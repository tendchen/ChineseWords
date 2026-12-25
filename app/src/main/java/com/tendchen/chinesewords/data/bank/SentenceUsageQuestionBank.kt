package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion

object SentenceUsageQuestionBank {
    val questions: List<SentenceUsageQuestion> = listOf(
        // ==================== 中高年級標準題 (NORMAL) ====================
        SentenceUsageQuestion(
            id = "su_n01",
            difficulty = Difficulty.NORMAL,
            targetWord = "畫蛇添足",
            wordMeaning = "比喻做了多餘的事，反而把原本好好的事情弄糟。",
            sentences = listOf(
                "妹妹在畫圖比賽時非常用心，把蛇畫得活靈活現，真是畫蛇添足。",
                "這篇作文結尾原本非常精彩，你又多補了兩段無關的話，反而是畫蛇添足。",
                "哥哥為了準備考試，每天多寫兩回練習卷，這種畫蛇添足的精神值得學習。",
                "動物園新來了一隻長得很可愛的蜥蜴，大家都誇牠畫蛇添足。"
            ),
            correctIndex = 1,
            explanation = "「畫蛇添足」是指多此一舉，反而弄巧成拙。只有選項 2 形容「多補無關的話反而破壞精彩結尾」才是正確用法！",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n02",
            difficulty = Difficulty.NORMAL,
            targetWord = "雪中送炭",
            wordMeaning = "比喻在別人最困難、急需幫助的時候給予溫暖的援助。",
            sentences = listOf(
                "大熱天的中午，哥哥買了一杯熱紅茶給我，真是雪中送炭。",
                "我昨天忘記帶午餐錢，同學立刻借我買便當，真是雪中送炭。",
                "小美考了滿分，爸爸又送她一台新腳踏車，這就是雪中送炭。",
                "冬天合歡山下雪時，大家一起去烤肉，場面真是雪中送炭。"
            ),
            correctIndex = 1,
            explanation = "「雪中送炭」是在別人危急困難時及時幫忙；原本已經很好再加賞賜叫做「錦上添花」，不是雪中送炭喔！",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n03",
            difficulty = Difficulty.NORMAL,
            targetWord = "一舉兩得",
            wordMeaning = "做一件事情，同時獲得兩種好處。",
            sentences = listOf(
                "哥哥一邊看電視一邊寫作業，結果字寫得歪七扭八，真是一舉兩得。",
                "騎腳踏車上學既能鍛鍊身體，又能減少空氣汙染，真是一舉兩得。",
                "我今天早上掉了鉛筆盒，下午又弄丟水壺，真是一舉兩得。",
                "妹妹舉起兩隻手大聲歡呼，老師稱讚她一舉兩得。"
            ),
            correctIndex = 1,
            explanation = "「一舉兩得」指一個行動同時得到兩個好處（正面意思），不能用來形容同時發生兩件倒楣事。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n04",
            difficulty = Difficulty.NORMAL,
            targetWord = "井底之蛙",
            wordMeaning = "比喻見識非常狹窄、眼界很小的人。",
            sentences = listOf(
                "小青蛙每天快樂地在水池裡游泳唱歌，真是一隻井底之蛙。",
                "哥哥博覽群書、知識淵博，班上同學都很佩服這位井底之蛙。",
                "我們應該多閱讀、多觀察世界，才不會變成眼光狹小的井底之蛙。",
                "這座古井的水質清涼甘甜，喝起來簡直像井底之蛙。"
            ),
            correctIndex = 2,
            explanation = "「井底之蛙」是貶義成語，比喻見識短淺的人，不能用來誇獎人或形容真正的青蛙。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n05",
            difficulty = Difficulty.NORMAL,
            targetWord = "異口同聲",
            wordMeaning = "形容大家說的話或意見完全一致。",
            sentences = listOf(
                "合唱團的同學每個人唱著不同的旋律，聽起來真是異口同聲。",
                "老師問大家校外教學想去哪裡，全班竟然異口同聲回答「動物園」！",
                "小明和小華為了遊戲規則吵得不可開交，兩人異口同聲互不相讓。",
                "這隻鸚鵡會模仿十種不同的鳥叫聲，真是異口同聲。"
            ),
            correctIndex = 1,
            explanation = "「異口同聲」指不同的人說出相同的話，表示意見非常一致，不能用來形容吵架或唱不同旋律。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n06",
            difficulty = Difficulty.NORMAL,
            targetWord = "名副其實",
            wordMeaning = "名聲或稱號和實際情況完全相符合。",
            sentences = listOf(
                "這家店號稱「極速快遞」，結果包裹寄了一個月還沒到，真是名副其實。",
                "阿傑每天苦練書法，最後奪下全國冠軍，是名副其實的書法小達人。",
                "妹妹說自己很會做菜，卻把荷包蛋煎得焦黑，真是名副其實。",
                "老師點名時把我的名字念錯了，真是名副其實。"
            ),
            correctIndex = 1,
            explanation = "「名副其實」表示名聲和實力相符，若是誇大其詞、和實際不符則應使用「名不副實」。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n07",
            difficulty = Difficulty.NORMAL,
            targetWord = "理直氣壯",
            wordMeaning = "理由充分正確，說話的氣勢就顯得剛正有力。",
            sentences = listOf(
                "他明明偷拿了同學的橡皮擦，卻還理直氣壯地發脾氣。",
                "既然這件事情你完全沒有做錯，就應該理直氣壯地向大家說明真相。",
                "這棵百年大樹長得又高又粗，看起來真是理直氣壯。",
                "哥哥因為沒寫功課，走進教室時顯得理直氣壯，頭也不敢抬。"
            ),
            correctIndex = 1,
            explanation = "「理直氣壯」必須是「真的有道理」才能理直氣壯；明明做錯事卻大聲叫囂應該叫「蠻橫無理」或「強詞奪理」。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n08",
            difficulty = Difficulty.NORMAL,
            targetWord = "水落石出",
            wordMeaning = "比喻事情的真相最後完全顯露出來。",
            sentences = listOf(
                "颱風過後溪水暴漲，淹沒了整條步道，真是水落石出。",
                "經過老師耐心查問，班費不見的原因終於水落石出，原來是夾在聯絡簿裡。",
                "弟弟把一整桶石頭倒進水池裡，開心地說這叫做水落石出。",
                "這座瀑布從山頂飛瀉而下，水花四濺，真是水落石出。"
            ),
            correctIndex = 1,
            explanation = "「水落石出」原指秋冬水位退去石頭露出，在造句中通常用來比喻真相大白！",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n09",
            difficulty = Difficulty.NORMAL,
            targetWord = "守株待兔",
            wordMeaning = "比喻墨守成規、不知變通，或妄想不勞而獲地等待好運再來。",
            sentences = listOf(
                "獵人耐心研究了動物的習性並設下完善的計畫，這種守株待兔的態度很專業。",
                "想考好成績必須靠平時認真複習，不能像守株待兔一樣只想靠運氣猜題。",
                "哥哥在公園長椅上等媽媽買冰淇淋回來，乖乖守株待兔。",
                "這隻小白兔總愛守在紅蘿蔔田旁邊，真是守株待兔。"
            ),
            correctIndex = 1,
            explanation = "「守株待兔」是貶義詞，比喻不知努力、死守經驗只想碰運氣的人，不能當成褒義或單純的「等人」。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n10",
            difficulty = Difficulty.NORMAL,
            targetWord = "對牛彈琴",
            wordMeaning = "比喻對不懂道理的人講深奧的話，白費口舌。",
            sentences = listOf(
                "音樂家在牧場裡拉小提琴給乳牛聽，希望能讓乳牛多產牛奶，這就是對牛彈琴的善舉。",
                "妹妹才兩歲，你跟她解釋複雜的微積分公式，簡直是對牛彈琴。",
                "姐姐鋼琴彈得非常優美，全場觀眾都陶醉在她對牛彈琴的樂聲中。",
                "這首曲子節奏輕快，聽起來就像在對牛彈琴一樣熱鬧。"
            ),
            correctIndex = 1,
            explanation = "「對牛彈琴」比喻說話不看對象，對聽不懂的人白費力氣講道理。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n11",
            difficulty = Difficulty.NORMAL,
            targetWord = "自相矛盾",
            wordMeaning = "比喻一個人的言語或行為前後互相抵觸、說法不一致。",
            sentences = listOf(
                "這兩隊拔河選手勢均力敵，互不相讓，場面真是自相矛盾。",
                "你剛剛說自己最怕吃辣，現在又點了特辣麻辣鍋，說法未免自相矛盾。",
                "博物館裡展示著古代戰士的長矛與盾牌，排列得自相矛盾。",
                "哥哥和小明意見不同吵了起來，老師說他們兩個自相矛盾。"
            ),
            correctIndex = 1,
            explanation = "「自相矛盾」重點在「自己跟自己」前後說法或做法互相衝突，不是指兩個人吵架。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n12",
            difficulty = Difficulty.NORMAL,
            targetWord = "塞翁失馬",
            wordMeaning = "比喻一時的損失或壞事，說不定會帶來意想不到的好結果。",
            sentences = listOf(
                "他因為上課一直偷看漫畫被沒收，真是塞翁失馬，活該受罰。",
                "雖然大雨取消了露營，我們改去科博館卻意外看到恐龍特展，真是塞翁失馬。",
                "農場裡的小馬掙脫韁繩跑進森林裡了，大家趕緊去塞翁失馬。",
                "小明考試每次都拿第一名，老師誇他真是塞翁失馬。"
            ),
            correctIndex = 1,
            explanation = "「塞翁失馬（焉知非福）」用來安慰或形容「壞事轉變為好事」，而不是指活該受罰或單純馬跑掉了。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n13",
            difficulty = Difficulty.NORMAL,
            targetWord = "實事求是",
            wordMeaning = "指做事講求實際根據，不誇大、不敷衍，追求真實正確。",
            sentences = listOf(
                "小華做自然科實驗時仔細記錄每一筆真實數據，態度非常實事求是。",
                "為了讓故事更精彩，他把原本五公分的魚吹牛成五十公分，真是實事求是。",
                "妹妹每天都在許願池前祈禱自己能考一百分，非常實事求是。",
                "這部科幻電影充滿天馬行空的想像力，劇情非常實事求是。"
            ),
            correctIndex = 0,
            explanation = "「實事求是」強調依據事實、嚴謹求真，和吹牛誇大、純靠許願剛好相反。",
            focusTag = "詞語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n14",
            difficulty = Difficulty.NORMAL,
            targetWord = "迫不及待",
            wordMeaning = "急迫得無法再等待，形容心情非常焦急或興奮期待。",
            sentences = listOf(
                "爺爺泡完茶後慢慢品嘗，一副迫不及待的悠閒模樣。",
                "放假前一天，弟弟已經迫不及待把隔天要去海邊玩的泳圈裝進背包。",
                "這隻樹懶爬樹的速度很慢，動作顯得迫不及待。",
                "因為功課還沒寫完，小明迫不及待地拖延時間不想出門。"
            ),
            correctIndex = 1,
            explanation = "「迫不及待」形容急切地想馬上做某件事，與悠閒、緩慢、拖延完全相反。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n15",
            difficulty = Difficulty.NORMAL,
            targetWord = "津津有味",
            wordMeaning = "形容吃東西很香甜，或看書、聽故事非常有興致。",
            sentences = listOf(
                "這道青椒炒苦瓜味道太苦了，弟弟咬了一口就津津有味地吐了出來。",
                "姐姐一拿到新買的偵探小說，就坐在窗邊看得津津有味。",
                "這堂課太無聊了，許多同學聽得津津有味，差點打瞌睡。",
                "這座遊樂園的雲霄飛車非常刺激，大家嚇得津津有味。"
            ),
            correctIndex = 1,
            explanation = "「津津有味」只用於形容吃得很香甜或看書、聽講興致濃厚，不用於害怕、討厭或想睡覺。",
            focusTag = "成語辨義"
        ),
        SentenceUsageQuestion(
            id = "su_n16",
            difficulty = Difficulty.NORMAL,
            targetWord = "按部就班",
            wordMeaning = "做事依照一定的次序與條理，循序漸進。",
            sentences = listOf(
                "距離考試只剩一天，他才臨時抱佛腳熬夜背書，真是按部就班。",
                "只要每天按部就班完成讀書計畫，段考時自然能從容應對。",
                "大掃除時大家亂成一團，掃地和拖地擠在一起，真是按部就班。",
                "班長宣布明天放假，同學們開心地按部就班跳了起來。"
            ),
            correctIndex = 1,
            explanation = "「按部就班」強調有條理、照步驟一步一步完成，不能形容臨時抱佛腳或混亂。",
            focusTag = "成語辨義"
        ),

        // ==================== 難題挑戰：大家常誤用的詞語造句 (COMMON_TRAP) ====================
        SentenceUsageQuestion(
            id = "su_h01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "首當其衝",
            wordMeaning = "比喻最先受到災難、攻擊或不利事件的衝擊（並非「勇敢衝第一」）。",
            sentences = listOf(
                "大隊接力比賽開始時，跑得最快的小傑首當其衝，搶下第一名！",
                "這次強烈颱風從東海岸登陸，宜蘭與花蓮地區首當其衝，風雨最為猛烈。",
                "班長做事總是首當其衝，帶頭幫大家搬運課本，非常熱心。",
                "這間餐廳的招牌牛肉麵味道絕佳，是老饕們首當其衝的必點美食。"
            ),
            correctIndex = 1,
            explanation = "大人也超常誤用！「首當其衝」意思是「最先承受災難或衝擊」（多用於不利情況），不是衝鋒陷陣搶第一，也不是首選！",
            focusTag = "高頻誤用詞"
        ),
        SentenceUsageQuestion(
            id = "su_h02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "差強人意",
            wordMeaning = "勉強還能讓人滿意（並非「很差、令人不滿意」）。",
            sentences = listOf(
                "這家餐廳服務態度惡劣、餐點又難吃，表現實在差強人意，氣死人了。",
                "雖然我們這組準備時間倉促，但上台報告的成果還算差強人意，老師也點頭稱許。",
                "小明這次數學只考了二十五分，成績差強人意，回家被罵了一頓。",
                "這場電影劇情無聊透頂，觀眾們覺得差強人意，紛紛中途離席。"
            ),
            correctIndex = 1,
            explanation = "超級大陷阱！「差」在這裡念 ㄔㄚ，意思是「稍微、尚且」；「差強人意」是指「大體上還算令人滿意」，不是「很差」喔！",
            focusTag = "高頻誤用詞"
        ),
        SentenceUsageQuestion(
            id = "su_h03",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "不以為然",
            wordMeaning = "不認為這樣是對的，表示反對或不同意（並非「不在乎」）。",
            sentences = listOf(
                "媽媽提醒他明天會變冷要多穿衣服，他卻不以為然，出門連外套都沒帶。",
                "對於他把失敗全都推給隊友的說法，在場每個人都搖頭表示不以為然。",
                "比賽輸了之後，他對這個結果不以為然，還是笑嘻嘻地去玩遊戲。",
                "地震發生時，小貓對劇烈的搖晃似乎不以為然，繼續呼呼大睡。"
            ),
            correctIndex = 1,
            explanation = "「不以為然」的「然」是「對、正確」的意思，指「不認為是對的」；若要表達「不在乎、沒放在心上」，應該用「不以為意」！",
            focusTag = "易混詞辨析"
        ),
        SentenceUsageQuestion(
            id = "su_h04",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "美輪美奐",
            wordMeaning = "形容建築物非常高大雄偉、裝飾華麗美觀（只用於建築）。",
            sentences = listOf(
                "媽媽今天煮的紅燒獅子頭香氣撲鼻、美輪美奐，我吃了兩碗飯。",
                "這座新落成的市立圖書館外觀設計獨特、內部裝潢美輪美奐，吸引許多人前來參觀。",
                "姐姐穿著一身美輪美奐的畢業禮服上台領獎，非常耀眼。",
                "這篇作文文筆流暢、詞藻美輪美奐，被老師張貼在布告欄。"
            ),
            correctIndex = 1,
            explanation = "「輪」指高大，「奐」指華麗。「美輪美奐」專用來形容房屋、建築物，不能用來形容食物、衣服或文章喔！",
            focusTag = "使用對象限制"
        ),
        SentenceUsageQuestion(
            id = "su_h05",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "炙手可熱",
            wordMeaning = "比喻人的權勢非常強大，氣焰極盛（含貶義，傳統上不用來形容商品熱賣）。",
            sentences = listOf(
                "剛出爐的烤地瓜炙手可熱，小心拿的時候不要燙到手。",
                "這位大臣深受皇帝寵信，在朝廷中一時炙手可熱，連宰相都得讓他三分。",
                "夏天正午的柏油路被太陽曬得炙手可熱，光腳踩上去會起水泡。",
                "弟弟發高燒時額頭炙手可熱，媽媽趕緊帶他去看醫生。"
            ),
            correctIndex = 1,
            explanation = "「炙手可熱」出自唐代詩句，原本形容權貴氣勢囂張、讓人不敢靠近，並非形容地瓜或馬路很燙！",
            focusTag = "高頻誤用詞"
        ),
        SentenceUsageQuestion(
            id = "su_h06",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "拋磚引玉",
            wordMeaning = "謙虛的說法，比喻自己先提出淺薄的意見，希望能引出別人更精彩的見解（只用於自己）。",
            sentences = listOf(
                "王教授剛才的演講精闢透徹，真是拋磚引玉，讓我們獲益良多。",
                "關於園遊會的攤位主題，我先提出一個小點子拋磚引玉，歡迎大家踴躍發表更好的想法。",
                "這名小偷打破窗戶偷走珠寶，警方說這是拋磚引玉的手法。",
                "老師請作文寫得最好的小美先上台拋磚引玉，給大家當示範。"
            ),
            correctIndex = 1,
            explanation = "「拋磚引玉」是謙詞，把自己比作「磚」、別人比作「玉」，所以只能用在自己身上，不能說別人「拋磚引玉」！",
            focusTag = "謙敬詞陷阱"
        ),
        SentenceUsageQuestion(
            id = "su_h07",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "鼎力相助",
            wordMeaning = "敬詞，形容對方給予極大的幫忙（只用於感謝或請求別人，不可用於自己）。",
            sentences = listOf(
                "你搬家那天如果缺人手，我一定會鼎力相助，不用客氣！",
                "這次班級園遊會能順利完成，全靠各位家長熱心的鼎力相助。",
                "哥哥對妹妹說：「這題數學很簡單，待會兒我來鼎力相助你。」",
                "小明主動幫同學撿起掉落的課本，並自豪地說自己鼎力相助。"
            ),
            correctIndex = 1,
            explanation = "「鼎力相助」是敬詞，只能用來稱讚或感謝「別人的大力協助」；如果是自己幫別人，要說「盡綿薄之力」或「全力幫忙」！",
            focusTag = "謙敬詞陷阱"
        ),
        SentenceUsageQuestion(
            id = "su_h08",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "七月流火",
            wordMeaning = "指農曆七月天氣開始轉涼，暑熱漸退（並非七月非常炎熱）。",
            sentences = listOf(
                "暑假七月流火，太陽曬得大家滿頭大汗，只想待在冷氣房裡。",
                "時序進入七月流火的初秋，傍晚吹來的微風已經帶有一絲涼意。",
                "這間鐵板燒廚房裡七月流火，廚師忙得不可開交。",
                "森林大火延燒了一整夜，遠遠看去真是七月流火。"
            ),
            correctIndex = 1,
            explanation = "「七月流火」出自《詩經》，「火」指的是大火星（心宿二），農曆七月這顆星向西沉降，代表夏天快結束、天氣要轉涼了！",
            focusTag = "經典誤用詞"
        ),
        SentenceUsageQuestion(
            id = "su_h09",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "不脛而走",
            wordMeaning = "比喻消息、名聲或好作品沒有刻意宣傳就迅速傳播開來（並非東西長腳跑掉）。",
            sentences = listOf(
                "我昨天放在書包裡的新橡皮擦今天竟然不見了，難道它不脛而走嗎？",
                "這家巷口豆花店雖然沒打廣告，但靠著綿密口感，好名聲很快就透過鄰居口耳相傳而不脛而走。",
                "大隊接力比賽時，小宇跑得飛快，轉眼間就不脛而走衝過終點線。",
                "剛學會爬行的小寶寶還沒辦法站起來，只能在客廳裡不脛而走。"
            ),
            correctIndex = 1,
            explanation = "「脛」指小腿。「不脛而走」形容消息、聲譽或好作品流傳極快，不能用來形容東西遺失或人跑得很快喔！",
            focusTag = "高頻誤用詞"
        ),
        SentenceUsageQuestion(
            id = "su_h10",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.COMMON_TRAP,
            targetWord = "刮目相看",
            wordMeaning = "指別人進步很大，不能再用以前的老眼光來看待他。",
            sentences = listOf(
                "阿里山的日出景色壯麗迷人，讓所有遊客都刮目相看。",
                "阿明一個學期來苦練跳繩，竟然破了全校紀錄，真讓人刮目相看！",
                "這間博物館展出了許多珍貴的恐龍化石，看得大家刮目相看。",
                "沙塵暴來襲時風沙太大，路人只好一直刮目相看。"
            ),
            correctIndex = 1,
            explanation = "「刮目相看」是用來形容「人」在能力或表現上有明顯進步，令人另眼相看，不能用來形容欣賞風景或展覽。",
            focusTag = "使用對象限制"
        ),

        // ==================== 難題挑戰：進階較少見成語 (RARE_WORD) ====================
        SentenceUsageQuestion(
            id = "su_r01",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            targetWord = "登堂入室",
            wordMeaning = "比喻學問或技藝由淺入深，逐漸達到非常高深的境界。",
            sentences = listOf(
                "小偷趁著夜色偷偷撬開大門，登堂入室把客廳的電視搬走了。",
                "經過十年不懈的練習，他的二胡演奏技藝早已登堂入室，受邀到國家音樂廳演出。",
                "客人們脫下鞋子後依序登堂入室，在客廳裡聊天喝茶。",
                "新家終於裝潢完成，我們全家人今天開心地登堂入室。"
            ),
            correctIndex = 1,
            explanation = "【進階詞語】「登堂入室」出自《論語》，是稱讚人的學問或才藝造詣極深，千萬不能用來形容小偷闖空門或走進屋子！",
            focusTag = "稀世詞義"
        ),
        SentenceUsageQuestion(
            id = "su_r02",
            difficulty = Difficulty.HARD,
            hardCategory = HardCategory.RARE_WORD,
            targetWord = "側目而視",
            wordMeaning = "斜著眼睛看人，形容對對方心懷畏懼、不滿或鄙視（並非敬佩）。",
            sentences = listOf(
                "這位熱心助人的志工爺爺深受鄰居愛戴，大家見到他無不側目而視。",
                "他在圖書館裡大聲講電話還把腳翹在桌上，引得周圍讀者紛紛側目而視。",
                "小英在演講比賽奪得第一名，全校師生都對她側目而視、拍手叫好。",
                "這幅畫作色彩繽紛細膩，參觀的民眾全都駐足側目而視。"
            ),
            correctIndex = 1,
            explanation = "【進階詞語】「側目而視」帶有反感、輕視或懼怕的意思，不是敬佩讚賞，不能用來形容受人愛戴或欣賞畫作！",
            focusTag = "稀世詞義"
        )
    )
}
