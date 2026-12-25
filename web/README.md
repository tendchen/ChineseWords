# 國字小達人｜GitHub Pages 網頁版 ＋ Cloudflare 雲端計數部署指南

完全不需要開本機電腦或伺服器，免費部署到 **GitHub Pages**（給 iPhone / 平板 / 電腦隨時連網開啟），並使用 **Cloudflare Workers + KV** 免費額度同步網頁版與 Android 手機版的使用次數！

---

## 第一步：在 Cloudflare 建立免費雲端計數器（純瀏覽器操作，約 3 分鐘）

1. 登入 [Cloudflare Dashboard](https://dash.cloudflare.com/)（免費註冊帳號即可）。
2. **建立 KV 資料庫（保存計數）**：
   - 左側選單點 **Storage & Databases → Workers KV** → 點 **Create a namespace**。
   - 名稱輸入 `CHINESE_WORDS_STATS` → 點 **Add**。
3. **建立 Worker（計數 API）**：
   - 左側選單點 **Compute (Workers) → Workers & Pages** → 點 **Create** → 選擇 **Create Worker**。
   - 名稱輸入 `chinese-words-stats` → 點 **Deploy**。
   - 建立完成後點 **Edit code**，把專案裡的 `cloudflare-worker/worker.js` 內容**全選複製貼上**覆蓋原本的程式碼 → 點右上角 **Deploy**。
4. **綁定 KV 到 Worker**：
   - 回到 `chinese-words-stats` 的 Worker 頁面 → 切到 **Settings → Bindings** → 點 **Add** → 選 **KV Namespace**。
   - **Variable name** 務必填寫：`STATS_KV`
   - **KV namespace** 選擇剛建立的 `CHINESE_WORDS_STATS` → 點 **Save**。
5. **取得你的 Cloudflare 計數網址**：
   - 複製 Worker 頁面上方的網址，格式像這樣：
     `https://chinese-words-stats.你的帳號名稱.workers.dev`
   - 用瀏覽器直接開 `https://chinese-words-stats.你的帳號名稱.workers.dev/api/stats`，若看到 JSON 數字（`webToday: 0...`）就代表成功了！

---

## 第二步：把 Cloudflare 網址填入網頁版與 Android 版

1. **網頁版**：打開 `web/config.js`，把你的 Worker 網址填進去：
   ```js
   window.CW_CONFIG = {
     statsApiUrl: "https://chinese-words-stats.你的帳號名稱.workers.dev"
   };
   ```
2. **Android 手機版**（任選一種方式）：
   - **免重編譯方式**：直接在手機打開 App → 點右上角圓圈 `ⓘ` → 點「設定跨平台同步伺服器」→ 貼上同一個 `https://...workers.dev` 網址 → 按「儲存並立即同步」。
   - **寫進預設值（之後重裝也會記住）**：把 `UsageStatsRepository.kt` 裡的 `DEFAULT_SYNC_URL` 改成該網址再重新編譯安裝。

---

## 第三步：將網頁版部署到 GitHub Pages（自動發布）

本專案已幫你準備好 `.github/workflows/deploy-pages.yml`，它只會發布 `web/` 資料夾，完全不會影響 Android 程式碼：

1. 在 GitHub 建立一個新的 Repository（例如 `ChineseWords`，建議設為 Public 即可免費使用 GitHub Pages）。
2. 把本專案推送到 GitHub 的 `main` 分支（可用 Android Studio 內建 `Git → GitHub → Share Project on GitHub`，或指令 `git push`）。
3. 打開 GitHub 專案網頁 → **Settings → Pages**。
4. 在 **Build and deployment → Source** 下拉選單選擇 **GitHub Actions**。
5. 點上方 **Actions** 分頁，等待 `Deploy ChineseWords Web to GitHub Pages` 出現綠色勾勾（約 30 秒），就會拿到你的專屬網址：
   `https://<你的GitHub帳號>.github.io/<倉庫名稱>/`

---

## 第四步：在太太的 iPhone 加入主畫面

1. 用 iPhone 的 **Safari** 打開 `https://<你的GitHub帳號>.github.io/<倉庫名稱>/`。
2. 點螢幕最下方中間的 **「分享 ⬆️」** → 選 **「加入主畫面」** → 點 **「新增」**。
3. 以後不論在家或外出用 4G/5G，點桌面的「國字小達人」圖示就能全螢幕使用，並與你的 Android 手機透過 Cloudflare 即時統計使用次數！
