package com.example.data

object BookData {
    const val BOOK_TITLE = "إستكفي مما تزرع"
    const val AUTHOR_NAME = "الدكتور مالك عبدالرحمن الرميمة"
    const val AUTHOR_PHONE = "771134103"
    const val START_DATE = "الخميس 14 / 7 / 2022م"
    const val BOOK_CONCEPT = "يتحدث الكتاب عن طرق زراعة بعض الأشجار من الخضروات والفواكه المستخدمة في طعامنا اليومي بمساحة صغيرة محيطة ببيتك"

    val chapters: List<BookChapter> = listOf(
        BookChapter(
            pageNumber = 1,
            title = "غلاف الكتاب وفكرة العمل",
            subtitle = "بسم الله الرحمن الرحيم",
            rawContent = """
                بسم الله الرحمن الرحيم
                كتاب: إستكفي مما تزرع
                إعداد وتأليف: الدكتور مالك عبدالرحمن الرميمة
                هاتف: 771134103
                
                فكرة الكتاب:
                يتحدث الكتاب عن طرق زراعة بعض الأشجار من الخضروات والفواكه المستخدمة في طعامنا اليومي بمساحة صغيرة محيطة ببيتك لتحقيق الاكتفاء الذاتي الأسري والغذائي.
                
                البداية كانت يوم الخميس 14 / 7 / 2022م.
            """.trimIndent(),
            isCover = true
        ),
        BookChapter(
            pageNumber = 2,
            title = "الإهداء",
            subtitle = "إلى الوالد الكريم رحمه الله",
            rawContent = """
                ولك يا أبي أهديت ثمار شجرتك الذي زرعتها بكامل حبك وعطفك واسقيتها بماء اهتمامك ورعايتك.
                
                رحمة الله تغشاك
                أسكنك الله الفردوس الأعلى بإذنه
                آمين اللهم آمين
                وسلاماً على المرسلين والحمد لله رب العالمين
                وصلى الله على النبي الأمين وعلى آله وصحبه أجمعين
            """.trimIndent(),
            isDedication = true
        ),
        BookChapter(
            pageNumber = 3,
            title = "فهرس محتويات الكتاب",
            subtitle = "أبواب وفصول الدليل الزراعي",
            rawContent = "الفهرس الرئيسي لموضوعات كتاب إستكفي مما تزرع",
            bulletPoints = listOf(
                "اكتساب مهارة المزارعة (ص 4)",
                "تجهيز المساحات الزراعية (ص 5 - 6)",
                "معرفة الأشجار والثمار المطلوبة (ص 7 - 9)",
                "طرق الزراعة والري (ص 10 - 11)",
                "تنبيه وإرشادات هامة (ص 12)",
                "جني الثمار (ص 13)",
                "الاحتفاظ بالبذور لموسم آخر (ص 14)",
                "الخاتمة والرسالة الوطنية (ص 15)"
            ),
            isIndex = true
        ),
        BookChapter(
            pageNumber = 4,
            title = "إكتساب مهارة المزارعة",
            subtitle = "الخطوة الأولى في طريق الاستكفاء الذاتي",
            rawContent = "لبدء رحلة الاستكفاء الزراعي بنجاح، يجب اكتساب المعرفة والخبرة من مصادرها الأساسية:",
            bulletPoints = listOf(
                "النظر لكتب الزراعة وقراءة المواضيع المحتوية على الثمار والفواكه والأشجار التي تحتاج لها، سيكسبك ذلك ثقافة قيّمة في مشوار استكفائك الزراعي الذاتي.",
                "الجلوس مع المهندسين الزراعيين والاستفادة منهم والعمل تحت إشرافهم شرط أساسي في مسيرتك الزراعية لتجنب الأخطاء الشائعة.",
                "مشورة ذوي الخبرة الزراعية في بعض أمور الزراعة وكذا مواسم الزراعة والفصول الزراعية ثقافة بحد ذاتها في مسيرة الاستكفاء الزراعي الذاتي.",
                "متابعة البرامج التلفزيونية والوسائط الزراعية المتخصصة لاكتساب أحدث أساليب الزراعة المنزلية."
            )
        ),
        BookChapter(
            pageNumber = 5,
            title = "تجهيز المساحات الزراعية (1)",
            subtitle = "استصلاح الأراضي المحيطة بالمنزل",
            rawContent = "استصلاح المساحات التابعة لك والتي بجوار بيتك من خلال الخطوات الأساسية التالية:",
            bulletPoints = listOf(
                "وضع الحوائط باستخدام الشباك الحديدي وإحكام تطويقها.",
                "وضع مدخل ومخرج واحد بإمكانك الدخول متى شئت وإغلاقه متى شئت، وبذا تكون حافظت على زرعك من دخول الحيوانات الأليفة وغيرها.",
                "المحافظة على المساحة الزراعية وحمايتها من التصحر وعوامل التعرية.",
                "وضع التربة الخصبة في المساحة الزراعية وتجهيزها.",
                "وضع مقومات التربة والمحتوية على المعادن والمواد العضوية التي تحتاجها هذه التربة في المرحلة الزراعية."
            )
        ),
        BookChapter(
            pageNumber = 6,
            title = "تجهيز المساحات الزراعية (2)",
            subtitle = "الزراعة في البلكونات وأسطح المنازل",
            rawContent = "استغلال مساحات الشرفات والأسطح لتحقيق إنتاج زراعي وفير:",
            bulletPoints = listOf(
                "وضع الأوعية والأحواض الصالحة للزراعة في بلكونات وأسطح المنزل.",
                "تعبئة الأوعية بالأتربة الخصبة الصالحة للزراعة وتوفير التصريف المناسب للمياه.",
                "وضع العناصر والمعادن والمغذيات التي تحتاجها هذه التربة لعملية الإخصاب الزراعي والنمو الصحي.",
                "يُفضل استشارة مهندس زراعي من ناحية تحديد التربة المناسبة والمواد العضوية الجيدة لهذه التربة أو العمل تحت إشرافه المباشر."
            )
        ),
        BookChapter(
            pageNumber = 7,
            title = "معرفة الأشجار والثمار المطلوبة (1)",
            subtitle = "دليل الخضروات والأعشاب الأساسية",
            rawContent = "إن معظم ما نحتاجه من الأشجار من فواكه وثمار وخضروات لنزرعها ونستكفي منها كالآتي:",
            bulletPoints = listOf(
                "زراعة الطماط (الطماطم)",
                "زراعة البطاط (البطاطس)",
                "زراعة الكبزرة (الكزبرة)",
                "زراعة البغدونس (البقدونس)",
                "زراعة شجرة الحلقة (الحلبة الخضراء)",
                "زراعة البقل (الكراث والورقيات)",
                "زراعة الثوم",
                "زراعة الجرجير",
                "زراعة الفول",
                "زراعة الفاصوليا والبازيليا",
                "زراعة العثرب (نبات بري يمني علاجي)",
                "زراعة الدبأ البلدي والخارجي (القرع والكوسة الكبيرة)",
                "زراعة الخس",
                "زراعة البن (البن اليمني الأصيل)"
            )
        ),
        BookChapter(
            pageNumber = 8,
            title = "معرفة الأشجار والثمار المطلوبة (2)",
            subtitle = "دليل التوابل والفواكه المنزلية",
            rawContent = "استكمال قائمة المحاصيل والأشجار المثمرة الصالحة للزراعة:",
            bulletPoints = listOf(
                "زراعة الجلجل (السمسم)",
                "زراعة حبة السوداء (حبة البركة)",
                "زراعة الحلبة",
                "زراعة البصل",
                "زراعة البسباس بأنواعه (الفلفل الحار والبارد)",
                "زراعة النعظة (نبات عطري يمني)",
                "زراعة الشاهي (الشاي الأخضر والأسود)",
                "زراعة النعناع بأنواعه (البلدي، المغربي، الحساوي)",
                "زراعة الباذنجان",
                "زراعة الحبحب (البطيخ)",
                "زراعة الشمام (القاوون)",
                "زراعة الفرسك (الخوخ البلدي)",
                "زراعة المنجا (المانجو)",
                "زراعة الرمان",
                "زراعة البلس (التين / التين الشوكي)",
                "زراعة الليم (الليمون الحامض)",
                "زراعة التفاح",
                "زراعة المشمش",
                "زراعة العنبشام (البابايا / الفاكهة الاستوائية)",
                "زراعة النخل (نخيل التمور)"
            )
        ),
        BookChapter(
            pageNumber = 9,
            title = "معرفة الأشجار والثمار المطلوبة (3)",
            subtitle = "المحاصيل الحقلية والبقوليات والخضار",
            rawContent = "بقية أصناف المحاصيل الشائعة للاكتفاء المنزلي والمحيطي:",
            bulletPoints = listOf(
                "زراعة الملوخية",
                "زراعة الدخن والذرة (البيضاء والصفراء)",
                "زراعة البسول الهندي",
                "زراعة الضدح (نبات ورقي يمني شهير)",
                "زراعة الروما",
                "زراعة شجرة الملوك",
                "زراعة عبادة الشمس (دوار الشمس)",
                "زراعة بعض الرياحين والزهور العطرية",
                "زراعة الشمار (الحبة الحلوة)",
                "زراعة العدس بأنواعه",
                "زراعة الدجر (اللوبيا / الفاصوليا العين السوداء)",
                "زراعة العنب بمختلف أصنافه",
                "زراعة الليمون",
                "زراعة الموز",
                "زراعة الشذاب (نبات عطري طبيعي)",
                "زراعة الجزر",
                "زراعة الخيار",
                "زراعة البسباس البيبر (الفلفل الحلو الرومي)",
                "زراعة البامية",
                "زراعة الكوسة",
                "زراعة الحمص"
            )
        ),
        BookChapter(
            pageNumber = 10,
            title = "طرق الزراعة وتوزيع التربة",
            subtitle = "التقسيم الهندسي للأحواض والبذور ومصدات الرياح",
            rawContent = "هناك بعض الطرق المستخدمة في زراعة وري الأشجار في محيطنا المعيشي وللاستفادة القصوى من مياه الأمطار:",
            bulletPoints = listOf(
                "تقسيم التربة إلى أحواض صغيرة وزرع كل صنف في حوض مستقل لتسهيل العناية والري.",
                "عمل أحواض مائية دائرية للأشجار الكبيرة لحبس الرطوبة والمياه حول الجذور.",
                "البذور الصغيرة عند وضعها في التربة يجب أن تكون قريبة من السطح لضمان إنباتها السريع.",
                "البذور الكبيرة لا بأس أن تنغمس نوعاً ما في عمق التربة لتثبيت جذورها القوية.",
                "الأشجار المقاومة للريح توضع كغطاء ومصدات لحماية الأشجار الحساسة والشتلات الضعيفة.",
                "الأشجار المتسلقة توضع بالقرب من الشبوكات الحديدية ويتم تثبيتها فيما بعد على الشبوكات الحديدية لتمتد وتنمو عمودياً."
            )
        ),
        BookChapter(
            pageNumber = 11,
            title = "طرق الري والتسميد",
            subtitle = "الدعائم وجداول الري بالتنقيط والجالون",
            rawContent = "العناية بنمو الثمار وطرق الري الفعالة المتبعة في بيئتنا:",
            bulletPoints = listOf(
                "الأشجار ذات الثمار الثقيلة والغصون الصغيرة يتم وضع دعائم وحبال لتستند عليها بعد طلوعها وحمايتها من الانكسار.",
                "وضع بعض الأسمدة ومنها السماد الأبيض قبل هطول المطر مباشرة أو قبل الري لتمتصه التربة بفاعلية.",
                "الري في مواسم هطول الأمطار: وفيه تكثر الزراعة واستغلال مياه الغيث.",
                "الري كل ثلاث أيام مرة بواسطة جالون ووعاء صغير للأخذ من الجالون.",
                "الري كل أسبوع مرة بواسطة جالون ووعاء صغير للأخذ من الجالون (للأشجار المتحملة للجفاف).",
                "الري كل يوم مرة بواسطة جالون ووعاء صغير للأخذ من الجالون (للورقيات والخضار الحساسة).",
                "الري بالتنقيط بواسطة أنابيب موصلة بخزان ماء صغير للري وقت الاحتياج وهو الأوفر والأكثر كفاءة."
            )
        ),
        BookChapter(
            pageNumber = 12,
            title = "تنبيه زراعي هام جداً",
            subtitle = "حماية المحصول ومنع تصحر التربة",
            rawContent = "إرشادات وقائية حاسمة لسلامة التربة والمحاصيل:",
            importantNotice = "من الضروري جداً عدم دخول المساحات الزراعية أثناء وبعد هطول الأمطار، وأيضاً أثناء فترة نمو الأشجار، حفاظاً على طلوع المحصول وسلامة البادرات، ومنعاً من تصحر التربة الزراعية وانضغاطها وفقدان مساميتها وخصوبتها."
        ),
        BookChapter(
            pageNumber = 13,
            title = "جني الثمار وحصاد المحصول",
            subtitle = "طرق القطف وأدوات الحصاد",
            rawContent = "تنقسم طرق جني وحصاد الثمار إلى أربعة أنواع رئيسية:",
            bulletPoints = listOf(
                "ثمار تُجنى مرة واحدة مع أشجارها وجذورها (مثل البصل والثوم والفجل والجزر).",
                "ثمار تُجنى مع بقاء شجرتها لحصاد آخر أو لفترة انتهاء موسمها (مثل الطماطم والخيار والباذنجان والبامية).",
                "أشجار دائمة تُجنى ثمارها وتبقى الشجرة بكامل صحتها وقوتها (مثل الرمان والتين والليمون والنخيل والموز).",
                "أشجار تُجنى ثمارها مع استصلاح الأغصان والجذوع والتقليم لتنتج وتزهر مرة أخرى (مثل العنب والتوت).",
                "أدوات جني الثمار المستحسنة: مقص التقليم الحاد لتجنب تجريح الأغصان، وحامل ثمار (عبارة عن وعاء أو كيس قماشي نظيف) توضع فيه الثمار المقطوفة بعناية."
            )
        ),
        BookChapter(
            pageNumber = 14,
            title = "الاحتفاظ بالبذور لموسم آخر",
            subtitle = "أسرار حفظ واستدامة البذور والشتلات",
            rawContent = "ما كان يفعله المزارعون الحكماء في محيطنا البيئي هو إبقاء القليل من المحصول كبذور لموسم آخر بالإضافة إلى أخذ بعض القلاع والشتلات من أماكن أخرى ووضعها في مساحاتهم الزراعية.",
            bulletPoints = listOf(
                "وضع البذور في أغلفة محكمة الإغلاق خالية تماماً من الرطوبة.",
                "وضع البذور في مكان آمن ومرتفع بعيداً عن أيدي الأطفال والحيوانات.",
                "وضع صندوق مكيّف أو خزانة جافة ومعتدلة الحرارة لحفظ البذور.",
                "إضافة بعض المواد الطبيعية أو المبيدات الوقائية للبذور لتحسينها زراعياً وحمايتها من السوس والآفات.",
                "تعريض البذور التي تحتاج لأشعة الشمس للشمس المباشرة لتجفيفها جيداً قبل التخزين."
            )
        ),
        BookChapter(
            pageNumber = 15,
            title = "الخاتمة والرسالة الوطنية",
            subtitle = "بسم الله الرحمن الرحيم - نداء الاكتفاء الذاتي",
            rawContent = """
                بسم الله الرحمن الرحيم
                الحمد لله رب العالمين والصلاة والسلام على نبينا محمد
                
                وبعد:
                
                • أمة لا تزرع كيف لها أن تحصد
                • أمة تعيش على الاستيراد من الخارج كيف لها أن تنهض وتقاوم الفقر والجوع
                • أمة تأكل من أيادي غيرها كيف لها أن تأمن مكرهم
                • أمة تفقر لتغني غيرها كيف لها أن تغني نفسها
                
                وصلى الله على النبي الأمين وعلى آله وصحبه أجمعين.
                
                تم بحمد الله
                تم إنهاء الكتاب في يوم الخميس 14 / 7 / 2022م
            """.trimIndent(),
            isConclusion = true
        )
    )

    // Complete index of 55 crops and plants explicitly mentioned across pages 7, 8, 9
    val plantsList: List<PlantItem> = listOf(
        PlantItem(
            id = "tomato",
            name = "زراعة الطماط (الطماطم)",
            bookPage = 7,
            category = PlantCategory.VEGETABLES,
            description = "من أهم الخضروات اليومية، تزرع في أحواض أو أوعية مشمسة وتتطلب رياً منتظماً ودعائم خشبية.",
            plantingDepth = "قريبة من السطح (0.5 سم)",
            spaceNeeded = "أحواض صغيرة أو أوعية شرفات",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "تُجنى مع بقاء شجرتها لحصاد آخر خلال الموسم",
            seedPreservationTip = "استخراج بذور الطماطم الناضجة، غسلها، وتجفيفها بالشمس قبل تخزينها بغلاف جاف."
        ),
        PlantItem(
            id = "potato",
            name = "زراعة البطاط (البطاطس)",
            bookPage = 7,
            category = PlantCategory.VEGETABLES,
            description = "محصول درني أساسي يحتاج إلى تربة خصبة خفيفة عميقة وجيدة التهوية مع التغطية بالتراب المستمر.",
            plantingDepth = "منغمسة في التربة (10-15 سم)",
            spaceNeeded = "أحواض أرضية أو أكياس زراعية عميقة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "تُجنى مرة واحدة مع الشجرة والدرنات",
            seedPreservationTip = "الاحتفاظ بالدرنات الصغيرة السليمة ذات العيون البارزة في مكان مظلم وجاف لموسم قادم."
        ),
        PlantItem(
            id = "coriander",
            name = "زراعة الكبزرة (الكزبرة)",
            bookPage = 7,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات ورقي عطري سريع النمو وسهل الزراعة في البلكونات والحدائق المنزلية.",
            plantingDepth = "قريبة جداً من السطح مع رش طبقة تربة خفيفة",
            spaceNeeded = "أوعية بلكونات أو أحواض صغيرة",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قص الأوراق مع بقاء الجذور للنمو المتكرر",
            seedPreservationTip = "ترك النبات حتى يزهر ويكون بذور كروية، ثم قطفها وتجفيفها بالشمس."
        ),
        PlantItem(
            id = "parsley",
            name = "زراعة البغدونس (البقدونس)",
            bookPage = 7,
            category = PlantCategory.HERBS_GREENS,
            description = "ورقيات خضراء غنية بالفيتامينات والمعادن، تزرع في كل الأوقات وتستمر بالإنتاج مع الحش المنتظم.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أوعية بلكونة وأحواض منزلية",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "حش الأوراق المستمر وتبقى الشجيرة حية",
            seedPreservationTip = "جمع بذور السنابل الزهرية وتجفيفها وحفظها في علب مغلقة."
        ),
        PlantItem(
            id = "halqah",
            name = "زراعة شجرة الحلقة (الحلبة الخضراء)",
            bookPage = 7,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات ورقي يمني تقليدي غني بالفوائد الصحية، يستخدم كطعام يومي وورقيات طازجة.",
            plantingDepth = "سطحية خفيفة",
            spaceNeeded = "أحواض صغيرة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "حش الورقيات أو قطفها كاملة",
            seedPreservationTip = "حفظ بذور الحلبة الجافة في أكياس قماشية جافة بعيدة عن الرطوبة."
        ),
        PlantItem(
            id = "baql",
            name = "زراعة البقل (الكراث والورقيات)",
            bookPage = 7,
            category = PlantCategory.HERBS_GREENS,
            description = "من أهم الورقيات في المائدة اليومية، دائم النمو وسريع التجدد بعد كل قطفة.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أحواض مقسمة أو أوعية",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قص مستمر فوق سطح التربة وينمو مجدداً",
            seedPreservationTip = "جمع بذور الأزهار السوداء وتجفيفها وحفظها بعيداً عن أيدي الأطفال."
        ),
        PlantItem(
            id = "garlic",
            name = "زراعة الثوم",
            bookPage = 7,
            category = PlantCategory.VEGETABLES,
            description = "زراعة فصوص الثوم مباشرة في التربة الخصبة، مقاوم للآفات ومحصول رئيسي لا غنى عنه.",
            plantingDepth = "منغمسة في التربة (3-5 سم)",
            spaceNeeded = "أحواض مقسمة ومسطحة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "تُجنى مرة واحدة عند اصفرار الأوراق وجفافها",
            seedPreservationTip = "تعليق رؤوس الثوم الجافة في مكان مهوى ومظلل لاستخدام فصوصها كبذور."
        ),
        PlantItem(
            id = "arugula",
            name = "زراعة الجرجير",
            bookPage = 7,
            category = PlantCategory.HERBS_GREENS,
            description = "ورقيات سريعة الإنبات والنمو، تزرع في الشرفات والحدائق المنزلية على مدار السنة.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أوعية بلاستيكية أو أحواض منزلية",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قص الأوراق وتعاود النمو عدة مرات",
            seedPreservationTip = "جمع القرون البذرية وتفريغ البذور الدقيقة في مغلف ورقي جاف."
        ),
        PlantItem(
            id = "fava_beans",
            name = "زراعة الفول",
            bookPage = 7,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "بقوليات غنية بالبروتين وتثبت النيتروجين في التربة لتحسين خصوبتها.",
            plantingDepth = "منغمسة في التربة (3-4 سم)",
            spaceNeeded = "أحواض مربعة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "قطف القرون الخضراء أو تركها لتجف",
            seedPreservationTip = "ترك أفضل القرون على الشجرة حتى تجف تماماً ثم حفظ حبوب الفول الجافة."
        ),
        PlantItem(
            id = "green_beans",
            name = "زراعة الفاصوليا والبازيليا",
            bookPage = 7,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "محاصيل قرنية لذيذة ومتسلقة أو شجيرية، تنتج قروناً وفيرة في المساحات المحيطة بالمنزل.",
            plantingDepth = "منغمسة (2-3 سم)",
            spaceNeeded = "بالقرب من الشبوكات الحديدية للتسلق",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = true,
            harvestType = "قطف دوري للقرون مع استمرار الشتلة في الإزهار",
            seedPreservationTip = "تجفيف القر الناضجة تحت الشمس وتخزين الحبوب مع القليل من المادة الحافظة الطبيعية."
        ),
        PlantItem(
            id = "athrab",
            name = "زراعة العثرب",
            bookPage = 7,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات شجيري يمني شهير بأوراقه الحامضة ذات الفوائد الطبية ومقاومته للجفاف.",
            plantingDepth = "عقل زراعية أو بذور في تربة خصبة",
            spaceNeeded = "أحواض محيطة أو مصدات رياح",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الأوراق الغضة والشجيرة دائمة",
            seedPreservationTip = "أخذ قلاع (عُقل) وتجذيرها أو جمع بذورها المجففة."
        ),
        PlantItem(
            id = "pumpkin",
            name = "زراعة الدبأ البلدي والخارجي",
            bookPage = 7,
            category = PlantCategory.VEGETABLES,
            description = "نبات قرعي زاحف أو متسلق ينتج ثماراً كبيرة ومغذية، ممتاز للمساحات الواسعة أو الشبوك.",
            plantingDepth = "منغمسة في التربة (3 سم)",
            spaceNeeded = "مساحات أرضية أو تسلق على السياج",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = true,
            harvestType = "قطف الثمار الناضجة مع بقاء الفروع حتى نهاية الموسم",
            seedPreservationTip = "استخراج لب البذور الكبيرة، تنظيفها وغسلها، وتجفيفها تحت أشعة الشمس."
        ),
        PlantItem(
            id = "lettuce",
            name = "زراعة الخس",
            bookPage = 7,
            category = PlantCategory.VEGETABLES,
            description = "خضار ورقي رائع للسلطات، يفضل الجو المعتدل والتربة الرطبة الغنية بالعناصر العضوية.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أحواض مقسمة أو أوعية البلكونة",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قص الأوراق الخارجية أو قلع الرأس كاملاً",
            seedPreservationTip = "ترك النبات يستطيل ويزهر، ثم جمع البذور بعد نضجها وتجفيفها."
        ),
        PlantItem(
            id = "coffee",
            name = "زراعة البن (البن اليمني)",
            bookPage = 7,
            category = PlantCategory.FRUITS_TREES,
            description = "شجرة البن اليمني العريقة، شجرة دائمة الخضرة تنتج كرزات البن الفاخرة، تحتاج لأحواض مائية وعناية.",
            plantingDepth = "شتلات أو بذور في تربة عميقة جيدة الصرف",
            spaceNeeded = "أحواض مائية دائرية للأشجار",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = true,
            climbing = false,
            harvestType = "شجرة دائمة تجنى ثمارها وتبقى الشجرة بكامل صحتها",
            seedPreservationTip = "تجفيف حبات البن الحمراء المقطوفة بالظل والشمس لإعادة زراعتها كشتلات."
        ),
        PlantItem(
            id = "sesame",
            name = "زراعة الجلجل (السمسم)",
            bookPage = 8,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "محصول زيتي ممتاز، ينتج قروناً ممتلئة ببذور السمسم الذهبية المفيدة جداً للصحة والطبخ.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أحواض حقلية صغيرة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "حصاد كامل السنابل عند اصفرارها ووضعها لتجف",
            seedPreservationTip = "قلب حزم السمسم وهزها لتساقط البذور، ثم حفظها في علب محكمة ضد الرطوبة."
        ),
        PlantItem(
            id = "black_seed",
            name = "زراعة حب السوداء (حبة البركة)",
            bookPage = 8,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "نبات طبي عظيم الفائدة، ينتج أزهاراً بيضاء وزرقاء تتحول إلى كبسولات بذور سوداء عطرية.",
            plantingDepth = "قريبة من السطح خفيفة",
            spaceNeeded = "أحواض صغيرة مشمسة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الكبسولات الجافة واستخراج البذور",
            seedPreservationTip = "حفظ الحبة السوداء في أكياس قماشية أو زجاجية خالية من الرطوبة."
        ),
        PlantItem(
            id = "fenugreek",
            name = "زراعة الحلبة",
            bookPage = 8,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "محصول تقليدي ذو أهمية غذائية وطبية بالغة في اليمن، تستخدم أوراقه وحبوبه.",
            plantingDepth = "سطحية (1-2 سم)",
            spaceNeeded = "أحواض مقسمة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "حصاد القرون بعد جفافها واصفرار العيدان",
            seedPreservationTip = "فصل البذور عن القرون وتشميسها وحفظها في صندوق مكيّف وجاف."
        ),
        PlantItem(
            id = "onion",
            name = "زراعة البصل",
            bookPage = 8,
            category = PlantCategory.VEGETABLES,
            description = "ركيزة المطبخ اليومي، يزرع من الشتلات أو البصيلات الصغيرة في تربة خصبة مهواة.",
            plantingDepth = "منغمسة قليلاً (2-3 سم)",
            spaceNeeded = "أحواض مقسمة منتظمة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "تُجنى مرة واحدة مع قلع الرؤوس عند جفاف العروق",
            seedPreservationTip = "ترك بعض البصل ليزهر وينتج قناديل البذور السوداء، أو حفظ البصيلات الصغيرة."
        ),
        PlantItem(
            id = "hot_pepper",
            name = "زراعة البسباس بأنواعه (الفلفل الحار)",
            bookPage = 8,
            category = PlantCategory.VEGETABLES,
            description = "شجيرات البسباس اليمني الحار بمختلف أشكاله وألوانه، غزيرة الإنتاج وطويلة البقاء.",
            plantingDepth = "قريبة من السطح (0.5 سم)",
            spaceNeeded = "أحواض وأوعية بلكونات",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "قطف الثمار مع بقاء الشجرة لعدة مواسم",
            seedPreservationTip = "تجفيف قرون البسباس الحمراء تماماً في الشمس واستخراج البذور."
        ),
        PlantItem(
            id = "naadha",
            name = "زراعة النعظة",
            bookPage = 8,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات عشبي عطري يمني معروف بنكهته المميزة في الأكلات التقليدية والشاي.",
            plantingDepth = "قريبة من السطح أو بالعُقل",
            spaceNeeded = "أوعية أو أحواض منزلية",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قص الأغصان العطرية وتتجدد تلقائياً",
            seedPreservationTip = "أخذ قلاع وعُقل خضراء للزراعة أو تجفيف البذور."
        ),
        PlantItem(
            id = "tea_plant",
            name = "زراعة الشاهي",
            bookPage = 8,
            category = PlantCategory.SPECIAL_PLANTS,
            description = "شجيرة الشاي، تقطف أوراقها الفتية العلوية لتجفيفها وإعداد مشروب الشاي الطازج.",
            plantingDepth = "شتلات في تربة حمضية خصبة",
            spaceNeeded = "أحواض حديقة مخصصة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "شجرة دائمة تقطف قمم الأوراق وتستمر بالنمو",
            seedPreservationTip = "التكاثر بالعُقل الطرفية أو بذور الشاي الزيتية."
        ),
        PlantItem(
            id = "mint",
            name = "زراعة النعناع بأنواعه",
            bookPage = 8,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات عطري لا غنى عنه، ينتشر سريعاً عبر الجذور والسيقان الممتدة في الأوعية والحدائق.",
            plantingDepth = "أفقي سطحي بالسيقان أو البذور",
            spaceNeeded = "أوعية بلكونات وأحواض رطبة",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قص متواصل للأوراق والأغصان وينمو بكثافة أكبر",
            seedPreservationTip = "التكاثر عن طريق أخذ عُقل وجذور ونقلها لأحواض جديدة."
        ),
        PlantItem(
            id = "eggplant",
            name = "زراعة الباذنجان",
            bookPage = 8,
            category = PlantCategory.VEGETABLES,
            description = "نبات شجيري ينتج ثماراً داكنة غنية بالحديد، يحتاج لأشعة شمس مباشرة وحماية من الرياح.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أحواض حديقة أو أوعية كبيرة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "قطف الثمار الناضجة مع استمرار الإزهار والإنتاج",
            seedPreservationTip = "ترك ثمرة باذنجان تنضج حتى اللون البني المصفر واستخراج البذور وغسلها."
        ),
        PlantItem(
            id = "watermelon",
            name = "زراعة الحبحب (البطيخ)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "محصول صيفي فاكهي منعش، يحتاج لمساحة ممتدة وتربة خصبة وري متوازن.",
            plantingDepth = "منغمسة في التربة (2-3 سم)",
            spaceNeeded = "مساحات أرضية مفتوحة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الثمار عند جفاف المحلاق القريب من عنق الثمرة",
            seedPreservationTip = "استخراج البذور السوداء من حبحب ناضج وتجفيفها بالشمس جيداً."
        ),
        PlantItem(
            id = "melon",
            name = "زراعة الشمام (القاوون)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "فاكهة سكرية عطرية تنمو على عروش زاحفة، تحتاج لتربة غنية وشمس دافئة.",
            plantingDepth = "منغمسة (2 سم)",
            spaceNeeded = "أحواض أرضية واسعة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الثمار عند انبعاث الرائحة الزكية وانفصال العنق بسهولة",
            seedPreservationTip = "غسل البذور من اللب وتجفيفها على أقمشة قطنية وتخزينها."
        ),
        PlantItem(
            id = "peach",
            name = "زراعة الفرسك (الخوخ البلدي)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "أشجار الفرسك اليمني الشهير بنكهته السكرية المميزة، شجرة متساقطة الأوراق متوسطة الحجم.",
            plantingDepth = "شتلات أو نوى في أحواض عميقة",
            spaceNeeded = "أحواض مائية للأشجار الكبيرة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = true,
            climbing = false,
            harvestType = "شجرة دائمة تثمر سنوياً مع تقليم الأغصان",
            seedPreservationTip = "كسر النواة الصلبة واستخراج البذرة أو زراعة شتلات مطعمة."
        ),
        PlantItem(
            id = "mango",
            name = "زراعة المنجا (المانجو)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "ملكة الفواكه الاستوائية، أشجار كبيرة وارفة الظلال تنتج ثماراً عصيرية فاخرة.",
            plantingDepth = "شتلات مجهزة في حفر عميقة غنية بالسماد",
            spaceNeeded = "أحواض مائية كبيرة ومساحة واسعة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = true,
            climbing = false,
            harvestType = "شجرة دائمة تجنى ثمارها سنوياً وتبقى الشجرة قوية",
            seedPreservationTip = "استخراج جنين بذرة المانجو وزراعته رطباً في أكياس تشتيل."
        ),
        PlantItem(
            id = "pomegranate",
            name = "زراعة الرمان",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "شجرة الرمان المباركة، تتحمل الظروف المناخية المختلفة وتنتج ثماراً ياقوتية لذيذة ومفيدة.",
            plantingDepth = "عُقل أو شتلات في أحواض مائية",
            spaceNeeded = "أحواض مائية للأشجار",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "شجرة دائمة تجنى ثمارها وتبقى الشجرة بكامل صحتها",
            seedPreservationTip = "التكاثر بالعُقل الخشبية في نهاية الشتاء هو الأفضل والأسرع."
        ),
        PlantItem(
            id = "fig",
            name = "زراعة البلس (التين / التين الشوكي)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "من أقدم وأبرك الأشجار، عالية الإنتاج ومقاومة جداً للجفاف وقليلة التكلفة.",
            plantingDepth = "عُقل خشبية أو ألواح في تربة جيدة",
            spaceNeeded = "أحواض حديقة أو على أطراف الأرض كمصدات",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "شجرة دائمة تجنى ثمارها مع تقليم خفيف للأغصان",
            seedPreservationTip = "أخذ عُقل وقلاع من الأشجار الممتازة وغرسها مباشرة."
        ),
        PlantItem(
            id = "lime",
            name = "زراعة الليم (الليمون الحامض الصغير)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "شجيرة حمضيات دائمة الخضرة ومستمرة الإثمار، ضرورية لكل منزل لاستعمالها اليومي.",
            plantingDepth = "شتلات في تربة مسمدة",
            spaceNeeded = "أحواض مائية أو أوعية كبيرة في الأسطح",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "شجرة دائمة تجنى ثمارها على مدار العام",
            seedPreservationTip = "زراعة البذور الطازجة فور استخراجها أو التطعيم على أصول مقاومة."
        ),
        PlantItem(
            id = "apple",
            name = "زراعة التفاح",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "أشجار التفاح المعتدل والبلدي، تتطلب شتاءً معتدل البرودة وتقليماً سنوياً للأغصان.",
            plantingDepth = "شتلات مطعمة في حفر مسمدة بالسماد الأبيض والعضوي",
            spaceNeeded = "أحواض مائية للأشجار الكبيرة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = true,
            climbing = false,
            harvestType = "شجرة دائمة مع استصلاح الأغصان بالتقليم السنوي",
            seedPreservationTip = "الاعتماد على التطعيم والشتلات المعتمدة لضمان جودة الثمار."
        ),
        PlantItem(
            id = "apricot",
            name = "زراعة المشمش",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "شجرة مثمرة مبكرة الإنتاج بأزهارها الجميلة وثمارها الذهبية الشهية.",
            plantingDepth = "شتلات في أحواض عميقة",
            spaceNeeded = "أحواض مائية دائرية",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = true,
            climbing = false,
            harvestType = "شجرة دائمة تثمر في أوائل الصيف",
            seedPreservationTip = "تطعيم الشتلات على أصول لوزية أو مشمش بري."
        ),
        PlantItem(
            id = "anbsham",
            name = "زراعة العنبشام (البابايا / الفاكهة الاستوائية)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "شجرة سريعة النمو تثمر على جذعها القائم عناقيد من الثمار اللذيذة الشبيهة بالشمام.",
            plantingDepth = "قريبة من السطح للبذور أو شتلات",
            spaceNeeded = "أحواض مائية مشمسة ومحمية من الرياح",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "تثمر باستمرار على الجذع الرئيسي",
            seedPreservationTip = "غسل البذور الجيلاتينية السوداء وتجفيفها بالظل ثم حفظها."
        ),
        PlantItem(
            id = "palm",
            name = "زراعة النخل (نخيل التمور)",
            bookPage = 8,
            category = PlantCategory.FRUITS_TREES,
            description = "شجرة مباركة تتحمل أقسى الظروف وتنتج التمور الغذائية المتكاملة لسنوات طويلة.",
            plantingDepth = "فسائل (قلاع) تغرس بعمق مناسب في حوض مائي",
            spaceNeeded = "أحواض مائية دائرية كبيرة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "شجرة معمرة دائمة تجنى عذوقها سنوياً",
            seedPreservationTip = "فصل الفسائل الصغيرة (القلاع) من الشجرة الأم وغرسها في مساحات جديدة."
        ),
        PlantItem(
            id = "molokhia",
            name = "زراعة الملوخية",
            bookPage = 9,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات ورقي صيفي عالي القيمة الغذائية، سريع النمو وينتج عدة حشات وفيرة.",
            plantingDepth = "قريبة جداً من السطح (بذور ناعمة)",
            spaceNeeded = "أحواض مقسمة أو أوعية مسطحة",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "حش السيقان لعدة مرات وتتفرع وتنمو من جديد",
            seedPreservationTip = "ترك بعض النباتات لتكوين قرون البذور وتجفيفها بالشمس وحفظها."
        ),
        PlantItem(
            id = "sorghum_millet",
            name = "زراعة الدخن والذرة",
            bookPage = 9,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "محاصيل حبوب يمنية أصيلة، تشكل عماد الأمن الغذائي وتتحمل الجفاف وتنتج حبوباً وأعلافاً.",
            plantingDepth = "منغمسة في التربة (2-4 سم)",
            spaceNeeded = "أحواض حقلية ومساحات واسعة",
            wateringRule = WateringRule.RAIN_SEASON,
            supportNeeded = false,
            climbing = false,
            harvestType = "حصاد السنابل والعذوق عند النضج وجفاف النبات",
            seedPreservationTip = "انتقاء أجود السنابل الممتلئة وربطها وتعليقها كبذور للموسم القادم."
        ),
        PlantItem(
            id = "dhadh",
            name = "زراعة الضدح",
            bookPage = 9,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات ورقي بري يمني يؤكل طازجاً أو مطبوخاً وله فوائد صحية وتراثية كبيرة.",
            plantingDepth = "سطحية خفيفة",
            spaceNeeded = "أحواض صغيرة أو بين الأشجار",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الأوراق والقمم النامية باستمرار",
            seedPreservationTip = "جمع البذور الدقيقة بعد جفاف الأزهار وحفظها ضد الرطوبة."
        ),
        PlantItem(
            id = "sunflower",
            name = "زراعة عبادة الشمس (دوار الشمس)",
            bookPage = 9,
            category = PlantCategory.SPECIAL_PLANTS,
            description = "نبات بهيج ذو قرص زهري ذهبي كبير ينتج بذوراً زيتية غنية ويجذب الملقحات للحديقة.",
            plantingDepth = "منغمسة في التربة (2-3 سم)",
            spaceNeeded = "أحواض جانبية أو كمصدات رياح خفيفة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "قطع القرص الزهري بعد جفافه واصفرار ظهر الزهرة",
            seedPreservationTip = "فرك القرص لإخراج البذور وتجفيفها في الشمس وحفظها."
        ),
        PlantItem(
            id = "basil_aromatics",
            name = "زراعة الرياحين والنباتات العطرية",
            bookPage = 9,
            category = PlantCategory.SPECIAL_PLANTS,
            description = "نباتات الريحان والفل والورد العطري تملأ البيت شذاً وجمالاً وتطرد الحشرات الضارة.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أوعية شرفات وبلكونات وأحواض زينة",
            wateringRule = WateringRule.DAILY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الأغصان المزهرة والشجيرة دائمة الخضرة",
            seedPreservationTip = "جمع البذور السوداء الدقيقة من السنابل الجافة وتخزينها في علب زجاجية."
        ),
        PlantItem(
            id = "fennel",
            name = "زراعة الشمار (الحبة الحلوة)",
            bookPage = 9,
            category = PlantCategory.HERBS_GREENS,
            description = "نبات عشبي عطري يشبه الشبت وله رائحة يانسونية طيبة، تستخدم أوراقه وبذوره كدواء وطعام.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أحواض مشمسة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الأوراق خضراء وجمع البذور بعد النضج",
            seedPreservationTip = "حصاد المظلات الزهرية الجافة وهزها لجمع بذور الشمار وتشميسها."
        ),
        PlantItem(
            id = "lentils",
            name = "زراعة العدس",
            bookPage = 9,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "بقوليات مهمة جداً ومغذية، تزرع في الأراضي الزراعية والمساحات المنزلية بسهولة.",
            plantingDepth = "منغمسة (2-3 سم)",
            spaceNeeded = "أحواض مقسمة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "حصاد كامل النبات عند اصفرار القرون وجفافها",
            seedPreservationTip = "دراسة القرون واستخراج حبوب العدس وتخزينها مع رماد طبيعي أو حافظ."
        ),
        PlantItem(
            id = "cowpea",
            name = "زراعة الدجر (اللوبيا البلدية)",
            bookPage = 9,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "محصول يمني عالي التحمل للجفاف، يؤكل كقرون خضراء أو حبوب جافة غنية بالبروتين.",
            plantingDepth = "منغمسة (2-3 سم)",
            spaceNeeded = "أحواض بجانب السياج أو مساحات مفتوحة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = true,
            harvestType = "قطف مستمر للقرون الخضراء أو جني الحبوب الجافة",
            seedPreservationTip = "ترك أفضل القرون لتجف بالشجرة ثم فركها وتخزين حبوب الدجر بعيداً عن الرطوبة."
        ),
        PlantItem(
            id = "grapes",
            name = "زراعة العنب (الأعناب اليمنية)",
            bookPage = 9,
            category = PlantCategory.FRUITS_TREES,
            description = "شجرة العنب الكريمة (الرازقي، العاصمي، الأسود)، تعرش على الشبوكات والتعريشات المنزلية.",
            plantingDepth = "عُقل خشبية مجذرة في تربة جيدة الصرف",
            spaceNeeded = "بالقرب من الشبوكات الحديدية والعرائش",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = true,
            climbing = true,
            harvestType = "شجرة معمرة تجنى عناقيدها مع استصلاح الأغصان بالتقليم الشتوي",
            seedPreservationTip = "أخذ عُقل شتوية سليمة (قلاع) من أشجار منتخبة لغرسها في الربيع."
        ),
        PlantItem(
            id = "lemon_tree",
            name = "زراعة الليمون",
            bookPage = 9,
            category = PlantCategory.FRUITS_TREES,
            description = "أشجار الليمون الكبيرة دائمة الخضرة، ثمارها وفيرة وغنية بفيتامين ج وتضفي انتعاشاً على الحديقة.",
            plantingDepth = "شتلات في أحواض مائية دائرية مسمدة",
            spaceNeeded = "أحواض مائية للأشجار الكبيرة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "شجرة دائمة تقطف ثمارها الصفراء الناضجة على فترات",
            seedPreservationTip = "التطعيم على أصول مقاومة للأمراض لضمان قوة الشجرة."
        ),
        PlantItem(
            id = "banana",
            name = "زراعة الموز",
            bookPage = 9,
            category = PlantCategory.FRUITS_TREES,
            description = "نبات عشبي عملاق يحب الرطوبة والحرارة والدبال العضوي، ينتج سباطات موز لذيذة.",
            plantingDepth = "خلفات وفسائل مأخوذة من جوار الأم",
            spaceNeeded = "أحواض مائية غنية بالسماد العضوي ومحمية من الرياح",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "قطع السباطة كاملة ثم قص الشجرة الأم لتنمو الخلفات بجوارها",
            seedPreservationTip = "فصل الخلفات الجانبية القوية (الفسائل) وإعادة زراعتها."
        ),
        PlantItem(
            id = "rue",
            name = "زراعة الشذاب",
            bookPage = 9,
            category = PlantCategory.SPECIAL_PLANTS,
            description = "نبات عشبي عطري معمر برائحته النفاذة المميزة وفوائده الطبية الشعبية المعروفة.",
            plantingDepth = "قريبة من السطح أو بالعُقل",
            spaceNeeded = "أحواض صغيرة وأوعية حديقة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "قص الأغصان العطرية وتبقى الشجيرة خضراء",
            seedPreservationTip = "جمع الكبسولات البذرية الجافة وتفريغ بذور الشذاب وحفظها بعيداً عن الأطفال."
        ),
        PlantItem(
            id = "carrot",
            name = "زراعة الجزر",
            bookPage = 9,
            category = PlantCategory.VEGETABLES,
            description = "خضار جذري حلو المذاق غني بالبيتاكاروتين، يتطلب تربة رملية ناعمة عميقة خالية من الحجارة.",
            plantingDepth = "قريبة جداً من السطح (0.5 سم)",
            spaceNeeded = "أحواض ناعمة التربة أو أوعية عميقة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "تُجنى مرة واحدة بقلع الجذور من التربة",
            seedPreservationTip = "إبقاء بعض نباتات الجزر حتى تزهر وتنتج بذوراً مظلية وتجفيفها."
        ),
        PlantItem(
            id = "cucumber",
            name = "زراعة الخيار",
            bookPage = 9,
            category = PlantCategory.VEGETABLES,
            description = "نبات متسلق سريع الإثمار، ثمار الخيار المنعشة تحصد بانتظام لتحفيز الأزهار الجديدة.",
            plantingDepth = "منغمسة قليلاً (1.5 سم)",
            spaceNeeded = "بجانب الشبوك أو دعائم عمودية",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = true,
            harvestType = "قطف مستمر للثمار الشابة وبقاء النبتة مثمرة",
            seedPreservationTip = "ترك ثمرة خيار كبيرة حتى تصفر وتلين، ثم غسل بذورها وتجفيفها بالشمس."
        ),
        PlantItem(
            id = "bell_pepper",
            name = "زراعة البسباس البيبر (الفلفل الرومي الحلو)",
            bookPage = 9,
            category = PlantCategory.VEGETABLES,
            description = "شجيرات فلفل حلو ملون (أخضر، أحمر، أصفر)، مثالية لأوعية البلكونات والحدائق المنزلية.",
            plantingDepth = "قريبة من السطح",
            spaceNeeded = "أوعية بلكونات وأحواض حديقة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = true,
            climbing = false,
            harvestType = "قطف الثمار مع استمرار الشجيرة في النمو والإثمار",
            seedPreservationTip = "استخراج البذور من فلفل مكتمل النضج وتجفيفها في الظل ثم تخزينها."
        ),
        PlantItem(
            id = "okra",
            name = "زراعة البامية",
            bookPage = 9,
            category = PlantCategory.VEGETABLES,
            description = "نبات صيفي محب للحرارة، ينتج قرون بامية شهية بانتظام عند قطفها وهي غضة وصغيرة.",
            plantingDepth = "منغمسة (2 سم)",
            spaceNeeded = "أحواض مشمسة ودافئة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف دوري للقرون كل يومين إلى ثلاثة أيام",
            seedPreservationTip = "ترك القرون السفلية حتى تكبر وتجف على الساق ثم فتحها واستخراج بذور البامية."
        ),
        PlantItem(
            id = "zucchini",
            name = "زراعة الكوسة",
            bookPage = 9,
            category = PlantCategory.VEGETABLES,
            description = "خضار سريع الإنتاج والنمو، تنتج شجيرته أزهاراً وثمار كوسة طرية متعددة الاستخدام.",
            plantingDepth = "منغمسة في التربة (2 سم)",
            spaceNeeded = "أحواض مربعة متسعة",
            wateringRule = WateringRule.EVERY_3_DAYS,
            supportNeeded = false,
            climbing = false,
            harvestType = "قطف الثمار وهي صغيرة مع استمرار الشجيرة بالإزهار",
            seedPreservationTip = "ترك ثمرة كوسة حتى تكبر ويتحول لونها للأصفر، واستخراج البذور وتجفيفها."
        ),
        PlantItem(
            id = "chickpeas",
            name = "زراعة الحمص",
            bookPage = 9,
            category = PlantCategory.GRAINS_LEGUMES,
            description = "بقوليات قيمة ومغذية تتحمل قلة المياه، ينتج نباتها قروناً صغيرة تحتوي حبوب الحمص اللذيذة.",
            plantingDepth = "منغمسة (3 سم)",
            spaceNeeded = "أحواض مقسمة ومفتوحة",
            wateringRule = WateringRule.WEEKLY,
            supportNeeded = false,
            climbing = false,
            harvestType = "حصاد النبات كاملاً عند اصفرار القرون وجفاف الحبوب",
            seedPreservationTip = "فرك القرون واستخراج حبات الحمص وتخزينها في أوعية جافة محكمة."
        )
    )
}
