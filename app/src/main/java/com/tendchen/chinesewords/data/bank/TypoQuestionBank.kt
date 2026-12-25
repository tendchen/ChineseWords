package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.TypoQuestion

object TypoQuestionBank {
    val questions: List<TypoQuestion> = listOf(
        // ==================== 中高年級標準題 (NORMAL) ====================
        TypoQuestion(
            id = "tp_n01",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "弟弟一回到家就破不及待地打開禮物。",
            wrongChar = "破",
            correctChar = "迫",
            correctWord = "迫不及待",
            explanation = "「迫不及待」的「迫」是急迫的意思，不是打破的「破」喔！",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n02",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "全班同學把教室打掃得一塵不冉。",
            wrongChar = "冉",
            correctChar = "染",
            correctWord = "一塵不染",
            explanation = "「一塵不染」的「染」意思是沾染灰塵，不能寫成「冉」。",
            focusTag = "形近錯別字"
        ),
        TypoQuestion(
            id = "tp_n03",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "老師稱讚哥哥做功課總是全神慣注。",
            wrongChar = "慣",
            correctChar = "貫",
            correctWord = "全神貫注",
            explanation = "「全神貫注」的「貫」是集中、連貫的意思，不是習慣的「慣」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n04",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "這場大雨下個不停，害大家狼狽不刊。",
            wrongChar = "刊",
            correctChar = "堪",
            correctWord = "狼狽不堪",
            explanation = "「狼狽不堪」的「堪」意思是忍受、承受，不是報刊的「刊」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n05",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "這隻小狗找不到主人，露出焦急的神情，真令人心滕。",
            wrongChar = "滕",
            correctChar = "疼",
            correctWord = "心疼",
            explanation = "「心疼」是「疒」部的「疼」，表示疼愛或難過，不是「滕」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n06",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "妹妹畫完水彩畫後，滿臉得義地給大家看。",
            wrongChar = "義",
            correctChar = "意",
            correctWord = "得意",
            explanation = "「得意」是指稱心如意、很開心，要寫成心部的「意」，不是「義」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n07",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "運動會前夕，選手們都在操場上刻苦練息。",
            wrongChar = "息",
            correctChar = "習",
            correctWord = "練習",
            explanation = "「練習」的「習」是反覆學習的意思，休息才用「息」喔！",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n08",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "這座森林裡的樹木茂盛，處處充滿生機，真是鳥語花香的世外逃源。",
            wrongChar = "逃",
            correctChar = "桃",
            correctWord = "世外桃源",
            explanation = "「世外桃源」出自〈桃花源記〉，指開滿桃花的美好地方，是木部的「桃」，不是逃跑的「逃」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n09",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "遇到困難時應該勇敢面對，不可以半途而費。",
            wrongChar = "費",
            correctChar = "廢",
            correctWord = "半途而廢",
            explanation = "「半途而廢」的「廢」表示停止、放棄，不是花費的「費」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n10",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "我們應該養成節約的好習慣，不可以浪廢食物。",
            wrongChar = "廢",
            correctChar = "費",
            correctWord = "浪費",
            explanation = "「浪費」是無節制地花費、消耗，要用貝部的「費」，而不是「廢」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n11",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "他剛學會騎腳踏車，還沒辦法保持平恆。",
            wrongChar = "恆",
            correctChar = "衡",
            correctWord = "平衡",
            explanation = "「平衡」的「衡」本指秤桿，引申為平穩均勻，不是永恆的「恆」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n12",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "暑假期間，這座遊樂園每天都有成千上萬的遊客人山人海，真是名不須傳。",
            wrongChar = "須",
            correctChar = "虛",
            correctWord = "名不虛傳",
            explanation = "「名不虛傳」意思是名聲與實際相符，沒有虛假，要用「虛」，不是必須的「須」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n13",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "奶奶講的童話故事生動有趣，大家聽得津津有未。",
            wrongChar = "未",
            correctChar = "味",
            correctWord = "津津有味",
            explanation = "「津津有味」形容很有趣味或吃得很香甜，要用口部的「味」，不是未來的「未」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n14",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "班長為人誠懇正直，在班上深受大家信賴與尊敬，總是言行一至。",
            wrongChar = "至",
            correctChar = "致",
            correctWord = "言行一致",
            explanation = "「一致」表示相同、沒有分歧，要寫作「致」，不是「至」。",
            focusTag = "同音錯別字"
        ),
        TypoQuestion(
            id = "tp_n15",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "那隻頑皮的小猴子在樹枝間跳來跳去，模樣十分滑稽可笑，惹得觀眾哈哈大消。",
            wrongChar = "消",
            correctChar = "笑",
            correctWord = "哈哈大笑",
            explanation = "「哈哈大笑」要用竹部的「笑」，不能寫成「消」。",
            focusTag = "形音辨析"
        ),
        TypoQuestion(
            id = "tp_n16",
            difficulty = Difficulty.NORMAL,
            sentenceWithTypo = "姐姐為了準備演講比賽，每天晚上都在房間裡反復練習。",
            wrongChar = "復",
            correctChar = "覆",
            correctWord = "反覆",
            explanation = "表示一次又一次重複時，標準寫法是「反覆」（覆有翻轉、重複之意），不是「反復」。",
            focusTag = "形近錯別字"
        ),

        // ==================== 難題挑戰：平常一般人常用卻常錯 (COMMON_TRAP) ====================
        TypoQuestion(
            id = "tp_h01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "學任何才藝都要按步就班，切忌操之過急。",
            wrongChar = "步",
            correctChar = "部",
            correctWord = "按部就班",
            explanation = "超級常錯字！「按部就班」的「部」指門類、次序，「按部就班」就是依照條理順序進行，不是腳步的「步」！",
            focusTag = "高頻易錯字"
        ),
        TypoQuestion(
            id = "tp_h02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "這次籃球比賽雖然輸了，大家約定好下次要再接再勵。",
            wrongChar = "勵",
            correctChar = "厲",
            correctWord = "再接再厲",
            explanation = "「再接再厲」原指公雞相鬥前先磨利嘴喙，「厲」通「礪」（磨利），不是鼓勵的「勵」！",
            focusTag = "高頻易錯字"
        ),
        TypoQuestion(
            id = "tp_h03",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "他剛才還好好的，突然莫明其妙生起氣來。",
            wrongChar = "明",
            correctChar = "名",
            correctWord = "莫名其妙",
            explanation = "「莫名其妙」的「名」是「說出」的意思，指說不出其中的奧妙，不能寫成明白的「明」！",
            focusTag = "高頻易錯字"
        ),
        TypoQuestion(
            id = "tp_h04",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "這條鬧區的大馬路上每天車輛穿流不息。",
            wrongChar = "穿",
            correctChar = "川",
            correctWord = "川流不息",
            explanation = "「川流不息」形容人車像河川水流一樣連續不斷，是河川的「川」，不是穿過的「穿」！",
            focusTag = "高頻易錯字"
        ),
        TypoQuestion(
            id = "tp_h05",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "我們做事要懂得創新思考，不可一味默守成規。",
            wrongChar = "默",
            correctChar = "墨",
            correctWord = "墨守成規",
            explanation = "「墨守成規」出自戰國墨子善於守城的故事，因此是「墨」而不是安靜的「默」！",
            focusTag = "典故錯別字"
        ),
        TypoQuestion(
            id = "tp_h06",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "這名通緝犯已經走頭無路，最後只好向警方自首。",
            wrongChar = "頭",
            correctChar = "投",
            correctWord = "走投無路",
            explanation = "「走投無路」的「投」是投奔的意思，指無路可走、無處投靠，不是「走頭無路」！",
            focusTag = "高頻易錯字"
        ),
        TypoQuestion(
            id = "tp_h07",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "面對這道棘手的難題，大家想了半天仍是一愁莫展。",
            wrongChar = "愁",
            correctChar = "籌",
            correctWord = "一籌莫展",
            explanation = "「一籌莫展」的「籌」指計策、辦法，意思是一點辦法也想不出來，不是憂愁的「愁」！",
            focusTag = "高頻易錯字"
        ),
        TypoQuestion(
            id = "tp_h08",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "只要你真心知錯並改過，老師可以既往不究。",
            wrongChar = "究",
            correctChar = "咎",
            correctWord = "既往不咎",
            explanation = "「既往不咎」的「咎」是責備、怪罪的意思，指對過去的錯誤不再追究責怪，不是研究的「究」！",
            focusTag = "高頻易錯字"
        ),
        TypoQuestion(
            id = "tp_h09",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "這家新開的甜點店大排長龍，年輕人都趨之若騖。",
            wrongChar = "騖",
            correctChar = "鶩",
            correctWord = "趨之若鶩",
            explanation = "「趨之若鶩」指像野鴨（鶩，鳥部）成群奔去一樣爭相追逐，下方是「鳥」，不是馬部的「騖」！",
            focusTag = "形近錯別字"
        ),
        TypoQuestion(
            id = "tp_h10",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "做事若不小心查證，很容易成為大家茶餘飯後的笑病。",
            wrongChar = "病",
            correctChar = "柄",
            correctWord = "笑柄",
            explanation = "「笑柄」的「柄」是把柄的意思，指被人當作笑話談論的資料，不能寫成生病的「病」。",
            focusTag = "形近錯別字"
        ),
        TypoQuestion(
            id = "tp_h11",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            sentenceWithTypo = "古人為了專心讀書，甚至留下懸樑刺股的感人故事。",
            wrongChar = "樑",
            correctChar = "梁",
            correctWord = "懸梁刺股",
            explanation = "「懸梁刺股」的「梁」沒有左邊的木字旁！古代屋梁原本就寫作「梁」。",
            focusTag = "高頻易錯字"
        ),

        // ==================== 難題挑戰：不常見生字字形 (RARE_WORD) ====================
        TypoQuestion(
            id = "tp_r01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            sentenceWithTypo = "這首詩詞意境優美，千百年來一直是燴炙人口的名作。",
            wrongChar = "燴",
            correctChar = "膾",
            correctWord = "膾炙人口",
            explanation = "【稀世生字】「膾炙」指切細的肉（肉部「膾」）與烤肉（「炙」），形容美味人人都愛，不是火部的「燴」！",
            focusTag = "稀世生字"
        ),
        TypoQuestion(
            id = "tp_r02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            sentenceWithTypo = "那名歹徒走投無路之下竟然挺而走險，最後遭到逮捕。",
            wrongChar = "挺",
            correctChar = "鋌",
            correctWord = "鋌而走險",
            explanation = "【稀世生字】「鋌」念 ㄊㄧㄥˇ，是急走疾奔的樣子，「鋌而走險」是金部的「鋌」，不是手部的「挺」！",
            focusTag = "稀世生字"
        ),
        TypoQuestion(
            id = "tp_r03",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            sentenceWithTypo = "壞習慣應該趁早改正，千萬不要等到病入膏盲才後悔。",
            wrongChar = "盲",
            correctChar = "肓",
            correctWord = "病入膏肓",
            explanation = "【稀世生字】「肓」念 ㄏㄨㄤ，下方是肉部「月」（不是目部「盲」），指心臟與橫膈膜之間藥力難達之處。",
            focusTag = "稀世生字"
        ),
        TypoQuestion(
            id = "tp_r04",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            sentenceWithTypo = "這本小說裡記載許多民間趣聞，讀起來頗有裨官野史的趣味。",
            wrongChar = "裨",
            correctChar = "稗",
            correctWord = "稗官野史",
            explanation = "【稀世生字】「稗」念 ㄅㄞˋ，禾部，古代稱收集街談巷語的小官為「稗官」，不是衣部的「裨」（ㄅㄧˋ）。",
            focusTag = "稀世生字"
        ),
        TypoQuestion(
            id = "tp_r05",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            sentenceWithTypo = "保護環境要懂得永續經營，不可竭澤而魚。",
            wrongChar = "魚",
            correctChar = "漁",
            correctWord = "竭澤而漁",
            explanation = "【稀世生字】「竭澤而漁」的「漁」是動詞「捕魚」（水部），形容只顧眼前利益而不留後路。",
            focusTag = "稀世生字"
        )
    )
}
