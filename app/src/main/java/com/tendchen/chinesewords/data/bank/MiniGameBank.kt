package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.MeaningLinkPair
import com.tendchen.chinesewords.data.model.TypoWhackItem
import com.tendchen.chinesewords.data.model.ZhuyinMatchPair

object MiniGameBank {

    val zhuyinPairs: List<ZhuyinMatchPair> = listOf(
        // Normal (國小中高年級多音字)
        ZhuyinMatchPair("zm_01", "音「樂」", "樂", "ㄩㄝˋ", "音樂、樂器都念 ㄩㄝˋ"),
        ZhuyinMatchPair("zm_02", "銀「行」", "行", "ㄏㄤˊ", "銀行、一行樹念 ㄏㄤˊ"),
        ZhuyinMatchPair("zm_03", "「數」星星", "數", "ㄕㄨˇ", "點算數目時念 ㄕㄨˇ"),
        ZhuyinMatchPair("zm_04", "「重」新", "重", "ㄔㄨㄥˊ", "再一次的意思念 ㄔㄨㄥˊ"),
        ZhuyinMatchPair("zm_05", "「便」宜", "便", "ㄆㄧㄢˊ", "價格低廉念 ㄆㄧㄢˊ"),
        ZhuyinMatchPair("zm_06", "人「參」", "參", "ㄕㄣ", "中藥材人參念 ㄕㄣ"),
        ZhuyinMatchPair("zm_07", "「朝」陽", "朝", "ㄓㄠ", "早晨的太陽念 ㄓㄠ"),
        ZhuyinMatchPair("zm_08", "出「差」", "差", "ㄔㄞ", "被派去公幹念 ㄔㄞ"),
        ZhuyinMatchPair("zm_09", "暑「假」", "假", "ㄐㄧㄚˋ", "放假休假念 ㄐㄧㄚˋ"),
        ZhuyinMatchPair("zm_10", "「縫」補", "縫", "ㄈㄥˊ", "用針線縫合念 ㄈㄥˊ"),
        ZhuyinMatchPair("zm_11", "首「都」", "都", "ㄉㄨ", "都市首都念 ㄉㄨ"),
        ZhuyinMatchPair("zm_12", "「興」高采烈", "興", "ㄒㄧㄥˋ", "興致高昂念 ㄒㄧㄥˋ"),

        // Hard (大家常錯 + 稀世生字)
        ZhuyinMatchPair("zm_h01", "「角」色", "角", "ㄐㄩㄝˊ", "戲劇角色標準讀音 ㄐㄩㄝˊ", isHard = true),
        ZhuyinMatchPair("zm_h02", "步「驟」", "驟", "ㄗㄡˋ", "步驟是平舌音 ㄗㄡˋ", isHard = true),
        ZhuyinMatchPair("zm_h03", "「莘」莘學子", "莘", "ㄕㄣ", "眾多學子念 ㄕㄣ", isHard = true),
        ZhuyinMatchPair("zm_h04", "粗「糙」", "糙", "ㄘㄠ", "粗糙、糙米念第一聲 ㄘㄠ", isHard = true),
        ZhuyinMatchPair("zm_h05", "破「綻」", "綻", "ㄓㄢˋ", "破綻、綻放念 ㄓㄢˋ", isHard = true),
        ZhuyinMatchPair("zm_h06", "「狙」擊", "狙", "ㄐㄩ", "埋伏狙擊念 ㄐㄩ", isHard = true),
        ZhuyinMatchPair("zm_h07", "「剖」析", "剖", "ㄆㄡˇ", "解剖、剖析念 ㄆㄡˇ", isHard = true),
        ZhuyinMatchPair("zm_h08", "「校」對", "校", "ㄐㄧㄠˋ", "核對文字念 ㄐㄧㄠˋ", isHard = true),
        ZhuyinMatchPair("zm_h09", "氣「氛」", "氛", "ㄈㄣ", "氣氛念第一聲 ㄈㄣ", isHard = true),
        ZhuyinMatchPair("zm_h10", "「戛」然而止", "戛", "ㄐㄧㄚˊ", "稀世生字！念 ㄐㄧㄚˊ", isHard = true),
        ZhuyinMatchPair("zm_h11", "「瞠」目結舌", "瞠", "ㄔㄥ", "稀世生字！念 ㄔㄥ", isHard = true),
        ZhuyinMatchPair("zm_h12", "怙惡不「悛」", "悛", "ㄑㄩㄢ", "稀世生字！念 ㄑㄩㄢ", isHard = true)
    )

    val typoWhackItems: List<TypoWhackItem> = listOf(
        TypoWhackItem("tw_01", "破不及待", "迫不及待", "破", "迫", "急迫的「迫」"),
        TypoWhackItem("tw_02", "一塵不冉", "一塵不染", "冉", "染", "沾染的「染」"),
        TypoWhackItem("tw_03", "全神慣注", "全神貫注", "慣", "貫", "貫通集中的「貫」"),
        TypoWhackItem("tw_04", "狼狽不刊", "狼狽不堪", "刊", "堪", "忍受的「堪」"),
        TypoWhackItem("tw_05", "世外逃源", "世外桃源", "逃", "桃", "桃花的「桃」"),
        TypoWhackItem("tw_06", "半途而費", "半途而廢", "費", "廢", "荒廢停止的「廢」"),
        TypoWhackItem("tw_07", "名不須傳", "名不虛傳", "須", "虛", "虛假的「虛」"),
        TypoWhackItem("tw_08", "津津有未", "津津有味", "未", "味", "味道的「味」"),
        TypoWhackItem("tw_09", "言行一至", "言行一致", "至", "致", "一致的「致」"),
        TypoWhackItem("tw_10", "刻苦練息", "刻苦練習", "息", "習", "學習的「習」"),
        TypoWhackItem("tw_11", "按步就班", "按部就班", "步", "部", "門類次序的「部」", isHard = true),
        TypoWhackItem("tw_12", "再接再勵", "再接再厲", "勵", "厲", "磨利奮勉的「厲」", isHard = true),
        TypoWhackItem("tw_13", "莫明其妙", "莫名其妙", "明", "名", "說出來的「名」", isHard = true),
        TypoWhackItem("tw_14", "穿流不息", "川流不息", "穿", "川", "河川的「川」", isHard = true),
        TypoWhackItem("tw_15", "默守成規", "墨守成規", "默", "墨", "墨子守城的「墨」", isHard = true),
        TypoWhackItem("tw_16", "走頭無路", "走投無路", "頭", "投", "投奔的「投」", isHard = true),
        TypoWhackItem("tw_17", "一愁莫展", "一籌莫展", "愁", "籌", "計策的「籌」", isHard = true),
        TypoWhackItem("tw_18", "既往不究", "既往不咎", "究", "咎", "責怪的「咎」", isHard = true),
        TypoWhackItem("tw_19", "趨之若騖", "趨之若鶩", "騖", "鶩", "野鴨鳥部的「鶩」", isHard = true),
        TypoWhackItem("tw_20", "懸樑刺股", "懸梁刺股", "樑", "梁", "沒有木旁的「梁」", isHard = true),
        TypoWhackItem("tw_21", "燴炙人口", "膾炙人口", "燴", "膾", "肉部的「膾」", isHard = true),
        TypoWhackItem("tw_22", "病入膏盲", "病入膏肓", "盲", "肓", "肉部「肓」念 ㄏㄨㄤ", isHard = true)
    )

    val correctWordsPool: List<String> = listOf(
        "畫龍點睛", "一帆風順", "雪中送炭", "名副其實", "異口同聲",
        "水落石出", "實事求是", "理直氣壯", "一舉兩得", "自相矛盾",
        "守株待兔", "塞翁失馬", "井底之蛙", "對牛彈琴", "興高采烈",
        "鳥語花香", "專心致志", "持之以恆", "風和日麗", "欣欣向榮",
        "目不轉睛", "聚精會神", "拔山倒樹", "落英繽紛", "豁然開朗",
        "不屈不撓", "千載難逢", "精益求精", "飲水思源", "相得益彰"
    )

    val meaningLinkPairs: List<MeaningLinkPair> = listOf(
        MeaningLinkPair("ml_01", "畫蛇添足", "多此一舉反把事情弄糟"),
        MeaningLinkPair("ml_02", "雪中送炭", "在別人最困難時及時相助"),
        MeaningLinkPair("ml_03", "一舉兩得", "做一件事同時得到兩種好處"),
        MeaningLinkPair("ml_04", "井底之蛙", "比喻眼界狹小、見識短淺"),
        MeaningLinkPair("ml_05", "異口同聲", "大家說的話或意見完全一致"),
        MeaningLinkPair("ml_06", "名副其實", "名聲和實際表現完全相符"),
        MeaningLinkPair("ml_07", "水落石出", "經過調查後事情真相大白"),
        MeaningLinkPair("ml_08", "自相矛盾", "自己說的話前後互相衝突"),
        MeaningLinkPair("ml_09", "塞翁失馬", "一時的壞事說不定變成好事"),
        MeaningLinkPair("ml_10", "對牛彈琴", "對不懂道理的人白費口舌"),
        MeaningLinkPair("ml_11", "實事求是", "講求真實根據、不誇大敷衍"),
        MeaningLinkPair("ml_12", "迫不及待", "急迫得無法再等待下去"),
        MeaningLinkPair("ml_13", "按部就班", "依照條理步驟循序漸進"),
        MeaningLinkPair("ml_14", "津津有味", "吃得香甜或看書興致濃厚"),
        MeaningLinkPair("ml_h01", "首當其衝", "最先受到災難或不利衝擊", isHard = true),
        MeaningLinkPair("ml_h02", "差強人意", "大體上勉強還能讓人滿意", isHard = true),
        MeaningLinkPair("ml_h03", "不以為然", "不認為這是對的、表示反對", isHard = true),
        MeaningLinkPair("ml_h04", "美輪美奐", "形容建築物非常高大華美", isHard = true),
        MeaningLinkPair("ml_h05", "拋磚引玉", "謙稱先提淺見引出高明意見", isHard = true),
        MeaningLinkPair("ml_h06", "鼎力相助", "敬詞，感謝對方大力幫忙", isHard = true),
        MeaningLinkPair("ml_h07", "七月流火", "農曆七月天氣開始轉涼", isHard = true),
        MeaningLinkPair("ml_h08", "不脛而走", "消息名聲未宣傳卻迅速流傳", isHard = true),
        MeaningLinkPair("ml_h09", "登堂入室", "學問或技藝達到高深境界", isHard = true),
        MeaningLinkPair("ml_h10", "側目而視", "斜眼看人，心懷不滿或畏懼", isHard = true)
    )
}
