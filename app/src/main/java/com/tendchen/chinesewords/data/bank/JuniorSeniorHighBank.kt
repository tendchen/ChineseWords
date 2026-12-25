package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion

object JuniorSeniorHighBank {

    val questions: List<WordQuestion> = listOf(
        // =========================================================================
        // 國中一年級 (J1) — 課文與基礎會考先修
        // =========================================================================
        ZhuyinQuestion(
            id = "jh1_zy01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J1,
            promptSentence = "朱自清〈背影〉寫道，父親肥胖的身軀「蹣」跚地走到鐵道邊買橘子。",
            targetWord = "蹣跚",
            targetChar = "蹣",
            options = listOf("ㄇㄢˊ", "ㄆㄢˊ", "ㄇㄢˇ", "ㄆㄢˋ"),
            correctIndex = 1,
            explanation = "【國一先修・背影】「蹣跚」念作 ㄆㄢˊ ㄕㄢ，形容腳步緩慢搖擺、行走不便的樣子，很多人容易誤念成 ㄇㄢˊ！",
            focusTag = "國一先修"
        ),
        ZhuyinQuestion(
            id = "jh1_zy02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J1,
            promptSentence = "沈復〈兒時記趣〉寫自己仰頭觀蚊太久，脖子僵硬得項為之「強」。",
            targetWord = "項為之強",
            targetChar = "強",
            options = listOf("ㄑㄧㄤˊ", "ㄑㄧㄤˇ", "ㄐㄧㄤˋ", "ㄐㄧㄤ"),
            correctIndex = 2,
            explanation = "【國一先修・兒時記趣】「強」在此通「僵」，念作 ㄐㄧㄤˋ，意思是脖子因此變得僵硬痠痛。",
            focusTag = "國一古音"
        ),
        TypoQuestion(
            id = "jh1_tp01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J1,
            sentenceWithTypo = "他觀察事物總能明察秋豪，連最細微的變化也逃不過雙眼。",
            wrongChar = "豪",
            correctChar = "毫",
            correctWord = "明察秋毫",
            explanation = "【國一先修・兒時記趣】「明察秋毫」的「毫」指秋天鳥獸新長的細毛（毛部），形容眼力極佳，不是豪爽的「豪」。",
            focusTag = "國一字形"
        ),
        TypoQuestion(
            id = "jh1_tp02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J1,
            sentenceWithTypo = "五柳先生生活十分自在，從不戚戚於貧淺。",
            wrongChar = "淺",
            correctChar = "賤",
            correctWord = "貧賤",
            explanation = "【國一先修・五柳先生傳】「不戚戚於貧賤」指不因貧窮低微而憂愁，要用貝部的「賤」，不是水部的「淺」。",
            focusTag = "國一字形"
        ),
        SentenceUsageQuestion(
            id = "jh1_su01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J1,
            targetWord = "不求甚解",
            wordMeaning = "讀書重在領會大意與精神，不刻意鑽牛角尖；現代也常指學習馬虎不深入。",
            sentences = listOf(
                "這道數學題太難了，小華不求甚解，整張考卷全部交白卷。",
                "讀課外散文時，老師鼓勵我們先不求甚解地欣賞文章整體美感，不必急著每個字查字典。",
                "妹妹把打結的鞋帶直接剪斷，爸爸稱讚她不求甚解。",
                "這座遊樂園的迷宮非常複雜，遊客走進去都不求甚解。"
            ),
            correctIndex = 1,
            explanation = "【國一先修・五柳先生傳】陶淵明說「好讀書，不求甚解」，原意是讀書重在領會神韻、不死背字句，選項 2 最貼合文意。",
            focusTag = "國一詞義"
        ),
        SentenceUsageQuestion(
            id = "jh1_su02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J1,
            targetWord = "怡然自得",
            wordMeaning = "形容心情安適愉快、十分滿足的樣子。",
            sentences = listOf(
                "考試前五分鐘才發現忘記帶鉛筆盒，小明急得怡然自得。",
                "週日午後，爺爺在陽台泡茶聽戲曲，神情顯得怡然自得。",
                "這場籃球賽進入最後三秒，雙方球員爭搶籃板球，場面怡然自得。",
                "哥哥剛跑完三千公尺氣喘吁吁，累得怡然自得。"
            ),
            correctIndex = 1,
            explanation = "【國一先修・兒時記趣】「怡然自得」形容悠閒愉快、內心滿足，不能用於緊張、焦急或精疲力竭的情境。",
            focusTag = "國一詞義"
        ),

        // =========================================================================
        // 國中二年級 (J2) — 古文名篇與進階成語
        // =========================================================================
        ZhuyinQuestion(
            id = "jh2_zy01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J2,
            promptSentence = "周敦頤〈愛蓮說〉讚美蓮花出淤泥而不染，「濯」清漣而不妖。",
            targetWord = "濯清漣",
            targetChar = "濯",
            options = listOf("ㄩㄝˋ", "ㄓㄨㄛˊ", "ㄉㄧˊ", "ㄓㄠˋ"),
            correctIndex = 1,
            explanation = "【國二先修・愛蓮說】「濯」念作 ㄓㄨㄛˊ，意思是洗滌。「濯清漣而不妖」指經清水洗滌卻不顯媚俗。",
            focusTag = "國二先修"
        ),
        ZhuyinQuestion(
            id = "jh2_zy02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J2,
            promptSentence = "蓮花莊重清雅，可遠觀而不可「褻」玩焉。",
            targetWord = "褻玩",
            targetChar = "褻",
            options = listOf("ㄓˊ", "ㄒㄧㄝˋ", "ㄖㄜˋ", "ㄕㄜˋ"),
            correctIndex = 1,
            explanation = "【國二先修・愛蓮說】「褻」念作 ㄒㄧㄝˋ，意思是輕慢、不莊重地親近把玩。",
            focusTag = "國二先修"
        ),
        TypoQuestion(
            id = "jh2_tp01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J2,
            sentenceWithTypo = "諸葛亮足智多謀，善於運籌唯幄，多次化險為夷。",
            wrongChar = "唯",
            correctChar = "帷",
            correctWord = "運籌帷幄",
            explanation = "【國二先修・空城計】「帷幄」指古代軍隊的帳幕（巾部「帷」），「運籌帷幄」指在幕後策畫計謀，不是口部的「唯」。",
            focusTag = "國二字形"
        ),
        TypoQuestion(
            id = "jh2_tp02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J2,
            sentenceWithTypo = "劉禹錫〈陋室銘〉寫道：「談笑有洪儒，往來無白丁。」",
            wrongChar = "洪",
            correctChar = "鴻",
            correctWord = "鴻儒",
            explanation = "【國二先修・陋室銘】「鴻儒」指學問淵博的學者，要用鳥部的「鴻」（大），不是洪水的「洪」。",
            focusTag = "國二字形"
        ),
        SentenceUsageQuestion(
            id = "jh2_su01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J2,
            targetWord = "草木皆兵",
            wordMeaning = "形容人在極度驚恐時疑神疑鬼，連風吹草動都以為是敵人。",
            sentences = listOf(
                "春天百花齊放、綠草如茵，公園裡生氣勃勃，真是草木皆兵。",
                "剛看完鬼片的小弟走在暗巷裡，聽到樹葉沙沙響就嚇得草木皆兵。",
                "部隊在草原上整齊列隊操演，氣勢磅礴，簡直草木皆兵。",
                "這座植物園種滿了各種珍奇花卉，讓遊客看得草木皆兵。"
            ),
            correctIndex = 1,
            explanation = "【國二先修・淝水之戰】「草木皆兵」出自東晉淝水之戰，形容極度恐懼、杯弓蛇影的心理，不能形容公園很美或軍容壯盛。",
            focusTag = "國二詞義"
        ),
        SentenceUsageQuestion(
            id = "jh2_su02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J2,
            targetWord = "舉足輕重",
            wordMeaning = "形容某人或某事的地位非常重要，一舉一動都能影響大局。",
            sentences = listOf(
                "弟弟剛學會走路，搖搖晃晃的模樣真是舉足輕重。",
                "台積電在全球半導體產業中佔有舉足輕重的關鍵地位。",
                "哥哥背著十公斤的大背包爬山，走起路來舉足輕重。",
                "這雙新買的氣墊運動鞋穿起來很舒服，讓我跑步時舉足輕重。"
            ),
            correctIndex = 1,
            explanation = "【國二先修】「舉足輕重」比喻地位極具影響力，不能照字面誤以為是走路很輕或腳步很重！",
            focusTag = "國二詞義"
        ),

        // =========================================================================
        // 國中三年級 (J3) — 會考精選高頻難題
        // =========================================================================
        ZhuyinQuestion(
            id = "jh3_zy01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J3,
            promptSentence = "諸葛亮〈出師表〉勸勉後主不宜妄自「菲」薄，引喻失義。",
            targetWord = "妄自菲薄",
            targetChar = "菲",
            options = listOf("ㄈㄟ", "ㄈㄟˇ", "ㄈㄟˋ", "ㄆㄟˇ"),
            correctIndex = 1,
            explanation = "【國三會考・出師表】「菲」在「妄自菲薄、菲薄」中表示微薄、輕視，念第三聲 ㄈㄟˇ；在「芳菲」中才念第一聲 ㄈㄟ。",
            focusTag = "國三會考"
        ),
        ZhuyinQuestion(
            id = "jh3_zy02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J3,
            promptSentence = "《孟子》寫道，經歷磨難能夠「曾」益其所不能。",
            targetWord = "曾益其所不能",
            targetChar = "曾",
            options = listOf("ㄘㄥˊ", "ㄗㄥ", "ㄗㄥˋ", "ㄘㄥ"),
            correctIndex = 1,
            explanation = "【國三會考・生於憂患死於安樂】「曾」在此通「增」（增加），念作 ㄗㄥ，指增添原本做不到的能力。",
            focusTag = "國三通假字"
        ),
        TypoQuestion(
            id = "jh3_tp01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J3,
            sentenceWithTypo = "面對大自然的壯闊景觀，人類的建築往往顯得相形見拙。",
            wrongChar = "拙",
            correctChar = "絀",
            correctWord = "相形見絀",
            explanation = "【國三會考高頻字形】「相形見絀」的「絀」（ㄔㄨˋ，糸部）意思是不足、欠缺，不是笨拙的「拙」！",
            focusTag = "國三字形"
        ),
        TypoQuestion(
            id = "jh3_tp02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J3,
            sentenceWithTypo = "颱風季節來臨前，社區志工已經未雨綢謬，先清理好水溝。",
            wrongChar = "謬",
            correctChar = "繆",
            correctWord = "未雨綢繆",
            explanation = "【國三會考高頻字形】「綢繆」（ㄔㄡˊ ㄇㄡˊ）兩字皆為糸部，指趁還沒下雨先修補鳥巢，比喻事先準備；不是言部的「謬」。",
            focusTag = "國三字形"
        ),
        SentenceUsageQuestion(
            id = "jh3_su01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J3,
            targetWord = "妄自菲薄",
            wordMeaning = "過分看輕自己，缺乏自信心。",
            sentences = listOf(
                "小強考了滿分就到處炫耀、看不起同學，真是妄自菲薄。",
                "你畫畫這麼有創意，不要因為一次沒入選就妄自菲薄，要相信自己的實力！",
                "這件冬天的羽毛衣布料太單薄了，穿起來妄自菲薄。",
                "他對別人提出的建議總是妄自菲薄、不放在眼裡。"
            ),
            correctIndex = 1,
            explanation = "【國三會考・出師表】「妄自菲薄」專指胡亂看輕「自己」（自卑），不是看不起別人或衣服太薄喔！",
            focusTag = "國三詞義"
        ),
        SentenceUsageQuestion(
            id = "jh3_su02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.JUNIOR_HIGH,
            grade = SchoolGrade.J3,
            targetWord = "未雨綢繆",
            wordMeaning = "比喻在災難或問題發生之前，就先做好防範準備。",
            sentences = listOf(
                "等到下大雨漏水了才急忙找師傅修屋頂，真是未雨綢繆。",
                "為了因應明年的乾旱，水利署早在冬季就啟動節水計畫，可說是未雨綢繆。",
                "今天的毛毛細雨下個不停，讓整個城市顯得未雨綢繆。",
                "小明考前完全沒讀書，考完試才未雨綢繆地懊悔不已。"
            ),
            correctIndex = 1,
            explanation = "【國三會考】「未雨綢繆」強調「事先預防」，事情已經發生才補救叫「亡羊補牢」，不是未雨綢繆。",
            focusTag = "國三詞義"
        ),

        // =========================================================================
        // 高中一年級 (S1) — 經典古文先修體驗
        // =========================================================================
        ZhuyinQuestion(
            id = "sh1_zy01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S1,
            promptSentence = "韓愈〈師說〉寫道：彼童子之師，授之書而習其句「讀」者也。",
            targetWord = "句讀",
            targetChar = "讀",
            options = listOf("ㄉㄨˊ", "ㄉㄡˋ", "ㄉㄨˋ", "ㄉㄡˇ"),
            correctIndex = 1,
            explanation = "【高一先修・師說】古代文章沒有標點，語意完整的叫「句」，語中短暫停頓的叫「讀」，在此必念 ㄉㄡˋ！",
            focusTag = "高一必考"
        ),
        ZhuyinQuestion(
            id = "sh1_zy02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S1,
            promptSentence = "蘇軾〈赤壁賦〉寫道：駕一葉之「扁」舟，舉匏樽以相屬。",
            targetWord = "扁舟",
            targetChar = "扁",
            options = listOf("ㄅㄧㄢˇ", "ㄆㄧㄢ", "ㄆㄧㄢˊ", "ㄅㄧㄢˋ"),
            correctIndex = 1,
            explanation = "【高一先修・赤壁賦】「扁舟」指小船，「扁」念第一聲 ㄆㄧㄢ（在「扁平」才念 ㄅㄧㄢˇ）。",
            focusTag = "高一必考"
        ),
        TypoQuestion(
            id = "sh1_tp01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S1,
            sentenceWithTypo = "歸有光〈項脊軒志〉描寫明月半牆，桂影班駁，風移影動。",
            wrongChar = "班",
            correctChar = "斑",
            correctWord = "斑駁",
            explanation = "【高一先修・項脊軒志】「斑駁」形容色彩交錯雜亂，要用文部中間有「文」的「斑」，不是班級的「班」。",
            focusTag = "高一字形"
        ),
        TypoQuestion(
            id = "sh1_tp02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S1,
            sentenceWithTypo = "蘇軾感嘆人類在浩瀚宇宙中，不過是滄海一栗。",
            wrongChar = "栗",
            correctChar = "粟",
            correctWord = "滄海一粟",
            explanation = "【高一先修・赤壁賦】「滄海一粟」的「粟」（ㄙㄨˋ，米部）指一顆小米粒，比喻極渺小；不是木部的栗子「栗」！",
            focusTag = "高一字形"
        ),
        SentenceUsageQuestion(
            id = "sh1_su01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S1,
            targetWord = "滄海一粟",
            wordMeaning = "大海裡的一粒小米，比喻非常渺小、微不足道。",
            sentences = listOf(
                "這座跨海大橋橫跨海峽、氣勢雄偉，遠看真是滄海一粟。",
                "站在天文望遠鏡前仰望銀河系，深感人類在無垠宇宙中宛如滄海一粟。",
                "我們班這次園遊會賣出兩百杯珍珠奶茶，業績真是滄海一粟。",
                "農夫今年種的小米大豐收，穀倉堆得滿坑滿谷，簡直滄海一粟。"
            ),
            correctIndex = 1,
            explanation = "【高一先修・赤壁賦】「滄海一粟」用來形容事物在宏大背景襯托下極度渺小。",
            focusTag = "高一詞義"
        ),
        SentenceUsageQuestion(
            id = "sh1_su02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S1,
            targetWord = "豁然開朗",
            wordMeaning = "原指從狹窄陰暗處走進開闊明亮的空間，引申為原本困惑突然領悟通達。",
            sentences = listOf(
                "這題幾何證明我卡了好久，經老師一點撥，思路立刻豁然開朗！",
                "弟弟把客廳的玩具撒得滿地都是，房間看起來豁然開朗。",
                "走進漆黑狹小的地下室儲藏間，讓人覺得豁然開朗。",
                "他個性內向害羞，遇到陌生人就躲起來，非常豁然開朗。"
            ),
            correctIndex = 0,
            explanation = "【高一先修・桃花源記】「豁然開朗」形容眼界大開或頭腦瞬間明白，與狹窄昏暗、雜亂相反。",
            focusTag = "高一詞義"
        ),

        // =========================================================================
        // 高中二年級 (S2) — 古文經典與文學修養
        // =========================================================================
        ZhuyinQuestion(
            id = "sh2_zy01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S2,
            promptSentence = "范仲淹〈岳陽樓記〉形容洞庭湖水勢浩大：浩浩「湯」湯，橫無際涯。",
            targetWord = "浩浩湯湯",
            targetChar = "湯",
            options = listOf("ㄊㄤ", "ㄕㄤ", "ㄊㄤˋ", "ㄧㄤˊ"),
            correctIndex = 1,
            explanation = "【高二先修・岳陽樓記】「湯湯」念作 ㄕㄤ ㄕㄤ，形容水流盛大奔騰的樣子，是高中必考經典破音字！",
            focusTag = "高二必考"
        ),
        ZhuyinQuestion(
            id = "sh2_zy02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S2,
            promptSentence = "王羲之〈蘭亭集序〉記載文人雅集，圍坐溪畔流「觴」曲水賦詩飲酒。",
            targetWord = "流觴曲水",
            targetChar = "觴",
            options = listOf("ㄔㄤˊ", "ㄕㄤ", "ㄕㄤˇ", "ㄊㄤ"),
            correctIndex = 1,
            explanation = "【高二先修・蘭亭集序】「觴」念作 ㄕㄤ，是古代盛酒的杯子。",
            focusTag = "高二先修"
        ),
        TypoQuestion(
            id = "sh2_tp01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S2,
            sentenceWithTypo = "岳陽樓上眺望洞庭湖的朝暉夕陰，真是氣向萬千。",
            wrongChar = "向",
            correctChar = "象",
            correctWord = "氣象萬千",
            explanation = "【高二先修・岳陽樓記】「氣象萬千」形容景色或格局壯麗多變，要用「象」，不是方向的「向」。",
            focusTag = "高二字形"
        ),
        TypoQuestion(
            id = "sh2_tp02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S2,
            sentenceWithTypo = "〈醉翁亭記〉寫滁州百姓扶老攜幼出遊，呈現傴僂提攜、觥愁交錯的歡樂畫面。",
            wrongChar = "愁",
            correctChar = "籌",
            correctWord = "觥籌交錯",
            explanation = "【高二先修・醉翁亭記】「觥」（ㄍㄨㄥ）是酒杯，「籌」是行酒令的竹籤，形容宴會熱鬧盡興，不是憂愁的「愁」。",
            focusTag = "高二字形"
        ),
        SentenceUsageQuestion(
            id = "sh2_su01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S2,
            targetWord = "項莊舞劍",
            wordMeaning = "出自〈鴻門宴〉，比喻表面上在做某件事，暗地裡卻別有用心、針對特定目標。",
            sentences = listOf(
                "哥哥參加擊劍社團展現高超劍術，贏得全場掌聲，真是項莊舞劍。",
                "他表面上稱讚新產品設計精良，其實是項莊舞劍，暗指舊款設計得不夠好。",
                "這場古裝舞台劇的武打場面精彩絕倫，演員們項莊舞劍令人陶醉。",
                "體育老師教大家做暖身操，動作整齊劃一，堪稱項莊舞劍。"
            ),
            correctIndex = 1,
            explanation = "【高二先修・鴻門宴】「項莊舞劍，意在沛公」比喻行動表面看似無害，背後卻藏著真正的針對目標。",
            focusTag = "高二典故"
        ),
        SentenceUsageQuestion(
            id = "sh2_su02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S2,
            targetWord = "氣象萬千",
            wordMeaning = "形容自然景觀或宏大場面雄偉壯麗、變化無窮。",
            sentences = listOf(
                "今天氣象預報說降雨機率百分之八十，真是氣象萬千。",
                "登上玉山主峰眺望翻騰的雲海與日出，只見山巒疊翠、氣象萬千。",
                "妹妹整理完鉛筆盒裡五顏六色的色鉛筆，桌面顯得氣象萬千。",
                "弟弟的房間亂得像被颱風掃過一樣，看起來氣象萬千。"
            ),
            correctIndex = 1,
            explanation = "【高二先修・岳陽樓記】「氣象萬千」指宏偉壯麗的景色變化，不是指天氣預報或小桌面。",
            focusTag = "高二詞義"
        ),

        // =========================================================================
        // 高中三年級 (S3) — 學測大魔王先修體驗
        // =========================================================================
        ZhuyinQuestion(
            id = "sh3_zy01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S3,
            promptSentence = "〈燭之武退秦師〉中，年邁的燭之武在夜裡夜「縋」而出，出城遊說秦王。",
            targetWord = "夜縋而出",
            targetChar = "縋",
            options = listOf("ㄓㄨㄟ", "ㄓㄨㄟˋ", "ㄔㄨㄟˊ", "ㄙㄨㄟˋ"),
            correctIndex = 1,
            explanation = "【高三學測・燭之武退秦師】「縋」念作 ㄓㄨㄟˋ，意思是用繩子拴住人或物體從高處往下放。",
            focusTag = "高三學測"
        ),
        ZhuyinQuestion(
            id = "sh3_zy02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S3,
            promptSentence = "身為團隊領袖應該虛心納諫，切忌剛「愎」自用、一意孤行。",
            targetWord = "剛愎自用",
            targetChar = "愎",
            options = listOf("ㄈㄨˋ", "ㄅㄧˋ", "ㄈㄨˊ", "ㄆㄧˋ"),
            correctIndex = 1,
            explanation = "【高三學測超高頻】「愎」念作 ㄅㄧˋ（不要看右邊「復」誤念成 ㄈㄨˋ！），「剛愎自用」指固執己見、不願聽勸。",
            focusTag = "高三學測"
        ),
        TypoQuestion(
            id = "sh3_tp01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S3,
            sentenceWithTypo = "魏徵〈諫太宗十思疏〉提醒君王民如水，水能載舟亦能復舟。",
            wrongChar = "復",
            correctChar = "覆",
            correctWord = "覆舟",
            explanation = "【高三學測・諫太宗十思疏】「覆舟」指翻覆船隻，要用西部的「覆」（傾覆），不是恢復的「復」。",
            focusTag = "高三字形"
        ),
        TypoQuestion(
            id = "sh3_tp02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S3,
            sentenceWithTypo = "聰明人懂得曲突徒薪，在意外發生前就消除隱患。",
            wrongChar = "徒",
            correctChar = "徙",
            correctWord = "曲突徙薪",
            explanation = "【高三學測成語】「曲突徙薪」的「徙」（ㄒㄧˇ）是搬移的意思（把煙囪改彎、搬開柴火防失火），不是徒弟的「徒」！",
            focusTag = "高三字形"
        ),
        SentenceUsageQuestion(
            id = "sh3_su01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S3,
            targetWord = "剛愎自用",
            wordMeaning = "個性倔強固執，只相信自己的意見，完全不肯接受別人的勸告。",
            sentences = listOf(
                "姐姐獨立自主、自己整理書包和功課，媽媽誇她剛愎自用。",
                "這位隊長從不聽隊友的戰術建議，剛愎自用之下導致全隊輸掉比賽。",
                "這把鋼製剪刀非常堅固耐用，剪起厚紙板剛愎自用。",
                "小明堅持每天練字一小時，展現了剛愎自用的好習慣。"
            ),
            correctIndex = 1,
            explanation = "【高三學測】「剛愎自用」是貶義成語，指固執傲慢、不納忠言，不是稱讚人獨立或堅持好習慣喔！",
            focusTag = "高三詞義"
        ),
        SentenceUsageQuestion(
            id = "sh3_su02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.SENIOR_HIGH,
            grade = SchoolGrade.S3,
            targetWord = "曲突徙薪",
            wordMeaning = "把直煙囪改成彎的、把柴火搬離灶旁，比喻事先採取防範措施以消除隱患。",
            sentences = listOf(
                "露營時大家圍著營火烤棉花糖，氣氛非常曲突徙薪。",
                "資訊工程師在網站遭駭客攻擊前就先修補所有漏洞，正是曲突徙薪的智慧。",
                "這條山路彎彎曲曲像蛇一樣，開車經過真是曲突徙薪。",
                "火災發生後消防員英勇撲滅火勢，眾人稱讚他們曲突徙薪。"
            ),
            correctIndex = 1,
            explanation = "【高三學測】「曲突徙薪」比喻防患於未然（事發前先消除危險），事發後才救火叫「焦頭爛額」，剛好成對比！",
            focusTag = "高三典故"
        )
    )
}
