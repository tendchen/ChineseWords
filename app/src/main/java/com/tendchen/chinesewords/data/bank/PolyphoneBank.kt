package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.PolyphoneEntry
import com.tendchen.chinesewords.data.model.PolyphoneReading
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.WordQuestion

object PolyphoneBank {

    val entries: List<PolyphoneEntry> = listOf(
        PolyphoneEntry(
            id = "p01",
            character = "長",
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄔㄤˊ", "距離大或時間久", listOf("長度", "長城", "長短"), "這條環湖步道全長大約有三公里。"),
                PolyphoneReading("ㄓㄤˇ", "生長、年紀大或首領", listOf("長大", "班長", "成長"), "小樹苗在陽光照耀下慢慢長大了。")
            ),
            tip = "形容距離、時間念 ㄔㄤˊ；表示成長或領導者念 ㄓㄤˇ。"
        ),
        PolyphoneEntry(
            id = "p02",
            character = "行",
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄒㄧㄥˊ", "走路、移動或實行", listOf("行走", "旅行", "行為"), "我們全家計畫暑假到花東旅行。"),
                PolyphoneReading("ㄏㄤˊ", "排列、行業或營業機構", listOf("銀行", "一行樹", "行業"), "爸爸帶我到銀行開立兒童儲蓄帳戶。")
            ),
            tip = "和走路、做事有關念 ㄒㄧㄥˊ；排列成行或商店機構念 ㄏㄤˊ。"
        ),
        PolyphoneEntry(
            id = "p03",
            character = "樂",
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄌㄜˋ", "歡喜、開心", listOf("快樂", "樂觀", "遊樂園"), "假日到遊樂園玩讓大家非常快樂。"),
                PolyphoneReading("ㄩㄝˋ", "音樂、有節奏的聲音", listOf("音樂", "樂器", "交響樂"), "姊姊最喜歡上學校的音樂課。")
            ),
            tip = "心情開心念 ㄌㄜˋ；和聲音旋律有關念 ㄩㄝˋ。"
        ),
        PolyphoneEntry(
            id = "p04",
            character = "數",
            publisher = TextbookPublisher.HAN_LIN,
            readings = listOf(
                PolyphoneReading("ㄕㄨˇ", "點算、計算動作", listOf("數星星", "數一數", "數不清"), "夜晚的草原上有數不清的星星。"),
                PolyphoneReading("ㄕㄨˋ", "數目、計算學科", listOf("數學", "數字", "分數"), "我每天都會複習今天的數學作業。"),
                PolyphoneReading("ㄕㄨㄛˋ", "屢次、頻繁", listOf("數見不鮮", "頻數"), "這種季節交替的陣雨在台灣數見不鮮。")
            ),
            tip = "動詞點算念 ㄕㄨˇ，名詞數目念 ㄕㄨˋ，成語中表示屢次念 ㄕㄨㄛˋ。"
        ),
        PolyphoneEntry(
            id = "p05",
            character = "重",
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄓㄨㄥˋ", "分量大或要緊", listOf("重量", "重要", "慎重"), "保護眼睛是每個人都很重要的事。"),
                PolyphoneReading("ㄔㄨㄥˊ", "再一次或層疊", listOf("重新", "重複", "重逢"), "寫錯字沒關係，擦乾淨重新寫好就行。")
            ),
            tip = "分量沉重、重要念 ㄓㄨㄥˋ；再來一次念 ㄔㄨㄥˊ。"
        ),
        PolyphoneEntry(
            id = "p06",
            character = "和",
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄏㄜˊ", "溫和、協調或連詞", listOf("和平", "溫和", "和氣"), "今天微風徐徐，天氣十分溫和舒適。"),
                PolyphoneReading("ㄏㄜˋ", "跟著唱或應聲附和", listOf("附和", "一唱一和", "曲高和寡"), "大家紛紛點頭附和班長的提議。"),
                PolyphoneReading("ㄏㄨㄛˋ", "攪拌、混合在一起", listOf("和麵", "和稀泥"), "奶奶正在廚房裡熟練地和麵做饅頭。")
            ),
            tip = "平靜友好念 ㄏㄜˊ；跟著回應念 ㄏㄜˋ；攪拌混合念 ㄏㄨㄛˋ。"
        ),
        PolyphoneEntry(
            id = "p07",
            character = "著",
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄓㄜ˙", "放在動詞後表示持續", listOf("看著", "笑著", "拿著"), "小狗搖著尾巴在門口迎接我回家。"),
                PolyphoneReading("ㄓㄠˊ", "接觸到、感受或睡熟", listOf("睡著", "著涼", "著急"), "夜晚氣溫驟降，蓋好棉被才不會著涼。"),
                PolyphoneReading("ㄓㄨㄛˊ", "穿戴、落實或穩重", listOf("穿著", "沉著", "著陸"), "面對突發狀況時，我們要保持沉著冷靜。")
            ),
            tip = "動作持續輕聲 ㄓㄜ˙；睡著著涼念 ㄓㄠˊ；書面詞如沉著穿著念 ㄓㄨㄛˊ。"
        ),
        PolyphoneEntry(
            id = "p08",
            character = "得",
            publisher = TextbookPublisher.HAN_LIN,
            readings = listOf(
                PolyphoneReading("ㄉㄜˊ", "獲得、取得或滿意", listOf("得到", "得意", "心得"), "她在朗讀比賽中得到了第一名。"),
                PolyphoneReading("ㄉㄟˇ", "必須、應該", listOf("得趕快", "總得"), "天快黑了，我們得趕快收拾書包回家。"),
                PolyphoneReading("ㄉㄜ˙", "動詞後連接程度補語", listOf("跑得快", "寫得好", "高興得很"), "弟弟這學期的字寫得比以前工整多了。")
            ),
            tip = "得到收穫念 ㄉㄜˊ；表示必須念 ㄉㄟˇ；形容程度接在動詞後念輕聲 ㄉㄜ˙。"
        ),
        PolyphoneEntry(
            id = "p09",
            character = "分",
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄈㄣ", "區隔、分開或計量單位", listOf("分開", "分享", "分數"), "下課時我把餅乾分享給好朋友吃。"),
                PolyphoneReading("ㄈㄣˋ", "成分、名分或本分", listOf("水分", "身分", "養分"), "多吃蔬菜水果能補充身體需要的水分。")
            ),
            tip = "動詞分配與分數念 ㄈㄣ；成分、本分、身分念第四聲 ㄈㄣˋ。"
        ),
        PolyphoneEntry(
            id = "p10",
            character = "便",
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄅㄧㄢˋ", "順利、省事或就", listOf("方便", "便利", "便條"), "捷運通車後，大家出門變得更加方便。"),
                PolyphoneReading("ㄆㄧㄢˊ", "價錢低廉", listOf("便宜", "大腹便便"), "這家傳統市場的水果既新鮮又便宜。")
            ),
            tip = "方便便利念 ㄅㄧㄢˋ；價錢划算的便宜念 ㄆㄧㄢˊ。"
        ),
        PolyphoneEntry(
            id = "p11",
            character = "差",
            publisher = TextbookPublisher.HAN_LIN,
            readings = listOf(
                PolyphoneReading("ㄔㄚ", "不同、錯誤或減法結果", listOf("差別", "差錯", "相差"), "這兩幅畫看起來很像，其實有五處差別。"),
                PolyphoneReading("ㄔㄚˋ", "欠缺或接近", listOf("差不多", "差一點"), "我們差不多再走十分鐘就會到達山頂。"),
                PolyphoneReading("ㄔㄞ", "派遣去辦事", listOf("出差", "差遣", "郵差"), "熱心的郵差叔叔每天準時把信送到家。")
            ),
            tip = "不同處念 ㄔㄚ；差不多念 ㄔㄚˋ；派去公幹或郵差念 ㄔㄞ。"
        ),
        PolyphoneEntry(
            id = "p12",
            character = "假",
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄐㄧㄚˇ", "不真實或借用", listOf("真假", "假裝", "假如"), "網路訊息真假難辨，一定要先查證。"),
                PolyphoneReading("ㄐㄧㄚˋ", "休假、請假", listOf("暑假", "假日", "請假"), "放寒假時我們計畫去阿里山看日出。")
            ),
            tip = "虛假、假如念 ㄐㄧㄚˇ；放假、請假念 ㄐㄧㄚˋ。"
        ),
        PolyphoneEntry(
            id = "p13",
            character = "朝",
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄔㄠˊ", "面對方向或朝代", listOf("朝代", "朝向", "唐朝"), "向日葵的花盤總是朝向溫暖的陽光。"),
                PolyphoneReading("ㄓㄠ", "清晨、早晨", listOf("朝陽", "朝氣", "朝夕相處"), "清晨的朝陽把天空染成一片金黃色。")
            ),
            tip = "面向與歷史朝代念 ㄔㄠˊ；早晨念 ㄓㄠ。"
        ),
        PolyphoneEntry(
            id = "p14",
            character = "參",
            publisher = TextbookPublisher.HAN_LIN,
            readings = listOf(
                PolyphoneReading("ㄘㄢ", "加入、查考或拜見", listOf("參加", "參考", "參觀"), "明天全班要一起去科博館參觀特展。"),
                PolyphoneReading("ㄕㄣ", "植物藥材或星宿名", listOf("人參", "花旗參"), "冬天天氣寒冷，媽媽煮了人參雞湯暖身。"),
                PolyphoneReading("ㄘㄣ", "長短高矮不整齊", listOf("參差不齊"), "花園裡的矮樹叢長得參差不齊，該修剪了。")
            ),
            tip = "參加參觀念 ㄘㄢ；人參念 ㄕㄣ；參差不齊念 ㄘㄣ。"
        ),
        PolyphoneEntry(
            id = "p15",
            character = "轉",
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄓㄨㄢˇ", "改變方向、傳達或變化", listOf("轉彎", "轉告", "轉學"), "騎腳踏車在路口轉彎前要先減速看車。"),
                PolyphoneReading("ㄓㄨㄢˋ", "繞著中心打轉", listOf("旋轉", "轉圈", "公轉"), "陀螺在地板上快速旋轉了將近一分鐘。")
            ),
            tip = "轉彎轉交念 ㄓㄨㄢˇ；繞圈圈旋轉念 ㄓㄨㄢˋ。"
        ),
        PolyphoneEntry(
            id = "p16",
            character = "倒",
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄉㄠˇ", "傾跌、橫躺或垮台", listOf("跌倒", "倒塌", "打倒"), "地板剛拖完還很濕滑，小心不要跌倒。"),
                PolyphoneReading("ㄉㄠˋ", "傾出液體、上下顛倒或退後", listOf("倒水", "倒立", "倒車"), "客人來訪時，我主動幫忙倒了一杯溫茶。")
            ),
            tip = "人或物垮下來念 ㄉㄠˇ；倒茶水、上下顛倒念 ㄉㄠˋ。"
        ),
        PolyphoneEntry(
            id = "p17",
            character = "省",
            publisher = TextbookPublisher.HAN_LIN,
            readings = listOf(
                PolyphoneReading("ㄕㄥˇ", "節約、減免或行政區", listOf("節省", "省電", "省略"), "隨手關燈拔插頭可以幫家裡省電。"),
                PolyphoneReading("ㄒㄧㄥˇ", "自我檢討或探望長輩", listOf("反省", "省親", "不省人事"), "做錯事後要誠實反省，下次才不會再犯。")
            ),
            tip = "節省省錢念 ㄕㄥˇ；反省與回鄉省親念 ㄒㄧㄥˇ。"
        ),
        PolyphoneEntry(
            id = "p18",
            character = "處",
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄔㄨˋ", "地點、場所或機關部門", listOf("到處", "住處", "好處"), "春天的校園裡到處都是盛開的杜鵑花。"),
                PolyphoneReading("ㄔㄨˇ", "辦理、安置或交往共居", listOf("處理", "相處", "處罰"), "同學之間要互相尊重，才能和睦相處。")
            ),
            tip = "名詞地點好處念 ㄔㄨˋ；動詞處理相處念 ㄔㄨˇ。"
        ),
        PolyphoneEntry(
            id = "p19",
            character = "背",
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄅㄟˋ", "背部、後面或記憶朗誦", listOf("背景", "背誦", "手背"), "我已經把這首唐詩背誦得滾瓜爛熟了。"),
                PolyphoneReading("ㄅㄟ", "用肩膀或背部扛起", listOf("背書包", "背負"), "一年級新生開心地背著新書包去上學。")
            ),
            tip = "背書、背景、背部念 ㄅㄟˋ；扛在肩背上念第一聲 ㄅㄟ。"
        ),
        PolyphoneEntry(
            id = "p20",
            character = "曲",
            publisher = TextbookPublisher.HAN_LIN,
            readings = listOf(
                PolyphoneReading("ㄑㄩ", "彎折、不直或委屈", listOf("彎曲", "曲折", "是非曲直"), "這條山路十分彎曲，坐車時要繫好安全帶。"),
                PolyphoneReading("ㄑㄩˇ", "音樂歌調或戲劇唱詞", listOf("歌曲", "樂曲", "主題曲"), "這首輕快的畢業歌曲讓人聽了很感動。")
            ),
            tip = "形狀彎曲念第一聲 ㄑㄩ；歌曲樂曲念第三聲 ㄑㄩˇ。"
        ),
        PolyphoneEntry(
            id = "p21",
            character = "鮮",
            difficulty = Difficulty.HARD,
            publisher = TextbookPublisher.KANG_HSUAN,
            readings = listOf(
                PolyphoneReading("ㄒㄧㄢ", "新奇、味美或色彩明亮", listOf("新鮮", "鮮豔", "海鮮"), "清晨現採的高麗菜吃起來特別新鮮清甜。"),
                PolyphoneReading("ㄒㄧㄢˇ", "稀少、罕見", listOf("鮮為人知", "屢見不鮮", "寡廉鮮恥"), "這座百年古廟背後有一段鮮為人知的歷史。")
            ),
            tip = "新鮮鮮豔念 ㄒㄧㄢ；表示「少」時（鮮為人知）念第三聲 ㄒㄧㄢˇ！"
        ),
        PolyphoneEntry(
            id = "p22",
            character = "率",
            difficulty = Difficulty.HARD,
            publisher = TextbookPublisher.NAN_I,
            readings = listOf(
                PolyphoneReading("ㄕㄨㄞˋ", "帶領、直爽或輕率", listOf("率領", "坦率", "草率"), "隊長率領校隊在全國大賽中勇奪冠軍。"),
                PolyphoneReading("ㄌㄩˋ", "兩個數量相比的程度", listOf("效率", "機率", "圓周率"), "先擬定讀書計畫可以大幅提高複習效率。")
            ),
            tip = "率領、坦率、草率念 ㄕㄨㄞˋ；比率、效率、機率念 ㄌㄩˋ。"
        ),
        PolyphoneEntry(
            id = "p23",
            character = "載",
            difficulty = Difficulty.HARD,
            publisher = TextbookPublisher.HAN_LIN,
            readings = listOf(
                PolyphoneReading("ㄗㄞˋ", "裝運、乘載或充滿", listOf("載貨", "滿載而歸", "載歌載舞"), "這趟生態戶外教學讓大家滿載而歸。"),
                PolyphoneReading("ㄗㄞˇ", "年份或記錄刊登", listOf("記載", "一年半載", "刊載"), "這本地方誌詳細記載了家鄉百年的變遷。")
            ),
            tip = "裝運承載念 ㄗㄞˋ；刊載記載與年份（一年半載）念 ㄗㄞˇ。"
        ),
        PolyphoneEntry(
            id = "p24",
            character = "強",
            difficulty = Difficulty.HARD,
            publisher = TextbookPublisher.MIXED,
            readings = listOf(
                PolyphoneReading("ㄑㄧㄤˊ", "力量大、健壯或勝過", listOf("強壯", "堅強", "強烈"), "規律運動和均衡飲食能讓身體更強壯。"),
                PolyphoneReading("ㄑㄧㄤˇ", "硬要、盡力迫使", listOf("勉強", "強迫", "強詞奪理"), "大家應該互相溝通，不要強迫別人接受意見。"),
                PolyphoneReading("ㄐㄧㄤˋ", "脾氣固執不服輸", listOf("倔強"), "雖然屢次失敗，但他倔強的個性讓他堅持到底。")
            ),
            tip = "強大堅強念 ㄑㄧㄤˊ；勉強強迫念 ㄑㄧㄤˇ；倔強念 ㄐㄧㄤˋ。"
        )
    )

    val generatedQuestions: List<WordQuestion> = entries.flatMap { it.toZhuyinQuestions() }

    fun byPublisher(publisher: TextbookPublisher): List<PolyphoneEntry> {
        return if (publisher == TextbookPublisher.MIXED) {
            entries
        } else {
            entries.filter { it.publisher == publisher || it.publisher == TextbookPublisher.MIXED }
        }
    }
}
