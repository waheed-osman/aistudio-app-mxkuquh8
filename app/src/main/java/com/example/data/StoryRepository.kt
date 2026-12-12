package com.example.data

import com.example.R

object StoryRepository {

    const val STORY_TITLE = "حكاية الأرنب فلفول ومفتاح الغابة السحري"
    const val STORY_SUBTITLE = "قصة أطفال مليئة بالمغامرة والتشويق، تعلمنا أن الشجاعة الحقيقية في مساعدة الآخرين."
    const val STORY_MORAL = "الشجاعة الحقيقية في مساعدة الآخرين"

    val chapters: List<StoryChapter> = listOf(
        StoryChapter(
            id = 1,
            numberLabel = "الفصل الأول",
            title = "الأرنب الصغير",
            summary = "تعرّف على فلفول الأبيض الصغير ونصيحة أمه الذهبية عن الشجاعة.",
            badgeLabel = "بداية الحكاية",
            illustrationRes = R.drawable.img_cover_forest,
            segments = listOf(
                StorySegment.Narration("في غابة جميلة مليئة بالأشجار العالية والزهور الملونة، كان يعيش أرنب صغير اسمه فلفول."),
                StorySegment.Narration("كان فلفول أبيض اللون، له أذنان طويلتان وعينان واسعتان، وكان يحب اللعب والقفز بين الزهور."),
                StorySegment.Narration("لكنه كان يملك عيبًا صغيرًا؛ فقد كان يخاف من كل شيء! يخاف من الظلام، ويخاف من الأصوات العالية، ويخاف حتى من الفراشات الكبيرة!"),
                StorySegment.Dialogue(
                    speaker = "أم فلفول",
                    text = "يا فلفول، لا تجعل الخوف يمنعك من اكتشاف العالم، فالشجاعة ليست ألا تخاف، بل أن تفعل الصواب رغم خوفك.",
                    speakerRole = SpeakerRole.MOTHER
                ),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "حاضر يا أمي، سأحاول!",
                    speakerRole = SpeakerRole.FALFUL
                )
            )
        ),
        StoryChapter(
            id = 2,
            numberLabel = "الفصل الثاني",
            title = "السر الغامض",
            summary = "يكتشف فلفول مفتاحًا ذهبيًا تحت شجرة البلوط القديمة ويقابل البومة الحكيمة لوزة.",
            badgeLabel = "اكتشاف المفتاح",
            illustrationRes = R.drawable.img_cover_forest,
            segments = listOf(
                StorySegment.Narration("في صباح يوم مشمس، خرج فلفول للعب بالقرب من شجرة البلوط القديمة."),
                StorySegment.Narration("وبينما كان يحفر في التراب بحثًا عن جزرة صغيرة، اصطدمت قدمه بشيء معدني. أزاح التراب، فوجد مفتاحًا ذهبيًا صغيرًا، يلمع كأنه قطعة من الشمس!"),
                StorySegment.Narration("وفجأة سمع صوتًا غريبًا يقول:"),
                StorySegment.Dialogue(
                    speaker = "صوت غامض",
                    text = "أخيرًا... لقد وجد أحدهم مفتاح الغابة!",
                    speakerRole = SpeakerRole.OWL
                ),
                StorySegment.Narration("قفز فلفول من الخوف واختبأ خلف الشجرة. ثم ظهر أمامه طائر بومة عجوز يرتدي نظارة مستديرة."),
                StorySegment.Dialogue(
                    speaker = "الحكيمة لوزة",
                    text = "لا تخف يا صغيري، أنا الحكيمة لوزة. هذا المفتاح يفتح باب الكنز الموجود داخل الجبل الكبير.",
                    speakerRole = SpeakerRole.OWL
                ),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "كنز؟! هل هو مليء بالجزر؟",
                    speakerRole = SpeakerRole.FALFUL
                ),
                StorySegment.Dialogue(
                    speaker = "الحكيمة لوزة",
                    text = "ليس كل كنز ذهبًا يا صغيري!",
                    speakerRole = SpeakerRole.OWL
                ),
                StorySegment.Narration("ثم أخبرته أن باب الجبل لن يُفتح إلا إذا وصل المفتاح إليه قبل غروب الشمس.")
            ),
            interaction = ChapterInteraction.DigOakTree(
                prompt = "ساعد فلفول في الحفر تحت شجرة البلوط القديمة للعثور على المفتاح السحري!",
                successMessage = "رائع! وجدت المفتاح الذهبي السحري الذي يلمع كأنه قطعة من الشمس!"
            )
        ),
        StoryChapter(
            id = 3,
            numberLabel = "الفصل الثالث",
            title = "الأصدقاء الثلاثة",
            summary = "يستعين فلفول بصديقته السلحفاة تمتمة والقرد المشاغب بندق ليبدأوا الرحلة معًا.",
            badgeLabel = "روح الفريق",
            illustrationRes = R.drawable.img_river_boat,
            segments = listOf(
                StorySegment.Narration("قرر فلفول أن يخوض المغامرة، لكنه لم يرد الذهاب وحده. ذهب إلى صديقته السلحفاة تمتمة، وإلى القرد المشاغب بندق."),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "وجدت مفتاحًا سحريًا، وعلينا أن نصل به إلى الجبل قبل الغروب!",
                    speakerRole = SpeakerRole.FALFUL
                ),
                StorySegment.Dialogue(
                    speaker = "بندق",
                    text = "مغامرة؟ أنا أول المتطوعين!",
                    speakerRole = SpeakerRole.MONKEY
                ),
                StorySegment.Dialogue(
                    speaker = "تمتمة",
                    text = "وأنا سأذهب معكما، لكن تذكرا أن السرعة ليست دائمًا أهم شيء.",
                    speakerRole = SpeakerRole.TURTLE
                ),
                StorySegment.Narration("انطلق الأصدقاء الثلاثة في الطريق.")
            )
        ),
        StoryChapter(
            id = 4,
            numberLabel = "الفصل الرابع",
            title = "النهر الكبير",
            summary = "يتعاون الأصدقاء في بناء قارب من الأغصان وأوراق الشجر ويثبت فلفول شجاعته في مواجهة الموجة.",
            badgeLabel = "الشجاعة والتعاون",
            illustrationRes = R.drawable.img_river_boat,
            segments = listOf(
                StorySegment.Narration("وصل الأصدقاء إلى نهر واسع، وكانت المياه تجري بسرعة."),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "كيف سنعبر؟ أنا لا أجيد السباحة!",
                    speakerRole = SpeakerRole.FALFUL
                ),
                StorySegment.Dialogue(
                    speaker = "بندق",
                    text = "لا تقلقوا، سأحضر أغصانًا ونصنع قاربًا!",
                    speakerRole = SpeakerRole.MONKEY
                ),
                StorySegment.Narration("جمع بندق الأغصان، وساعدته تمتمة في ترتيبها، بينما أحضر فلفول أوراق الأشجار الكبيرة لربطها. وبعد قليل صنعوا قاربًا صغيرًا. ركبوا جميعًا، وبدأوا التجديف."),
                StorySegment.Narration("لكن في منتصف النهر، اصطدمت موجة كبيرة بالقارب!"),
                StorySegment.Dialogue(
                    speaker = "بندق",
                    text = "النجدة! سنغرق!",
                    speakerRole = SpeakerRole.MONKEY
                ),
                StorySegment.Narration("شعر فلفول بالخوف، لكنه تذكر كلام أمه. أمسك بالحبل بقوة وقال:"),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "لا تتركوا أيديكم! تمتمة، أمسكي بهذا الغصن!",
                    speakerRole = SpeakerRole.FALFUL
                ),
                StorySegment.Narration("وبمساعدة أصدقائه، تمكنوا من الوصول إلى الضفة الأخرى."),
                StorySegment.Dialogue(
                    speaker = "تمتمة",
                    text = "أحسنت يا فلفول، لقد كنت شجاعًا!",
                    speakerRole = SpeakerRole.TURTLE
                ),
                StorySegment.Narration("ابتسم فلفول لأول مرة دون أن يشعر بالخوف من نفسه.")
            ),
            interaction = ChapterInteraction.BuildBoat(
                prompt = "تعاون مع الأصدقاء الثلاثة لصناعة القارب وعبور النهر الكبير!",
                steps = listOf(
                    "اجمع الأغصان القوية مع بندق",
                    "رتّب الأغصان بتوازن مع تمتمة",
                    "اربطها بأوراق الأشجار مع فلفول وأمسك الحبل بقوة"
                ),
                successMessage = "أحسنت! عبر الأصدقاء النهر الكبير بسلام بفضل التعاون والشجاعة!"
            )
        ),
        StoryChapter(
            id = 5,
            numberLabel = "الفصل الخامس",
            title = "الذئب الطيب",
            summary = "لغز ذكي في الجزء المظلم من الغابة يكشف عن طيبة قلب فلفول وأصدقائه.",
            badgeLabel = "لغز الغابة",
            illustrationRes = R.drawable.img_wolf_mountain,
            segments = listOf(
                StorySegment.Narration("مع اقتراب الغروب، دخل الأصدقاء جزءًا مظلمًا من الغابة. وفجأة سمعوا صوتًا عميقًا:"),
                StorySegment.Dialogue(
                    speaker = "صوت عميق",
                    text = "من الذي يسير في غابتي؟",
                    speakerRole = SpeakerRole.WOLF
                ),
                StorySegment.Narration("ظهر ذئب ضخم بين الأشجار! ارتجف فلفول واختبأ خلف تمتمة."),
                StorySegment.Dialogue(
                    speaker = "الذئب الطيب",
                    text = "لماذا تحملون هذا المفتاح؟",
                    speakerRole = SpeakerRole.WOLF
                ),
                StorySegment.Dialogue(
                    speaker = "بندق",
                    text = "نريد الوصول إلى الجبل وفتح الكنز!",
                    speakerRole = SpeakerRole.MONKEY
                ),
                StorySegment.Dialogue(
                    speaker = "الذئب الطيب",
                    text = "لا يمكنكم المرور قبل أن تجيبوا عن سؤالي: ما الشيء الذي كلما أعطيته للآخرين زاد عندك؟",
                    speakerRole = SpeakerRole.WOLF
                ),
                StorySegment.Dialogue(
                    speaker = "بندق",
                    text = "المال؟",
                    speakerRole = SpeakerRole.MONKEY
                ),
                StorySegment.Narration("هز الذئب رأسه."),
                StorySegment.Dialogue(
                    speaker = "تمتمة",
                    text = "الطعام؟",
                    speakerRole = SpeakerRole.TURTLE
                ),
                StorySegment.Dialogue(
                    speaker = "الذئب الطيب",
                    text = "لا.",
                    speakerRole = SpeakerRole.WOLF
                ),
                StorySegment.Narration("نظر فلفول إلى أصدقائه ثم قال:"),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "الحب! كلما أعطينا الآخرين حبًا، زاد الحب في قلوبنا!",
                    speakerRole = SpeakerRole.FALFUL
                ),
                StorySegment.Dialogue(
                    speaker = "الذئب الطيب",
                    text = "إجابة صحيحة! لقد أثبتم أنكم تملكون قلوبًا طيبة.",
                    speakerRole = SpeakerRole.WOLF
                ),
                StorySegment.Narration("ثم ابتعد عن الطريق وقال:"),
                StorySegment.Dialogue(
                    speaker = "الذئب الطيب",
                    text = "اذهبوا، وسأدلكم على أقصر طريق إلى الجبل.",
                    speakerRole = SpeakerRole.WOLF
                )
            ),
            interaction = ChapterInteraction.WolfRiddle(
                question = "ما الشيء الذي كلما أعطيته للآخرين زاد عندك؟",
                options = listOf("المال", "الطعام", "الحب"),
                correctIndex = 2,
                wrongHint = "فكّر بقلبك كما فعل فلفول... هذا الشيء ينقص إذا كان ماديًا، لكنه يزداد في القلب!",
                successMessage = "إجابة صحيحة! كلما أعطينا الآخرين حبًا، زاد الحب في قلوبنا!"
            )
        ),
        StoryChapter(
            id = 6,
            numberLabel = "الفصل السادس",
            title = "الكنز الحقيقي",
            summary = "يُفتح باب الجبل الحجري قبل غروب الشمس ليكشف عن أعظم سر للغابة.",
            badgeLabel = "سر الكنز",
            illustrationRes = R.drawable.img_wolf_mountain,
            segments = listOf(
                StorySegment.Narration("وصل الأصدقاء إلى الجبل قبل اختفاء آخر شعاع من الشمس. وجدوا بابًا حجريًا ضخمًا عليه مكان صغير للمفتاح."),
                StorySegment.Narration("أدخل فلفول المفتاح وأداره ببطء... فُتح الباب، وخرج منه نور ذهبي ساطع!"),
                StorySegment.Narration("دخل الأصدقاء بحماس، لكنهم فوجئوا بأن الغرفة لم تكن مليئة بالذهب أو المجوهرات. كانت مليئة بصناديق صغيرة، داخل كل صندوق بذور ملونة وكتب وأدوات زراعة."),
                StorySegment.Narration("وفي منتصف الغرفة كانت هناك لوحة مكتوب عليها:"),
                StorySegment.QuotePlaque("«هذا الكنز ليس لمن يجمعه لنفسه، بل لمن يستخدمه ليسعد الآخرين»."),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "لكن أين الذهب؟",
                    speakerRole = SpeakerRole.FALFUL
                ),
                StorySegment.Narration("وفجأة ظهرت البومة الحكيمة لوزة وقالت:"),
                StorySegment.Dialogue(
                    speaker = "الحكيمة لوزة",
                    text = "هذه البذور تستطيع أن تحول أرض الغابة الجافة إلى حديقة مليئة بالأشجار والثمار. وهذا هو الكنز الحقيقي.",
                    speakerRole = SpeakerRole.OWL
                ),
                StorySegment.Narration("نظر الأصدقاء إلى بعضهم، وابتسموا."),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "سنزرع البذور في كل مكان، حتى لا يجوع أحد في الغابة!",
                    speakerRole = SpeakerRole.FALFUL
                )
            ),
            interaction = ChapterInteraction.UnlockMountainDoor(
                prompt = "أدخل المفتاح الذهبي وأدره ببطء لفتح باب الجبل قبل اختفاء آخر شعاع شمس!",
                plaqueText = "«هذا الكنز ليس لمن يجمعه لنفسه، بل لمن يستخدمه ليسعد الآخرين».",
                successMessage = "انفتح الباب بنور ذهبي ساطع! الكنز هو البذور الملونة والكتب لإسعاد أهل الغابة!"
            )
        ),
        StoryChapter(
            id = 7,
            numberLabel = "الفصل السابع",
            title = "أجمل مفاجأة",
            summary = "تتحول الغابة إلى جنة خضراء ويتوج فلفول بميدالية الشجاعة والطيبة.",
            badgeLabel = "وسام البطل",
            illustrationRes = R.drawable.img_magic_garden,
            segments = listOf(
                StorySegment.Narration("عاد الأصدقاء إلى الغابة وبدأوا في توزيع البذور على الحيوانات. زرع القنفذ الصغير أشجار التفاح، وزرعت السناجب أشجار البندق، وساعدت العصافير في نشر البذور. أما فلفول فكان يعمل من الصباح حتى المساء."),
                StorySegment.Narration("وبعد أسابيع قليلة، تحولت الغابة إلى جنة خضراء مليئة بالأشجار والثمار والأزهار."),
                StorySegment.Narration("وفي يوم الاحتفال، اجتمعت حيوانات الغابة كلها. تقدمت البومة لوزة وقالت:"),
                StorySegment.Dialogue(
                    speaker = "الحكيمة لوزة",
                    text = "اليوم نكرم بطل الغابة الجديد!",
                    speakerRole = SpeakerRole.OWL
                ),
                StorySegment.Dialogue(
                    speaker = "فلفول",
                    text = "أنا؟ لكنني مجرد أرنب صغير!",
                    speakerRole = SpeakerRole.FALFUL
                ),
                StorySegment.Dialogue(
                    speaker = "أم فلفول",
                    text = "أنت صغير في الحجم يا فلفول، لكن قلبك كبير!",
                    speakerRole = SpeakerRole.MOTHER
                ),
                StorySegment.Narration("ثم قدمت له ميدالية ذهبية مكتوبًا عليها:"),
                StorySegment.QuotePlaque("«الشجاعة والطيبة تصنعان الأبطال»."),
                StorySegment.Narration("فرح فلفول كثيرًا، وعانق أمه وأصدقاءه. ومنذ ذلك اليوم، لم يعد يخاف من الظلام كما كان، لأنه عرف أن النور الحقيقي موجود داخل القلب الطيب.")
            ),
            interaction = ChapterInteraction.PlantForestSeeds(
                prompt = "شارك أصدقاء الغابة في زراعة البذور لتحويل الغابة إلى جنة خضراء!",
                seeds = listOf(
                    "بذور أشجار التفاح مع القنفذ الصغير",
                    "بذور أشجار البندق مع السناجب",
                    "بذور الأزهار الملونة مع العصافير"
                ),
                successMessage = "مبارك! تحولت الغابة إلى جنة خضراء، ونال فلفول ميدالية الشجاعة والطيبة!"
            )
        )
    )

    val characters: List<StoryCharacter> = listOf(
        StoryCharacter(
            id = "falful",
            name = "الأرنب فلفول",
            roleLabel = "بطل الحكاية",
            description = "أرنب أبيض صغير بأذنين طويلتين وعينين واسعتين. كان يخاف من كل شيء، لكنه تعلّم أن الشجاعة هي فعل الصواب ومساعدة الآخرين رغم الخوف.",
            signatureQuote = "سنزرع البذور في كل مكان، حتى لا يجوع أحد في الغابة!",
            speakerRole = SpeakerRole.FALFUL,
            emojiBadge = "🐰"
        ),
        StoryCharacter(
            id = "mother",
            name = "أم فلفول",
            roleLabel = "نبع الحكمة والحنان",
            description = "الأم الحنونة التي زرعت في قلب فلفول معنى الشجاعة الحقيقية، وكانت أول من كرّمه بميدالية الأبطال.",
            signatureQuote = "الشجاعة ليست ألا تخاف، بل أن تفعل الصواب رغم خوفك.",
            speakerRole = SpeakerRole.MOTHER,
            emojiBadge = "🌸"
        ),
        StoryCharacter(
            id = "louza",
            name = "البومة الحكيمة لوزة",
            roleLabel = "حارسة سر الغابة",
            description = "بومة عجوز ترتدي نظارة مستديرة، أرشدت فلفول إلى الجبل الكبير وكشفت له أن الكنز الحقيقي هو إسعاد الآخرين.",
            signatureQuote = "ليس كل كنز ذهبًا يا صغيري!",
            speakerRole = SpeakerRole.OWL,
            emojiBadge = "🦉"
        ),
        StoryCharacter(
            id = "tamtama",
            name = "السلحفاة تمتمة",
            roleLabel = "الصديقة الهادئة الحكيمة",
            description = "صديقة فلفول المتزنة التي ساعدته في ترتيب أغصان القارب وأمسكت بالغصن وقت العاصفة.",
            signatureQuote = "تذكرا أن السرعة ليست دائمًا أهم شيء.",
            speakerRole = SpeakerRole.TURTLE,
            emojiBadge = "🐢"
        ),
        StoryCharacter(
            id = "bunduq",
            name = "القرد بندق",
            roleLabel = "المغامر النشيط",
            description = "قرد مشاغب مليء بالحماس، تطوع فورًا للمغامرة وأحضر الأغصان لبناء قارب عبور النهر.",
            signatureQuote = "مغامرة؟ أنا أول المتطوعين!",
            speakerRole = SpeakerRole.MONKEY,
            emojiBadge = "🐒"
        ),
        StoryCharacter(
            id = "wolf",
            name = "الذئب الطيب",
            roleLabel = "حارس الطريق المظلم",
            description = "ذئب ضخم بصوت عميق وقلب يقدر الطيبة، اختبر الأصدقاء بلغز المحبة ثم دلّهم على أقصر طريق إلى الجبل.",
            signatureQuote = "إجابة صحيحة! لقد أثبتم أنكم تملكون قلوبًا طيبة.",
            speakerRole = SpeakerRole.WOLF,
            emojiBadge = "🐺"
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = 1,
            question = "ماذا علّمت أم فلفول ابنها عن الشجاعة الحقيقية؟",
            options = listOf(
                "ألا يخاف من أي شيء أبدًا",
                "أن يفعل الصواب رغم خوفه",
                "أن يبقى مختبئًا في البيت"
            ),
            correctIndex = 1,
            explanation = "قالت أم فلفول: «الشجاعة ليست ألا تخاف، بل أن تفعل الصواب رغم خوفك»."
        ),
        QuizQuestion(
            id = 2,
            question = "أين وجد فلفول المفتاح الذهبي السحري؟",
            options = listOf(
                "في التراب قرب شجرة البلوط القديمة",
                "في قاع النهر الكبير",
                "على قمة الجبل الثلجي"
            ),
            correctIndex = 0,
            explanation = "اصطدمت قدم فلفول بالمفتاح الذهبي بينما كان يحفر بحثًا عن جزرة قرب شجرة البلوط القديمة."
        ),
        QuizQuestion(
            id = 3,
            question = "كيف عبر الأصدقاء الثلاثة النهر الكبير؟",
            options = listOf(
                "سبحوا بسرعة وحدهم",
                "صنعوا قاربًا من الأغصان وأوراق الأشجار وتعاونوا",
                "انتظروا حتى جف النهر"
            ),
            correctIndex = 1,
            explanation = "أحضر بندق الأغصان ورتبتها تمتمة وأحضر فلفول الأوراق لربطها، وتعاونوا معًا رغم الموجة الكبيرة."
        ),
        QuizQuestion(
            id = 4,
            question = "ما كانت إجابة فلفول الصحيحة على لغز الذئب الطيب؟",
            options = listOf(
                "المال",
                "الطعام",
                "الحب"
            ),
            correctIndex = 2,
            explanation = "الحب هو الشيء الذي كلما أعطيناه للآخرين زاد في قلوبنا!"
        ),
        QuizQuestion(
            id = 5,
            question = "ما الكنز الحقيقي الذي وجده الأصدقاء داخل الجبل؟",
            options = listOf(
                "بذور ملونة وكتب وأدوات زراعة لإسعاد الغابة",
                "صناديق من الجزر الذهبي فقط",
                "مجوهرات وأحجار كريمة"
            ),
            correctIndex = 0,
            explanation = "الكنز الحقيقي هو البذور والكتب التي حولت الغابة إلى حديقة خضراء يسعد بها الجميع."
        )
    )

    fun chapterById(id: Int): StoryChapter =
        chapters.firstOrNull { it.id == id } ?: chapters.first()
}
