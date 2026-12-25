package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.ZhuyinQuestion

object ZhuyinQuestionBank {
    val questions: List<ZhuyinQuestion> = listOf(
        // ==================== 中高年級標準題 (NORMAL) ====================
        ZhuyinQuestion(
            id = "zy_n01",
            difficulty = Difficulty.NORMAL,
            promptSentence = "妹妹每天放學後都會開心地練習音「樂」。",
            targetWord = "音樂",
            targetChar = "樂",
            options = listOf("ㄌㄜˋ", "ㄩㄝˋ", "ㄧㄠˋ", "ㄌㄠˋ"),
            correctIndex = 1,
            explanation = "「樂」在「音樂、樂器、交響樂」中念作 ㄩㄝˋ；在「快樂、樂觀」中才念作 ㄌㄜˋ。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n02",
            difficulty = Difficulty.NORMAL,
            promptSentence = "媽媽帶我去銀「行」把過年的紅包存起來。",
            targetWord = "銀行",
            targetChar = "行",
            options = listOf("ㄒㄧㄥˊ", "ㄏㄤˋ", "ㄏㄤˊ", "ㄒㄧㄥˋ"),
            correctIndex = 2,
            explanation = "「行」表示行業、營業機構或排列時念 ㄏㄤˊ（如銀行、一行字）；表示走路、實行時念 ㄒㄧㄥˊ。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n03",
            difficulty = Difficulty.NORMAL,
            promptSentence = "夏天的夜晚，我們躺在草地上「數」星星。",
            targetWord = "數星星",
            targetChar = "數",
            options = listOf("ㄕㄨˋ", "ㄕㄨˇ", "ㄕㄨㄛˋ", "ㄙㄨˋ"),
            correctIndex = 1,
            explanation = "「數」當作動詞「計算、點算」時念 ㄕㄨˇ（如數星星、數一數）；當作名詞「數量、數學」時念 ㄕㄨˋ。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n04",
            difficulty = Difficulty.NORMAL,
            promptSentence = "這份習題寫錯了，請擦掉「重」新計算一次。",
            targetWord = "重新",
            targetChar = "重",
            options = listOf("ㄓㄨㄥˋ", "ㄔㄨㄥˊ", "ㄔㄨㄥˇ", "ㄓㄨㄥˇ"),
            correctIndex = 1,
            explanation = "「重」表示再一次、重複時念 ㄔㄨㄥˊ（如重新、重複）；表示分量大或要緊時念 ㄓㄨㄥˋ（如重量、重要）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n05",
            difficulty = Difficulty.NORMAL,
            promptSentence = "這家文具店賣的筆記本非常「便」宜。",
            targetWord = "便宜",
            targetChar = "便",
            options = listOf("ㄅㄧㄢˋ", "ㄆㄧㄢˊ", "ㄅㄧㄢˇ", "ㄆㄧㄢˋ"),
            correctIndex = 1,
            explanation = "「便」在「便宜、大腹便便」中念 ㄆㄧㄢˊ；在「方便、便利商店」中念 ㄅㄧㄢˋ。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n06",
            difficulty = Difficulty.NORMAL,
            promptSentence = "奶奶燉了一鍋香噴噴的人「參」雞湯給大家補身體。",
            targetWord = "人參",
            targetChar = "參",
            options = listOf("ㄘㄢ", "ㄕㄣ", "ㄘㄣ", "ㄙㄢ"),
            correctIndex = 1,
            explanation = "「參」指中藥材（人參、花旗參）或星宿時念 ㄕㄣ；在「參加、參考」中念 ㄘㄢ；在「參差不齊」中念 ㄘㄣ。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n07",
            difficulty = Difficulty.NORMAL,
            promptSentence = "這場園遊會大家玩得「興」高采烈，不想回家。",
            targetWord = "興高采烈",
            targetChar = "興",
            options = listOf("ㄒㄧㄥ", "ㄒㄧㄥˊ", "ㄒㄧㄥˇ", "ㄒㄧㄥˋ"),
            correctIndex = 3,
            explanation = "「興」表示興致、情緒時念 ㄒㄧㄥˋ（如興高采烈、興趣）；表示興起、振作時念 ㄒㄧㄥ（如興奮、興建）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n08",
            difficulty = Difficulty.NORMAL,
            promptSentence = "清晨的「朝」陽照耀在湖面上，閃閃發光。",
            targetWord = "朝陽",
            targetChar = "朝",
            options = listOf("ㄔㄠˊ", "ㄓㄠ", "ㄓㄠˋ", "ㄔㄠˇ"),
            correctIndex = 1,
            explanation = "「朝」表示早晨時念 ㄓㄠ（如朝陽、朝氣蓬勃）；表示面對或朝代時念 ㄔㄠˊ（如朝代、朝前走）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n09",
            difficulty = Difficulty.NORMAL,
            promptSentence = "爸爸下星期要到高雄出「差」三天。",
            targetWord = "出差",
            targetChar = "差",
            options = listOf("ㄔㄚ", "ㄔㄚˋ", "ㄔㄞ", "ㄘ"),
            correctIndex = 2,
            explanation = "「差」表示被派遣去辦事時念 ㄔㄞ（如出差、差遣）；在「差別、差錯」中念 ㄔㄚ；在「差不多」中念 ㄔㄚˋ。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n10",
            difficulty = Difficulty.NORMAL,
            promptSentence = "放暑「假」的時候，我們全家人一起去海邊玩。",
            targetWord = "暑假",
            targetChar = "假",
            options = listOf("ㄐㄧㄚˇ", "ㄐㄧㄚˋ", "ㄐㄧㄚ", "ㄒㄧㄚˊ"),
            correctIndex = 1,
            explanation = "「假」表示休假、請假時念 ㄐㄧㄚˋ（如暑假、假日）；表示不真實時念 ㄐㄧㄚˇ（如真假、假裝）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n11",
            difficulty = Difficulty.NORMAL,
            promptSentence = "弟弟不小心把果汁「倒」在桌上了。",
            targetWord = "倒果汁",
            targetChar = "倒",
            options = listOf("ㄉㄠˇ", "ㄉㄠˋ", "ㄉㄠ", "ㄊㄠˋ"),
            correctIndex = 1,
            explanation = "「倒」表示傾出液體、顛倒時念 ㄉㄠˋ（如倒水、倒立）；表示跌下、橫躺時念 ㄉㄠˇ（如跌倒、打倒）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n12",
            difficulty = Difficulty.NORMAL,
            promptSentence = "走過前面那個「轉」彎處，就能看到圖書館了。",
            targetWord = "轉彎",
            targetChar = "轉",
            options = listOf("ㄓㄨㄢˇ", "ㄓㄨㄢˋ", "ㄓㄨㄞˇ", "ㄓㄨㄢ"),
            correctIndex = 0,
            explanation = "「轉」表示改變方向、傳遞時念 ㄓㄨㄢˇ（如轉彎、轉告）；表示繞圈圈打轉時念 ㄓㄨㄢˋ（如旋轉、轉圈）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n13",
            difficulty = Difficulty.NORMAL,
            promptSentence = "這件衣服破了一個洞，奶奶細心地幫我「縫」補起來。",
            targetWord = "縫補",
            targetChar = "縫",
            options = listOf("ㄈㄥˋ", "ㄈㄥˊ", "ㄈㄥ", "ㄆㄥˊ"),
            correctIndex = 1,
            explanation = "「縫」當動詞用針線連結時念 ㄈㄥˊ（如縫補、縫紉）；當名詞指裂開的細口時念 ㄈㄥˋ（如裂縫、門縫）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n14",
            difficulty = Difficulty.NORMAL,
            promptSentence = "台灣的首「都」台北市有許多博物館與公園。",
            targetWord = "首都",
            targetChar = "都",
            options = listOf("ㄉㄡ", "ㄉㄨ", "ㄉㄨˋ", "ㄉㄡˋ"),
            correctIndex = 1,
            explanation = "「都」指大城市或國家政治中心時念 ㄉㄨ（如首都、都市）；表示全部、總括時念 ㄉㄡ（如都是、大家都來）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n15",
            difficulty = Difficulty.NORMAL,
            promptSentence = "一陣大風吹來，把大家剛掛好的衣服吹得「散」落一地。",
            targetWord = "散落",
            targetChar = "散",
            options = listOf("ㄙㄢˇ", "ㄙㄢˋ", "ㄙㄢ", "ㄕㄢˋ"),
            correctIndex = 1,
            explanation = "「散」當動詞表示分散、消失時念 ㄙㄢˋ（如散落、散步、解散）；表示鬆開、零碎時念 ㄙㄢˇ（如散文、鬆散）。",
            focusTag = "多音字"
        ),
        ZhuyinQuestion(
            id = "zy_n16",
            difficulty = Difficulty.NORMAL,
            promptSentence = "公園裡的大榕樹樹「幹」十分粗壯，三個人才抱得住。",
            targetWord = "樹幹",
            targetChar = "幹",
            options = listOf("ㄍㄢ", "ㄍㄢˇ", "ㄍㄢˋ", "ㄏㄢˋ"),
            correctIndex = 2,
            explanation = "「幹」指植物的主莖、骨幹或做事能力時念 ㄍㄢˋ（如樹幹、能幹）；「乾」在「乾淨、乾燥」才念 ㄍㄢ。",
            focusTag = "形音辨析"
        ),
        ZhuyinQuestion(
            id = "zy_n17",
            difficulty = Difficulty.NORMAL,
            promptSentence = "我們應該養成早睡早起的好習「慣」。",
            targetWord = "習慣",
            targetChar = "慣",
            options = listOf("ㄍㄨㄢ", "ㄍㄨㄢˇ", "ㄍㄨㄢˋ", "ㄎㄨㄢˋ"),
            correctIndex = 2,
            explanation = "「慣」念作 ㄍㄨㄢˋ，表示習以為常或縱容，例如習慣、嬌生慣養。",
            focusTag = "常用字音"
        ),
        ZhuyinQuestion(
            id = "zy_n18",
            difficulty = Difficulty.NORMAL,
            promptSentence = "這座古老的吊橋「橫」跨在清澈的溪谷上方。",
            targetWord = "橫跨",
            targetChar = "橫",
            options = listOf("ㄏㄥˊ", "ㄏㄥˋ", "ㄏㄨㄤˊ", "ㄏㄥ"),
            correctIndex = 0,
            explanation = "「橫」表示水平方向、跨越時念 ㄏㄥˊ（如橫跨、縱橫）；表示蠻橫、意外災禍時念 ㄏㄥˋ（如蠻橫、橫禍）。",
            focusTag = "多音字"
        ),

        // ==================== 難題挑戰：平常一般人常用卻常錯 (COMMON_TRAP) ====================
        ZhuyinQuestion(
            id = "zy_h01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "她在這齣舞台劇中扮演的「角」色非常討喜。",
            targetWord = "角色",
            targetChar = "角",
            options = listOf("ㄐㄧㄠˇ", "ㄐㄩㄝˊ", "ㄐㄩㄝˇ", "ㄐㄧㄠˋ"),
            correctIndex = 1,
            explanation = "大家最常念錯的字之一！「角色、主角、丑角」的「角」標準讀音是 ㄐㄩㄝˊ，不是 ㄐㄧㄠˇ喔！",
            focusTag = "高頻易錯音"
        ),
        ZhuyinQuestion(
            id = "zy_h02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "做自然實驗時，必須按照老師教的步「驟」一步步進行。",
            targetWord = "步驟",
            targetChar = "驟",
            options = listOf("ㄓㄡˋ", "ㄗㄡˋ", "ㄘㄡˋ", "ㄓㄡ"),
            correctIndex = 1,
            explanation = "很多人習慣念成 ㄓㄡˋ，但「步驟、驟雨、暴風驟雨」的「驟」正確讀音是平舌音 ㄗㄡˋ！",
            focusTag = "平翹舌陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h03",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "這座圖書館藏書豐富，嘉惠了無數「莘」莘學子。",
            targetWord = "莘莘學子",
            targetChar = "莘",
            options = listOf("ㄒㄧㄣ", "ㄕㄣ", "ㄒㄧㄣˊ", "ㄙㄣ"),
            correctIndex = 1,
            explanation = "「莘莘」形容眾多的樣子，讀作 ㄕㄣ ㄕㄣ，許多大人常誤看成「辛」而念成 ㄒㄧㄣ！",
            focusTag = "有邊讀邊陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h04",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "這罐手工醬油經過長時間醞「釀」，香氣非常濃郁。",
            targetWord = "醞釀",
            targetChar = "釀",
            options = listOf("ㄖㄤˋ", "ㄋㄧㄤˋ", "ㄌㄧㄤˋ", "ㄋㄧㄤˊ"),
            correctIndex = 1,
            explanation = "「釀」的聲母是 ㄋ，讀作 ㄋㄧㄤˋ（如醞釀、釀酒、釀成大禍），常被誤念成 ㄖㄤˋ。",
            focusTag = "有邊讀邊陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h05",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "這塊原木還沒打磨，摸起來表面十分粗「糙」。",
            targetWord = "粗糙",
            targetChar = "糙",
            options = listOf("ㄗㄠˋ", "ㄘㄠ", "ㄘㄠˋ", "ㄗㄠ"),
            correctIndex = 1,
            explanation = "「糙」讀作第一聲 ㄘㄠ（如粗糙、糙米），很多人會受右邊「造」影響而誤念為 ㄗㄠˋ！",
            focusTag = "有邊讀邊陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h06",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "那位小偷的說詞漏洞百出，立刻被警察看穿了破「綻」。",
            targetWord = "破綻",
            targetChar = "綻",
            options = listOf("ㄉㄧㄥˋ", "ㄓㄢˋ", "ㄉㄧㄢˋ", "ㄓㄢˇ"),
            correctIndex = 1,
            explanation = "「綻」念 ㄓㄢˋ（如破綻、綻放），意思是衣縫裂開或花朵開放，千萬別受右邊「定」誤導念成 ㄉㄧㄥˋ！",
            focusTag = "有邊讀邊陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h07",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "這座森林公園的風景優美，幾乎可以和國家公園「媲」美。",
            targetWord = "媲美",
            targetChar = "媲",
            options = listOf("ㄅㄧˋ", "ㄆㄧˋ", "ㄆㄧˇ", "ㄅㄧˇ"),
            correctIndex = 1,
            explanation = "「媲美」意思是美好程度不相上下，「媲」讀作 ㄆㄧˋ，不是 ㄅㄧˋ。",
            focusTag = "高頻易錯音"
        ),
        ZhuyinQuestion(
            id = "zy_h08",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "新聞報導指出，特勤隊派出「狙」擊手在屋頂待命。",
            targetWord = "狙擊",
            targetChar = "狙",
            options = listOf("ㄗㄨˇ", "ㄐㄩ", "ㄐㄩˇ", "ㄘㄨ"),
            correctIndex = 1,
            explanation = "「狙」意思是埋伏襲擊，讀作 ㄐㄩ（如狙擊），日常生活中極常被誤念成 ㄗㄨˇ！",
            focusTag = "有邊讀邊陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h09",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "科學家仔細「剖」析這次地震發生的原因。",
            targetWord = "剖析",
            targetChar = "剖",
            options = listOf("ㄆㄠ", "ㄆㄡˇ", "ㄆㄡ", "ㄅㄡˇ"),
            correctIndex = 1,
            explanation = "「剖」念作第三聲 ㄆㄡˇ（如剖析、解剖），口語中常常被誤念為 ㄆㄠˇ 或 ㄆㄠ。",
            focusTag = "高頻易錯音"
        ),
        ZhuyinQuestion(
            id = "zy_h10",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "編輯叔叔正專心地「校」對這本童書的印刷稿件。",
            targetWord = "校對",
            targetChar = "校",
            options = listOf("ㄒㄧㄠˋ", "ㄐㄧㄠˋ", "ㄐㄧㄠˇ", "ㄒㄧㄠˇ"),
            correctIndex = 1,
            explanation = "「校」在「學校、校長」念 ㄒㄧㄠˋ；但表示核對、修訂時要念 ㄐㄧㄠˋ（如校對、校閱、校正）。",
            focusTag = "多音字陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h11",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "水庫負責供「給」整個城市每天所需的自來水。",
            targetWord = "供給",
            targetChar = "給",
            options = listOf("ㄍㄟˇ", "ㄐㄧˇ", "ㄐㄧˊ", "ㄍㄟˋ"),
            correctIndex = 1,
            explanation = "「給」在「供給、給予、自給自足」等書面語詞中念 ㄐㄧˇ；口語「送給你」才念 ㄍㄟˇ。",
            focusTag = "多音字陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h12",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "過年圍爐時，家裡充滿了溫馨熱鬧的氣「氛」。",
            targetWord = "氣氛",
            targetChar = "氛",
            options = listOf("ㄈㄣˋ", "ㄈㄣ", "ㄈㄣˊ", "ㄈㄣˇ"),
            correctIndex = 1,
            explanation = "「氛」念第一聲 ㄈㄣ（如氣氛、氛圍），許多人講話時容易誤念成第四聲 ㄈㄣˋ！",
            focusTag = "聲調陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h13",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "這位小泳將展現了驚人的「潛」力，未來不可限量。",
            targetWord = "潛力",
            targetChar = "潛",
            options = listOf("ㄑㄧㄢˇ", "ㄑㄧㄢˊ", "ㄐㄧㄢˋ", "ㄑㄧㄢˋ"),
            correctIndex = 1,
            explanation = "「潛」標準讀音是第二聲 ㄑㄧㄢˊ（如潛水、潛力、潛移默化），經常被誤念成第三聲 ㄑㄧㄢˇ。",
            focusTag = "聲調陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h14",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "這兩款手機外觀太像了，害客人一時混「淆」分不清楚。",
            targetWord = "混淆",
            targetChar = "淆",
            options = listOf("ㄒㄧㄠˊ", "ㄒㄧㄠˋ", "ㄧㄠˇ", "ㄐㄧㄠˇ"),
            correctIndex = 0,
            explanation = "「混淆」意思是混雜不清，「淆」在教育部標準讀音中念 ㄒㄧㄠˊ。",
            focusTag = "高頻易錯音"
        ),
        ZhuyinQuestion(
            id = "zy_h15",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "運動員必須「恪」守比賽規則，展現良好的運動家精神。",
            targetWord = "恪守",
            targetChar = "恪",
            options = listOf("ㄍㄜˋ", "ㄎㄜˋ", "ㄌㄨㄛˋ", "ㄎㄜˇ"),
            correctIndex = 1,
            explanation = "「恪」意思是恭敬謹慎，讀作 ㄎㄜˋ（如恪守、恪遵），常被誤認成「各」而念成 ㄍㄜˋ。",
            focusTag = "有邊讀邊陷阱"
        ),
        ZhuyinQuestion(
            id = "zy_h16",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            promptSentence = "這篇專欄文章字字珠璣，精準針「砭」了現今的交通問題。",
            targetWord = "針砭",
            targetChar = "砭",
            options = listOf("ㄅㄧㄢˇ", "ㄅㄧㄢ", "ㄈㄚˊ", "ㄆㄧㄢ"),
            correctIndex = 1,
            explanation = "「砭」原指古代治病的石針，引申為規勸過失，讀作第一聲 ㄅㄧㄢ，容易跟「貶」混淆成第三聲。",
            focusTag = "形近音誤"
        ),

        // ==================== 難題挑戰：不常見生字或注音 (RARE_WORD) ====================
        ZhuyinQuestion(
            id = "zy_r01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "當校長走進教室時，原本吵鬧的聊天聲「戛」然而止。",
            targetWord = "戛然而止",
            targetChar = "戛",
            options = listOf("ㄍㄚ", "ㄐㄧㄚˊ", "ㄐㄧㄚˇ", "ㄎㄚˇ"),
            correctIndex = 1,
            explanation = "【稀世生字】「戛」讀作 ㄐㄧㄚˊ。「戛然而止」形容聲音突然停住。",
            focusTag = "稀世生字"
        ),
        ZhuyinQuestion(
            id = "zy_r02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "魔術師把鴿子變不見的瞬間，台下觀眾全都「瞠」目結舌。",
            targetWord = "瞠目結舌",
            targetChar = "瞠",
            options = listOf("ㄊㄤˊ", "ㄔㄥ", "ㄉㄥˋ", "ㄔㄥˊ"),
            correctIndex = 1,
            explanation = "【稀世生字】「瞠」意思是瞪大眼睛直視，讀作 ㄔㄥ（如瞠目結舌、瞠乎其後）。",
            focusTag = "稀世生字"
        ),
        ZhuyinQuestion(
            id = "zy_r03",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "他屢次犯錯卻依然怙惡不「悛」，讓人非常失望。",
            targetWord = "怙惡不悛",
            targetChar = "悛",
            options = listOf("ㄐㄩㄣˋ", "ㄑㄩㄢ", "ㄙㄨㄛ", "ㄑㄩㄣˊ"),
            correctIndex = 1,
            explanation = "【稀世生字】「悛」意思是改過，讀作 ㄑㄩㄢ。「怙惡不悛」形容堅持做壞事、死不悔改。",
            focusTag = "稀世生字"
        ),
        ZhuyinQuestion(
            id = "zy_r04",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "這場夜市美食節簡直是老饕們的饕「餮」盛宴。",
            targetWord = "饕餮",
            targetChar = "餮",
            options = listOf("ㄊㄧㄝˋ", "ㄘㄢ", "ㄊㄧㄢˇ", "ㄊㄧㄝ"),
            correctIndex = 0,
            explanation = "【稀世生字】「饕餮」念作 ㄊㄠ ㄊㄧㄝˋ，是古代神話中非常貪吃的怪獸，後來也形容愛吃美食的人或豐盛大餐。",
            focusTag = "稀世生字"
        ),
        ZhuyinQuestion(
            id = "zy_r05",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "曾祖父雖然已屆「耄」耋之年，每天仍堅持到公園散步。",
            targetWord = "耄耋之年",
            targetChar = "耄",
            options = listOf("ㄇㄠˊ", "ㄇㄠˋ", "ㄌㄠˇ", "ㄉㄧㄝˊ"),
            correctIndex = 1,
            explanation = "【稀世生字】「耄耋」念作 ㄇㄠˋ ㄉㄧㄝˊ，指八、九十歲的高齡長者。",
            focusTag = "稀世生字"
        ),
        ZhuyinQuestion(
            id = "zy_r06",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "傍晚的巷子裡，一隻小黑狗孤單地「踽」踽獨行。",
            targetWord = "踽踽獨行",
            targetChar = "踽",
            options = listOf("ㄩˇ", "ㄐㄩˇ", "ㄩˊ", "ㄐㄩˋ"),
            correctIndex = 1,
            explanation = "【稀世生字】「踽」念作 ㄐㄩˇ，「踽踽獨行」形容獨自一人孤單行走的樣子。",
            focusTag = "稀世生字"
        ),
        ZhuyinQuestion(
            id = "zy_r07",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "那隻受驚的小花貓「齜」牙咧嘴，警告大家不要靠近。",
            targetWord = "齜牙咧嘴",
            targetChar = "齜",
            options = listOf("ㄘˇ", "ㄗ", "ㄘ", "ㄓ"),
            correctIndex = 1,
            explanation = "【稀世生字】「齜」念作 ㄗ，意思是露出牙齒，「齜牙咧嘴」形容兇狠或疼痛難忍的表情。",
            focusTag = "稀世生字"
        ),
        ZhuyinQuestion(
            id = "zy_r08",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            promptSentence = "這兩位壞人經常「沆」瀣一氣，聯手欺負弱小。",
            targetWord = "沆瀣一氣",
            targetChar = "沆",
            options = listOf("ㄎㄤˋ", "ㄏㄤˋ", "ㄏㄤˊ", "ㄎㄥ"),
            correctIndex = 1,
            explanation = "【稀世生字】「沆瀣」念作 ㄏㄤˋ ㄒㄧㄝˋ，比喻氣味相投的人勾結在一起（多用於貶義）。",
            focusTag = "稀世生字"
        )
    )
}
