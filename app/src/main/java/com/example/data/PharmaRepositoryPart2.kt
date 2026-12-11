package com.example.data

import com.example.model.ActiveIngredient

object PharmaRepositoryPart2 {
    val extraCategories = listOf(
        "أدوية العيون والأذن والأنف",
        "الأدوية الجلدية والموضعية",
        "الفيتامينات والمعادن والمكملات",
        "مضادات الفطور والطفيليات",
        "أدوية عصبية ونفسية أساسية"
    )

    val ingredientsPart2 = listOf(
        // ==========================================
        // أدوية العيون والأذن والأنف (121 - 150)
        // ==========================================
        ActiveIngredient(
            id = 121,
            activeIngredientEn = "Tobramycin Ophthalmic",
            activeIngredientAr = "توبرايسين قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية", "مرهم عيني"),
            iconType = "drops",
            primaryUse = "مضاد حيوي أمينوغليكوزيدي لإنتانات العيون البكتيرية والتهاب الملتحمة.",
            practicalNote = "تُحفظ في الثلاجة قبل الفتح؛ تفصل 5 دقائق عن أي قطرة عينية أخرى."
        ),
        ActiveIngredient(
            id = 122,
            activeIngredientEn = "Moxifloxacin Ophthalmic",
            activeIngredientAr = "موكسيفلوكساسين قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مضاد حيوي فلوروكينولوني واسع الطيف لالتهاب الملتحمة الجرثومي وقرحة القرنية.",
            practicalNote = "جرعة مرة إلى 3 مرات يومياً؛ لا ترتدي العدسات اللاصقة أثناء الإصابة الحادة."
        ),
        ActiveIngredient(
            id = 123,
            activeIngredientEn = "Hypromellose (Artificial Tears)",
            activeIngredientAr = "هيبروميلوز (دموع صناعية مرطبة)",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية مرطبة"),
            iconType = "drops",
            primaryUse = "ترطيب العيون الجافة والمتهتكة بسبب الغبار أو الشاشات.",
            practicalNote = "آمن للاستخدام المتكرر عند اللزوم؛ انزع العدسات قبل وضعها بـ 15 دقيقة."
        ),
        ActiveIngredient(
            id = 124,
            activeIngredientEn = "Carboxymethylcellulose",
            activeIngredientAr = "كاربوكسي ميثيل سلولوز",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مرطب عيني متقدم يحاكي الدموع الطبيعية لجفاف العين المزمن.",
            practicalNote = "خالٍ من المواد الحافظة غالباً (في العبوات وحيدة الجرعة)؛ ممتاز للعيون الحساسة."
        ),
        ActiveIngredient(
            id = 125,
            activeIngredientEn = "Olopatadine",
            activeIngredientAr = "أولوباتادين قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مضاد هيستامين ومثبت خلايا بدينة لالتهاب الملتحمة التحسسي (حكة ودموع).",
            practicalNote = "تُعطى قطرة واحدة مرتين يومياً للسيطرة على الحساسية الموسمية."
        ),
        ActiveIngredient(
            id = 126,
            activeIngredientEn = "Ketotifen Ophthalmic",
            activeIngredientAr = "كيتوتيفين قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مضاد تحسس عيني سريع المفعول للحكة التحسسية الموسمية.",
            practicalNote = "يبدأ تأثيره خلال دقائق ويمتد لعدة ساعات."
        ),
        ActiveIngredient(
            id = 127,
            activeIngredientEn = "Dexamethasone Ophthalmic",
            activeIngredientAr = "ديكساميثازون قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية", "مرهم"),
            iconType = "drops",
            primaryUse = "كورتيكوستيرويد موضعي عيني مضاد للالتهاب الشديد بعد العمليات أو التحسس.",
            practicalNote = "لا تستخدم لفترات طويلة بدون فحص ضغط العين لخطورة إحداث الجلوكوما."
        ),
        ActiveIngredient(
            id = 128,
            activeIngredientEn = "Fluorometholone",
            activeIngredientAr = "فلوروميثولون قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات معلقة عينية"),
            iconType = "drops",
            primaryUse = "كورتيزون عيني خفيف التهابي (أقل تأثيراً على ضغط العين الداخلي).",
            practicalNote = "ترج الزجاجة جيدا قبل كل استخدام للحصول على التجانس."
        ),
        ActiveIngredient(
            id = 129,
            activeIngredientEn = "Timolol Maleate",
            activeIngredientAr = "تيمولول قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "حاجب بيتا لعلاج ارتفاع ضغط العين (الجلوكوما).",
            practicalNote = "قد يُمتص جهازياً ويسبب تباطؤ نبض القلب؛ يُذر بحذر شديد مع مرضى الربو."
        ),
        ActiveIngredient(
            id = 130,
            activeIngredientEn = "Latanoprost",
            activeIngredientAr = "لاتانوبروست قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "نظير بروستاغلاندين لخفض ضغط العين المرتفع والجلوكوما مفتوحة الزاوية.",
            practicalNote = "تُؤخذ قطرة واحدة مساءً قبل النوم؛ قد تسبب تغيراً تدريجياً في لون الرموش والعين."
        ),
        ActiveIngredient(
            id = 131,
            activeIngredientEn = "Cyclopentolate",
            activeIngredientAr = "سايكلوبنتولات قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية موسعة للحدقة"),
            iconType = "drops",
            primaryUse = "توسيع حدقة العين وشلل المطابقة لفحص قاع العين.",
            practicalNote = "يسبب تغؤش رؤية مؤقت وحساسية ضوئية لعدة ساعات بعد الفحص."
        ),
        ActiveIngredient(
            id = 132,
            activeIngredientEn = "Chloramphenicol Ophthalmic",
            activeIngredientAr = "كلورامفينيكول قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية", "مرهم"),
            iconType = "drops",
            primaryUse = "مضاد حيوي واسع الطيف لإنتانات العين والتهاب الجفن.",
            practicalNote = "يُستخدم بحذر شديد وبالفترات المحددة لتجنب أي تأثيرات نادرة على نقي العظم."
        ),
        ActiveIngredient(
            id = 133,
            activeIngredientEn = "Ciprofloxacin Ophthalmic",
            activeIngredientAr = "سيبروفلوكساسين قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "قطرة مضاد حيوي كينولوني لتقرحات القرنية والإنتانات الجرثومية للعين والأذن.",
            practicalNote = "تؤكد سلامة الاستخدام وعدم ملامسة قطارة العبوة للعين."
        ),
        ActiveIngredient(
            id = 134,
            activeIngredientEn = "Ciprofloxacin + Dexamethasone Ear Drops",
            activeIngredientAr = "سيبروفلوكساسين + ديكساميثازون (قطرة أذن)",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات أذن"),
            iconType = "drops",
            primaryUse = "مضاد بكتيري وكورتيزون موضعي لعلاج التهاب الأذن الخارجية (حكة وألم وإفرازات).",
            practicalNote = "تدفأ العبوة بحرارة اليدين قليلاً قبل التقطير لتجنب الدوار الناتج عن السائل البارد."
        ),
        ActiveIngredient(
            id = 135,
            activeIngredientEn = "Clotrimazole Ear Drops",
            activeIngredientAr = "كلوтримаزول قطرة أذن",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات أذن فطرية"),
            iconType = "drops",
            primaryUse = "علاج الفطريات الخارجية لقناة الأذن (Otomycosis).",
            practicalNote = "تُنظف الأذن وتجفف بحذر قبل التقطير للحصول على الفعالية المثلى."
        ),
        ActiveIngredient(
            id = 136,
            activeIngredientEn = "Fluticasone Furoate Nasal Spray",
            activeIngredientAr = "فلوتيكازون فورييت بخاخ أنفي",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("بخاخ أنفي"),
            iconType = "inhaler",
            primaryUse = "بخاخ كورتيزون أنفي لعلاج التهاب الأنف التحسسي وحمى القش والسلائل الأنفية.",
            practicalNote = "يوجه الرذاذ بعيداً عن الحاجز الأنفي لمنع الرعاف والنزيف."
        ),
        ActiveIngredient(
            id = 137,
            activeIngredientEn = "Mometasone Furoate Nasal Spray",
            activeIngredientAr = "موميتازون بخاخ أنفي",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("بخاخ أنفي"),
            iconType = "inhaler",
            primaryUse = "كورتيزون أنفي وقائي وعلاجي للتهاب الجيوب الأنفية والتحسس.",
            practicalNote = "الاستخدام بانتظام يومياً ضروري للحصول على النتيجة الكاملة بعد عدة أيام."
        ),
        ActiveIngredient(
            id = 138,
            activeIngredientEn = "Azelastine Nasal Spray",
            activeIngredientAr = "أزيلاستين بخاخ أنفي",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("بخاخ أنفي مضاد للهيستامين"),
            iconType = "inhaler",
            primaryUse = "مضاد هيستامين أنفي سريع المفعول لإزالة احتقان وحكة الأنف التحسسي.",
            practicalNote = "قد يسبب طعماً مريراً مؤقتاً في الحلق بعد الرش."
        ),
        ActiveIngredient(
            id = 139,
            activeIngredientEn = "Oxymetazoline Nasal Spray",
            activeIngredientAr = "أوكسي ميتازولين بخاخ أنفي",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("بخاخ أنفي"),
            iconType = "drops",
            primaryUse = "مزيل احتقان أنفي سريع وفعال لنزلات البرد الحادة والجيوب.",
            practicalNote = "لا يُستخدم أكثر من 3 إلى 5 أيام متتالية لمنع الاحتقان الارتدادي."
        ),
        ActiveIngredient(
            id = 140,
            activeIngredientEn = "Sea Water Nasal Spray (Saline)",
            activeIngredientAr = "بخاخ ماء البحر المعقم (سائل ملحي)",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("بخاخ أنفي معقم"),
            iconType = "drops",
            primaryUse = "تنظيف وترطيب المخاط الأنفي وتخفيف اللزوجة بأمان تام.",
            practicalNote = "آمن تماماً وطبيعي 100% لجميع الأعمار وللحوامل والمرضعات بدون قيود."
        ),
        ActiveIngredient(
            id = 141,
            activeIngredientEn = "Sodium Cromoglicate Ophthalmic",
            activeIngredientAr = "كروموجليكات الصوديوم قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مثبت خلايا بدينة وقائي لالتهاب الملتحمة التحسسي.",
            practicalNote = "يُستخدم وقائياً قبل موسم الحساسية بأيام للحصول على أفضل سيطرة."
        ),
        ActiveIngredient(
            id = 142,
            activeIngredientEn = "Artificial Tears Gel (Carbomer)",
            activeIngredientAr = "جل مرطب للعين (كارbومير)",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("جل عيني مرطب"),
            iconType = "drops",
            primaryUse = "ترطيب مكثف وطويل الأمد للعيون الجافة الشديدة (خاصة ليلاً).",
            practicalNote = "يسبب تغؤشاً خفيفاً مؤقتاً عند وضعه لذا يفضل استخدامه قبل النوم."
        ),
        ActiveIngredient(
            id = 143,
            activeIngredientEn = "Brimonidine Tartrate",
            activeIngredientAr = "بريمونيدين قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "خافض ضغط عيني عبر تقليل إفراز الخلط المائي وتقوية التدفق.",
            practicalNote = "قد يسبب نعاساً خفيفاً أو جفاف فم أحياناً."
        ),
        ActiveIngredient(
            id = 144,
            activeIngredientEn = "Dorzolamide",
            activeIngredientAr = "دورزولاميد قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مثبط لإنزيم الأنهيدراز الكربونية لخفض ضغط العين.",
            practicalNote = "قد يترك طعماً مراً في الفم؛ يفصل 10 دقائق عن أي قطرة أخرى."
        ),
        ActiveIngredient(
            id = 145,
            activeIngredientEn = "Xylometazoline + Dexpanthenol Nasal",
            activeIngredientAr = "زيلوميتازولين + ديكسبانثينول (بخاخ أنفي)",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("بخاخ أنفي"),
            iconType = "drops",
            primaryUse = "إزالة الاحتقان مع ترطيب وتجديد الخلايا المخاطية المتضررة.",
            practicalNote = "يقلل الجفاف والتقرحات الناتجة عن زيلوميتازولين وحده."
        ),
        ActiveIngredient(
            id = 146,
            activeIngredientEn = "Polymyxin B + Neomycin + Hydrocortisone Ear Drops",
            activeIngredientAr = "بوليميكسين + نيوميسين + هيدروكورتيزون (قطرة أذن)",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات أذن مركبة"),
            iconType = "drops",
            primaryUse = "مضادات حيوية وكورتيزون لإنتانات الأذن الوسطى والخارجية والتهابات قناة الأذن.",
            practicalNote = "لا تُستخدم في حال وجود تمزق في غشاء الطبل إلا باستشارة الطبيب."
        ),
        ActiveIngredient(
            id = 147,
            activeIngredientEn = "Budesonide Nasal Spray",
            activeIngredientAr = "بوديزونيد بخاخ أنفي",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("بخاخ أنفي"),
            iconType = "inhaler",
            primaryUse = "كورتيزون أنفي للسيطرة على حساسية الأنف المزمنة.",
            practicalNote = "يُرج جيداً قبل كل استخدام ويُرش باتجاه الجدار الجانبي للأنف."
        ),
        ActiveIngredient(
            id = 148,
            activeIngredientEn = "Phenylephrine Ophthalmic",
            activeIngredientAr = "فينيليفرين قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مقبض للأوعية الدموية الموسعة وموسع للحدقة لفحص العين.",
            practicalNote = "يرفع ضغط الدم النظامي بحذر لدى مرضى ارتفاع الضغط والقلب."
        ),
        ActiveIngredient(
            id = 149,
            activeIngredientEn = "Sodium Hyaluronate Ophthalmic",
            activeIngredientAr = "هيالورونات الصوديوم قطرة عينية",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات عينية"),
            iconType = "drops",
            primaryUse = "مرطب فائق للعين الجافة واحتفاظ طويل بالرطوبة السطحية للقرنية.",
            practicalNote = "ممتاز لمرتدي العدسات ولجفاف العين الناتج عن العمل الطويل أمام الشاشات."
        ),
        ActiveIngredient(
            id = 150,
            activeIngredientEn = "Glycerin Ear Drops",
            activeIngredientAr = "جلسرين قطرة أذن",
            category = "أدوية العيون والأذن والأنف",
            dosageForms = listOf("قطرات أذن ملينة"),
            iconType = "drops",
            primaryUse = "تليين وإذابة الشمع المتصلب في قناة الأذن الخارجية قبل الإزالة.",
            practicalNote = "تُقطر بضع قطرات وتُغلق الأذن بقطنة نظيفة لفترة قصيرة."
        ),

        // ==========================================
        // الأدوية الجلدية والموضعية (151 - 180)
        // ==========================================
        ActiveIngredient(
            id = 151,
            activeIngredientEn = "Ketoconazole Topical",
            activeIngredientAr = "كيتوكونازول كريم / شامبو",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم موضعي", "شامبو طبي"),
            iconType = "cream",
            primaryUse = "مضاد فطري موضعي للقشرة، سعفة الرأس، والتهاب الجلد الدهني والفطريات.",
            practicalNote = "للشامبو: يُترك على فروة الرأس لمدة 3-5 دقائق قبل الشطف لضمان الفعالية."
        ),
        ActiveIngredient(
            id = 152,
            activeIngredientEn = "Terbinafine Topical",
            activeIngredientAr = "تربينافين كريم",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم موضعي", "بخاخ جلدي"),
            iconType = "cream",
            primaryUse = "مضاد فطري قوي (أليل أمين) لسعفة القدم والقدم الرياضي والفطريات الجلدية.",
            practicalNote = "غالباً ما يكفي استخدامه لمدة أسبوع واحد فقط بفضل فعاليته العالية."
        ),
        ActiveIngredient(
            id = 153,
            activeIngredientEn = "Miconazole Topical",
            activeIngredientAr = "ميكونازول كريم / جل فموي",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم", "جل فموي", "بودرة"),
            iconType = "cream",
            primaryUse = "مضاد فطري للفطريات الجلدية وإصابات الفم الفطرية (القلاع).",
            practicalNote = "الجل الفموي يُبقى في الفم مدة قبل بلعه لعلاج قلاع الفم."
        ),
        ActiveIngredient(
            id = 154,
            activeIngredientEn = "Clobetasol Propionate",
            activeIngredientAr = "كلوبيتاسول بروبيونات (كورتيزون قوي جداً)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("مرهم", "كريم", "لوشن رأسي"),
            iconType = "cream",
            primaryUse = "كورتيزون موضعي فائق القوة لعلاج الصدفية الحادة والأكزيما المقاومة.",
            practicalNote = "لا تزيد مدة الاستخدام المستمر عن أسبوعين لتجنب الضمور الجلدي وامتصاص الكورتيزون."
        ),
        ActiveIngredient(
            id = 155,
            activeIngredientEn = "Betamethasone Valerate",
            activeIngredientAr = "بيتاثاميثازون فاليرات",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم", "مرهم", "لوشن"),
            iconType = "cream",
            primaryUse = "كورتيزون موضعي متوسط إلى قوي لالتهاب الجلد والأكزيما الحادة.",
            practicalNote = "يُدهن طبقة خفيفة مرة إلى مرتين يومياً على المنطقة المصابة فقط."
        ),
        ActiveIngredient(
            id = 156,
            activeIngredientEn = "Triamcinolone Acetonide Topical",
            activeIngredientAr = "تريامسينولون أسيتونيد",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم", "مرهم فموي لصاق"),
            iconType = "cream",
            primaryUse = "كورتيزون موضعي متوسط القوة، والمرهم الفموي يعالج تقرحات الفم المؤلمة (آفت).",
            practicalNote = "المعجون الفموي يوضع كمية صغيرة على التقرح بعد تجفيفه قليلاً."
        ),
        ActiveIngredient(
            id = 157,
            activeIngredientEn = "Clindamycin + Tretinoin Topical",
            activeIngredientAr = "كليندامايسين + تريتينوين (لحب الشباب)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("جل موضعي"),
            iconType = "cream",
            primaryUse = "علاج حب الشباب الملتهب عبر قتل البكتيريا وتجديد الخلايا.",
            practicalNote = "يُستخدم ليلاً فقط؛ يزيد حساسية الجلد للشمس لذا يجب استخدام واقي شمس نهاراً."
        ),
        ActiveIngredient(
            id = 158,
            activeIngredientEn = "Benzoyl Peroxide",
            activeIngredientAr = "بنزويل بيروكسيد",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("جل", "غسول موضعي"),
            iconType = "cream",
            primaryUse = "مضاد بكتيري موضعي قوي لقتل جرثومة حب الشباب (P. acnes).",
            practicalNote = "قد يبيّض الملابس والأقمشة والمناشف الملونة لذا احذر."
        ),
        ActiveIngredient(
            id = 159,
            activeIngredientEn = "Salicylic Acid Topical",
            activeIngredientAr = "حامض الساليسيليك",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("محلول", "جل", "لاصقات الثآليل"),
            iconType = "cream",
            primaryUse = "مقشر موضعي للكيراتين لإزالة الثآليل، مسامير اللحم، والقشرة والصدفية.",
            practicalNote = "يُحذر وضعه على الجروح المفتوحة أو المساحات الواسعة جداً من الجسم."
        ),
        ActiveIngredient(
            id = 160,
            activeIngredientEn = "Urea Topical",
            activeIngredientAr = "يوريا (مرهم مرطب)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم", "مرهم بتركيزات 10% إلى 40%"),
            iconType = "cream",
            primaryUse = "ترطيب مكثف وتقشير لطيف للجلد الجاف جداً، المتشقق، والكعبين الخشنين.",
            practicalNote = "تراكيز 40% ممتازة لإزالة الطبقات السمكية ومتشقق الكعبين."
        ),
        ActiveIngredient(
            id = 161,
            activeIngredientEn = "Zinc Oxide Topical",
            activeIngredientAr = "أكسيد الزنك (مرهم الأطفال والحماية)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("مرهم", "كريمة واقية"),
            iconType = "cream",
            primaryUse = "حماية وعلاج طفح الحفاض للرضع، والالتهابات الجلدية والحروق السطحية.",
            practicalNote = "يشكل طبقة عازلة بيضاء واقية تحمي الجلد من الرطوبة والتهيج."
        ),
        ActiveIngredient(
            id = 162,
            activeIngredientEn = "Bepanthen (Dexpanthenol) Cream",
            activeIngredientAr = "ديكسبانثينول (بيبانثين)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم مرطب ومجدد"),
            iconType = "cream",
            primaryUse = "ترطيب وتجديد خلايا البشرة المتهتكة، الحروق الشمسية، والعناية بالبشرة.",
            practicalNote = "آمن جداً وممتاز للعناية اليومية وتهيج الجلد والرضع."
        ),
        ActiveIngredient(
            id = 163,
            activeIngredientEn = "Mupirocin",
            activeIngredientAr = "موبييروسين مرهم (مرهم بكتيري)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("مرهم موضعي"),
            iconType = "cream",
            primaryUse = "مضاد حيوي موضعي فعال جداً للقوباء (ImpETigo) وإنتانات الجلد البكتيرية والمكورات العنقودية.",
            practicalNote = "ممتاز للقوباء الجلدية وعلاج التهابات بصيلات الشعر الموضعية."
        ),
        ActiveIngredient(
            id = 164,
            activeIngredientEn = "Fusidic Acid + Betamethasone",
            activeIngredientAr = "حمض الفوسيبيك + بيتاثاميثازون (فوسيبريد مكس)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم", "مرهم"),
            iconType = "cream",
            primaryUse = "مضاد حيوي موضعي مع كورتيزون لعلاج الإنتانات الجلدية المصحوبة بالالتهاب والحكة.",
            practicalNote = "يُستخدم للفترات القصيرة للسيطرة على الالتهاب الحاد والعدوى المرافقة."
        ),
        ActiveIngredient(
            id = 165,
            activeIngredientEn = "Calcipotriol",
            activeIngredientAr = "كالسيپوتريول",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("مرهم", "كريم"),
            iconType = "cream",
            primaryUse = "مشتق فيتامين د موضعي لعلاج الصدفية الجلدية المزمنة.",
            practicalNote = "لا تُتجاوز الجرعة الأسبوعية القصوى لئلا يحدث اضطراب في أيض الكالسيوم."
        ),
        ActiveIngredient(
            id = 166,
            activeIngredientEn = "Calamine Lotion",
            activeIngredientAr = "غسول الكاماين",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("لوشن جلدي ملطف"),
            iconType = "cream",
            primaryUse = "لطف وتهدئة الحكة الجلدية، جدري الماء، لدغات الحشرات، وحروق الشمس.",
            practicalNote = "يُرج جيداً قبل الاستخدام؛ يترك طبقة وردية جافة تلطف الحكة فوراً."
        ),
        ActiveIngredient(
            id = 167,
            activeIngredientEn = "Coal Tar Topical",
            activeIngredientAr = "قطران الفحم (كول تار)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("شامبو", "مرهم"),
            iconType = "cream",
            primaryUse = "علاج الصدفية، قشرة الرأس المزمنة، والأكزيما الدهنية.",
            practicalNote = "له رائحة قوية ولون داكن قد يلطخ الملابس فاتحة اللون."
        ),
        ActiveIngredient(
            id = 168,
            activeIngredientEn = "Acyclovir Topical",
            activeIngredientAr = "أسيكلوفير كريم موضعي",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم موضعي"),
            iconType = "cream",
            primaryUse = "علاج الهربس البسيط الشفوي (قرحة البرد) عند ظهور الأعراض المبكرة.",
            practicalNote = "يبدأ وضعه فور الشعور بالوخز المبكر لتقليل مدة وبلاغة الإصابة."
        ),
        ActiveIngredient(
            id = 169,
            activeIngredientEn = "Podophyllotoxin",
            activeIngredientAr = "پودوفيليلوتوكسين",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("محلول موضعي", "كريمة"),
            iconType = "cream",
            primaryUse = "علاج الثآليل التناسلية الخارجية.",
            practicalNote = "يوضع بدقة على الثؤلول فقط ويُتجنب الجلد السليم المحيط منعاً للتقرح."
        ),
        ActiveIngredient(
            id = 170,
            activeIngredientEn = "Imiquimod",
            activeIngredientAr = "إيميكويمود كريم",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("أكياس كريمة موضعية"),
            iconType = "cream",
            primaryUse = "محفز مناعي موضعي للثآليل التناسلية وبعض آفات الجلد السطحية.",
            practicalNote = "يُدهن ويُترك 6-10 ساعات ثم يُغسل بالماء والصابون؛ يسبب احمراراً تفاعلياً مناعياً."
        ),
        ActiveIngredient(
            id = 171,
            activeIngredientEn = "Minoxidil Topical",
            activeIngredientAr = "مينوكسيديل محلول / بخاخ",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("محلول موضعي", "رغوة (فوم)"),
            iconType = "cream",
            primaryUse = "تحفيز نمو الشعر وعلاج الصلع الوراثي وتساقط الشعر.",
            practicalNote = "الاستمرار ضروري؛ عند التوقف يعود التساقط تدريجياً خلال أشهر."
        ),
        ActiveIngredient(
            id = 172,
            activeIngredientEn = "Ciclopirox Olamine",
            activeIngredientAr = "سيكلوبيروقس أولامين",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريم", "طلاء أظافر طبي"),
            iconType = "cream",
            primaryUse = "مضاد فطري واسع الطيف لفطريات الجلد وأظافر اليدين والرجلين.",
            practicalNote = "طلاء الأظافر الطبي يوضع بانتظام فوق الأظافر المصابة بالفطريات."
        ),
        ActiveIngredient(
            id = 173,
            activeIngredientEn = "Tolnaftate",
            activeIngredientAr = "تولنافتات",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة", "بودرة", "بخاخ"),
            iconType = "cream",
            primaryUse = "مضاد فطري جلدي لسعفة القدم والتنيا.",
            practicalNote = "تُنظف وتجفف المنطقة جيداً قبل الاستخدام لضمان الامتصاص والفعالية."
        ),
        ActiveIngredient(
            id = 174,
            activeIngredientEn = "Hydroquinone Topical",
            activeIngredientAr = "هيدروكينون",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة تفتيح"),
            iconType = "cream",
            primaryUse = "تفتيح التصبغات الجلدية، الكلف، وآثار النمش والبقع الداكنة.",
            practicalNote = "يُستخدم ليلاً فقط مع ضرورة الحماية الصارمة من الشمس نهاراً."
        ),
        ActiveIngredient(
            id = 175,
            activeIngredientEn = "Azelaic Acid",
            activeIngredientAr = "حمض الأزيلايك",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("جل", "كريمة"),
            iconType = "cream",
            primaryUse = "علاج حب الشباب والتصبغات المصاحبة للوردية (Rosacea).",
            practicalNote = "خيار ممتاز وآمن نسبياً للبشرة الحساسة وللحوامل لعلاج حب الشباب."
        ),
        ActiveIngredient(
            id = 176,
            activeIngredientEn = "Benzyl Benzoate",
            activeIngredientAr = "بنزيل بنزوات غسول",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("غسول جلدي"),
            iconType = "cream",
            primaryUse = "علاج الطفيليات الجلدية والجرب.",
            practicalNote = "يُدهن الجسم بعد الاستحمام ويُترك للمدة الموصى بها طبياً ثم يُغسل."
        ),
        ActiveIngredient(
            id = 177,
            activeIngredientEn = "Crotamiton",
            activeIngredientAr = "كروتاميتون",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة", "غسول"),
            iconType = "cream",
            primaryUse = "مضاد للحكة الشديدة وعلاج الجرب.",
            practicalNote = "له مفعول مزدوج مهدئ للحكة ومبيد للطفيليات."
        ),
        ActiveIngredient(
            id = 178,
            activeIngredientEn = "Talcum / Medicated Powders",
            activeIngredientAr = "بودرة طبية مطهرة",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("بودرة جلدية"),
            iconType = "cream",
            primaryUse = "امتصاص الرطوبة ومنع احتكاك وفطريات الثنايا الجلدية.",
            practicalNote = "تُحفظ بعيداً عن استنشاق الرضع والأطفال."
        ),
        ActiveIngredient(
            id = 179,
            activeIngredientEn = "Ichthammol Ointment",
            activeIngredientAr = "مرهم إيخثامول (المرهم الأسود)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("مرهم موضعي"),
            iconType = "cream",
            primaryUse = "سحب الدمامل والالتهابات الجلدية وتقليل الدمام الموضعية.",
            practicalNote = "له رائحة نفاذة ولون أسود مميز؛ يوضع تحت ضماد نظيف."
        ),
        ActiveIngredient(
            id = 180,
            activeIngredientEn = "Collodion Flexible",
            activeIngredientAr = "كولوديون مرن (جلد صناعي سائل)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("محلول موضعي"),
            iconType = "cream",
            primaryUse = "تغطية وحماية الجروح السطحية الصغيرة والشقوق الجلدية وتثبيت العلاجات.",
            practicalNote = "يتبخر المحلول سريعاً تاركاً طبقة رقيقة شفافة عازلة للماء."
        ),

        // ==========================================
        // الفيتامينات والمعادن والمكملات الأساسية (181 - 215)
        // ==========================================
        ActiveIngredient(
            id = 181,
            activeIngredientEn = "Vitamin B Complex",
            activeIngredientAr = "مجموعة فيتامينات ب المركبة (B-Complex)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "كبسولات", "حقن عضلية"),
            iconType = "tablet",
            primaryUse = "دعم الجهاز العصبي، إنتاج الطاقة، وصحة الدم والأعصاب.",
            practicalNote = "يلون البول بلون أصفر فاقع (طبيعي تماماً بسبب فيتامين B2)؛ يؤخذ صباحاً."
        ),
        ActiveIngredient(
            id = 182,
            activeIngredientEn = "Methylcobalamin (Active B12)",
            activeIngredientAr = "ميثيل كوبالامين (فيتامين ب12 النشط)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص تحت اللسان", "بخاخ فموي"),
            iconType = "tablet",
            primaryUse = "علاج اعتلال الأعصاب ونقص B12 بشكل فائق الامتصاص.",
            practicalNote = "أقراص تحت اللسان تذوب ببطء لضمان الامتصاص المباشر بالدم."
        ),
        ActiveIngredient(
            id = 183,
            activeIngredientEn = "Magnesium Citrate / Oxide",
            activeIngredientAr = "مغنيسيوم (سترات / أكسيد)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "كبسولات", "أكياس فوارة"),
            iconType = "tablet",
            primaryUse = "استرخاء العضلات، تخفيف التشنجات الليلية، دعم النوم والأعصاب.",
            practicalNote = "شكل الـ Citrate ممتاز للامتصاص وقليل التأثير الملين مقارنة بالـ Oxide."
        ),
        ActiveIngredient(
            id = 184,
            activeIngredientEn = "Omega-3 Fish Oil",
            activeIngredientAr = "أوميغا 3 (زيت السمك)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات جيلاتينية رخوة"),
            iconType = "capsule",
            primaryUse = "دعم صحة القلب، خفض الدهون الثلاثية، تعزيز الذاكرة ووظائف الدماغ.",
            practicalNote = "تُؤخذ مع الوجبات الدسمة الرئيسية لتقليل طعم السمك المرتجع."
        ),
        ActiveIngredient(
            id = 185,
            activeIngredientEn = "Vitamin D3 High Dose (50,000 IU)",
            activeIngredientAr = "فيتامين د3 جرعة عالية (50 ألف وحدة)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات أسبوعية"),
            iconType = "capsule",
            primaryUse = "تصحيح النقص الشديد في فيتامين د ودعم مناعة العظام.",
            practicalNote = "تُؤخذ عادة كبسولة واحدة أسبوعياً حصراً مع وجبة رئيسية دسمة."
        ),
        ActiveIngredient(
            id = 186,
            activeIngredientEn = "Vitamin E (Tocopherol)",
            activeIngredientAr = "فيتامين إي (توكوفيرول)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات جيلاتينية"),
            iconType = "capsule",
            primaryUse = "مضاد أكسدة قوي لحماية الخلايا، صحة البشرة، والدورة الدموية.",
            practicalNote = "يؤخذ بحذر مع مميعات الدم لتعزيزه الطفيف لسيولة الدم بجرعات عالية."
        ),
        ActiveIngredient(
            id = 187,
            activeIngredientEn = "Vitamin K2 + D3",
            activeIngredientAr = "فيتامين ك2 + د3",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات", "قطرات"),
            iconType = "capsule",
            primaryUse = "توجيه الكالسيوم نحو العظام ومنع ترسبه في الشرايين والكلية.",
            practicalNote = "تأثير تكافلي ممتاز لصحة العظام والقلب معاً."
        ),
        ActiveIngredient(
            id = 188,
            activeIngredientEn = "Iron + Folic Acid + Vit C",
            activeIngredientAr = "حديد + حمض الفوليك + فيتامين سي (مركب للأنيميا)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "كبسولات"),
            iconType = "tablet",
            primaryUse = "علاج فقر الدم ونقص الحديد مع فيتامين C لزيادة الامتصاص.",
            practicalNote = "فيتامين C المضاف يضاعف امتصاص الحديد في الأمعاء بشكل ملحوظ."
        ),
        ActiveIngredient(
            id = 189,
            activeIngredientEn = "Zinc Gluconate / Sulfate",
            activeIngredientAr = "زنك (غلوكونات / كبريتات)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "أقراص مص"),
            iconType = "tablet",
            primaryUse = "تعزيز المناعة، صحة الشعر والأظافر، وتقليل مدة نزلات البرد.",
            practicalNote = "أقراص المص للبرد تُذاب ببطء في الفم لتلامس الحلق مباشرة."
        ),
        ActiveIngredient(
            id = 190,
            activeIngredientEn = "Calcium Citrate + Vit D3",
            activeIngredientAr = "سترات الكالسيوم + فيتامين د3",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "دعم كتلة العظام والوقاية من الهشاشة (شكل سترات الكالسيوم ممتاز لمن لديهم حموضة معدة منخفضة).",
            practicalNote = "لا يتاثر بوجود حموضة المعدة ككربونات الكالسيوم لذا يمكن أخذه في أي وقت."
        ),
        ActiveIngredient(
            id = 191,
            activeIngredientEn = "Biotin (Vitamin H / B7)",
            activeIngredientAr = "بيوتين (فيتامين ب7 / للشعر والأظافر)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "كبسولات علكة"),
            iconType = "tablet",
            primaryUse = "تقوية بصيلات الشعر، منع التساقط، وتقوية الأظافر والجلد.",
            practicalNote = "يحسن أيض الكربوهيدرات والبروتينات في الجسم."
        ),
        ActiveIngredient(
            id = 192,
            activeIngredientEn = "Glucosamine + Chondroitin",
            activeIngredientAr = "غلوكوزامين + شوندرويتين",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "كبسولات"),
            iconType = "tablet",
            primaryUse = "دعم الغضاريف والمفاصل وتقليل خشونة المفاصل والآلام.",
            practicalNote = "يحتاج الاستخدام لمدة شهر إلى 3 أشهر لملاحظة التحسن الفعلي في حركة المفاصل."
        ),
        ActiveIngredient(
            id = 193,
            activeIngredientEn = "Coenzyme Q10 (CoQ10)",
            activeIngredientAr = "إنزيم كيو 10 (CoQ10)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات رخوة"),
            iconType = "capsule",
            primaryUse = "إنتاج طاقة الخلايا، دعم عضلة القلب، وتقليل آلام العضلات المرافقة للستاتين.",
            practicalNote = "يؤخذ مع الأكل لأنه مادة ذائبة في الدهون؛ ممتاز للمرضى المستخدمين لأدوية الستاتين."
        ),
        ActiveIngredient(
            id = 194,
            activeIngredientEn = "Colagen Hydrolyzate",
            activeIngredientAr = "كولاجين متحلل (للجلد والمفاصل)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("بودرة للشرب", "أقراص"),
            iconType = "tablet",
            primaryUse = "دعم نضارة البشرة، مرونة المفاصل، وتقوية الأنسجة الضامة.",
            practicalNote = "يُخلط مع الماء أو العصير ويُشرب بانتظام يومياً."
        ),
        ActiveIngredient(
            id = 195,
            activeIngredientEn = "Multivitamin + Minerals Prenatal",
            activeIngredientAr = "ملتي فيتامين الحوامل (بريناتال)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "كبسولات"),
            iconType = "capsule",
            primaryUse = "دعم تغذية الأم الحامل والجنين بالحديد والفيتامينات الأساسية وحمض الفوليك.",
            practicalNote = "مخصص طوال فترة الحمل والرضاعة لتلبية الاحتياجات المتزايدة."
        ),
        ActiveIngredient(
            id = 196,
            activeIngredientEn = "Probiotics Complex",
            activeIngredientAr = "البروبيوتيك (البكتيريا النافعة)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات معوية", "أكياس مسحوق"),
            iconType = "capsule",
            primaryUse = "إعادة توازن فلورا الأمعاء، علاج القولون العصبي، والإسهال المرافق للمضادات الحيوية.",
            practicalNote = "يُفضل إعطاؤه بفاصل ساعتين على الأقل عن المضاد الحيوي لكي لا يقضي المضاد على البكتيريا النافعة."
        ),
        ActiveIngredient(
            id = 197,
            activeIngredientEn = "Melatonin",
            activeIngredientAr = "ميلاتونين (هرمون النوم)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص تحت اللسان", "علكة نوم"),
            iconType = "tablet",
            primaryUse = "تنظيم ساعه النوم البيولوجية وعلاج الأرق واضطراب رحلات السفر.",
            practicalNote = "يُؤخذ قبل النوم بـ 30 إلى 60 دقيقة في غرفة مظلمة."
        ),
        ActiveIngredient(
            id = 198,
            activeIngredientEn = "L-Carnitine",
            activeIngredientAr = "إل-كارنيتين",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("شراب", "أقراص", "حقن"),
            iconType = "syrup",
            primaryUse = "نقل الأحماض الدهنية للميتوكوندريا لإنتاج الطاقة وحرق الدهون ودعم النشاط.",
            practicalNote = "يُستخدم لدعم الطاقة الرياضية وأيض الدهون."
        ),
        ActiveIngredient(
            id = 199,
            activeIngredientEn = "Ashwagandha Extract",
            activeIngredientAr = "مستخلص الأشواغاندا",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "عشبة أدابتوجين لتقليل التوتر، خفض هرمون الكورتيزون، ودعم الاسترخاء.",
            practicalNote = "تؤخذ بانتظام لأسابيع لملاحظة التحسن في إدارة التوتر والقلق."
        ),
        ActiveIngredient(
            id = 200,
            activeIngredientEn = "Ginseng Extract",
            activeIngredientAr = "مستخلص الجينسينغ",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات", "أقراص"),
            iconType = "capsule",
            primaryUse = "مقوي عام، زيادة الطاقة والتركيز، ودعم الحيوية البدنية.",
            practicalNote = "يُؤخذ صباحاً؛ يرفع الطاقة ويحذر مريض الضغط المرتفع غير المنضبط منه."
        ),
        ActiveIngredient(
            id = 201,
            activeIngredientEn = "Royal Jelly (غذاء ملكات النحل)",
            activeIngredientAr = "غذاء ملكات النحل (رويال جلي)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أمبولات للشرب", "كبسولات"),
            iconType = "syrup",
            primaryUse = "منشط ومقوي عام للجسم، محاربة الإرهاق الشديد ودعم المناعة.",
            practicalNote = "يُحذر منه للأشخاص الذين لديهم حساسية تجاه منتجات النحل والعسل."
        ),
        ActiveIngredient(
            id = 202,
            activeIngredientEn = "Spirulina",
            activeIngredientAr = "سبيرولينا (الطحالب الخضراء المزرقة)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "بودرة"),
            iconType = "tablet",
            primaryUse = "مكمل غذائي فائق الغنى بالبروتينات، الحديد، ومضادات الأكسدة ومقوي عام.",
            practicalNote = "يُؤخذ مع الماء بكميات كافية لتعزيز الحيوية وتنقية الجسم."
        ),
        ActiveIngredient(
            id = 203,
            activeIngredientEn = "Inositol + Folic Acid",
            activeIngredientAr = "إينوزيتول + حمض الفوليك (تكيس المبايض)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أكياس فوارة", "أقراص"),
            iconType = "tablet",
            primaryUse = "تنظيم الهرمونات، تحسين حساسية الإنسولين، ودعم علاج متلازمة تكيس المبايض (PCOS).",
            practicalNote = "يُذيب محتوى الكيس في الماء مرتين يومياً."
        ),
        ActiveIngredient(
            id = 204,
            activeIngredientEn = "Saw Palmetto",
            activeIngredientAr = "سو بالميتو (البلميط المنشري)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "دعم صحة البروستاتا وتخفيف أعراض تضخم البروستاتا الحميد (BPH).",
            practicalNote = "مستخلص عشبي طبيعي شائع لصحة المسالك البولية للرجال."
        ),
        ActiveIngredient(
            id = 205,
            activeIngredientEn = "Cranberry Extract",
            activeIngredientAr = "مستخلص التوت البري (كرانبيري)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات", "شراب"),
            iconType = "capsule",
            primaryUse = "الوقاية من التهاب المسالك البولية المتكرر عبر منع التصاق البكتيريا بجدار المثانة.",
            practicalNote = "شرب عصير الكرانبيري أو الكبسولات بانتظام يقلل نكس التهابات البول."
        ),
        ActiveIngredient(
            id = 206,
            activeIngredientEn = "Silymarin (Milk Thistle)",
            activeIngredientAr = "سيليمارين (حليب الشوك للكبد)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "حماية خلايا الكبد، دعم إزالة السموم، وتجديد أنسجة الكبد.",
            practicalNote = "مستخلص طبيعي ممتاز لحماية الكبد مع الأدوية طويلة الأمد."
        ),
        ActiveIngredient(
            id = 207,
            activeIngredientEn = "Ginkgo Biloba",
            activeIngredientAr = "جنكة بيلوبا",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "كبسولات"),
            iconType = "tablet",
            primaryUse = "تحسين الدورة الدموية الدماغية، الذاكرة، وتقليل الدوار وطنين الأذن.",
            practicalNote = "له تأثير مميع خفيف للدم؛ يحذر أخذه مع مميعات قوية مثل الوارفارين."
        ),
        ActiveIngredient(
            id = 208,
            activeIngredientEn = "Lactase Enzyme",
            activeIngredientAr = "إنزيم اللاكتاز",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص قابلة للمضغ"),
            iconType = "tablet",
            primaryUse = "هضم سكر الحليب (اللاكتوز) لمن يعانون من حساسية وعدم تحمل اللاكتوز.",
            practicalNote = "تُؤخذ مع أول قطمة من أي طعام يحتوي على الحليب أو الأجبان."
        ),
        ActiveIngredient(
            id = 209,
            activeIngredientEn = "Evening Primrose Oil",
            activeIngredientAr = "زيت زهرة الربيع المسائية",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات رخوة"),
            iconType = "capsule",
            primaryUse = "تخفيف آلام الثدي الدورية، أعراض متلازمة ما قبل الحيض (PMS)، وصحة الجلد.",
            practicalNote = "يحتوي على أحماض غاما لينولينيك (GLA) المضادة للالتهاب."
        ),
        ActiveIngredient(
            id = 210,
            activeIngredientEn = "L-Arginine",
            activeIngredientAr = "إل-أرجينين",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص", "أكياس فوارة"),
            iconType = "tablet",
            primaryUse = "حمض أميني لإنتاج أكسيد النيتريك لتوسيع الأوعية الدموية، دعم الدورة الدموية والخصوبة.",
            practicalNote = "يُستخدم لتدفق الدم وتحسين الأداء البدني والوعائي."
        ),
        ActiveIngredient(
            id = 211,
            activeIngredientEn = "L-Carnitine + Zinc + Selenium",
            activeIngredientAr = "كارنيتين + زنك + سيلينيوم (خصوبة الرجال)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أكياس", "أقراص"),
            iconType = "tablet",
            primaryUse = "دعم وتحسين جودة وحركة الحيوانات المنوية والخصوبة لدى الرجال.",
            practicalNote = "يُؤخذ لفترة 3 أشهر على الأقل لملاحظة التحسن السريري المخبري."
        ),
        ActiveIngredient(
            id = 212,
            activeIngredientEn = "Fiber / Psyllium Husk",
            activeIngredientAr = "ألياف السيليوم الطبيعية",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أكياس مسحوق"),
            iconType = "tablet",
            primaryUse = "تنظيم حركة الأمعاء، علاج الإمساك، وخفض الكولسترول بطريقة طبيعية.",
            practicalNote = "يجب شرب كوب كبير جداً من الماء مع كل كيس لئلا تسبب انسداداً معوياً."
        ),
        ActiveIngredient(
            id = 213,
            activeIngredientEn = "Chondroitin + MSM",
            activeIngredientAr = "إم إس إم + غلوكوزامين (للمفاصل)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد التهاب طبيعي ومجدد لغضاريف المفاصل وتقليل الآلام الروماتيزمية.",
            practicalNote = "مركب فعال لتخفيف خشونة الركبة والمفاصل."
        ),
        ActiveIngredient(
            id = 214,
            activeIngredientEn = "Lactoferrin",
            activeIngredientAr = "لاكتوفيرين (بروتين المناعة)",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("أكياس مسحوق", "أقراص"),
            iconType = "tablet",
            primaryUse = "بروتين طبيعي مضاد للميكروبات، داعم للمناعة وعلاج فقر الدم عبر تنظيم امتصاص الحديد.",
            practicalNote = "ممتاز لرفع المناعة ومقاومة العدوى الفيروسية والجرثومية."
        ),
        ActiveIngredient(
            id = 215,
            activeIngredientEn = "Active Hexose Corrated Compound (AHCC)",
            activeIngredientAr = "مركب AHCC المناعي الفائق",
            category = "الفيتامينات والمعادن والمكملات",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "تعزيز المناعة الخلوية ومقاومة الفيروسات والعدوى المزمنة.",
            practicalNote = "مكمل مناعي متقدم يدعم خلايا المناعة القاتلة الطبيعية (NK cells)."
        ),

        // ==========================================
        // مضادات الفطور والطفيليات والفيروسات والعصبية (216 - 235)
        // ==========================================
        ActiveIngredient(
            id = 216,
            activeIngredientEn = "Albendazole",
            activeIngredientAr = "ألبيندازول",
            category = "مضادات الفطور والطفيليات",
            dosageForms = listOf("أقراص", "شراب معلق"),
            iconType = "tablet",
            primaryUse = "مضاد طفيليات ودودان معوية واسع الطيف.",
            practicalNote = "يُؤخذ مع وجبة دسمة لزيادة امتصاصه المعوي؛ يُكرر أحياناً بعد أسبوعين."
        ),
        ActiveIngredient(
            id = 217,
            activeIngredientEn = "Mebendazole",
            activeIngredientAr = "ميبيندازول",
            category = "مضادات الفطور والطفيليات",
            dosageForms = listOf("أقراص للمضغ", "شراب"),
            iconType = "tablet",
            primaryUse = "طارد الديدان المعوية والدبوسية والإسكاريس.",
            practicalNote = "يمكن مضغ القرص أو طحنه؛ يعالج جميع أفراد العائلة معاً لتجنب العدوى التبادلية."
        ),
        ActiveIngredient(
            id = 218,
            activeIngredientEn = "Itraconazole",
            activeIngredientAr = "إيتراكونازول",
            category = "مضادات الفطور والطفيليات",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "مضاد فطري جهازي وموضعي قوي لالتهابات الأظافر والفطريات الجهازية.",
            practicalNote = "يُؤخذ حصراً مع وجبة الطعام الرئيسية لضمان الامتصاص الجيد."
        ),
        ActiveIngredient(
            id = 219,
            activeIngredientEn = "Terbinafine Oral",
            activeIngredientAr = "تربينافين أقراص فموية",
            category = "مضادات الفطور والطفيليات",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد فطري فموي فعال جداً لعلاج فطريات الأظافر العميقة (Onychomycosis).",
            practicalNote = "يتطلب مراقبة وظائف الكبد أثناء العلاج طويل الأمد للأظافر (6 أسابيع إلى 3 أشهر)."
        ),
        ActiveIngredient(
            id = 220,
            activeIngredientEn = "Valacyclovir",
            activeIngredientAr = "فالاسيكلوفير",
            category = "مضادات الفطور والطفيليات",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد فيروسات متطور لعلاج الهربس النطاقي (الحزام الناري) والهربس البسيط.",
            practicalNote = "يتحول في الجسم إلى أسيكلوفير بامتصاص أفضل ومرات إعطاء أقل."
        ),
        ActiveIngredient(
            id = 221,
            activeIngredientEn = "Pregabalin",
            activeIngredientAr = "بريجابالين (ليريكا)",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "علاج آلام الأعصاب (الاعتلال العصبي السكري)، الصرع، واضطراب القلق العام.",
            practicalNote = "دواء خاضع للرقابة الطبية؛ لا يُوقف فجأة لئلا يحدث أعراض انسحابية."
        ),
        ActiveIngredient(
            id = 222,
            activeIngredientEn = "Gabapentin",
            activeIngredientAr = "غابابنتين",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("كبسولات", "أقراص"),
            iconType = "capsule",
            primaryUse = "علاج آلام الأعصاب الناتجة عن الهربس والسكري، ونوبات الصرع.",
            practicalNote = "يُؤخذ تدريجياً بالجرعات تفادياً للدوخة والنعاس الشديد."
        ),
        ActiveIngredient(
            id = 223,
            activeIngredientEn = "Carbamazepine",
            activeIngredientAr = "كاربابيمازيبين (تجريتول)",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "علاج الصرع، آلام العصب الخامس (Trigeminal Neuralgia)، واضطراب ثنائي القطب.",
            practicalNote = "له تفاعلات دوائية عديدة ويزيل فعالية موانع الحمل الهرمونية."
        ),
        ActiveIngredient(
            id = 224,
            activeIngredientEn = "Sertraline",
            activeIngredientAr = "سيرترالين",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد اكتئاب من عائلة مثبطات استرجاع السيروتونين الاختيارية (SSRI).",
            practicalNote = "يحتاج أسابيع (2-4 أسابيع) لملاحظة التحسن النفسي الكامل؛ لا يُوقف فجأة."
        ),
        ActiveIngredient(
            id = 225,
            activeIngredientEn = "Escitalopram",
            activeIngredientAr = "إسيتالوبرام",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص", "قطرات"),
            iconType = "tablet",
            primaryUse = "علاج الاكتئاب واضطراب الهلع والقلق العام (SSRI عالي الانتقائية).",
            practicalNote = "يتميز بأنه قليل التفاعلات الدوائية مقارنة بمضادات الاكتئاب القديمة."
        ),
        ActiveIngredient(
            id = 226,
            activeIngredientEn = "Fluoxetine",
            activeIngredientAr = "فلوكستين (بروزاك)",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("كبسولات", "شراب"),
            iconType = "capsule",
            primaryUse = "مضاد اكتئاب وعلاج الوسواس القهري (OCD) واضطراب الهلع.",
            practicalNote = "له عمر نصفي طويل جداً لذا يبقى في الدم لأيام بعد إيقافه."
        ),
        ActiveIngredient(
            id = 227,
            activeIngredientEn = "Alprazolam",
            activeIngredientAr = "ألبرازولام (زانكس)",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد للقلق والتوتر الحاد ونوبات الهلع (من البنزوديازيبينات).",
            practicalNote = "دواء خاضع للرقابة المخدرة؛ يسبب اعتياداً وتعوداً ولا يستخدم لفترات طويلة."
        ),
        ActiveIngredient(
            id = 228,
            activeIngredientEn = "Clonazepam",
            activeIngredientAr = "كلونازيبام",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد للصرع ونوبات الهلع واسترخاء العضلات العصبي.",
            practicalNote = "دواء خاضع للرقابة؛ يسبب نعاساً شديداً وتثبيتاً تنفسياً مع الكحول."
        ),
        ActiveIngredient(
            id = 229,
            activeIngredientEn = "Quetiapine",
            activeIngredientAr = "كويتيابين",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص عادية و مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "مضاد ذهان غير نمطي لعلاج الفصام، ثنائي القطب، ومساعد لعلاج الأرق الشديد.",
            practicalNote = "يسبب نعاساً قوياً وزيادة في الشهية والوزن."
        ),
        ActiveIngredient(
            id = 230,
            activeIngredientEn = "Olanzapine",
            activeIngredientAr = "أولانزابين",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص عادية وتذوب بالفم"),
            iconType = "tablet",
            primaryUse = "مضاد ذهان واضطرابات المزاج.",
            practicalNote = "يؤدي لزيادة سكر الدم والدهون والوزن لذا تتطلب مراقبة استقلابية دورية."
        ),
        ActiveIngredient(
            id = 231,
            activeIngredientEn = "Donepezil",
            activeIngredientAr = "دونيبيزيل",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط لإنزيم أستيل كولين إستيراز لتحسين الذاكرة وتباطؤ أعراض ألزهايمر.",
            practicalNote = "يؤخذ ليلاً قبل النوم؛ قد يسبب أحلاماً مزعجة واضطرابات هضمية."
        ),
        ActiveIngredient(
            id = 232,
            activeIngredientEn = "Betahistine",
            activeIngredientAr = "بيتاهيستين",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "علاج دوار المتاهة (Vertigo)، متلازمة مينيير، وطنين الأذن.",
            practicalNote = "يُؤخذ مع الوجبات الغذائية لتقليل اضطرابات المعدة وتحسين الامتصاص."
        ),
        ActiveIngredient(
            id = 233,
            activeIngredientEn = "Cinnarizine",
            activeIngredientAr = "سيناريزين",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "علاج دوار الحركة، اضطرابات التروية الدموية الدماغية والمحيطية.",
            practicalNote = "قد يسبب نعاساً خفيفاً؛ يُؤخذ بعد الأكل."
        ),
        ActiveIngredient(
            id = 234,
            activeIngredientEn = "Piracetam",
            activeIngredientAr = "بيراسيترام",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص", "شراب", "حقن"),
            iconType = "tablet",
            primaryUse = "منشط للذاكرة ووظائف الخلايا العصبية ودعم الإدراك الذهني.",
            practicalNote = "يُفضل أخذه صباحاً وظهراً لئلا يسبب أرقاً ليلياً."
        ),
        ActiveIngredient(
            id = 235,
            activeIngredientEn = "Citicoline",
            activeIngredientAr = "سيتيكولين",
            category = "أدوية عصبية ونفسية أساسية",
            dosageForms = listOf("أقراص", "شراب", "حقن"),
            iconType = "tablet",
            primaryUse = "دعم وترميم أغشية الخلايا العصبية الدماغية بعد الجلطات وتحسين الذاكرة.",
            practicalNote = "مركب حيوي ممتاز لدعم التعافي العصبي والإدراكي."
        )
    )
}
