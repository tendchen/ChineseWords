(() => {
  'use strict';

  const DATA = window.CW_DATA || { questions: [], textbookVocab: [], polyphones: [], miniGames: {} };
  const CONFIG = window.CW_CONFIG || { statsApiUrl: '' };
  const STORAGE_PROGRESS = 'cw_web_progress_v1';
  const STORAGE_STATS = 'cw_web_usage_stats_v1';
  const STORAGE_API_OVERRIDE = 'cw_web_stats_api_override_v1';

  const PUBLISHERS = [
    { id: 'MIXED', short: '混合', label: '混合版本', bg: '#F2EBFF', fg: '#7E57C2' },
    { id: 'KANG_HSUAN', short: '康軒', label: '康軒版', bg: '#E8F1FF', fg: '#3478F6' },
    { id: 'NAN_I', short: '南一', label: '南一版', bg: '#FFEFE6', fg: '#E96D2F' },
    { id: 'HAN_LIN', short: '翰林', label: '翰林版', bg: '#E0F5F0', fg: '#0E8F78' }
  ];

  const ELEMENTARY_GRADES = [
    { id: 'E1', short: '小一', label: '國小一年級' },
    { id: 'E2', short: '小二', label: '國小二年級' },
    { id: 'E3', short: '小三', label: '國小三年級' },
    { id: 'E4', short: '小四', label: '國小四年級' },
    { id: 'E5', short: '小五', label: '國小五年級' },
    { id: 'E6', short: '小六', label: '國小六年級' }
  ];

  const JUNIOR_GRADES = [
    { id: 'J1', short: '國一', label: '國中一年級' },
    { id: 'J2', short: '國二', label: '國中二年級' },
    { id: 'J3', short: '國三', label: '國中三年級' }
  ];

  const SENIOR_GRADES = [
    { id: 'S1', short: '高一', label: '高中一年級' },
    { id: 'S2', short: '高二', label: '高中二年級' },
    { id: 'S3', short: '高三', label: '高中三年級' }
  ];

  const CIRCLED_I_SVG = `
    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
      <circle cx="12" cy="12" r="10"></circle>
      <line x1="12" y1="16" x2="12" y2="11.5"></line>
      <circle cx="12" cy="8" r="0.9" fill="currentColor" stroke="none"></circle>
    </svg>
  `;

  // ==================== Utilities ====================
  function todayKey() {
    const d = new Date();
    const y = d.getFullYear();
    const m = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    return `${y}-${m}-${day}`;
  }

  function esc(str) {
    return String(str ?? '')
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;');
  }

  function shuffle(arr) {
    const copy = arr.slice();
    for (let i = copy.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1));
      [copy[i], copy[j]] = [copy[j], copy[i]];
    }
    return copy;
  }

  function formatDateTime(ts) {
    const d = new Date(ts);
    const mm = String(d.getMonth() + 1).padStart(2, '0');
    const dd = String(d.getDate()).padStart(2, '0');
    const hh = String(d.getHours()).padStart(2, '0');
    const mi = String(d.getMinutes()).padStart(2, '0');
    return `${mm}/${dd} ${hh}:${mi}`;
  }

  function getPublisherMeta(pubId) {
    return PUBLISHERS.find(p => p.id === pubId) || PUBLISHERS[0];
  }

  function showToast(msg) {
    const root = document.getElementById('toast-root');
    if (!root) return;
    root.innerHTML = `<div class="toast-pill">${esc(msg)}</div>`;
    clearTimeout(showToast._t);
    showToast._t = setTimeout(() => { root.innerHTML = ''; }, 2400);
  }

  // ==================== Speech (Web Speech API zh-TW) ====================
  const speechState = {
    slowMode: false,
    speak(text) {
      if (!('speechSynthesis' in window)) {
        showToast('此瀏覽器不支援語音朗讀');
        return;
      }
      try {
        window.speechSynthesis.cancel();
        const u = new SpeechSynthesisUtterance(text);
        u.lang = 'zh-TW';
        u.rate = this.slowMode ? 0.68 : 0.94;
        const voices = window.speechSynthesis.getVoices() || [];
        const twVoice = voices.find(v => /zh[-_]TW/i.test(v.lang)) || voices.find(v => /zh/i.test(v.lang));
        if (twVoice) u.voice = twVoice;
        window.speechSynthesis.speak(u);
      } catch (_) {
        showToast('語音朗讀初始化中，請再點一次');
      }
    },
    stop() {
      if ('speechSynthesis' in window) {
        try { window.speechSynthesis.cancel(); } catch (_) {}
      }
    }
  };

  // ==================== Progress Repository (localStorage) ====================
  function loadProgress() {
    const def = {
      totalAnswered: 0,
      totalCorrect: 0,
      bestQuizScore: 0,
      bestCompetitionScore: 0,
      bestWhackScore: 0,
      bestLinkScore: 0,
      memoryGamesCleared: 0,
      mistakes: {},
      recentScores: []
    };
    try {
      const raw = localStorage.getItem(STORAGE_PROGRESS);
      if (!raw) return def;
      return { ...def, ...JSON.parse(raw) };
    } catch (_) {
      return def;
    }
  }

  let progress = loadProgress();

  function saveProgress() {
    try { localStorage.setItem(STORAGE_PROGRESS, JSON.stringify(progress)); } catch (_) {}
  }

  function recordAnswer(qId, isCorrect) {
    progress.totalAnswered += 1;
    if (isCorrect) progress.totalCorrect += 1;

    const existing = progress.mistakes[qId];
    if (!isCorrect) {
      progress.mistakes[qId] = {
        questionId: qId,
        wrongCount: (existing ? existing.wrongCount : 0) + 1,
        reviewCorrectStreak: 0,
        lastWrongMillis: Date.now(),
        mastered: false
      };
    } else if (existing && !existing.mastered) {
      const nextStreak = existing.reviewCorrectStreak + 1;
      progress.mistakes[qId] = {
        ...existing,
        reviewCorrectStreak: nextStreak,
        mastered: nextStreak >= 2
      };
    }
    saveProgress();
  }

  function recordScore(modeTitle, score, maxScore, accuracyPercent, maxCombo, isComp) {
    if (isComp) progress.bestCompetitionScore = Math.max(progress.bestCompetitionScore, score);
    else progress.bestQuizScore = Math.max(progress.bestQuizScore, score);
    progress.recentScores.unshift({
      id: `${Date.now()}_${Math.random().toString(36).slice(2, 6)}`,
      modeTitle,
      score,
      maxScore,
      accuracyPercent,
      maxCombo,
      timestampMillis: Date.now()
    });
    progress.recentScores = progress.recentScores.slice(0, 12);
    saveProgress();
  }

  function getActiveMistakeCount() {
    return Object.values(progress.mistakes).filter(m => !m.mastered).length;
  }

  function getAccuracyPercent() {
    return progress.totalAnswered === 0 ? 0 : Math.round((progress.totalCorrect * 100) / progress.totalAnswered);
  }

  function getStudentRank() {
    const c = progress.totalCorrect;
    if (c >= 120) return '國學小博士';
    if (c >= 70) return '國字小狀元';
    if (c >= 35) return '字音字形高手';
    if (c >= 12) return '詞語探險家';
    return '國字小萌新';
  }

  // ==================== Cloudflare Worker / Local Usage Statistics ====================
  function getStatsApiBase() {
    try {
      const override = localStorage.getItem(STORAGE_API_OVERRIDE);
      if (override && override.trim()) return override.trim().replace(/\/+$/, '');
    } catch (_) {}
    if (CONFIG.statsApiUrl && CONFIG.statsApiUrl.trim()) {
      return CONFIG.statsApiUrl.trim().replace(/\/+$/, '');
    }
    return '';
  }

  function setStatsApiOverride(url) {
    const cleaned = (url || '').trim().replace(/\/+$/, '');
    try {
      if (cleaned) localStorage.setItem(STORAGE_API_OVERRIDE, cleaned);
      else localStorage.removeItem(STORAGE_API_OVERRIDE);
    } catch (_) {}
  }

  function loadLocalStats() {
    const today = todayKey();
    const def = {
      todayDate: today,
      webToday: 0,
      webTotal: 0,
      mobileToday: 0,
      mobileTotal: 0,
      isSyncedWithServer: false
    };
    try {
      const raw = localStorage.getItem(STORAGE_STATS);
      if (!raw) return def;
      const parsed = { ...def, ...JSON.parse(raw) };
      if (parsed.todayDate !== today) {
        parsed.todayDate = today;
        parsed.webToday = 0;
        parsed.mobileToday = 0;
      }
      return parsed;
    } catch (_) {
      return def;
    }
  }

  let usageStats = loadLocalStats();

  function saveLocalStats() {
    try { localStorage.setItem(STORAGE_STATS, JSON.stringify(usageStats)); } catch (_) {}
  }

  async function recordWebLaunchHit() {
    const today = todayKey();
    if (usageStats.todayDate !== today) {
      usageStats.todayDate = today;
      usageStats.webToday = 0;
      usageStats.mobileToday = 0;
    }
    usageStats.webToday += 1;
    usageStats.webTotal += 1;
    saveLocalStats();

    const apiBase = getStatsApiBase();
    if (!apiBase) return;
    try {
      const res = await fetch(`${apiBase}/api/stats/hit?platform=web`, { method: 'POST', cache: 'no-store' });
      if (res.ok) {
        const remote = await res.json();
        usageStats = {
          todayDate: remote.todayDate || today,
          webToday: Number(remote.webToday || 0),
          webTotal: Number(remote.webTotal || 0),
          mobileToday: Number(remote.mobileToday || 0),
          mobileTotal: Number(remote.mobileTotal || 0),
          isSyncedWithServer: true
        };
        saveLocalStats();
        if (state.showInfoModal) renderModal();
      }
    } catch (_) {
      usageStats.isSyncedWithServer = false;
    }
  }

  async function refreshUsageStatsFromServer(showFeedback = false) {
    const apiBase = getStatsApiBase();
    if (!apiBase) {
      usageStats.isSyncedWithServer = false;
      if (showFeedback) showToast('尚未設定 Cloudflare Worker 網址，目前顯示本機統計');
      if (state.showInfoModal) renderModal();
      return;
    }
    try {
      const res = await fetch(`${apiBase}/api/stats`, { cache: 'no-store' });
      if (res.ok) {
        const remote = await res.json();
        usageStats = {
          todayDate: remote.todayDate || todayKey(),
          webToday: Number(remote.webToday || 0),
          webTotal: Number(remote.webTotal || 0),
          mobileToday: Number(remote.mobileToday || 0),
          mobileTotal: Number(remote.mobileTotal || 0),
          isSyncedWithServer: true
        };
        saveLocalStats();
        if (showFeedback) showToast('已與 Cloudflare 雲端計數器同步最新數據');
      } else if (showFeedback) {
        showToast('同步失敗，請確認 Cloudflare Worker 網址是否正確');
      }
    } catch (_) {
      usageStats.isSyncedWithServer = false;
      if (showFeedback) showToast('無法連線至 Cloudflare Worker，顯示本機統計');
    }
    if (state.showInfoModal) renderModal();
  }

  // ==================== Question Filtering ====================
  function filterQuestions({
    type = null,
    difficulty = null,
    hardCategory = null,
    grade = null,
    publisher = 'MIXED',
    polyphoneOnly = false
  } = {}) {
    const exact = DATA.questions.filter(q =>
      (!type || q.type === type) &&
      (!difficulty || q.difficulty === difficulty) &&
      (!hardCategory || q.hardCategory === hardCategory) &&
      (!grade || q.grade === grade) &&
      (!polyphoneOnly || q.isPolyphone) &&
      (publisher === 'MIXED' || q.publisher === publisher || (difficulty === 'HARD' && q.publisher === 'MIXED'))
    );
    if (exact.length > 0 || publisher === 'MIXED') return exact;
    return DATA.questions.filter(q =>
      (!type || q.type === type) &&
      (!difficulty || q.difficulty === difficulty) &&
      (!hardCategory || q.hardCategory === hardCategory) &&
      (!grade || q.grade === grade) &&
      (!polyphoneOnly || q.isPolyphone)
    );
  }

  function buildMixedExam({
    count = 10,
    type = null,
    difficulty = null,
    hardCategory = null,
    grade = null,
    publisher = 'MIXED',
    polyphoneOnly = false
  } = {}) {
    const pool = filterQuestions({ type, difficulty, hardCategory, grade, publisher, polyphoneOnly });
    if (type || polyphoneOnly || pool.length <= count) return shuffle(pool).slice(0, count);
    const zy = shuffle(pool.filter(q => q.type === 'ZHUYIN'));
    const tp = shuffle(pool.filter(q => q.type === 'TYPO'));
    const su = shuffle(pool.filter(q => q.type === 'SENTENCE_USAGE'));
    const per = Math.floor(count / 3);
    const res = [...zy.slice(0, per), ...tp.slice(0, per), ...su.slice(0, per)];
    const rest = shuffle([...zy.slice(per), ...tp.slice(per), ...su.slice(per)]);
    res.push(...rest.slice(0, Math.max(0, count - res.length)));
    return shuffle(res);
  }

  function getQuestionById(id) {
    return DATA.questions.find(q => q.id === id) || null;
  }

  // ==================== App Navigation State ====================
  const state = {
    route: 'cover', // cover | main | polyphones | session | game_memory | game_whack | game_link
    tab: 'home',    // home | textbook | games | challenge | mistakes
    selectedPublisher: 'MIXED',
    selectedGrade: 'E1',
    mistakeFilter: 'active',
    showInfoModal: false,
    showCloudSettings: false,
    showQuizPicker: false,
    session: null,
    game: null
  };

  let activeTimer = null;
  function clearActiveTimer() {
    if (activeTimer) {
      clearInterval(activeTimer);
      activeTimer = null;
    }
  }

  // ==================== Launchers ====================
  function launchSession(mode, title, questions, meta = {}) {
    speechState.stop();
    clearActiveTimer();
    const list = questions.length > 0 ? questions : shuffle(DATA.questions).slice(0, 10);
    state.route = 'session';
    state.session = {
      mode,
      title,
      questions: list,
      meta,
      index: 0,
      answered: false,
      isCorrect: false,
      selectedIndex: -1,
      score: 0,
      correctCount: 0,
      answeredCount: 0,
      combo: 0,
      maxCombo: 0,
      hearts: 3,
      timeLeft: 90,
      wrongQuestions: [],
      finished: false
    };
    if (mode === 'COMPETITION') {
      activeTimer = setInterval(() => {
        if (!state.session || state.session.finished) {
          clearActiveTimer();
          return;
        }
        state.session.timeLeft -= 1;
        if (state.session.timeLeft <= 0) {
          finishSession();
        } else {
          const timerEl = document.getElementById('comp-timer');
          if (timerEl) timerEl.textContent = `⏱ ${state.session.timeLeft}秒`;
        }
      }, 1000);
    }
    render();
    window.scrollTo(0, 0);
  }

  function startPractice(opts = {}) {
    const pub = opts.publisher || state.selectedPublisher;
    const pubPrefix = pub === 'MIXED' ? '' : `${getPublisherMeta(pub).short}・`;
    const merged = { ...opts, publisher: pub };
    const qs = shuffle(filterQuestions(merged));
    const gradeLabel = [...ELEMENTARY_GRADES, ...JUNIOR_GRADES, ...SENIOR_GRADES].find(g => g.id === opts.grade)?.label || '';
    const title = opts.polyphoneOnly ? `${pubPrefix}多音字・自由練習`
      : opts.grade ? `${pubPrefix}${gradeLabel}・自由練習`
      : opts.hardCategory === 'COMMON_TRAP' ? '大家常錯・自由練習'
      : opts.hardCategory === 'RARE_WORD' ? '稀世生字・自由練習'
      : opts.hardCategory === 'JUNIOR_HIGH' ? '國中先修・自由練習'
      : opts.hardCategory === 'SENIOR_HIGH' ? '高中先修・自由練習'
      : opts.type === 'ZHUYIN' ? `${pubPrefix}選注音・自由練習`
      : opts.type === 'TYPO' ? `${pubPrefix}挑錯字・自由練習`
      : opts.type === 'SENTENCE_USAGE' ? `${pubPrefix}詞語造句・自由練習`
      : `${pubPrefix}綜合自由練習`;
    launchSession('PRACTICE', title, qs, merged);
  }

  function startQuiz(opts = {}) {
    const pub = opts.publisher || state.selectedPublisher;
    const pubPrefix = pub === 'MIXED' ? '' : `${getPublisherMeta(pub).short}・`;
    const merged = { ...opts, publisher: pub };
    const qs = buildMixedExam({ count: 10, ...merged });
    const gradeLabel = [...ELEMENTARY_GRADES, ...JUNIOR_GRADES, ...SENIOR_GRADES].find(g => g.id === opts.grade)?.label || '';
    const title = opts.polyphoneOnly ? `${pubPrefix}多音字・正式測驗`
      : opts.grade ? `${pubPrefix}${gradeLabel}・正式測驗`
      : opts.hardCategory === 'COMMON_TRAP' ? '大家常錯・正式測驗'
      : opts.hardCategory === 'RARE_WORD' ? '稀世生字・正式測驗'
      : opts.hardCategory === 'JUNIOR_HIGH' ? '國中先修・正式測驗'
      : opts.hardCategory === 'SENIOR_HIGH' ? '高中先修・正式測驗'
      : opts.difficulty === 'HARD' ? '魔王進階測驗'
      : opts.type === 'ZHUYIN' ? `${pubPrefix}選注音・專項測驗`
      : opts.type === 'TYPO' ? `${pubPrefix}挑錯字・專項測驗`
      : opts.type === 'SENTENCE_USAGE' ? `${pubPrefix}詞語造句・專項測驗`
      : `${pubPrefix}國小綜合正式測驗`;
    launchSession('QUIZ', title, qs, merged);
  }

  function startCompetition(difficulty = null) {
    const pub = difficulty === 'HARD' ? 'MIXED' : state.selectedPublisher;
    const qs = shuffle(filterQuestions({ difficulty, publisher: pub }));
    const title = difficulty === 'HARD' ? '全領域魔王極速競賽'
      : pub === 'MIXED' ? '極速競賽模式'
      : `${getPublisherMeta(pub).short}・極速競賽`;
    launchSession('COMPETITION', title, qs, { difficulty, publisher: pub });
  }

  function finishSession() {
    clearActiveTimer();
    const s = state.session;
    if (!s || s.finished) return;
    s.finished = true;
    const acc = s.answeredCount === 0 ? 0 : Math.round((s.correctCount * 100) / s.answeredCount);
    if (s.mode === 'QUIZ') {
      const finalScore = s.questions.length === 0 ? 0 : Math.round((s.correctCount * 100) / s.questions.length);
      s.score = finalScore;
      recordScore(s.title, finalScore, 100, acc, s.maxCombo, false);
    } else if (s.mode === 'COMPETITION') {
      recordScore(s.title, s.score, 0, acc, s.maxCombo, true);
    }
    render();
  }

  function answerCurrentQuestion(chosenIndex, isCorrect) {
    const s = state.session;
    if (!s || s.answered) return;
    const q = s.questions[s.index];
    s.answered = true;
    s.selectedIndex = chosenIndex;
    s.isCorrect = isCorrect;
    s.answeredCount += 1;

    recordAnswer(q.id, isCorrect);

    if (isCorrect) {
      s.correctCount += 1;
      s.combo += 1;
      s.maxCombo = Math.max(s.maxCombo, s.combo);
      if (s.mode === 'COMPETITION') {
        const multiplier = Math.min(3, 1 + Math.floor((s.combo - 1) / 3));
        s.score += 10 * multiplier;
      }
    } else {
      s.combo = 0;
      s.wrongQuestions.push(q);
      if (s.mode === 'COMPETITION') s.hearts -= 1;
    }
    render();
  }

  function nextQuestion() {
    const s = state.session;
    if (!s) return;
    speechState.stop();
    if (s.mode === 'COMPETITION' && s.hearts <= 0) {
      finishSession();
      return;
    }
    if (s.index + 1 >= s.questions.length) {
      if (s.mode === 'COMPETITION' && s.timeLeft > 0) {
        s.questions = shuffle(s.questions);
        s.index = 0;
        s.answered = false;
        s.selectedIndex = -1;
        render();
      } else {
        finishSession();
      }
    } else {
      s.index += 1;
      s.answered = false;
      s.selectedIndex = -1;
      render();
      window.scrollTo(0, 0);
    }
  }

  // ==================== Mini-Games Logic ====================
  function startMemoryGame(isHard) {
    clearActiveTimer();
    const pool = (DATA.miniGames.zhuyinPairs || []).filter(p => p.isHard === isHard);
    const picked = shuffle(pool).slice(0, 6);
    const cards = shuffle(picked.flatMap(p => [
      { uid: `${p.id}_w`, pairId: p.id, text: p.displayWord, kind: 'word', tip: p.tip, matched: false },
      { uid: `${p.id}_z`, pairId: p.id, text: p.zhuyin, kind: 'zhuyin', tip: p.tip, matched: false }
    ]));
    state.route = 'game_memory';
    state.game = {
      isHard,
      cards,
      opened: [],
      moves: 0,
      locked: false,
      lastTip: '翻開一張詞語卡和一張注音卡，找出正確配對！',
      won: false
    };
    render();
  }

  function flipMemoryCard(idx) {
    const g = state.game;
    if (!g || g.locked || g.won) return;
    const card = g.cards[idx];
    if (card.matched || g.opened.includes(idx)) return;
    g.opened.push(idx);
    render();
    if (g.opened.length === 2) {
      g.moves += 1;
      g.locked = true;
      const [aIdx, bIdx] = g.opened;
      const a = g.cards[aIdx];
      const b = g.cards[bIdx];
      if (a.pairId === b.pairId && a.kind !== b.kind) {
        a.matched = true;
        b.matched = true;
        g.lastTip = `配對成功！${a.tip}`;
        g.opened = [];
        g.locked = false;
        if (g.cards.every(c => c.matched)) {
          g.won = true;
          progress.memoryGamesCleared += 1;
          saveProgress();
        }
        render();
      } else {
        setTimeout(() => {
          if (state.route === 'game_memory' && state.game === g) {
            g.opened = [];
            g.locked = false;
            render();
          }
        }, 720);
      }
    }
  }

  function buildWhackBoard(isHard) {
    const typoPool = (DATA.miniGames.typoWhackItems || []).filter(t => isHard ? true : !t.isHard);
    const typos = shuffle(typoPool).slice(0, 2).map(t => ({
      text: t.wrongWord, isTypo: true, correctWord: t.correctWord, tip: t.tip, status: null
    }));
    const corrects = shuffle(DATA.miniGames.correctWordsPool || []).slice(0, 4).map(w => ({
      text: w, isTypo: false, correctWord: w, tip: `「${w}」沒有錯字喔！`, status: null
    }));
    return shuffle([...typos, ...corrects]);
  }

  function startWhackGame(isHard) {
    clearActiveTimer();
    state.route = 'game_whack';
    state.game = {
      isHard, timeLeft: 45, score: 0, combo: 0,
      tiles: buildWhackBoard(isHard),
      feedback: '快找出有「錯別字」的詞語並點擊它！',
      finished: false
    };
    activeTimer = setInterval(() => {
      const g = state.game;
      if (state.route !== 'game_whack' || !g || g.finished) { clearActiveTimer(); return; }
      g.timeLeft -= 1;
      if (g.timeLeft <= 0) {
        g.finished = true;
        clearActiveTimer();
        progress.bestWhackScore = Math.max(progress.bestWhackScore, g.score);
        saveProgress();
        render();
      } else {
        const el = document.getElementById('whack-timer');
        if (el) el.textContent = `⏱ ${g.timeLeft}秒`;
      }
    }, 1000);
    render();
  }

  function tapWhackTile(idx) {
    const g = state.game;
    if (!g || g.finished) return;
    const t = g.tiles[idx];
    if (t.status) return;
    if (t.isTypo) {
      t.status = 'hit-ok';
      g.combo += 1;
      g.score += 10 + Math.min(20, (g.combo - 1) * 5);
      g.feedback = `抓到了！「${t.text}」應為「${t.correctWord}」（${t.tip}）`;
    } else {
      t.status = 'hit-bad';
      g.combo = 0;
      g.score = Math.max(0, g.score - 5);
      g.feedback = `哎呀！${t.tip}`;
    }
    const remainingTypos = g.tiles.filter(x => x.isTypo && !x.status).length;
    render();
    if (remainingTypos === 0) {
      setTimeout(() => {
        if (state.route === 'game_whack' && state.game === g && !g.finished) {
          g.tiles = buildWhackBoard(g.isHard);
          render();
        }
      }, 420);
    }
  }

  function startLinkGame(isHard) {
    clearActiveTimer();
    const pool = shuffle((DATA.miniGames.meaningLinkPairs || []).filter(p => p.isHard === isHard));
    const rounds = [pool.slice(0, 4), pool.slice(4, 8), pool.slice(8, 12)].filter(r => r.length >= 2);
    state.route = 'game_link';
    state.game = {
      isHard, rounds, roundIndex: 0,
      board: { left: shuffle(rounds[0] || []), right: shuffle(rounds[0] || []), matchedIds: [] },
      selectedLeft: null, wrongPair: null, score: 0, finished: false
    };
    render();
  }

  function selectLinkLeft(id) {
    const g = state.game;
    if (!g || g.finished || g.board.matchedIds.includes(id)) return;
    g.selectedLeft = id;
    g.wrongPair = null;
    render();
  }

  function selectLinkRight(id) {
    const g = state.game;
    if (!g || g.finished || !g.selectedLeft || g.board.matchedIds.includes(id)) return;
    if (g.selectedLeft === id) {
      g.board.matchedIds.push(id);
      g.selectedLeft = null;
      g.score += 15;
      if (g.board.matchedIds.length === g.board.left.length) {
        if (g.roundIndex + 1 >= g.rounds.length) {
          g.finished = true;
          progress.bestLinkScore = Math.max(progress.bestLinkScore, g.score);
          saveProgress();
        } else {
          g.roundIndex += 1;
          const items = g.rounds[g.roundIndex];
          g.board = { left: shuffle(items), right: shuffle(items), matchedIds: [] };
        }
      }
      render();
    } else {
      g.wrongPair = [g.selectedLeft, id];
      g.score = Math.max(0, g.score - 3);
      render();
      setTimeout(() => {
        if (state.route === 'game_link' && state.game === g) {
          g.wrongPair = null;
          g.selectedLeft = null;
          render();
        }
      }, 500);
    }
  }

  // ==================== Shared UI Helpers ====================
  function renderPublisherChips() {
    return `
      <div class="chip-row">
        ${PUBLISHERS.map(p => `
          <button class="chip ${state.selectedPublisher === p.id ? 'active' : ''}" data-action="select-publisher" data-pub="${p.id}">
            ${p.label}
          </button>
        `).join('')}
      </div>
    `;
  }

  // ==================== Render Views ====================
  function renderCover() {
    return `
      <div class="cover-screen">
        <div class="cover-top">
          <div class="cover-pill">✨ 康軒・南一・翰林課本生字・多音字</div>
          <button class="circled-info-btn" data-action="open-info" aria-label="App 介紹與使用統計" title="App 介紹與使用統計">
            ${CIRCLED_I_SVG}
          </button>
        </div>

        <div class="cover-center">
          <div class="emblem-wrap">
            <div class="orbit-badge orbit-1"><strong>音</strong><span>多音字</span></div>
            <div class="orbit-badge orbit-2"><strong>形</strong><span>挑錯字</span></div>
            <div class="orbit-badge orbit-3"><strong>義</strong><span>選造句</span></div>
            <div class="emblem-tile">
              <span class="emblem-char">字</span>
              <span class="emblem-zy"><span>ㄗ</span><span>ˋ</span></span>
              <span class="emblem-seal">達人</span>
            </div>
            <div class="orbit-sound">🔊</div>
          </div>

          <div>
            <h1 class="cover-title">國字小達人</h1>
            <p class="cover-subtitle">字音・多音字・字形・字義 全方位互動學習寶典</p>
          </div>

          <div class="cover-chips">
            <span class="cover-chip">康軒・南一・翰林三版本</span>
            <span class="cover-chip">多音字寶典</span>
            <span class="cover-chip">語音朗讀</span>
            <span class="cover-chip">三款漢字小遊戲</span>
            <span class="cover-chip">國一～高三先修</span>
          </div>
        </div>

        <div class="cover-footer">
          <button class="cta-btn" data-action="enter-app">
            開始探索國字世界 <span>➜</span>
          </button>
          <div class="cover-note">內含 ${DATA.questions.length} 題精選字音・多音字・字形・造句與三版本課本生字</div>
        </div>
      </div>
    `;
  }

  function renderHomeTab() {
    const activeMistakes = getActiveMistakeCount();
    const curPub = getPublisherMeta(state.selectedPublisher);
    return `
      <div class="hero-card">
        <div class="hero-header">
          <div>
            <h1 class="hero-title">國字小達人</h1>
            <p class="hero-sub">康軒・南一・翰林課本生字・多音字・國高中先修</p>
          </div>
          <div class="hero-right">
            <span class="rank-pill">🎓 ${esc(getStudentRank())}</span>
            <button class="circled-info-btn" data-action="open-info" aria-label="App 介紹與使用統計" title="App 介紹與使用統計">
              ${CIRCLED_I_SVG}
            </button>
          </div>
        </div>
        <div class="hero-stats">
          <div class="hero-stat">
            <div class="hero-stat-val">${progress.totalAnswered} 題</div>
            <div class="hero-stat-lbl">累計答題</div>
          </div>
          <div class="hero-stat">
            <div class="hero-stat-val">${getAccuracyPercent()}%</div>
            <div class="hero-stat-lbl">平均正確率</div>
          </div>
          <div class="hero-stat">
            <div class="hero-stat-val">${progress.bestCompetitionScore} 分</div>
            <div class="hero-stat-lbl">競賽最高</div>
          </div>
        </div>
      </div>

      <div class="card col" style="gap:8px">
        <div class="row-between">
          <span class="bold" style="font-size:14px">📚 課本版本選擇</span>
          <span class="small bold" style="color:var(--jade)">目前：${curPub.label}</span>
        </div>
        ${renderPublisherChips()}
      </div>

      ${activeMistakes > 0 ? `
        <button class="mistake-banner" data-action="goto-tab" data-tab="mistakes">
          <div class="mode-icon" style="background:var(--crimson);color:#fff;border-radius:50%">📝</div>
          <div class="mode-body">
            <div class="bold" style="color:var(--crimson);font-size:15px">你有 ${activeMistakes} 題常錯題等待複習！</div>
            <div class="muted small">點我進入錯題本，重複練習直到精熟</div>
          </div>
        </button>
      ` : ''}

      <h2 class="section-title">選擇學習模式</h2>
      <div class="col">
        <button class="card card-clickable mode-card" data-action="start-practice">
          <div class="mode-icon" style="background:var(--jade-soft);color:var(--jade)">📖</div>
          <div class="mode-body">
            <div class="mode-top">
              <span class="mode-name">自由練習模式</span>
              <span class="pill" style="background:var(--jade-soft);color:var(--jade)">${curPub.short}暖身</span>
            </div>
            <div class="mode-desc">附提示與詳細解析，不限時間輕鬆學</div>
          </div>
        </button>

        <button class="card card-clickable mode-card" data-action="open-quiz-picker">
          <div class="mode-icon" style="background:var(--blue-soft);color:var(--blue)">✅</div>
          <div class="mode-body">
            <div class="mode-top">
              <span class="mode-name">正式測驗模式</span>
              <span class="pill" style="background:var(--blue-soft);color:var(--blue)">
                ${progress.bestQuizScore > 0 ? `最佳 ${progress.bestQuizScore} 分` : '計分評等'}
              </span>
            </div>
            <div class="mode-desc">10 題綜合評分（滿分 100 分），自動收錄錯題</div>
          </div>
        </button>

        <button class="card card-clickable mode-card" data-action="start-competition">
          <div class="mode-icon" style="background:var(--amber-soft);color:#C47705">⚡</div>
          <div class="mode-body">
            <div class="mode-top">
              <span class="mode-name">極速競賽模式</span>
              <span class="pill" style="background:var(--amber-soft);color:#C47705">
                ${progress.bestCompetitionScore > 0 ? `最高 ${progress.bestCompetitionScore}` : '限時搶分'}
              </span>
            </div>
            <div class="mode-desc">90 秒限時挑戰＋3 顆愛心＋連擊倍率加分！</div>
          </div>
        </button>
      </div>

      <h2 class="section-title">三大題型專項訓練</h2>
      <div class="quick-grid">
        <button class="quick-tile" style="background:var(--blue-soft);border-color:rgba(52,120,246,0.28)" data-action="start-type" data-type="ZHUYIN">
          <span class="quick-tile-icon">🗣️</span>
          <span class="quick-tile-title" style="color:var(--blue)">選注音</span>
          <span class="quick-tile-sub">字音辨識</span>
        </button>
        <button class="quick-tile" style="background:var(--orange-soft);border-color:rgba(233,109,47,0.28)" data-action="start-type" data-type="TYPO">
          <span class="quick-tile-icon">🔍</span>
          <span class="quick-tile-title" style="color:var(--orange)">挑錯字</span>
          <span class="quick-tile-sub">字形抓漏</span>
        </button>
        <button class="quick-tile" style="background:var(--purple-soft);border-color:rgba(126,87,194,0.28)" data-action="start-type" data-type="SENTENCE_USAGE">
          <span class="quick-tile-icon">📚</span>
          <span class="quick-tile-title" style="color:var(--purple)">選造句</span>
          <span class="quick-tile-sub">詞語字義</span>
        </button>
      </div>

      <button class="spotlight-card" style="background:var(--purple-soft);border:1px solid rgba(126,87,194,0.25)" data-action="open-polyphones">
        <div class="mode-icon" style="background:var(--purple);color:#fff">🔤</div>
        <div class="mode-body">
          <div class="bold" style="color:var(--purple);font-size:15px">多音字寶典 ＆ 破音字專項特訓</div>
          <div class="small" style="color:#4E3A78">收錄 ${(DATA.polyphones || []).length} 組必學多音字（長、行、樂、和、著、得、差、強…）語音對照＋測驗！</div>
        </div>
      </button>

      <button class="spotlight-card" style="background:var(--jade-soft)" data-action="goto-tab" data-tab="textbook">
        <div class="mode-icon" style="background:var(--jade);color:#fff">📕</div>
        <div class="mode-body">
          <div class="bold" style="color:var(--jade-dark);font-size:15px">國小 1~6 年級課本生字（康軒／南一／翰林）</div>
          <div class="small" style="color:#20574C">共 ${(DATA.textbookVocab || []).length} 個課本生字、田字格與台灣國語語音朗讀！</div>
        </div>
      </button>

      <button class="spotlight-card" style="background:var(--amber-soft)" data-action="goto-tab" data-tab="challenge">
        <div class="mode-icon" style="background:var(--orange);color:#fff">🔥</div>
        <div class="mode-body">
          <div class="bold" style="color:#8F4209;font-size:15px">難題挑戰 ＆ 國一～高三先修體驗</div>
          <div class="small" style="color:#7C4A1D">大家常錯字、稀世生字與國高中經典題庫搶先體驗！</div>
        </div>
      </button>

      ${progress.recentScores.length > 0 ? `
        <h2 class="section-title">最近測驗與競賽紀錄</h2>
        <div class="col">
          ${progress.recentScores.slice(0, 5).map(r => `
            <div class="card row-between">
              <div class="row">
                <span style="font-size:24px">🏆</span>
                <div>
                  <div class="bold" style="font-size:14px">${esc(r.modeTitle)}</div>
                  <div class="muted small">${formatDateTime(r.timestampMillis)} ・ 正確率 ${r.accuracyPercent}% ・ 連擊 ${r.maxCombo}</div>
                </div>
              </div>
              <div class="bold" style="color:var(--jade);font-size:16px">
                ${r.maxScore > 0 ? `${r.score}/${r.maxScore}` : `${r.score} 分`}
              </div>
            </div>
          `).join('')}
        </div>
      ` : ''}
    `;
  }

  function renderTextbookTab() {
    const curPub = getPublisherMeta(state.selectedPublisher);
    const items = DATA.textbookVocab.filter(v =>
      v.grade === state.selectedGrade &&
      (state.selectedPublisher === 'MIXED' || v.publisher === state.selectedPublisher)
    );
    const gradeObj = ELEMENTARY_GRADES.find(g => g.id === state.selectedGrade) || ELEMENTARY_GRADES[0];

    return `
      <div class="row-between">
        <div>
          <h1 class="section-title" style="font-size:21px">國小 1~6 年級課本生字</h1>
          <div class="muted small">支援康軒／南一／翰林與混合版本・語音朗讀</div>
        </div>
        <button class="btn btn-sm ${speechState.slowMode ? 'btn-amber' : 'btn-soft'}" data-action="toggle-slow">
          ${speechState.slowMode ? '🐢 慢速' : '🔊 正常'}
        </button>
      </div>

      ${renderPublisherChips()}

      <div class="chip-row">
        ${ELEMENTARY_GRADES.map(g => `
          <button class="chip ${g.id === state.selectedGrade ? 'active' : ''}" data-action="select-grade" data-grade="${g.id}">
            ${g.short}
          </button>
        `).join('')}
      </div>

      <div class="card" style="background:var(--jade-soft);border-color:rgba(14,143,120,0.25)">
        <div class="bold" style="color:var(--jade-dark);font-size:16px">${curPub.label}・${gradeObj.label}（${items.length} 個生字）</div>
        <div class="small" style="color:#245E52;margin-top:2px">讀完生字後，馬上挑戰本版本本年級的注音測驗！</div>
        <div class="grid-2" style="margin-top:10px">
          <button class="btn btn-primary btn-sm" data-action="grade-practice" data-grade="${gradeObj.id}">📖 本年級練習</button>
          <button class="btn btn-blue btn-sm" data-action="grade-quiz" data-grade="${gradeObj.id}">✅ 本年級測驗</button>
        </div>
      </div>

      <button class="spotlight-card" style="background:var(--purple-soft);padding:12px 14px" data-action="open-polyphones">
        <div class="mode-icon" style="width:40px;height:40px;font-size:20px;background:var(--purple);color:#fff">🔤</div>
        <div class="mode-body">
          <div class="bold" style="color:var(--purple);font-size:14px">多音字寶典（破音字專區）</div>
          <div class="small" style="color:#4E3A78">查看 24 組多音字完整對照與測驗 →</div>
        </div>
      </button>

      <div class="col">
        ${items.map(v => {
          const pm = getPublisherMeta(v.publisher);
          return `
            <div class="card vocab-card">
              <div class="vocab-top">
                <div class="tianzige-box">
                  <div class="tianzige-char">${esc(v.character)}</div>
                  <div class="tianzige-zy">${esc(v.zhuyin)}</div>
                </div>
                <div style="flex:1;min-width:0">
                  <div class="row-between">
                    <div class="row" style="gap:5px;flex-wrap:wrap">
                      <span class="pill" style="background:${pm.bg};color:${pm.fg}">${pm.short}</span>
                      <span class="pill" style="background:var(--amber-soft);color:#9B5800">${esc(v.radical)}部・${v.strokeCount}畫</span>
                    </div>
                    <button class="btn btn-sm btn-soft" data-action="speak" data-text="${esc(`${v.character}，${v.words.join('，')}`)}">🔊</button>
                  </div>
                  <div class="word-tags">
                    ${v.words.map(w => `<button class="word-tag" data-action="speak" data-text="${esc(w)}">${esc(w)} 🔊</button>`).join('')}
                  </div>
                </div>
              </div>
              <div class="vocab-example">
                <div class="row-between" style="margin-bottom:4px">
                  <span class="small bold" style="color:var(--jade-dark)">例句</span>
                  <button class="btn btn-sm btn-soft" style="padding:3px 9px" data-action="speak" data-text="${esc(v.exampleSentence)}">🔊 朗讀例句</button>
                </div>
                <div>${esc(v.exampleSentence)}</div>
              </div>
              <div class="muted small">💡 ${esc(v.meaningTip)}</div>
            </div>
          `;
        }).join('')}
      </div>
    `;
  }

  function renderPolyphonesScreen() {
    const curPub = getPublisherMeta(state.selectedPublisher);
    const list = (DATA.polyphones || []).filter(p =>
      state.selectedPublisher === 'MIXED' || p.publisher === state.selectedPublisher || p.publisher === 'MIXED'
    );
    const readingColors = ['#3478F6', '#E96D2F', '#7E57C2'];

    return `
      <div class="session-screen">
        <div class="session-topbar">
          <button class="btn btn-sm btn-soft" data-action="exit-to-main">← 返回</button>
          <div class="bold" style="font-size:16px">🔤 多音字寶典（破音字專區）</div>
          <button class="btn btn-sm ${speechState.slowMode ? 'btn-amber' : 'btn-soft'}" data-action="toggle-slow">
            ${speechState.slowMode ? '🐢' : '🔊'}
          </button>
        </div>

        ${renderPublisherChips()}

        <div class="card" style="background:var(--purple-soft);border-color:rgba(126,87,194,0.28)">
          <div class="bold" style="color:var(--purple);font-size:16px">${curPub.label}・多音字精選（共 ${list.length} 字）</div>
          <div class="small muted" style="margin-top:3px">點詞語或例句就能聽發音對照，記熟後馬上來測驗！</div>
          <div class="grid-2" style="margin-top:10px">
            <button class="btn btn-soft btn-sm" data-action="poly-practice">📖 多音字練習</button>
            <button class="btn btn-sm" style="background:var(--purple);color:#fff" data-action="poly-quiz">✅ 多音字 10 題測驗</button>
          </div>
        </div>

        <div class="col">
          ${list.map(entry => {
            const pm = getPublisherMeta(entry.publisher);
            return `
              <div class="card col">
                <div class="row" style="gap:12px">
                  <div class="tianzige-box" style="width:66px;height:66px">
                    <div class="tianzige-char" style="font-size:34px">${esc(entry.character)}</div>
                  </div>
                  <div style="flex:1">
                    <div class="bold" style="font-size:16px">「${esc(entry.character)}」有 ${entry.readings.length} 種讀音</div>
                    <div class="row" style="margin-top:5px;gap:6px">
                      <span class="pill" style="background:${pm.bg};color:${pm.fg}">${pm.label}</span>
                      ${entry.difficulty === 'HARD' ? `<span class="pill" style="background:var(--crimson-soft);color:var(--crimson)">進階必考</span>` : ''}
                    </div>
                  </div>
                </div>

                ${entry.readings.map((r, idx) => `
                  <div class="vocab-example col" style="gap:6px">
                    <div class="row" style="flex-wrap:wrap">
                      <span class="pill" style="background:${readingColors[idx % readingColors.length]};color:#fff;font-size:14px;padding:3px 10px">${esc(r.zhuyin)}</span>
                      <span class="bold small">${esc(r.meaning)}</span>
                    </div>
                    <div class="word-tags" style="margin-top:0">
                      ${r.words.map(w => `<button class="word-tag" data-action="speak" data-text="${esc(w)}">${esc(w)} 🔊</button>`).join('')}
                    </div>
                    <div class="row-between">
                      <span class="small">${esc(r.exampleSentence)}</span>
                      <button class="btn btn-sm btn-soft" style="flex-shrink:0" data-action="speak" data-text="${esc(r.exampleSentence)}">🔊</button>
                    </div>
                  </div>
                `).join('')}

                <div class="small bold" style="color:var(--jade-dark)">💡 辨別秘訣：${esc(entry.tip)}</div>
              </div>
            `;
          }).join('')}
        </div>
      </div>
    `;
  }

  function renderGamesTab() {
    return `
      <div>
        <h1 class="section-title" style="font-size:22px">漢字小遊戲樂園</h1>
        <div class="muted small">邊玩邊記字音、字形與成語字義，支援國小標準與魔王難題模式！</div>
      </div>

      <div class="card col">
        <div class="row">
          <div class="mode-icon" style="background:var(--blue-soft);color:var(--blue)">🃏</div>
          <div class="mode-body">
            <div class="mode-top">
              <span class="mode-name">注音翻翻樂</span>
              <span class="pill" style="background:var(--blue-soft);color:var(--blue)">已通關 ${progress.memoryGamesCleared} 次</span>
            </div>
            <div class="mode-desc">翻開 12 張卡片，把多音字詞語和正確注音配對起來！</div>
          </div>
        </div>
        <div class="grid-2">
          <button class="btn btn-blue btn-sm" data-action="play-memory" data-hard="0">國小標準模式</button>
          <button class="btn btn-crimson btn-sm" data-action="play-memory" data-hard="1">🔥 魔王難題版</button>
        </div>
      </div>

      <div class="card col">
        <div class="row">
          <div class="mode-icon" style="background:var(--orange-soft);color:var(--orange)">🔨</div>
          <div class="mode-body">
            <div class="mode-top">
              <span class="mode-name">錯字抓抓樂</span>
              <span class="pill" style="background:var(--orange-soft);color:var(--orange)">最高 ${progress.bestWhackScore} 分</span>
            </div>
            <div class="mode-desc">45 秒眼明手快！專打寫錯字的詞語，別誤傷正確詞語喔！</div>
          </div>
        </div>
        <div class="grid-2">
          <button class="btn btn-amber btn-sm" data-action="play-whack" data-hard="0">國小標準模式</button>
          <button class="btn btn-crimson btn-sm" data-action="play-whack" data-hard="1">🔥 魔王難題版</button>
        </div>
      </div>

      <div class="card col">
        <div class="row">
          <div class="mode-icon" style="background:var(--purple-soft);color:var(--purple)">🔗</div>
          <div class="mode-body">
            <div class="mode-top">
              <span class="mode-name">詞義連連看</span>
              <span class="pill" style="background:var(--purple-soft);color:var(--purple)">最高 ${progress.bestLinkScore} 分</span>
            </div>
            <div class="mode-desc">將左邊的成語與右邊正確解釋連起來，一共 3 回合！</div>
          </div>
        </div>
        <div class="grid-2">
          <button class="btn btn-primary btn-sm" data-action="play-link" data-hard="0">國小標準模式</button>
          <button class="btn btn-crimson btn-sm" data-action="play-link" data-hard="1">🔥 魔王難題版</button>
        </div>
      </div>
    `;
  }

  function renderChallengeTab() {
    const commonCount = filterQuestions({ hardCategory: 'COMMON_TRAP' }).length;
    const rareCount = filterQuestions({ hardCategory: 'RARE_WORD' }).length;
    const previewHard = filterQuestions({ difficulty: 'HARD' }).slice(0, 8);

    const renderStageCards = (grades, color) => `
      <div class="col">
        ${grades.map(g => {
          const cnt = filterQuestions({ grade: g.id }).length;
          return `
            <div class="card row-between">
              <div>
                <div class="bold" style="color:${color}">${g.label} 先修題庫</div>
                <div class="muted small">收錄 ${cnt} 題經典字音、字形與成語造句</div>
              </div>
              <div class="row">
                <button class="btn btn-sm btn-soft" data-action="adv-practice" data-grade="${g.id}">練習</button>
                <button class="btn btn-sm" style="background:${color};color:#fff" data-action="adv-quiz" data-grade="${g.id}">測驗</button>
              </div>
            </div>
          `;
        }).join('')}
      </div>
    `;

    return `
      <div class="hero-card" style="background:linear-gradient(135deg,#C92A3E 0%,#E86F2C 100%)">
        <div>
          <h1 class="hero-title" style="font-size:23px">🔥 難題挑戰 ＆ 國高中先修</h1>
          <p class="hero-sub">收錄大人常錯高頻字、稀世生字，並開放國中 1~3 年級與高中 1~3 年級搶先體驗！</p>
        </div>
        <button class="btn btn-amber btn-block" data-action="start-hard-competition">
          ⚡ 挑戰全領域魔王 90 秒極速競賽
        </button>
      </div>

      <h2 class="section-title">大人也常錯 ＆ 稀世生字</h2>
      <div class="grid-2">
        <div class="card col">
          <div class="bold" style="color:var(--crimson)">🎯 大家常錯 (${commonCount}題)</div>
          <div class="muted small">角色、步驟、按部就班、差強人意…</div>
          <button class="btn btn-crimson btn-sm" data-action="cat-practice" data-cat="COMMON_TRAP">練習</button>
          <button class="btn btn-soft btn-sm" data-action="cat-quiz" data-cat="COMMON_TRAP">10 題測驗</button>
        </div>
        <div class="card col">
          <div class="bold" style="color:var(--purple)">💎 稀世生字 (${rareCount}題)</div>
          <div class="muted small">戛然而止、瞠目結舌、怙惡不悛…</div>
          <button class="btn btn-sm" style="background:var(--purple);color:#fff" data-action="cat-practice" data-cat="RARE_WORD">練習</button>
          <button class="btn btn-soft btn-sm" data-action="cat-quiz" data-cat="RARE_WORD">10 題測驗</button>
        </div>
      </div>

      <h2 class="section-title">國中 1~3 年級先修區</h2>
      ${renderStageCards(JUNIOR_GRADES, '#3478F6')}

      <h2 class="section-title">高中 1~3 年級先修區</h2>
      ${renderStageCards(SENIOR_GRADES, '#7E57C2')}

      <h2 class="section-title">難字小百科（點喇叭聽讀音）</h2>
      <div class="col">
        ${previewHard.map(q => {
          const title = q.type === 'ZHUYIN' ? `${q.targetWord}（${q.targetChar}：${q.options[q.correctIndex]}）`
            : q.type === 'TYPO' ? `${q.correctWord}（易誤寫：${q.wrongChar}）`
            : `${q.targetWord}（${q.wordMeaning}）`;
          const speakText = q.type === 'ZHUYIN' ? `${q.targetWord}。${q.promptSentence.replace(/[「」]/g, '')}`
            : q.type === 'TYPO' ? `${q.correctWord}。${q.correctedSentence}`
            : `${q.targetWord}，意思是${q.wordMeaning}`;
          return `
            <div class="card">
              <div class="row-between">
                <div class="bold" style="font-size:15px">${esc(title)}</div>
                <button class="btn btn-sm btn-soft" data-action="speak" data-text="${esc(speakText)}">🔊</button>
              </div>
              <div class="muted small" style="margin-top:6px">${esc(q.explanation)}</div>
            </div>
          `;
        }).join('')}
      </div>
    `;
  }

  function renderMistakesTab() {
    const entries = Object.values(progress.mistakes)
      .map(rec => ({ rec, q: getQuestionById(rec.questionId) }))
      .filter(x => x.q)
      .sort((a, b) => (b.rec.wrongCount - a.rec.wrongCount) || (b.rec.lastWrongMillis - a.rec.lastWrongMillis));

    const active = entries.filter(x => !x.rec.mastered);
    const mastered = entries.filter(x => x.rec.mastered);
    const shown = state.mistakeFilter === 'active' ? active
      : state.mistakeFilter === 'mastered' ? mastered
      : entries;

    return `
      <div>
        <h1 class="section-title" style="font-size:22px">智慧錯題本</h1>
        <div class="muted small">答錯會自動收錄；重複複習「連續答對 2 次」自動標記已精熟！</div>
      </div>

      <div class="grid-2">
        <div class="card center" style="background:var(--crimson-soft)">
          <div class="bold" style="font-size:26px;color:var(--crimson)">${active.length}</div>
          <div class="small bold" style="color:var(--crimson)">待複習錯題</div>
        </div>
        <div class="card center" style="background:var(--green-soft)">
          <div class="bold" style="font-size:26px;color:var(--green)">${mastered.length}</div>
          <div class="small bold" style="color:var(--green)">已精熟掌握</div>
        </div>
      </div>

      ${active.length > 0 ? `
        <button class="btn btn-crimson btn-block" style="height:48px;font-size:16px" data-action="drill-mistakes">
          🎯 開始錯題重複特訓（${active.length} 題）
        </button>
      ` : ''}

      <div class="chip-row">
        <button class="chip ${state.mistakeFilter === 'active' ? 'active' : ''}" data-action="mistake-filter" data-filter="active">待複習 (${active.length})</button>
        <button class="chip ${state.mistakeFilter === 'mastered' ? 'active' : ''}" data-action="mistake-filter" data-filter="mastered">已精熟 (${mastered.length})</button>
        <button class="chip ${state.mistakeFilter === 'all' ? 'active' : ''}" data-action="mistake-filter" data-filter="all">全部 (${entries.length})</button>
      </div>

      ${shown.length === 0 ? `
        <div class="card center col" style="padding:28px 16px">
          <div style="font-size:40px">🌟</div>
          <div class="bold" style="font-size:17px">${entries.length === 0 ? '目前沒有錯題，表現超棒！' : '這個分類目前是空的喔！'}</div>
          <div class="muted small">快去做練習或測驗，系統會自動幫你記錄容易搞混的題目</div>
          <button class="btn btn-primary" data-action="start-practice">馬上去練習</button>
        </div>
      ` : `
        <div class="col">
          ${shown.map(({ rec, q }) => {
            const headline = q.type === 'ZHUYIN' ? `【選注音】${q.targetWord}（${q.targetChar}：${q.options[q.correctIndex]}）`
              : q.type === 'TYPO' ? `【挑錯字】${q.wrongChar} → ${q.correctChar}（${q.correctWord}）`
              : `【選造句】${q.targetWord}（${q.wordMeaning}）`;
            return `
              <div class="card col">
                <div class="row-between">
                  <span class="pill" style="background:${rec.mastered ? 'var(--green-soft)' : 'var(--crimson-soft)'};color:${rec.mastered ? 'var(--green)' : 'var(--crimson)'}">
                    ${rec.mastered ? '✓ 已精熟' : `錯 ${rec.wrongCount} 次 ・ 連對 ${rec.reviewCorrectStreak}/2`}
                  </span>
                  <div class="row">
                    <button class="btn btn-sm btn-soft" data-action="toggle-mastered" data-id="${esc(q.id)}">${rec.mastered ? '移回複習' : '標記精熟'}</button>
                    <button class="btn btn-sm btn-soft" data-action="remove-mistake" data-id="${esc(q.id)}">刪除</button>
                  </div>
                </div>
                <div class="bold" style="font-size:15px">${esc(headline)}</div>
                <div class="muted small">${esc(q.explanation)}</div>
              </div>
            `;
          }).join('')}
        </div>
      `}
    `;
  }

  function renderMain() {
    const activeMistakes = getActiveMistakeCount();
    let content = '';
    if (state.tab === 'home') content = renderHomeTab();
    else if (state.tab === 'textbook') content = renderTextbookTab();
    else if (state.tab === 'games') content = renderGamesTab();
    else if (state.tab === 'challenge') content = renderChallengeTab();
    else if (state.tab === 'mistakes') content = renderMistakesTab();

    const tabs = [
      { id: 'home', icon: '🏠', label: '學習' },
      { id: 'textbook', icon: '📖', label: '課本' },
      { id: 'games', icon: '🎮', label: '小遊戲' },
      { id: 'challenge', icon: '🔥', label: '難題' },
      { id: 'mistakes', icon: '📝', label: '錯題本', badge: activeMistakes }
    ];

    return `
      <main class="main-content">${content}</main>
      <nav class="bottom-nav" aria-label="主導覽列">
        ${tabs.map(t => `
          <button class="nav-item ${state.tab === t.id ? 'active' : ''}" data-action="goto-tab" data-tab="${t.id}">
            <span class="nav-icon">${t.icon}</span>
            <span>${t.label}</span>
            ${t.badge ? `<span class="nav-badge">${t.badge}</span>` : ''}
          </button>
        `).join('')}
      </nav>
    `;
  }

  function renderSession() {
    const s = state.session;
    if (!s) return '';
    if (s.finished) {
      const acc = s.answeredCount === 0 ? 0 : Math.round((s.correctCount * 100) / s.answeredCount);
      const gradeLabel = acc >= 90 ? '🏆 滿分神手級！' : acc >= 75 ? '🌟 國字小達人！' : acc >= 60 ? '👍 表現不錯，繼續加油！' : '💪 多複習錯題就會進步神速！';
      return `
        <div class="session-screen">
          <div class="card center col" style="padding:26px 18px;margin-top:16px">
            <div style="font-size:48px">${acc >= 80 ? '🎉' : '📘'}</div>
            <h1 style="margin:0;font-size:24px">${esc(s.title)} 完成！</h1>
            <div class="bold" style="color:var(--jade);font-size:17px">${gradeLabel}</div>

            <div class="hero-stats" style="margin-top:8px">
              <div class="card center" style="padding:10px">
                <div class="bold" style="font-size:22px;color:var(--jade)">${s.mode === 'QUIZ' ? `${s.score}分` : s.mode === 'COMPETITION' ? `${s.score}分` : `${s.correctCount}/${s.answeredCount}`}</div>
                <div class="muted small">${s.mode === 'PRACTICE' || s.mode === 'MISTAKE_REVIEW' ? '答對題數' : '總成績'}</div>
              </div>
              <div class="card center" style="padding:10px">
                <div class="bold" style="font-size:22px;color:var(--blue)">${acc}%</div>
                <div class="muted small">正確率</div>
              </div>
              <div class="card center" style="padding:10px">
                <div class="bold" style="font-size:22px;color:var(--amber)">${s.maxCombo}</div>
                <div class="muted small">最高連擊</div>
              </div>
            </div>

            ${s.wrongQuestions.length > 0 ? `
              <button class="btn btn-crimson btn-block" data-action="review-wrong-now">
                🎯 針對本次答錯的 ${s.wrongQuestions.length} 題立刻重練
              </button>
            ` : ''}

            <div class="grid-2" style="width:100%;margin-top:4px">
              <button class="btn btn-primary" data-action="restart-session">再來一次</button>
              <button class="btn btn-soft" data-action="exit-to-main">回到主頁</button>
            </div>
          </div>
        </div>
      `;
    }

    const q = s.questions[s.index];
    const pct = Math.round(((s.index + (s.answered ? 1 : 0)) / s.questions.length) * 100);
    const typePill = q.type === 'ZHUYIN' ? { text: '字音：選注音', bg: 'var(--blue-soft)', fg: 'var(--blue)' }
      : q.type === 'TYPO' ? { text: '字形：方格挑錯字', bg: 'var(--orange-soft)', fg: 'var(--orange)' }
      : { text: '字義：挑正確造句', bg: 'var(--purple-soft)', fg: 'var(--purple)' };

    let bodyHtml = '';
    if (q.type === 'ZHUYIN') {
      const formatted = esc(q.promptSentence).replace(
        `「${esc(q.targetChar)}」`,
        `<span class="highlight-char">${esc(q.targetChar)}</span>`
      );
      const speakSentence = q.promptSentence.replace(/[「」]/g, '');
      bodyHtml = `
        <div class="card col">
          <div class="row-between">
            <span class="small bold muted">請問標示字的正確注音是？</span>
            <button class="btn btn-sm btn-soft" data-action="speak" data-text="${esc(speakSentence)}">🔊 朗讀題目</button>
          </div>
          <div class="prompt-sentence">${formatted}</div>
        </div>
        <div class="option-grid-2">
          ${q.options.map((opt, idx) => {
            let cls = 'option-btn';
            if (s.answered) {
              if (idx === q.correctIndex) cls += ' correct';
              else if (idx === s.selectedIndex) cls += ' wrong';
            }
            return `<button class="${cls}" data-action="answer-choice" data-index="${idx}">${esc(opt)}</button>`;
          }).join('')}
        </div>
      `;
    } else if (q.type === 'TYPO') {
      const chars = Array.from(q.sentenceWithTypo);
      const punctSet = new Set(['，', '。', '！', '？', '、', '：', '；', '「', '」', '（', '）', '…']);
      bodyHtml = `
        <div class="card col">
          <div class="row-between">
            <span class="small bold muted">點一下句子裡寫錯的國字方格！</span>
            <button class="btn btn-sm btn-soft" data-action="speak" data-text="${esc(q.correctedSentence)}">🔊 聽正確句</button>
          </div>
          <div class="char-tiles">
            ${chars.map((ch, idx) => {
              const isPunct = punctSet.has(ch);
              let cls = 'char-tile' + (isPunct ? ' punct' : '');
              if (s.answered) {
                if (idx === q.wrongCharIndex) cls += ' correct';
                else if (idx === s.selectedIndex) cls += ' wrong';
              }
              return `<button class="${cls}" ${isPunct ? 'disabled' : `data-action="answer-typo" data-index="${idx}"`}>${esc(ch)}</button>`;
            }).join('')}
          </div>
          ${s.answered ? `
            <div class="small bold" style="color:var(--jade-dark);margin-top:6px">
              正確訂正：「${esc(q.wrongChar)}」→「${esc(q.correctChar)}」（${esc(q.correctWord)}）
            </div>
          ` : ''}
        </div>
      `;
    } else {
      const letters = ['A', 'B', 'C', 'D'];
      bodyHtml = `
        <div class="card col">
          <div class="row-between">
            <div>
              <div class="muted small">請選出「詞語使用最正確」的句子</div>
              <div class="bold" style="font-size:26px;color:var(--purple);margin-top:2px">「${esc(q.targetWord)}」</div>
            </div>
            <button class="btn btn-sm btn-soft" data-action="speak" data-text="${esc(q.targetWord)}">🔊 聽詞語</button>
          </div>
        </div>
        <div class="col">
          ${q.sentences.map((sent, idx) => {
            let cls = 'sentence-option';
            if (s.answered) {
              if (idx === q.correctIndex) cls += ' correct';
              else if (idx === s.selectedIndex) cls += ' wrong';
            }
            return `
              <button class="${cls}" data-action="answer-choice" data-index="${idx}">
                <span class="opt-letter">${letters[idx] || idx + 1}</span>
                <span>${esc(sent)}</span>
              </button>
            `;
          }).join('')}
        </div>
      `;
    }

    const pm = q.publisher && q.publisher !== 'MIXED' ? getPublisherMeta(q.publisher) : null;
    return `
      <div class="session-screen">
        <div class="session-topbar">
          <button class="btn btn-sm btn-soft" data-action="exit-to-main">← 返回</button>
          <div class="bold" style="font-size:15px">${esc(s.title)}</div>
          ${s.mode === 'COMPETITION'
            ? `<span id="comp-timer" class="pill" style="background:var(--crimson-soft);color:var(--crimson)">⏱ ${s.timeLeft}秒</span>`
            : `<span class="pill" style="background:var(--jade-soft);color:var(--jade)">${s.index + 1} / ${s.questions.length}</span>`
          }
        </div>

        ${s.mode === 'COMPETITION' ? `
          <div class="row-between card" style="padding:10px 14px">
            <span class="bold">分數：${s.score}</span>
            <span>${'❤️'.repeat(Math.max(0, s.hearts))}${'🤍'.repeat(Math.max(0, 3 - s.hearts))}</span>
            <span class="bold" style="color:var(--amber)">🔥 ${s.combo} 連擊</span>
          </div>
        ` : `
          <div class="progress-track"><div class="progress-fill" style="width:${pct}%"></div></div>
        `}

        <div class="row" style="flex-wrap:wrap">
          <span class="pill" style="background:${typePill.bg};color:${typePill.fg}">${typePill.text}</span>
          <span class="pill" style="background:var(--surface-alt);color:var(--text-muted)">${esc(q.focusTag)}</span>
          ${pm ? `<span class="pill" style="background:${pm.bg};color:${pm.fg}">${pm.short}</span>` : ''}
          ${q.gradeLabel ? `<span class="pill" style="background:var(--amber-soft);color:#9A5700">${esc(q.gradeShort)}</span>` : ''}
        </div>

        ${bodyHtml}

        ${s.answered ? `
          <div class="explanation-box ${s.isCorrect ? 'ok' : 'bad'}">
            <div class="bold" style="margin-bottom:4px;font-size:16px">
              ${s.isCorrect ? '🎉 答對了！太棒了！' : '💡 差一點點！這題已自動收入錯題本'}
            </div>
            ${q.type === 'SENTENCE_USAGE' ? `<div class="bold small" style="margin-bottom:4px">詞義：${esc(q.wordMeaning)}</div>` : ''}
            <div>${esc(q.explanation)}</div>
          </div>
          <button class="btn btn-primary btn-block" style="height:50px;font-size:16px" data-action="next-question">
            ${(s.mode === 'COMPETITION' && s.hearts <= 0) || (s.mode !== 'COMPETITION' && s.index + 1 >= s.questions.length) ? '查看成績結算 →' : '下一題 →'}
          </button>
        ` : ''}
      </div>
    `;
  }

  function renderMemoryGame() {
    const g = state.game;
    return `
      <div class="session-screen">
        <div class="session-topbar">
          <button class="btn btn-sm btn-soft" data-action="exit-to-main">← 返回</button>
          <div class="bold">🃏 注音翻翻樂（${g.isHard ? '魔王版' : '國小版'}）</div>
          <span class="pill" style="background:var(--blue-soft);color:var(--blue)">步數 ${g.moves}</span>
        </div>
        <div class="card small bold" style="background:var(--blue-soft);color:#1D4E9E">${esc(g.lastTip)}</div>
        <div class="memory-grid">
          ${g.cards.map((c, idx) => {
            const isOpen = c.matched || g.opened.includes(idx);
            const cls = c.matched ? 'memory-card matched' : isOpen ? 'memory-card open' : 'memory-card';
            return `<button class="${cls}" data-action="flip-card" data-index="${idx}">${isOpen ? esc(c.text) : '？'}</button>`;
          }).join('')}
        </div>
        ${g.won ? `
          <div class="card center col" style="background:var(--green-soft)">
            <div class="bold" style="font-size:20px;color:var(--green)">🎉 恭喜全部配對完成！（共 ${g.moves} 步）</div>
            <div class="grid-2">
              <button class="btn btn-primary" data-action="play-memory" data-hard="${g.isHard ? '1' : '0'}">再玩一局</button>
              <button class="btn btn-soft" data-action="exit-to-main">回遊戲大廳</button>
            </div>
          </div>
        ` : ''}
      </div>
    `;
  }

  function renderWhackGame() {
    const g = state.game;
    return `
      <div class="session-screen">
        <div class="session-topbar">
          <button class="btn btn-sm btn-soft" data-action="exit-to-main">← 返回</button>
          <div class="bold">🔨 錯字抓抓樂（${g.isHard ? '魔王版' : '國小版'}）</div>
          <span id="whack-timer" class="pill" style="background:var(--crimson-soft);color:var(--crimson)">⏱ ${g.timeLeft}秒</span>
        </div>
        <div class="row-between card" style="padding:10px 14px">
          <span class="bold">分數：${g.score}</span>
          <span class="bold" style="color:var(--amber)">🔥 ${g.combo} 連擊</span>
        </div>
        <div class="card small bold" style="background:var(--orange-soft);color:#9B3E11">${esc(g.feedback)}</div>
        ${g.finished ? `
          <div class="card center col" style="padding:24px 16px">
            <div style="font-size:44px">🏆</div>
            <div class="bold" style="font-size:22px">時間到！本次得分：${g.score} 分</div>
            <div class="muted">歷史最高分：${progress.bestWhackScore} 分</div>
            <div class="grid-2" style="width:100%">
              <button class="btn btn-amber" data-action="play-whack" data-hard="${g.isHard ? '1' : '0'}">再挑戰一次</button>
              <button class="btn btn-soft" data-action="exit-to-main">回遊戲大廳</button>
            </div>
          </div>
        ` : `
          <div class="whack-grid">
            ${g.tiles.map((t, idx) => `
              <button class="whack-tile ${t.status || ''}" data-action="tap-whack" data-index="${idx}">${esc(t.text)}</button>
            `).join('')}
          </div>
        `}
      </div>
    `;
  }

  function renderLinkGame() {
    const g = state.game;
    return `
      <div class="session-screen">
        <div class="session-topbar">
          <button class="btn btn-sm btn-soft" data-action="exit-to-main">← 返回</button>
          <div class="bold">🔗 詞義連連看（第 ${g.roundIndex + 1}/${g.rounds.length} 回）</div>
          <span class="pill" style="background:var(--purple-soft);color:var(--purple)">${g.score} 分</span>
        </div>
        ${g.finished ? `
          <div class="card center col" style="padding:24px 16px">
            <div style="font-size:44px">🎊</div>
            <div class="bold" style="font-size:22px">全數連連看通關！得分：${g.score} 分</div>
            <div class="muted">歷史最高分：${progress.bestLinkScore} 分</div>
            <div class="grid-2" style="width:100%">
              <button class="btn btn-primary" data-action="play-link" data-hard="${g.isHard ? '1' : '0'}">再玩一次</button>
              <button class="btn btn-soft" data-action="exit-to-main">回遊戲大廳</button>
            </div>
          </div>
        ` : `
          <div class="muted small center">先點左邊成語，再點右邊正確意思！</div>
          <div class="link-columns">
            <div class="col">
              ${g.board.left.map(item => {
                const matched = g.board.matchedIds.includes(item.id);
                const selected = g.selectedLeft === item.id;
                const wrong = g.wrongPair && g.wrongPair[0] === item.id;
                const cls = `link-btn ${matched ? 'matched' : wrong ? 'wrong' : selected ? 'selected' : ''}`;
                return `<button class="${cls}" data-action="link-left" data-id="${esc(item.id)}">${esc(item.word)}</button>`;
              }).join('')}
            </div>
            <div class="col">
              ${g.board.right.map(item => {
                const matched = g.board.matchedIds.includes(item.id);
                const wrong = g.wrongPair && g.wrongPair[1] === item.id;
                const cls = `link-btn ${matched ? 'matched' : wrong ? 'wrong' : ''}`;
                return `<button class="${cls}" style="font-size:13px;text-align:left" data-action="link-right" data-id="${esc(item.id)}">${esc(item.meaning)}</button>`;
              }).join('')}
            </div>
          </div>
        `}
      </div>
    `;
  }

  // ==================== Modals (Circled i Info + Quiz Picker) ====================
  function renderModal() {
    const root = document.getElementById('modal-root');
    if (!root) return;

    if (state.showInfoModal) {
      const combinedToday = usageStats.webToday + usageStats.mobileToday;
      const combinedTotal = usageStats.webTotal + usageStats.mobileTotal;
      const apiBase = getStatsApiBase();
      root.innerHTML = `
        <div class="modal-backdrop" data-action="close-modals">
          <div class="modal-card" onclick="event.stopPropagation()">
            <div class="modal-header">
              <h2 class="modal-title">
                <span style="color:var(--jade);display:inline-flex;width:24px;height:24px">${CIRCLED_I_SVG}</span>
                關於「國字小達人」
              </h2>
              <button class="btn btn-sm btn-soft" data-action="refresh-stats">🔄 同步</button>
            </div>

            <div class="card" style="background:var(--surface-alt);border:none">
              <div class="bold" style="color:var(--jade-dark);margin-bottom:4px">App 簡介</div>
              <div class="small" style="line-height:1.6">
                專為台灣學童打造的「字音、多音字、字形、字義」互動學習工具，支援 <b>Android 手機版</b> 與 <b>GitHub Pages 網頁版（iPhone 專用）</b> 共存！
                <br>• 國小 1~6 年級康軒／南一／翰林與混合課本生字＋語音朗讀
                <br>• 多音字寶典（${(DATA.polyphones || []).length} 組）＋選注音、方格挑錯字、詞語造句
                <br>• 練習／100分測驗／90秒極速競賽＋三款趣味小遊戲
                <br>• 智慧錯題本＋大家常錯＆國一～高三先修（共 ${DATA.questions.length} 題）
              </div>
            </div>

            <div class="row-between">
              <div>
                <div class="bold" style="font-size:16px">使用人數與次數統計</div>
                <div class="muted small">統計日期：${esc(usageStats.todayDate)}</div>
              </div>
              <span class="pill" style="background:${usageStats.isSyncedWithServer ? 'var(--green-soft)' : 'var(--amber-soft)'};color:${usageStats.isSyncedWithServer ? 'var(--green)' : '#9C5E00'}">
                ${usageStats.isSyncedWithServer ? '☁️ Cloudflare 雲端即時同步' : '📱 本機統計模式'}
              </span>
            </div>

            <div class="stats-total-card">
              <div>
                <div class="small bold" style="opacity:0.92">合計累積使用次數</div>
                <div class="small bold" style="color:#FFE082;margin-top:2px">今日合計：${combinedToday} 次</div>
              </div>
              <div class="stats-total-num">${combinedTotal} 次</div>
            </div>

            <div class="platform-stat-row" style="border-color:rgba(52,120,246,0.35)">
              <div class="platform-icon-box" style="background:var(--blue-soft);color:var(--blue)">🌐</div>
              <div style="flex:1">
                <div class="bold" style="font-size:15px">網頁版（Web / iPhone）</div>
                <div class="row" style="gap:16px;margin-top:3px">
                  <span class="small bold" style="color:var(--blue)">當天：${usageStats.webToday} 次</span>
                  <span class="small bold muted">累積：${usageStats.webTotal} 次</span>
                </div>
              </div>
            </div>

            <div class="platform-stat-row" style="border-color:rgba(14,143,120,0.35)">
              <div class="platform-icon-box" style="background:var(--jade-soft);color:var(--jade)">📱</div>
              <div style="flex:1">
                <div class="bold" style="font-size:15px">手機版（Android）</div>
                <div class="row" style="gap:16px;margin-top:3px">
                  <span class="small bold" style="color:var(--jade)">當天：${usageStats.mobileToday} 次</span>
                  <span class="small bold muted">累積：${usageStats.mobileTotal} 次</span>
                </div>
              </div>
            </div>

            <div class="row-between">
              <span class="small muted">跨平台雲端計數設定</span>
              <button class="btn btn-sm btn-soft" data-action="toggle-cloud-settings">
                ${state.showCloudSettings ? '收起設定' : '⚙️ Cloudflare 網址'}
              </button>
            </div>

            ${state.showCloudSettings ? `
              <div class="col" style="background:var(--surface-alt);padding:12px;border-radius:14px">
                <label class="small bold" for="cf-url-input">Cloudflare Worker 網址</label>
                <input id="cf-url-input" type="url" value="${esc(apiBase)}" placeholder="https://chinese-words-stats.你的帳號.workers.dev"
                  style="width:100%;padding:9px 11px;border-radius:10px;border:1.5px solid var(--border);font-size:13px" />
                <button class="btn btn-primary btn-sm" data-action="save-cloud-url">儲存並立即同步</button>
              </div>
            ` : ''}

            <div class="muted small" style="background:var(--jade-soft);padding:10px 12px;border-radius:12px;color:#1D574C">
              💡 <b>iPhone 加入主畫面：</b>在 Safari 點底部「分享 ⬆️」→「加入主畫面」，就能像原生 App 一樣全螢幕開啟！
            </div>

            <button class="btn btn-primary btn-block" data-action="close-modals">關閉</button>
          </div>
        </div>
      `;
      return;
    }

    if (state.showQuizPicker) {
      const curPub = getPublisherMeta(state.selectedPublisher);
      root.innerHTML = `
        <div class="modal-backdrop" data-action="close-modals">
          <div class="modal-card" onclick="event.stopPropagation()">
            <h2 class="modal-title">選擇測驗卷類型（${curPub.label}）</h2>
            <button class="card card-clickable" data-action="pick-quiz" data-qmode="all">
              <div class="bold">綜合測驗（字音＋字形＋造句）</div>
              <div class="muted small">10 題全面檢測</div>
            </button>
            <button class="card card-clickable" data-action="pick-quiz" data-qmode="POLYPHONE">
              <div class="bold">🔤 多音字專項：破音字挑戰</div>
              <div class="muted small">10 題一字多音辨識測驗</div>
            </button>
            <button class="card card-clickable" data-action="pick-quiz" data-qmode="ZHUYIN">
              <div class="bold">字音專項：選擇正確注音</div>
              <div class="muted small">10 題字音與課本生字</div>
            </button>
            <button class="card card-clickable" data-action="pick-quiz" data-qmode="TYPO">
              <div class="bold">字形專項：句子挑錯字</div>
              <div class="muted small">10 題錯別字大搜查</div>
            </button>
            <button class="card card-clickable" data-action="pick-quiz" data-qmode="SENTENCE_USAGE">
              <div class="bold">字義專項：挑正確詞語造句</div>
              <div class="muted small">10 題詞義與成語運用</div>
            </button>
            <button class="card card-clickable" data-action="pick-quiz" data-qmode="HARD">
              <div class="bold">🔥 魔王進階測驗（難題挑戰）</div>
              <div class="muted small">10 題高難度常錯＋生字</div>
            </button>
            <button class="btn btn-soft btn-block" data-action="close-modals">取消</button>
          </div>
        </div>
      `;
      return;
    }

    root.innerHTML = '';
  }

  function render() {
    const app = document.getElementById('app');
    if (!app) return;
    if (state.route === 'cover') app.innerHTML = renderCover();
    else if (state.route === 'main') app.innerHTML = renderMain();
    else if (state.route === 'polyphones') app.innerHTML = renderPolyphonesScreen();
    else if (state.route === 'session') app.innerHTML = renderSession();
    else if (state.route === 'game_memory') app.innerHTML = renderMemoryGame();
    else if (state.route === 'game_whack') app.innerHTML = renderWhackGame();
    else if (state.route === 'game_link') app.innerHTML = renderLinkGame();
    renderModal();
  }

  // ==================== Global Event Delegation ====================
  document.addEventListener('click', (e) => {
    const target = e.target.closest('[data-action]');
    if (!target) return;
    const act = target.dataset.action;

    if (act === 'enter-app') {
      speechState.speak('歡迎來到國字小達人！');
      state.route = 'main';
      render();
      window.scrollTo(0, 0);
    } else if (act === 'open-info') {
      state.showInfoModal = true;
      renderModal();
      refreshUsageStatsFromServer(false);
    } else if (act === 'refresh-stats') {
      refreshUsageStatsFromServer(true);
    } else if (act === 'toggle-cloud-settings') {
      state.showCloudSettings = !state.showCloudSettings;
      renderModal();
    } else if (act === 'save-cloud-url') {
      const inp = document.getElementById('cf-url-input');
      if (inp) {
        setStatsApiOverride(inp.value);
        state.showCloudSettings = false;
        refreshUsageStatsFromServer(true);
      }
    } else if (act === 'close-modals') {
      state.showInfoModal = false;
      state.showQuizPicker = false;
      state.showCloudSettings = false;
      renderModal();
    } else if (act === 'select-publisher') {
      state.selectedPublisher = target.dataset.pub || 'MIXED';
      render();
    } else if (act === 'open-polyphones') {
      speechState.stop();
      clearActiveTimer();
      state.route = 'polyphones';
      render();
      window.scrollTo(0, 0);
    } else if (act === 'poly-practice') {
      startPractice({ polyphoneOnly: true, publisher: state.selectedPublisher });
    } else if (act === 'poly-quiz') {
      startQuiz({ polyphoneOnly: true, publisher: state.selectedPublisher });
    } else if (act === 'goto-tab') {
      speechState.stop();
      clearActiveTimer();
      state.route = 'main';
      state.tab = target.dataset.tab;
      render();
      window.scrollTo(0, 0);
    } else if (act === 'exit-to-main') {
      speechState.stop();
      clearActiveTimer();
      state.route = 'main';
      render();
      window.scrollTo(0, 0);
    } else if (act === 'speak') {
      speechState.speak(target.dataset.text || '');
    } else if (act === 'toggle-slow') {
      speechState.slowMode = !speechState.slowMode;
      showToast(speechState.slowMode ? '已切換為慢速清晰朗讀' : '已切換為正常語速');
      render();
    } else if (act === 'select-grade') {
      state.selectedGrade = target.dataset.grade;
      render();
    } else if (act === 'start-practice') {
      startPractice({ difficulty: 'NORMAL' });
    } else if (act === 'open-quiz-picker') {
      state.showQuizPicker = true;
      renderModal();
    } else if (act === 'pick-quiz') {
      state.showQuizPicker = false;
      const qm = target.dataset.qmode;
      if (qm === 'all') startQuiz({ difficulty: 'NORMAL' });
      else if (qm === 'POLYPHONE') startQuiz({ polyphoneOnly: true });
      else if (qm === 'HARD') startQuiz({ difficulty: 'HARD', publisher: 'MIXED' });
      else startQuiz({ type: qm, difficulty: 'NORMAL' });
    } else if (act === 'start-competition') {
      startCompetition(null);
    } else if (act === 'start-hard-competition') {
      startCompetition('HARD');
    } else if (act === 'start-type') {
      startPractice({ type: target.dataset.type, difficulty: 'NORMAL' });
    } else if (act === 'grade-practice') {
      startPractice({ grade: target.dataset.grade, publisher: state.selectedPublisher });
    } else if (act === 'grade-quiz') {
      startQuiz({ grade: target.dataset.grade, publisher: state.selectedPublisher });
    } else if (act === 'adv-practice') {
      startPractice({ grade: target.dataset.grade, publisher: 'MIXED' });
    } else if (act === 'adv-quiz') {
      startQuiz({ grade: target.dataset.grade, publisher: 'MIXED' });
    } else if (act === 'cat-practice') {
      startPractice({ difficulty: 'HARD', hardCategory: target.dataset.cat, publisher: 'MIXED' });
    } else if (act === 'cat-quiz') {
      startQuiz({ difficulty: 'HARD', hardCategory: target.dataset.cat, publisher: 'MIXED' });
    } else if (act === 'answer-choice') {
      const idx = Number(target.dataset.index);
      const q = state.session?.questions[state.session.index];
      if (q) answerCurrentQuestion(idx, idx === q.correctIndex);
    } else if (act === 'answer-typo') {
      const idx = Number(target.dataset.index);
      const q = state.session?.questions[state.session.index];
      if (q) answerCurrentQuestion(idx, idx === q.wrongCharIndex);
    } else if (act === 'next-question') {
      nextQuestion();
    } else if (act === 'restart-session') {
      const s = state.session;
      if (!s) return;
      if (s.mode === 'PRACTICE') startPractice(s.meta);
      else if (s.mode === 'QUIZ') startQuiz(s.meta);
      else if (s.mode === 'COMPETITION') startCompetition(s.meta.difficulty || null);
      else if (s.mode === 'MISTAKE_REVIEW') {
        const active = Object.values(progress.mistakes).filter(m => !m.mastered).map(m => getQuestionById(m.questionId)).filter(Boolean);
        launchSession('MISTAKE_REVIEW', '錯題重複特訓', active.length ? shuffle(active) : shuffle(s.questions));
      }
    } else if (act === 'review-wrong-now') {
      const wrongs = state.session?.wrongQuestions || [];
      if (wrongs.length) launchSession('MISTAKE_REVIEW', '答錯題目即時特訓', shuffle(wrongs));
    } else if (act === 'mistake-filter') {
      state.mistakeFilter = target.dataset.filter;
      render();
    } else if (act === 'drill-mistakes') {
      const active = Object.values(progress.mistakes).filter(m => !m.mastered).map(m => getQuestionById(m.questionId)).filter(Boolean);
      if (active.length) launchSession('MISTAKE_REVIEW', '錯題重複特訓', shuffle(active));
    } else if (act === 'toggle-mastered') {
      const rec = progress.mistakes[target.dataset.id];
      if (rec) {
        rec.mastered = !rec.mastered;
        if (!rec.mastered) rec.reviewCorrectStreak = 0;
        saveProgress();
        render();
      }
    } else if (act === 'remove-mistake') {
      delete progress.mistakes[target.dataset.id];
      saveProgress();
      render();
    } else if (act === 'play-memory') {
      startMemoryGame(target.dataset.hard === '1');
    } else if (act === 'flip-card') {
      flipMemoryCard(Number(target.dataset.index));
    } else if (act === 'play-whack') {
      startWhackGame(target.dataset.hard === '1');
    } else if (act === 'tap-whack') {
      tapWhackTile(Number(target.dataset.index));
    } else if (act === 'play-link') {
      startLinkGame(target.dataset.hard === '1');
    } else if (act === 'link-left') {
      selectLinkLeft(target.dataset.id);
    } else if (act === 'link-right') {
      selectLinkRight(target.dataset.id);
    }
  });

  render();
  recordWebLaunchHit();
})();
