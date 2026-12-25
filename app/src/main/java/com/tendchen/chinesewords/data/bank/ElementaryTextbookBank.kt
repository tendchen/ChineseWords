package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.TextbookVocabItem
import com.tendchen.chinesewords.data.model.WordQuestion

object ElementaryTextbookBank {

    val vocabItems: List<TextbookVocabItem> = listOf(
        // ==================== 國小一年級 (E1) 15字：康軒5 / 南一5 / 翰林5 ====================
        TextbookVocabItem(
            id = "e1_01", grade = SchoolGrade.E1, publisher = TextbookPublisher.KANG_HSUAN,
            character = "春", zhuyin = "ㄔㄨㄣ", radical = "日", strokeCount = 9,
            words = listOf("春天", "春風", "新春"),
            exampleSentence = "溫暖的春天到了，公園裡的花朵全都開了。",
            meaningTip = "一年四季的第一季，天氣漸暖、萬物生長。",
            distractorZhuyins = listOf("ㄘㄨㄣ", "ㄔㄨㄣˊ", "ㄔㄨㄣˇ")
        ),
        TextbookVocabItem(
            id = "e1_02", grade = SchoolGrade.E1, publisher = TextbookPublisher.NAN_I,
            character = "花", zhuyin = "ㄏㄨㄚ", radical = "艸", strokeCount = 8,
            words = listOf("花朵", "花園", "浪花"),
            exampleSentence = "蝴蝶在五顏六色的花園裡快樂地飛舞。",
            meaningTip = "艸部，多與植物相關，指植物開出的花朵。",
            distractorZhuyins = listOf("ㄏㄨㄚˊ", "ㄏㄨㄚˋ", "ㄈㄚ")
        ),
        TextbookVocabItem(
            id = "e1_03", grade = SchoolGrade.E1, publisher = TextbookPublisher.HAN_LIN,
            character = "鳥", zhuyin = "ㄋㄧㄠˇ", radical = "鳥", strokeCount = 11,
            words = listOf("小鳥", "候鳥", "飛鳥"),
            exampleSentence = "早晨窗外的小鳥吱吱喳喳地叫我起床。",
            meaningTip = "注意裡頭有一點，代表鳥兒明亮的眼睛，不要寫成烏鴉的「烏」。",
            distractorZhuyins = listOf("ㄌㄧㄠˇ", "ㄋㄧㄠˋ", "ㄇㄧㄠˇ")
        ),
        TextbookVocabItem(
            id = "e1_04", grade = SchoolGrade.E1, publisher = TextbookPublisher.KANG_HSUAN,
            character = "書", zhuyin = "ㄕㄨ", radical = "曰", strokeCount = 10,
            words = listOf("書本", "書包", "看書"),
            exampleSentence = "我每天晚上都會自己整理好書包再睡覺。",
            meaningTip = "指裝訂成冊的讀物，也可以表示寫字。",
            distractorZhuyins = listOf("ㄙㄨ", "ㄕㄨˊ", "ㄕㄨˋ")
        ),
        TextbookVocabItem(
            id = "e1_05", grade = SchoolGrade.E1, publisher = TextbookPublisher.NAN_I,
            character = "友", zhuyin = "ㄧㄡˇ", radical = "又", strokeCount = 4,
            words = listOf("朋友", "友愛", "好友"),
            exampleSentence = "我和班上的好朋友一起在下課時間玩鬼抓人。",
            meaningTip = "像兩隻手互相牽著幫忙，表示親近友好。",
            distractorZhuyins = listOf("ㄧㄡˊ", "ㄧㄡˋ", "ㄧㄡ")
        ),
        TextbookVocabItem(
            id = "e1_06", grade = SchoolGrade.E1, publisher = TextbookPublisher.HAN_LIN,
            character = "笑", zhuyin = "ㄒㄧㄠˋ", radical = "竹", strokeCount = 10,
            words = listOf("笑臉", "微笑", "大笑"),
            exampleSentence = "奶奶聽到我講笑話，臉上露出開心的笑臉。",
            meaningTip = "上面是竹字頭，下面是夭，表示高興時臉部展開。",
            distractorZhuyins = listOf("ㄒㄧㄠ", "ㄒㄧㄠˇ", "ㄙㄠˋ")
        ),
        TextbookVocabItem(
            id = "e1_07", grade = SchoolGrade.E1, publisher = TextbookPublisher.KANG_HSUAN,
            character = "星", zhuyin = "ㄒㄧㄥ", radical = "日", strokeCount = 9,
            words = listOf("星星", "星期", "流星"),
            exampleSentence = "晴朗的夜晚，天空中有數不清的星星一閃一閃。",
            meaningTip = "上面是日、下面是生，指夜晚在天空發亮的星體。",
            distractorZhuyins = listOf("ㄒㄧㄥˊ", "ㄒㄧㄥˇ", "ㄒㄧㄣ")
        ),
        TextbookVocabItem(
            id = "e1_08", grade = SchoolGrade.E1, publisher = TextbookPublisher.NAN_I,
            character = "雨", zhuyin = "ㄩˇ", radical = "雨", strokeCount = 8,
            words = listOf("下雨", "雨傘", "大雨"),
            exampleSentence = "天空烏雲密布，出門前要記得帶雨傘。",
            meaningTip = "象形字，像天空中降下來的雨滴。",
            distractorZhuyins = listOf("ㄩˊ", "ㄩˋ", "ㄧˇ")
        ),
        TextbookVocabItem(
            id = "e1_09", grade = SchoolGrade.E1, publisher = TextbookPublisher.HAN_LIN,
            character = "草", zhuyin = "ㄘㄠˇ", radical = "艸", strokeCount = 10,
            words = listOf("小草", "草地", "草莓"),
            exampleSentence = "下過雨後，操場旁的小草看起來更翠綠了。",
            meaningTip = "上面是艸字頭，下面是早，指地上柔軟的植物。",
            distractorZhuyins = listOf("ㄔㄠˇ", "ㄘㄠ", "ㄘㄠˋ")
        ),
        TextbookVocabItem(
            id = "e1_10", grade = SchoolGrade.E1, publisher = TextbookPublisher.KANG_HSUAN,
            character = "家", zhuyin = "ㄐㄧㄚ", radical = "宀", strokeCount = 10,
            words = listOf("家人", "回家", "大家"),
            exampleSentence = "放學鐘聲一響，同學們排好路隊一起回家。",
            meaningTip = "屋頂（宀）下面有「豕」，代表遮風避雨的住處。",
            distractorZhuyins = listOf("ㄐㄧㄚˊ", "ㄐㄧㄚˇ", "ㄐㄧㄚˋ")
        ),
        TextbookVocabItem(
            id = "e1_11", grade = SchoolGrade.E1, publisher = TextbookPublisher.NAN_I,
            character = "學", zhuyin = "ㄒㄩㄝˊ", radical = "子", strokeCount = 16,
            words = listOf("學習", "學校", "同學"),
            exampleSentence = "我在學校學會了唱歌、畫畫和寫國字。",
            meaningTip = "指孩子在屋子裡動手模仿、吸收新知識。",
            distractorZhuyins = listOf("ㄒㄩㄝˇ", "ㄒㄩㄝˋ", "ㄒㄧㄝˊ")
        ),
        TextbookVocabItem(
            id = "e1_12", grade = SchoolGrade.E1, publisher = TextbookPublisher.HAN_LIN,
            character = "魚", zhuyin = "ㄩˊ", radical = "魚", strokeCount = 11,
            words = listOf("金魚", "魚兒", "小魚"),
            exampleSentence = "清澈的小溪裡有好多小魚游來游去。",
            meaningTip = "象形字，下面是四點火（像魚尾），代表水裡的魚。",
            distractorZhuyins = listOf("ㄩˇ", "ㄩˋ", "ㄧˊ")
        ),
        TextbookVocabItem(
            id = "e1_13", grade = SchoolGrade.E1, publisher = TextbookPublisher.KANG_HSUAN,
            character = "雲", zhuyin = "ㄩㄣˊ", radical = "雨", strokeCount = 12,
            words = listOf("白雲", "烏雲", "雲朵"),
            exampleSentence = "藍藍的天空飄著一朵朵像棉花糖的白雲。",
            meaningTip = "上面是雨部、下面是云，指天空中聚集的水氣。",
            distractorZhuyins = listOf("ㄩㄣˇ", "ㄩㄣˋ", "ㄧㄣˊ")
        ),
        TextbookVocabItem(
            id = "e1_14", grade = SchoolGrade.E1, publisher = TextbookPublisher.NAN_I,
            character = "歌", zhuyin = "ㄍㄜ", radical = "欠", strokeCount = 14,
            words = listOf("唱歌", "兒歌", "歌聲"),
            exampleSentence = "音樂課時全班同學一起開心地唱歌。",
            meaningTip = "右邊是欠部，像張開嘴巴出聲歌唱的樣子。",
            distractorZhuyins = listOf("ㄍㄜˊ", "ㄍㄜˇ", "ㄎㄜ")
        ),
        TextbookVocabItem(
            id = "e1_15", grade = SchoolGrade.E1, publisher = TextbookPublisher.HAN_LIN,
            character = "風", zhuyin = "ㄈㄥ", radical = "風", strokeCount = 9,
            words = listOf("微風", "大風", "風箏"),
            exampleSentence = "星期天下午，爸爸帶我去河濱公園放風箏。",
            meaningTip = "指流動的空氣，也是常見的獨立部首。",
            distractorZhuyins = listOf("ㄈㄥˊ", "ㄈㄥˇ", "ㄈㄣ")
        ),

        // ==================== 國小二年級 (E2) 15字：康軒5 / 南一5 / 翰林5 ====================
        TextbookVocabItem(
            id = "e2_01", grade = SchoolGrade.E2, publisher = TextbookPublisher.KANG_HSUAN,
            character = "晴", zhuyin = "ㄑㄧㄥˊ", radical = "日", strokeCount = 12,
            words = listOf("晴天", "晴朗", "放晴"),
            exampleSentence = "今天是個陽光明媚的好晴天，適合去郊遊。",
            meaningTip = "「日」部表示與太陽天氣有關，和眼睛的「睛」、心情的「情」區分。",
            distractorZhuyins = listOf("ㄑㄧㄥ", "ㄑㄧㄥˇ", "ㄐㄧㄥˊ")
        ),
        TextbookVocabItem(
            id = "e2_02", grade = SchoolGrade.E2, publisher = TextbookPublisher.NAN_I,
            character = "暖", zhuyin = "ㄋㄨㄢˇ", radical = "日", strokeCount = 13,
            words = listOf("溫暖", "暖和", "暖氣"),
            exampleSentence = "冬天的太陽照在身上，感覺非常溫暖舒服。",
            meaningTip = "右邊是「爰」，不是「愛」，意思是柔和不寒冷。",
            distractorZhuyins = listOf("ㄌㄨㄢˇ", "ㄋㄨㄢˋ", "ㄋㄢˇ")
        ),
        TextbookVocabItem(
            id = "e2_03", grade = SchoolGrade.E2, publisher = TextbookPublisher.HAN_LIN,
            character = "幫", zhuyin = "ㄅㄤ", radical = "巾", strokeCount = 17,
            words = listOf("幫忙", "幫助", "幫手"),
            exampleSentence = "吃完晚餐後，我主動幫媽媽把碗盤收進廚房。",
            meaningTip = "指協助別人完成事情，下面是「巾」部。",
            distractorZhuyins = listOf("ㄅㄤˇ", "ㄅㄤˋ", "ㄆㄤ")
        ),
        TextbookVocabItem(
            id = "e2_04", grade = SchoolGrade.E2, publisher = TextbookPublisher.KANG_HSUAN,
            character = "謝", zhuyin = "ㄒㄧㄝˋ", radical = "言", strokeCount = 17,
            words = listOf("謝謝", "感謝", "道謝"),
            exampleSentence = "同學借我橡皮擦，我很有禮貌地向他道謝。",
            meaningTip = "言部，表示用言語表達感激之情。",
            distractorZhuyins = listOf("ㄒㄧㄝˊ", "ㄒㄧㄝˇ", "ㄒㄧㄝ")
        ),
        TextbookVocabItem(
            id = "e2_05", grade = SchoolGrade.E2, publisher = TextbookPublisher.NAN_I,
            character = "旅", zhuyin = "ㄌㄩˇ", radical = "方", strokeCount = 10,
            words = listOf("旅行", "旅遊", "旅客"),
            exampleSentence = "我們全家人計畫暑假去花蓮旅行三天。",
            meaningTip = "指離開住處到外地遊覽或拜訪。",
            distractorZhuyins = listOf("ㄋㄩˇ", "ㄌㄩˋ", "ㄌㄧˇ")
        ),
        TextbookVocabItem(
            id = "e2_06", grade = SchoolGrade.E2, publisher = TextbookPublisher.HAN_LIN,
            character = "亮", zhuyin = "ㄌㄧㄤˋ", radical = "亠", strokeCount = 9,
            words = listOf("月亮", "明亮", "發亮"),
            exampleSentence = "中秋節晚上的月亮又圓又明亮。",
            meaningTip = "形容有光彩、清楚明朗，也形容聲音宏亮。",
            distractorZhuyins = listOf("ㄋㄧㄤˋ", "ㄌㄧㄤˊ", "ㄌㄧㄤˇ")
        ),
        TextbookVocabItem(
            id = "e2_07", grade = SchoolGrade.E2, publisher = TextbookPublisher.KANG_HSUAN,
            character = "畫", zhuyin = "ㄏㄨㄚˋ", radical = "田", strokeCount = 12,
            words = listOf("畫畫", "圖畫", "水彩畫"),
            exampleSentence = "美勞課時，我用彩色筆畫了一座彩虹城堡。",
            meaningTip = "用筆描繪圖形，也可以當名詞指畫好的作品。",
            distractorZhuyins = listOf("ㄏㄨㄚ", "ㄏㄨㄚˊ", "ㄏㄨㄚˇ")
        ),
        TextbookVocabItem(
            id = "e2_08", grade = SchoolGrade.E2, publisher = TextbookPublisher.NAN_I,
            character = "影", zhuyin = "ㄧㄥˇ", radical = "彡", strokeCount = 15,
            words = listOf("影子", "電影", "身影"),
            exampleSentence = "走在路燈下，地上的影子一下子變長、一下子變短。",
            meaningTip = "光線被物體擋住形成的暗影，也指影像。",
            distractorZhuyins = listOf("ㄧㄥ", "ㄧㄥˊ", "ㄧㄣˇ")
        ),
        TextbookVocabItem(
            id = "e2_09", grade = SchoolGrade.E2, publisher = TextbookPublisher.HAN_LIN,
            character = "靜", zhuyin = "ㄐㄧㄥˋ", radical = "青", strokeCount = 16,
            words = listOf("安靜", "靜坐", "平靜"),
            exampleSentence = "走進圖書館要保持安靜，才不會打擾別人閱讀。",
            meaningTip = "形容沒有吵雜聲音，或心裡平穩安定。",
            distractorZhuyins = listOf("ㄐㄧㄥ", "ㄐㄧㄥˇ", "ㄑㄧㄥˋ")
        ),
        TextbookVocabItem(
            id = "e2_10", grade = SchoolGrade.E2, publisher = TextbookPublisher.KANG_HSUAN,
            character = "禮", zhuyin = "ㄌㄧˇ", radical = "示", strokeCount = 18,
            words = listOf("禮貌", "禮物", "敬禮"),
            exampleSentence = "見到老師和長輩要主動問好，才是懂禮貌的好孩子。",
            meaningTip = "左邊是「礻」（示部），不是衣部「衤」喔！",
            distractorZhuyins = listOf("ㄋㄧˇ", "ㄌㄧˊ", "ㄌㄧˋ")
        ),
        TextbookVocabItem(
            id = "e2_11", grade = SchoolGrade.E2, publisher = TextbookPublisher.NAN_I,
            character = "游", zhuyin = "ㄧㄡˊ", radical = "水", strokeCount = 12,
            words = listOf("游泳", "上游", "優游"),
            exampleSentence = "夏天去游泳池游泳，既清涼又能運動身體。",
            meaningTip = "水部，與水相關的「游泳、上游」用「游」，和「遊樂園」的「遊」不同。",
            distractorZhuyins = listOf("ㄧㄡˇ", "ㄧㄡˋ", "ㄧㄡ")
        ),
        TextbookVocabItem(
            id = "e2_12", grade = SchoolGrade.E2, publisher = TextbookPublisher.HAN_LIN,
            character = "夢", zhuyin = "ㄇㄥˋ", radical = "夕", strokeCount = 14,
            words = listOf("夢想", "作夢", "美夢"),
            exampleSentence = "弟弟昨晚做了一個搭火箭去太空探險的美夢。",
            meaningTip = "下面是「夕」（夜晚），指睡覺時的夢境或內心願望。",
            distractorZhuyins = listOf("ㄇㄥˊ", "ㄇㄥˇ", "ㄇㄣˋ")
        ),
        TextbookVocabItem(
            id = "e2_13", grade = SchoolGrade.E2, publisher = TextbookPublisher.KANG_HSUAN,
            character = "虹", zhuyin = "ㄏㄨㄥˊ", radical = "虫", strokeCount = 9,
            words = listOf("彩虹", "長虹"),
            exampleSentence = "午後雷陣雨停了，天空出現一道美麗的七色彩虹。",
            meaningTip = "古人以為虹像天上的神龍，所以是虫部，念第二聲 ㄏㄨㄥˊ。",
            distractorZhuyins = listOf("ㄍㄨㄥ", "ㄏㄨㄥˇ", "ㄏㄨㄥˋ")
        ),
        TextbookVocabItem(
            id = "e2_14", grade = SchoolGrade.E2, publisher = TextbookPublisher.NAN_I,
            character = "郵", zhuyin = "ㄧㄡˊ", radical = "邑", strokeCount = 11,
            words = listOf("郵票", "郵局", "郵差"),
            exampleSentence = "爺爺喜歡收集世界各地不同圖案的紀念郵票。",
            meaningTip = "右耳旁（邑部），與寄送信件包裹的服務有關。",
            distractorZhuyins = listOf("ㄧㄡˇ", "ㄧㄡˋ", "ㄌㄧㄡˊ")
        ),
        TextbookVocabItem(
            id = "e2_15", grade = SchoolGrade.E2, publisher = TextbookPublisher.HAN_LIN,
            character = "鄰", zhuyin = "ㄌㄧㄣˊ", radical = "邑", strokeCount = 15,
            words = listOf("鄰居", "相鄰", "鄰近"),
            exampleSentence = "我們家和隔壁的鄰居相處融洽，常互相分享水果。",
            meaningTip = "右耳旁（邑部），念 ㄌㄧㄣˊ，指住在附近或相連的人家。",
            distractorZhuyins = listOf("ㄋㄧㄣˊ", "ㄌㄧㄥˊ", "ㄌㄧㄣˇ")
        ),

        // ==================== 國小三年級 (E3) 15字：康軒5 / 南一5 / 翰林5 ====================
        TextbookVocabItem(
            id = "e3_01", grade = SchoolGrade.E3, publisher = TextbookPublisher.KANG_HSUAN,
            character = "勇", zhuyin = "ㄩㄥˇ", radical = "力", strokeCount = 9,
            words = listOf("勇敢", "勇氣", "英勇"),
            exampleSentence = "雖然台上有很多觀眾，她依然勇敢地完成演講。",
            meaningTip = "力部，指有膽量、不怕困難的氣魄。",
            distractorZhuyins = listOf("ㄩㄥˊ", "ㄩㄥˋ", "ㄖㄨㄥˇ")
        ),
        TextbookVocabItem(
            id = "e3_02", grade = SchoolGrade.E3, publisher = TextbookPublisher.NAN_I,
            character = "察", zhuyin = "ㄔㄚˊ", radical = "宀", strokeCount = 14,
            words = listOf("觀察", "警察", "視察"),
            exampleSentence = "自然課時我們用放大鏡仔細觀察毛毛蟲的成長。",
            meaningTip = "意思是細心查看、研究事物。",
            distractorZhuyins = listOf("ㄘㄚˊ", "ㄔㄚˇ", "ㄔㄚˋ")
        ),
        TextbookVocabItem(
            id = "e3_03", grade = SchoolGrade.E3, publisher = TextbookPublisher.HAN_LIN,
            character = "珍", zhuyin = "ㄓㄣ", radical = "玉", strokeCount = 9,
            words = listOf("珍惜", "珍貴", "珍珠"),
            exampleSentence = "水資源非常珍貴，我們平常要節約用水。",
            meaningTip = "玉部，原指寶貴的珠玉，引申為愛惜重視。",
            distractorZhuyins = listOf("ㄗㄣ", "ㄓㄣˇ", "ㄓㄣˋ")
        ),
        TextbookVocabItem(
            id = "e3_04", grade = SchoolGrade.E3, publisher = TextbookPublisher.KANG_HSUAN,
            character = "誠", zhuyin = "ㄔㄥˊ", radical = "言", strokeCount = 13,
            words = listOf("誠實", "誠懇", "真誠"),
            exampleSentence = "打破花瓶後，小華誠實向媽媽認錯，獲得了原諒。",
            meaningTip = "言部，指說話真實不欺騙、真心誠意。",
            distractorZhuyins = listOf("ㄘㄥˊ", "ㄔㄥˇ", "ㄔㄥˋ")
        ),
        TextbookVocabItem(
            id = "e3_05", grade = SchoolGrade.E3, publisher = TextbookPublisher.NAN_I,
            character = "探", zhuyin = "ㄊㄢˋ", radical = "手", strokeCount = 11,
            words = listOf("探索", "探險", "探望"),
            exampleSentence = "小小科學家最喜歡探索大自然的奧祕。",
            meaningTip = "手部，表示伸手摸索、尋求或前去拜訪。",
            distractorZhuyins = listOf("ㄊㄢ", "ㄊㄢˊ", "ㄊㄢˇ")
        ),
        TextbookVocabItem(
            id = "e3_06", grade = SchoolGrade.E3, publisher = TextbookPublisher.HAN_LIN,
            character = "嚴", zhuyin = "ㄧㄢˊ", radical = "口", strokeCount = 20,
            words = listOf("嚴格", "嚴肅", "莊嚴"),
            exampleSentence = "教練平時訓練非常嚴格，但私底下很關心我們。",
            meaningTip = "形容要求認真不放鬆，或神情莊重。",
            distractorZhuyins = listOf("ㄧㄢˇ", "ㄧㄢˋ", "ㄖㄢˊ")
        ),
        TextbookVocabItem(
            id = "e3_07", grade = SchoolGrade.E3, publisher = TextbookPublisher.KANG_HSUAN,
            character = "溪", zhuyin = "ㄒㄧ", radical = "水", strokeCount = 13,
            words = listOf("溪水", "小溪", "溪谷"),
            exampleSentence = "山間的小溪清澈見底，還能看到石頭下的小蝦。",
            meaningTip = "水部，指山谷裡流動的小河流。",
            distractorZhuyins = listOf("ㄑㄧ", "ㄒㄧˊ", "ㄒㄧˇ")
        ),
        TextbookVocabItem(
            id = "e3_08", grade = SchoolGrade.E3, publisher = TextbookPublisher.NAN_I,
            character = "勤", zhuyin = "ㄑㄧㄣˊ", radical = "力", strokeCount = 13,
            words = listOf("勤勞", "勤奮", "辛勤"),
            exampleSentence = "蜜蜂每天勤勞地穿梭在花叢間採集花蜜。",
            meaningTip = "力部，指做事努力不偷懶。",
            distractorZhuyins = listOf("ㄑㄧㄣˇ", "ㄑㄧㄣˋ", "ㄐㄧㄣˊ")
        ),
        TextbookVocabItem(
            id = "e3_09", grade = SchoolGrade.E3, publisher = TextbookPublisher.HAN_LIN,
            character = "讚", zhuyin = "ㄗㄢˋ", radical = "言", strokeCount = 26,
            words = listOf("稱讚", "讚美", "讚嘆"),
            exampleSentence = "全班把教室整理得乾淨整齊，受到校長大力稱讚。",
            meaningTip = "言部，指用好話誇獎、肯定別人的優點。",
            distractorZhuyins = listOf("ㄓㄢˋ", "ㄗㄢˇ", "ㄘㄢˋ")
        ),
        TextbookVocabItem(
            id = "e3_10", grade = SchoolGrade.E3, publisher = TextbookPublisher.KANG_HSUAN,
            character = "醒", zhuyin = "ㄒㄧㄥˇ", radical = "酉", strokeCount = 16,
            words = listOf("提醒", "清醒", "叫醒"),
            exampleSentence = "媽媽在出門前提醒我記得帶水壺和聯絡簿。",
            meaningTip = "酉部，指從睡夢中甦醒，或讓頭腦清楚明白。",
            distractorZhuyins = listOf("ㄒㄧㄥ", "ㄒㄧㄥˊ", "ㄒㄧㄥˋ")
        ),
        TextbookVocabItem(
            id = "e3_11", grade = SchoolGrade.E3, publisher = TextbookPublisher.NAN_I,
            character = "秘", zhuyin = "ㄇㄧˋ", radical = "禾", strokeCount = 10,
            words = listOf("秘密", "奧秘", "神秘"),
            exampleSentence = "這棵大樹洞是我們好朋友之間的秘密基地。",
            meaningTip = "標準讀音為 ㄇㄧˋ（不要誤念成 ㄅㄧˋ喔！）。",
            distractorZhuyins = listOf("ㄅㄧˋ", "ㄇㄧˇ", "ㄇㄧˊ")
        ),
        TextbookVocabItem(
            id = "e3_12", grade = SchoolGrade.E3, publisher = TextbookPublisher.HAN_LIN,
            character = "趣", zhuyin = "ㄑㄩˋ", radical = "走", strokeCount = 15,
            words = listOf("有趣", "興趣", "樂趣"),
            exampleSentence = "這本繪本故事充滿想像力，讀起來非常有趣。",
            meaningTip = "走部，指吸引人的滋味或喜愛的方向。",
            distractorZhuyins = listOf("ㄑㄩ", "ㄑㄩˇ", "ㄐㄩˋ")
        ),
        TextbookVocabItem(
            id = "e3_13", grade = SchoolGrade.E3, publisher = TextbookPublisher.KANG_HSUAN,
            character = "稻", zhuyin = "ㄉㄠˋ", radical = "禾", strokeCount = 15,
            words = listOf("稻田", "稻穗", "水稻"),
            exampleSentence = "秋天來臨時，金黃色的稻田隨風搖曳就像金色海浪。",
            meaningTip = "禾部，指我們每天吃的白米所生長的農作物。",
            distractorZhuyins = listOf("ㄉㄠˇ", "ㄊㄠ", "ㄉㄠ")
        ),
        TextbookVocabItem(
            id = "e3_14", grade = SchoolGrade.E3, publisher = TextbookPublisher.NAN_I,
            character = "覽", zhuyin = "ㄌㄢˇ", radical = "見", strokeCount = 21,
            words = listOf("展覽", "瀏覽", "遊覽"),
            exampleSentence = "週末爸媽帶我去美術館參觀恐龍化石展覽。",
            meaningTip = "見部，第三聲 ㄌㄢˇ，表示廣泛觀看欣賞。",
            distractorZhuyins = listOf("ㄋㄢˇ", "ㄌㄢˊ", "ㄌㄢˋ")
        ),
        TextbookVocabItem(
            id = "e3_15", grade = SchoolGrade.E3, publisher = TextbookPublisher.HAN_LIN,
            character = "築", zhuyin = "ㄓㄨˊ", radical = "竹", strokeCount = 16,
            words = listOf("築巢", "建築", "構築"),
            exampleSentence = "春天時燕子在老屋的屋簷下努力銜泥築巢。",
            meaningTip = "竹部，念第二聲 ㄓㄨˊ，意思是建造房屋或搭巢。",
            distractorZhuyins = listOf("ㄓㄨˋ", "ㄓㄨˇ", "ㄗㄨˊ")
        ),

        // ==================== 國小四年級 (E4) 15字：康軒5 / 南一5 / 翰林5 ====================
        TextbookVocabItem(
            id = "e4_01", grade = SchoolGrade.E4, publisher = TextbookPublisher.KANG_HSUAN,
            character = "謙", zhuyin = "ㄑㄧㄢ", radical = "言", strokeCount = 17,
            words = listOf("謙虛", "謙讓", "謙遜"),
            exampleSentence = "他雖然常考第一名，待人卻依然非常謙虛有禮。",
            meaningTip = "言部，表示不驕傲自滿，願意虛心向他人學習。",
            distractorZhuyins = listOf("ㄑㄧㄢˊ", "ㄑㄧㄢˇ", "ㄐㄧㄢ")
        ),
        TextbookVocabItem(
            id = "e4_02", grade = SchoolGrade.E4, publisher = TextbookPublisher.NAN_I,
            character = "堅", zhuyin = "ㄐㄧㄢ", radical = "土", strokeCount = 11,
            words = listOf("堅持", "堅固", "堅定"),
            exampleSentence = "只要堅持不放棄，再難的曲子也能練熟。",
            meaningTip = "土部，形容結實牢固，或意志不動搖。",
            distractorZhuyins = listOf("ㄐㄧㄢˇ", "ㄐㄧㄢˋ", "ㄑㄧㄢ")
        ),
        TextbookVocabItem(
            id = "e4_03", grade = SchoolGrade.E4, publisher = TextbookPublisher.HAN_LIN,
            character = "賞", zhuyin = "ㄕㄤˇ", radical = "貝", strokeCount = 15,
            words = listOf("欣賞", "賞花", "獎賞"),
            exampleSentence = "春天時大家相約上陽明山欣賞盛開的櫻花。",
            meaningTip = "貝部，原指給予獎品，也指細細觀看並體會美好。",
            distractorZhuyins = listOf("ㄙㄤˇ", "ㄕㄤ", "ㄕㄤˋ")
        ),
        TextbookVocabItem(
            id = "e4_04", grade = SchoolGrade.E4, publisher = TextbookPublisher.KANG_HSUAN,
            character = "塑", zhuyin = "ㄙㄨˋ", radical = "土", strokeCount = 13,
            words = listOf("塑膠", "雕塑", "塑造"),
            exampleSentence = "為了保護海洋生態，我們應該減少使用塑膠吸管。",
            meaningTip = "標準讀音是 ㄙㄨˋ（不可念成 ㄕㄨㄛˋ喔！）。",
            distractorZhuyins = listOf("ㄕㄨㄛˋ", "ㄙㄨㄛˋ", "ㄕㄨˋ")
        ),
        TextbookVocabItem(
            id = "e4_05", grade = SchoolGrade.E4, publisher = TextbookPublisher.NAN_I,
            character = "澈", zhuyin = "ㄔㄜˋ", radical = "水", strokeCount = 15,
            words = listOf("清澈", "透澈", "明澈"),
            exampleSentence = "這座高山湖泊的湖水清澈得像一面大鏡子。",
            meaningTip = "水部，形容水乾淨透明，和「徹底」的「徹」（彳部）區分。",
            distractorZhuyins = listOf("ㄘㄜˋ", "ㄔㄜˇ", "ㄓㄜˊ")
        ),
        TextbookVocabItem(
            id = "e4_06", grade = SchoolGrade.E4, publisher = TextbookPublisher.HAN_LIN,
            character = "毅", zhuyin = "ㄧˋ", radical = "殳", strokeCount = 15,
            words = listOf("毅力", "堅毅", "剛毅"),
            exampleSentence = "跑完馬拉松不只靠體力，更需要過人的毅力。",
            meaningTip = "指果決堅忍、持久不懈的意志力。",
            distractorZhuyins = listOf("ㄧˊ", "ㄧˇ", "ㄖˋ")
        ),
        TextbookVocabItem(
            id = "e4_07", grade = SchoolGrade.E4, publisher = TextbookPublisher.KANG_HSUAN,
            character = "銜", zhuyin = "ㄒㄧㄢˊ", radical = "金", strokeCount = 14,
            words = listOf("銜接", "頭銜", "銜泥"),
            exampleSentence = "大隊接力比賽最講究隊友之間接棒的流暢銜接。",
            meaningTip = "金部，念 ㄒㄧㄢˊ，指用口含著或前後相連結。",
            distractorZhuyins = listOf("ㄐㄧㄝ", "ㄒㄧㄢˇ", "ㄒㄧㄢˋ")
        ),
        TextbookVocabItem(
            id = "e4_08", grade = SchoolGrade.E4, publisher = TextbookPublisher.NAN_I,
            character = "環", zhuyin = "ㄏㄨㄢˊ", radical = "玉", strokeCount = 17,
            words = listOf("環保", "環境", "花環"),
            exampleSentence = "隨手做好垃圾分類，就能為愛護地球環境盡一份力。",
            meaningTip = "玉部，原指圓形玉器，引申為圍繞四周。",
            distractorZhuyins = listOf("ㄏㄨㄢˇ", "ㄏㄨㄢˋ", "ㄏㄨㄤˊ")
        ),
        TextbookVocabItem(
            id = "e4_09", grade = SchoolGrade.E4, publisher = TextbookPublisher.HAN_LIN,
            character = "躍", zhuyin = "ㄩㄝˋ", radical = "足", strokeCount = 21,
            words = listOf("跳躍", "活躍", "雀躍"),
            exampleSentence = "聽到明天可以去戶外教學，全班都高興得雀躍歡呼。",
            meaningTip = "足部，念作 ㄩㄝˋ，指向上跳起或精神振奮。",
            distractorZhuyins = listOf("ㄧㄠˋ", "ㄩㄝˊ", "ㄩㄝˇ")
        ),
        TextbookVocabItem(
            id = "e4_10", grade = SchoolGrade.E4, publisher = TextbookPublisher.KANG_HSUAN,
            character = "猶", zhuyin = "ㄧㄡˊ", radical = "犬", strokeCount = 12,
            words = listOf("猶豫", "猶如", "記憶猶新"),
            exampleSentence = "站在冰淇淋櫃前，弟弟猶豫了半天不知該選哪種口味。",
            meaningTip = "念第二聲 ㄧㄡˊ，「猶豫」指拿不定主意。",
            distractorZhuyins = listOf("ㄧㄡˇ", "ㄧㄡˋ", "ㄧㄡ")
        ),
        TextbookVocabItem(
            id = "e4_11", grade = SchoolGrade.E4, publisher = TextbookPublisher.NAN_I,
            character = "暢", zhuyin = "ㄔㄤˋ", radical = "日", strokeCount = 14,
            words = listOf("流暢", "舒暢", "暢銷"),
            exampleSentence = "這篇故事結構清楚、文字流暢，讀起來十分過癮。",
            meaningTip = "形容毫無阻礙、痛快舒爽。",
            distractorZhuyins = listOf("ㄘㄤˋ", "ㄔㄤˊ", "ㄔㄤˇ")
        ),
        TextbookVocabItem(
            id = "e4_12", grade = SchoolGrade.E4, publisher = TextbookPublisher.HAN_LIN,
            character = "儀", zhuyin = "ㄧˊ", radical = "人", strokeCount = 15,
            words = listOf("禮儀", "儀器", "儀式"),
            exampleSentence = "開學典禮的升旗儀式既莊嚴又充滿朝氣。",
            meaningTip = "人部，指端莊的舉止禮節或精密的測量器具。",
            distractorZhuyins = listOf("ㄧˇ", "ㄧˋ", "ㄋㄧˊ")
        ),
        TextbookVocabItem(
            id = "e4_13", grade = SchoolGrade.E4, publisher = TextbookPublisher.KANG_HSUAN,
            character = "譽", zhuyin = "ㄩˋ", radical = "言", strokeCount = 21,
            words = listOf("榮譽", "名譽", "讚譽"),
            exampleSentence = "為了爭取班級榮譽，大家每天放學都認真練習拔河。",
            meaningTip = "言部，念第四聲 ㄩˋ，指美好的名聲與讚美。",
            distractorZhuyins = listOf("ㄩˊ", "ㄩˇ", "ㄧˋ")
        ),
        TextbookVocabItem(
            id = "e4_14", grade = SchoolGrade.E4, publisher = TextbookPublisher.NAN_I,
            character = "邁", zhuyin = "ㄇㄞˋ", radical = "辵", strokeCount = 17,
            words = listOf("邁進", "豪邁", "年邁"),
            exampleSentence = "訂下目標後，我們一步一腳印朝著夢想邁進。",
            meaningTip = "辵部，念 ㄇㄞˋ，指跨開大步向前走。",
            distractorZhuyins = listOf("ㄨㄢˋ", "ㄇㄞˇ", "ㄇㄚˋ")
        ),
        TextbookVocabItem(
            id = "e4_15", grade = SchoolGrade.E4, publisher = TextbookPublisher.HAN_LIN,
            character = "矚", zhuyin = "ㄓㄨˇ", radical = "目", strokeCount = 26,
            words = listOf("矚目", "萬眾矚目", "高瞻遠矚"),
            exampleSentence = "這場國際機器人大賽成為全球科技迷矚目的焦點。",
            meaningTip = "目部，念第三聲 ㄓㄨˇ，意思是集中視線注視。",
            distractorZhuyins = listOf("ㄕㄨˇ", "ㄓㄨˋ", "ㄗㄨˇ")
        ),

        // ==================== 國小五年級 (E5) 15字：康軒5 / 南一5 / 翰林5 ====================
        TextbookVocabItem(
            id = "e5_01", grade = SchoolGrade.E5, publisher = TextbookPublisher.KANG_HSUAN,
            character = "蘊", zhuyin = "ㄩㄣˋ", radical = "艸", strokeCount = 19,
            words = listOf("蘊含", "蘊藏", "底蘊"),
            exampleSentence = "這首古詩短短二十字，卻蘊含著深厚的思鄉情感。",
            meaningTip = "艸部，念作 ㄩㄣˋ，指積聚、包含在裡頭。",
            distractorZhuyins = listOf("ㄨㄣ", "ㄩㄣˊ", "ㄩㄣˇ")
        ),
        TextbookVocabItem(
            id = "e5_02", grade = SchoolGrade.E5, publisher = TextbookPublisher.NAN_I,
            character = "粹", zhuyin = "ㄘㄨㄟˋ", radical = "米", strokeCount = 14,
            words = listOf("純粹", "精粹", "國粹"),
            exampleSentence = "書法與京劇都是流傳許久的珍貴文化國粹。",
            meaningTip = "米部，指潔白精純、不雜質的精華，別寫成「碎」。",
            distractorZhuyins = listOf("ㄔㄨㄟˋ", "ㄘㄨㄟˇ", "ㄙㄨㄟˋ")
        ),
        TextbookVocabItem(
            id = "e5_03", grade = SchoolGrade.E5, publisher = TextbookPublisher.HAN_LIN,
            character = "賦", zhuyin = "ㄈㄨˋ", radical = "貝", strokeCount = 15,
            words = listOf("天賦", "賦予", "詩賦"),
            exampleSentence = "除了擁有音樂天賦，她每天刻苦練習才是成功的關鍵。",
            meaningTip = "貝部，表示上天給予的才能，也是古代一種文體。",
            distractorZhuyins = listOf("ㄨˇ", "ㄈㄨˇ", "ㄈㄨˊ")
        ),
        TextbookVocabItem(
            id = "e5_04", grade = SchoolGrade.E5, publisher = TextbookPublisher.KANG_HSUAN,
            character = "澎", zhuyin = "ㄆㄥˊ", radical = "水", strokeCount = 15,
            words = listOf("澎湖", "澎湃", "心潮澎湃"),
            exampleSentence = "站在海岸邊看著澎湃的浪花拍打礁岩，內心十分震撼。",
            meaningTip = "「澎」標準音是第二聲 ㄆㄥˊ（如澎湖、澎湃）。",
            distractorZhuyins = listOf("ㄆㄥ", "ㄆㄥˇ", "ㄅㄥˊ")
        ),
        TextbookVocabItem(
            id = "e5_05", grade = SchoolGrade.E5, publisher = TextbookPublisher.NAN_I,
            character = "徘", zhuyin = "ㄆㄞˊ", radical = "彳", strokeCount = 11,
            words = listOf("徘徊", "徘徊不定"),
            exampleSentence = "小貓在公園長椅附近徘徊，似乎在尋找剛才掉的玩具球。",
            meaningTip = "彳部，念作 ㄆㄞˊ，「徘徊」指在原地來回走動、猶豫不決。",
            distractorZhuyins = listOf("ㄈㄟ", "ㄆㄞˇ", "ㄅㄞˊ")
        ),
        TextbookVocabItem(
            id = "e5_06", grade = SchoolGrade.E5, publisher = TextbookPublisher.HAN_LIN,
            character = "絢", zhuyin = "ㄒㄩㄢˋ", radical = "糸", strokeCount = 12,
            words = listOf("絢麗", "絢爛"),
            exampleSentence = "跨年夜的煙火在夜空中綻放出絢麗奪目的色彩。",
            meaningTip = "糸部，念作 ㄒㄩㄢˋ，形容色彩華美耀眼。",
            distractorZhuyins = listOf("ㄒㄩㄣˊ", "ㄒㄩㄢˊ", "ㄒㄩㄢˇ")
        ),
        TextbookVocabItem(
            id = "e5_07", grade = SchoolGrade.E5, publisher = TextbookPublisher.KANG_HSUAN,
            character = "撰", zhuyin = "ㄓㄨㄢˋ", radical = "手", strokeCount = 15,
            words = listOf("撰寫", "編撰", "杜撰"),
            exampleSentence = "這篇校刊報導是由五年級小記者親自採訪撰寫的。",
            meaningTip = "手部，念作 ㄓㄨㄢˋ，意思是寫作、編寫文章。",
            distractorZhuyins = listOf("ㄗㄨㄢˋ", "ㄓㄨㄢˇ", "ㄔㄨㄢˊ")
        ),
        TextbookVocabItem(
            id = "e5_08", grade = SchoolGrade.E5, publisher = TextbookPublisher.NAN_I,
            character = "瞬", zhuyin = "ㄕㄨㄣˋ", radical = "目", strokeCount = 17,
            words = listOf("瞬間", "轉瞬", "瞬息萬變"),
            exampleSentence = "流星劃過夜空的瞬間，大家紛紛閉上眼睛許願。",
            meaningTip = "目部，原指眨眼一下，形容極短暫的時間。",
            distractorZhuyins = listOf("ㄙㄨㄣˋ", "ㄕㄨㄣˊ", "ㄕㄨㄣˇ")
        ),
        TextbookVocabItem(
            id = "e5_09", grade = SchoolGrade.E5, publisher = TextbookPublisher.HAN_LIN,
            character = "綻", zhuyin = "ㄓㄢˋ", radical = "糸", strokeCount = 14,
            words = listOf("綻放", "破綻", "皮開肉綻"),
            exampleSentence = "經過春雨滋潤，校園裡的花苞在早晨一朵朵綻放了。",
            meaningTip = "念作 ㄓㄢˋ，表示花朵開放或衣縫裂開，不要受「定」影響念錯。",
            distractorZhuyins = listOf("ㄉㄧㄥˋ", "ㄉㄧㄢˋ", "ㄓㄢˇ")
        ),
        TextbookVocabItem(
            id = "e5_10", grade = SchoolGrade.E5, publisher = TextbookPublisher.KANG_HSUAN,
            character = "聳", zhuyin = "ㄙㄨㄥˇ", radical = "耳", strokeCount = 17,
            words = listOf("高聳", "聳立", "危言聳聽"),
            exampleSentence = "台北一零一大樓高聳入雲，是台灣著名的地標。",
            meaningTip = "平舌音第三聲 ㄙㄨㄥˇ，形容高高挺立的樣子。",
            distractorZhuyins = listOf("ㄕㄨㄥˇ", "ㄙㄨㄥˋ", "ㄘㄨㄥˇ")
        ),
        TextbookVocabItem(
            id = "e5_11", grade = SchoolGrade.E5, publisher = TextbookPublisher.NAN_I,
            character = "惋", zhuyin = "ㄨㄢˇ", radical = "心", strokeCount = 11,
            words = listOf("惋惜", "嘆惋"),
            exampleSentence = "這棵百年老樹在颱風中倒下，讓全校師生感到十分惋惜。",
            meaningTip = "心部，第三聲 ㄨㄢˇ，表示感到可惜、遺憾。",
            distractorZhuyins = listOf("ㄨㄢˋ", "ㄨㄢˊ", "ㄩㄢˋ")
        ),
        TextbookVocabItem(
            id = "e5_12", grade = SchoolGrade.E5, publisher = TextbookPublisher.HAN_LIN,
            character = "熾", zhuyin = "ㄔˋ", radical = "火", strokeCount = 16,
            words = listOf("熾熱", "熾烈", "白熾"),
            exampleSentence = "盛夏中午的陽光十分熾熱，戶外活動要記得多補充水分。",
            meaningTip = "火部，念作 ㄔˋ（不要誤念成 ㄓˋ喔！），形容火勢猛烈、非常炎熱。",
            distractorZhuyins = listOf("ㄓˋ", "ㄘˋ", "ㄔˊ")
        ),
        TextbookVocabItem(
            id = "e5_13", grade = SchoolGrade.E5, publisher = TextbookPublisher.KANG_HSUAN,
            character = "繽", zhuyin = "ㄅㄧㄣ", radical = "糸", strokeCount = 20,
            words = listOf("繽紛", "落英繽紛", "色彩繽紛"),
            exampleSentence = "花博園區內開滿各式花卉，呈現一片色彩繽紛的美景。",
            meaningTip = "糸部，念第一聲 ㄅㄧㄣ，形容繁多又美麗錯雜。",
            distractorZhuyins = listOf("ㄅㄧㄥ", "ㄆㄧㄣ", "ㄅㄧㄣˋ")
        ),
        TextbookVocabItem(
            id = "e5_14", grade = SchoolGrade.E5, publisher = TextbookPublisher.NAN_I,
            character = "懾", zhuyin = "ㄓㄜˊ", radical = "心", strokeCount = 21,
            words = listOf("震懾", "懾服", "懾人"),
            exampleSentence = "高山峽谷鬼斧神工的壯麗氣勢，令人看了不禁心生震懾。",
            meaningTip = "心部，台灣標準讀音念 ㄓㄜˊ，形容心神震動畏服。",
            distractorZhuyins = listOf("ㄕㄜˋ", "ㄋㄧㄝˋ", "ㄓㄜˋ")
        ),
        TextbookVocabItem(
            id = "e5_15", grade = SchoolGrade.E5, publisher = TextbookPublisher.HAN_LIN,
            character = "聆", zhuyin = "ㄌㄧㄥˊ", radical = "耳", strokeCount = 11,
            words = listOf("聆聽", "聆賞", "傾耳聆聽"),
            exampleSentence = "音樂廳裡鴉雀無聲，觀眾全神貫注地聆聽小提琴獨奏。",
            meaningTip = "耳部，念 ㄌㄧㄥˊ，意思是專心細心地聽。",
            distractorZhuyins = listOf("ㄌㄧㄥˋ", "ㄋㄧㄥˊ", "ㄌㄧㄣˊ")
        ),

        // ==================== 國小六年級 (E6) 15字：康軒5 / 南一5 / 翰林5 ====================
        TextbookVocabItem(
            id = "e6_01", grade = SchoolGrade.E6, publisher = TextbookPublisher.KANG_HSUAN,
            character = "瞻", zhuyin = "ㄓㄢ", radical = "目", strokeCount = 18,
            words = listOf("瞻仰", "高瞻遠矚", "馬首是瞻"),
            exampleSentence = "站在山頂往遠方瞻望，整片嘉南平原盡收眼底。",
            meaningTip = "目部，念第一聲 ㄓㄢ，意思是往上看或往遠處看。",
            distractorZhuyins = listOf("ㄉㄢ", "ㄓㄢˇ", "ㄕㄢˋ")
        ),
        TextbookVocabItem(
            id = "e6_02", grade = SchoolGrade.E6, publisher = TextbookPublisher.NAN_I,
            character = "摯", zhuyin = "ㄓˋ", radical = "手", strokeCount = 15,
            words = listOf("真摯", "摯友", "誠摯"),
            exampleSentence = "畢業典禮上，同學們互相寫下最真摯的祝福話語。",
            meaningTip = "念作 ㄓˋ，形容情感深厚誠懇。",
            distractorZhuyins = listOf("ㄓˊ", "ㄘˋ", "ㄓˇ")
        ),
        TextbookVocabItem(
            id = "e6_03", grade = SchoolGrade.E6, publisher = TextbookPublisher.HAN_LIN,
            character = "闡", zhuyin = "ㄔㄢˇ", radical = "門", strokeCount = 20,
            words = listOf("闡述", "闡明", "闡揚"),
            exampleSentence = "這場專題發表會中，同學清楚闡述了太陽能發電的原理。",
            meaningTip = "門部，念作第三聲 ㄔㄢˇ，意思是詳細說明、講清楚。",
            distractorZhuyins = listOf("ㄕㄢˋ", "ㄔㄢˊ", "ㄘㄢˇ")
        ),
        TextbookVocabItem(
            id = "e6_04", grade = SchoolGrade.E6, publisher = TextbookPublisher.KANG_HSUAN,
            character = "謐", zhuyin = "ㄇㄧˋ", radical = "言", strokeCount = 17,
            words = listOf("靜謐", "安謐", "寧謐"),
            exampleSentence = "清晨的森林裡薄霧繚繞，氣氛顯得格外靜謐祥和。",
            meaningTip = "言部，念作 ㄇㄧˋ，形容非常安靜平靜。",
            distractorZhuyins = listOf("ㄅㄧˋ", "ㄇㄧˇ", "ㄧˋ")
        ),
        TextbookVocabItem(
            id = "e6_05", grade = SchoolGrade.E6, publisher = TextbookPublisher.NAN_I,
            character = "驟", zhuyin = "ㄗㄡˋ", radical = "馬", strokeCount = 24,
            words = listOf("步驟", "驟雨", "氣溫驟降"),
            exampleSentence = "午後天色突變，一陣狂風驟雨讓路人紛紛跑進騎樓躲雨。",
            meaningTip = "平舌音 ㄗㄡˋ！原指馬急奔，引申為突然、急速或次序。",
            distractorZhuyins = listOf("ㄓㄡˋ", "ㄘㄡˋ", "ㄓㄡ")
        ),
        TextbookVocabItem(
            id = "e6_06", grade = SchoolGrade.E6, publisher = TextbookPublisher.HAN_LIN,
            character = "萃", zhuyin = "ㄘㄨㄟˋ", radical = "艸", strokeCount = 12,
            words = listOf("出類拔萃", "薈萃", "人文薈萃"),
            exampleSentence = "他在社團裡表現出類拔萃，獲選代表學校參加全國決賽。",
            meaningTip = "艸部，念作 ㄘㄨㄟˋ，指聚集或超出群倫；和米部的「純粹」不同喔！",
            distractorZhuyins = listOf("ㄔㄨㄟˋ", "ㄙㄨㄟˋ", "ㄗㄨㄟˋ")
        ),
        TextbookVocabItem(
            id = "e6_07", grade = SchoolGrade.E6, publisher = TextbookPublisher.KANG_HSUAN,
            character = "佇", zhuyin = "ㄓㄨˋ", radical = "人", strokeCount = 7,
            words = listOf("佇立", "佇足", "延佇"),
            exampleSentence = "夕陽西下時，我們佇立在海堤旁欣賞金黃色的海面。",
            meaningTip = "人部，念作 ㄓㄨˋ，意思是長久站立不動。",
            distractorZhuyins = listOf("ㄔㄨˇ", "ㄓㄨˇ", "ㄗㄨˋ")
        ),
        TextbookVocabItem(
            id = "e6_08", grade = SchoolGrade.E6, publisher = TextbookPublisher.NAN_I,
            character = "溯", zhuyin = "ㄙㄨˋ", radical = "水", strokeCount = 13,
            words = listOf("追溯", "溯溪", "追本溯源"),
            exampleSentence = "老師帶我們參觀古蹟，一起追溯家鄉百年前的歷史故事。",
            meaningTip = "念作 ㄙㄨˋ（不可念成 ㄕㄨㄛˋ），意思是逆流而上或回想過去。",
            distractorZhuyins = listOf("ㄕㄨㄛˋ", "ㄙㄨㄛˋ", "ㄕㄨˋ")
        ),
        TextbookVocabItem(
            id = "e6_09", grade = SchoolGrade.E6, publisher = TextbookPublisher.HAN_LIN,
            character = "憧", zhuyin = "ㄔㄨㄥ", radical = "心", strokeCount = 15,
            words = listOf("憧憬"),
            exampleSentence = "即將升上國中的畢業生，對未來的校園生活充滿憧憬。",
            meaningTip = "「憧憬」念作 ㄔㄨㄥ ㄐㄧㄥˇ，形容對美好未來的嚮往與期待。",
            distractorZhuyins = listOf("ㄊㄨㄥˊ", "ㄔㄨㄥˊ", "ㄓㄨㄤˋ")
        ),
        TextbookVocabItem(
            id = "e6_10", grade = SchoolGrade.E6, publisher = TextbookPublisher.KANG_HSUAN,
            character = "砥", zhuyin = "ㄉㄧˇ", radical = "石", strokeCount = 10,
            words = listOf("砥礪", "中流砥柱"),
            exampleSentence = "朋友之間應該互相砥礪，一起朝著夢想前進。",
            meaningTip = "石部，第三聲 ㄉㄧˇ，原指磨刀石，引申為互相磨練勉勵。",
            distractorZhuyins = listOf("ㄉㄧ", "ㄉㄧˋ", "ㄓˇ")
        ),
        TextbookVocabItem(
            id = "e6_11", grade = SchoolGrade.E6, publisher = TextbookPublisher.NAN_I,
            character = "醞", zhuyin = "ㄩㄣˋ", radical = "酉", strokeCount = 17,
            words = listOf("醞釀"),
            exampleSentence = "這篇得獎小說構思了整整半年，經過長時間醞釀才動筆。",
            meaningTip = "酉部，念作 ㄩㄣˋ，原指釀酒，比喻事情逐漸成熟的過程。",
            distractorZhuyins = listOf("ㄨㄣ", "ㄩㄣˊ", "ㄩㄣˇ")
        ),
        TextbookVocabItem(
            id = "e6_12", grade = SchoolGrade.E6, publisher = TextbookPublisher.HAN_LIN,
            character = "雋", zhuyin = "ㄐㄩㄢˋ", radical = "隹", strokeCount = 13,
            words = listOf("雋永", "賢雋"),
            exampleSentence = "這篇散文雖然字數不多，但意味深長、讀來十分雋永。",
            meaningTip = "「雋永」的「雋」念 ㄐㄩㄢˋ，形容文章言語意味深長耐人尋味。",
            distractorZhuyins = listOf("ㄐㄩㄣˋ", "ㄐㄩㄢˇ", "ㄑㄩㄢˊ")
        ),
        TextbookVocabItem(
            id = "e6_13", grade = SchoolGrade.E6, publisher = TextbookPublisher.KANG_HSUAN,
            character = "璀", zhuyin = "ㄘㄨㄟˇ", radical = "玉", strokeCount = 15,
            words = listOf("璀璨", "璀璨奪目"),
            exampleSentence = "夜晚登上象山俯瞰台北盆地，滿城燈火顯得璀璨迷人。",
            meaningTip = "玉部，念第三聲 ㄘㄨㄟˇ，形容珠玉或燈光鮮明耀眼。",
            distractorZhuyins = listOf("ㄘㄨㄟˋ", "ㄔㄨㄟˇ", "ㄗㄨㄟˇ")
        ),
        TextbookVocabItem(
            id = "e6_14", grade = SchoolGrade.E6, publisher = TextbookPublisher.NAN_I,
            character = "契", zhuyin = "ㄑㄧˋ", radical = "大", strokeCount = 9,
            words = listOf("默契", "契機", "契約"),
            exampleSentence = "這兩位羽球雙打搭檔合作多年，在場上展現十足默契。",
            meaningTip = "念作 ㄑㄧˋ，指心意相合或彼此約定的憑證。",
            distractorZhuyins = listOf("ㄑㄧㄝˋ", "ㄑㄧˊ", "ㄐㄧˋ")
        ),
        TextbookVocabItem(
            id = "e6_15", grade = SchoolGrade.E6, publisher = TextbookPublisher.HAN_LIN,
            character = "涵", zhuyin = "ㄏㄢˊ", radical = "水", strokeCount = 11,
            words = listOf("涵養", "內涵", "包涵"),
            exampleSentence = "多閱讀經典好書能豐富生活視野，也能培養深厚內涵。",
            meaningTip = "水部，念 ㄏㄢˊ，指包容蘊藏與個人修養。",
            distractorZhuyins = listOf("ㄏㄢˇ", "ㄏㄢˋ", "ㄏㄤˊ")
        )
    )

    fun byGrade(grade: SchoolGrade, publisher: TextbookPublisher = TextbookPublisher.MIXED): List<TextbookVocabItem> =
        vocabItems.filter {
            it.grade == grade && (publisher == TextbookPublisher.MIXED || it.publisher == publisher)
        }

    val generatedQuestions: List<WordQuestion> =
        vocabItems.map { it.toZhuyinQuestion() }
}
