package com.example.data

import com.example.model.ActiveIngredient

object PharmaRepository {
    val categories = listOf(
        "المسكنات وخافضات الحرارة",
        "المضادات الحيوية ومضادات العدوى",
        "أدوية الجهاز الهضمي",
        "أدوية الجهاز التنفسي والتحسس",
        "أدوية القلب والضغط والدهون",
        "أدوية السكري والغدد",
        "الأدوية الجلدية والموضعية",
        "الفيتامينات والمعادن"
    )

    val ingredients = listOf(
        // ==========================================
        // 1. المسكنات وخافضات الحرارة ومضادات الالتهاب (1-15)
        // ==========================================
        ActiveIngredient(
            id = 1,
            activeIngredientEn = "Paracetamol",
            activeIngredientAr = "باراسيتامول (أسيتامينوفين)",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "شراب", "تحاميل", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "خافض حرارة ومسكن آلام خفيف إلى متوسط.",
            practicalNote = "الجرعة القصوى للبالغين 4 غرام يومياً؛ تجنب الجرعات العالية مع مرضى الكبد."
        ),
        ActiveIngredient(
            id = 2,
            activeIngredientEn = "Ibuprofen",
            activeIngredientAr = "إيبوبروفين",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "كبسولات جيلاتينية", "شراب", "جل موضعي"),
            iconType = "capsule",
            primaryUse = "مضاد التهاب غير استيروئيدي (NSAID)، مسكن وخافض حرارة.",
            practicalNote = "يؤخذ بعد الطعام حصراً لتجنب التقرحات الهضمية؛ يذر بحذر مع مرضى الربو والكلية."
        ),
        ActiveIngredient(
            id = 3,
            activeIngredientEn = "Diclofenac Sodium",
            activeIngredientAr = "ديكلوفيناك الصوديوم",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص ممتدة المفعول", "حقن عضلية", "تحاميل", "جل موضعي"),
            iconType = "injection",
            primaryUse = "مسكن قوي ومضاد التهاب لآلام المفاصل والإصابات العضلية.",
            practicalNote = "الحقن العضلية يجب أن تؤخذ ببطء عميق في الربع العلوي الخارجي للألية لتجنب العصب الوركي."
        ),
        ActiveIngredient(
            id = 4,
            activeIngredientEn = "Naproxen",
            activeIngredientAr = "نابروكسين",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "مسكن ومضاد التهاب طويل المفعول (NSAID).",
            practicalNote = "يتميز بتأثيره المديد (8-12 ساعة)؛ يفضل تناوله مع الوجبات الغذائية."
        ),
        ActiveIngredient(
            id = 5,
            activeIngredientEn = "Aspirin (Acetylsalicylic Acid)",
            activeIngredientAr = "أسبرين (حامض أستيل ساليسيليك)",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص ملبسة معوية", "أقراص فوارة"),
            iconType = "tablet",
            primaryUse = "خافض حرارة ومسكن، وبجرعات منخفضة مانع لتخثر الدم.",
            practicalNote = "يمنع منعاً باتاً إعطاؤه للأطفال دون 16 سنة أثناء الإصابة الفيروسية لخطورة متلازمة راي."
        ),
        ActiveIngredient(
            id = 6,
            activeIngredientEn = "Celecoxib",
            activeIngredientAr = "سيليكوكسيب",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "مضاد التهاب انتقائي لمستقبلات (COX-2) لالتهاب المفاصل.",
            practicalNote = "أقل تأثيراً على المعدة مقارنة بالـ NSAIDs التقليدية، لكنه يتطلب حذراً قلبياً."
        ),
        ActiveIngredient(
            id = 7,
            activeIngredientEn = "Meloxicam",
            activeIngredientAr = "ميلوكسيكام",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "معلق فموي"),
            iconType = "tablet",
            primaryUse = "مضاد التهاب ومسكن لآلام المفاصل التنكسية.",
            practicalNote = "جرعة مرة واحدة يومياً؛ يؤخذ بعد الأكل لتقليل الاضطرابات الهضمية."
        ),
        ActiveIngredient(
            id = 8,
            activeIngredientEn = "Ketorolac",
            activeIngredientAr = "كيتورولاك",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("حقن عضلية/وريدية", "أقراص تحت اللسان"),
            iconType = "injection",
            primaryUse = "مسكن قوي جداً قصير الأمد للآلام الحادة الشديدة.",
            practicalNote = "لا تزيد مدة الاستخدام عن 5 أيام إجمالاً لتجنب الفشل الكلوي ونزيف الهضمية."
        ),
        ActiveIngredient(
            id = 9,
            activeIngredientEn = "Tramadol",
            activeIngredientAr = "ترامادول",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "كبسولات مديدة المفعول"),
            iconType = "capsule",
            primaryUse = "مسكن ألم مركزي أفيوني متوسط إلى شديد.",
            practicalNote = "دواء خاضع للرقابة (مخدر)؛ يسبب تعوداً وتثبيطاً تنفسياً عند الجرعات العالية."
        ),
        ActiveIngredient(
            id = 10,
            activeIngredientEn = "Mefenamic Acid",
            activeIngredientAr = "حمض الميفيناميك",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "مسكن وخاصة لعسر الطمث والآلام العضلية.",
            practicalNote = "يرتبط بزيادة حدوث الإسهال كأثر جانبى شائع؛ لا تستخدم لأكثر من 7 أيام."
        ),
        ActiveIngredient(
            id = 11,
            activeIngredientEn = "Metamizole Sodium",
            activeIngredientAr = "ميتااميزول الصوديوم (الديبيرون)",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "قطرات", "حقن عضلية"),
            iconType = "injection",
            primaryUse = "مسكن قوي وخافض للحرارة المقاومة.",
            practicalNote = "محظور في بعض الدول لخطورة تثبيط نقي العظم ونقص المحببات؛ يستخدم بحذر."
        ),
        ActiveIngredient(
            id = 12,
            activeIngredientEn = "Indomethacin",
            activeIngredientAr = "إندوميتاسين",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("كبسولات", "تحاميل شرجية"),
            iconType = "capsule",
            primaryUse = "مضاد التهاب قوي يستخدم في نوبات النقرس الحادة.",
            practicalNote = "يسبب صداعاً عصبياً كأثر جانبي شائع جداً لدى نسبة من المرضى."
        ),
        ActiveIngredient(
            id = 13,
            activeIngredientEn = "Dexketoprofen",
            activeIngredientAr = "ديكسكيبروبروفين",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "حبيبات فوارة", "حقن"),
            iconType = "tablet",
            primaryUse = "مسكن سريع الاستطباب للآلام الحادة والعضلية.",
            practicalNote = "يبدأ مفعوله أسرع من الإيبوبروفين؛ يؤخذ قبل الطعام بـ 15 دقيقة للسرعة."
        ),
        ActiveIngredient(
            id = 14,
            activeIngredientEn = "Etoricoxib",
            activeIngredientAr = "إيتوريكوكسيب",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد التهاب انتقائي COX-2 لعلاج التهاب المفاصل والنقرس.",
            practicalNote = "يجب مراقبة ضغط الدم بانتظام لأنه قد يرفع الضغط الشرياني."
        ),
        ActiveIngredient(
            id = 15,
            activeIngredientEn = "Nimesulide",
            activeIngredientAr = "نيميسوليد",
            category = "المسكنات وخافضات الحرارة",
            dosageForms = listOf("أقراص", "حبيبات معلقة"),
            iconType = "tablet",
            primaryUse = "مسكن ومضاد التهاب وخافض للحرارة.",
            practicalNote = "يُقيد استخدامه لفترات قصيرة (أقل من 10 أيام) حرصاً على سلامة الكبد."
        ),

        // ==========================================
        // 2. المضادات الحيوية ومضادات العدوى (16-35)
        // ==========================================
        ActiveIngredient(
            id = 16,
            activeIngredientEn = "Amoxicillin",
            activeIngredientAr = "أموكسيسيلين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("كبسولات", "معلق فموي", "أقراص"),
            iconType = "capsule",
            primaryUse = "مضاد حيوي واسع الاستطباب من عائلة البنسلين للإنتانات البكتيرية.",
            practicalNote = "اسأل دائماً عن قصة تحسس سابقة للبنسلين قبل الصرف."
        ),
        ActiveIngredient(
            id = 17,
            activeIngredientEn = "Amoxicillin + Clavulanic Acid",
            activeIngredientAr = "أموكسيسيلين + حافض الكلافولانيك (أوغمنتين)",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "معلق فموي", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "مضاد حيوي واسع الطيف مقاوم لإنزيمات بيتا-لاكتاماز.",
            practicalNote = "يؤخذ في بداية الوجبة الغذائية تماماً لتقليل الغثيان وزيادة الامتصاص."
        ),
        ActiveIngredient(
            id = 18,
            activeIngredientEn = "Azithromycin",
            activeIngredientAr = "أزيثرومايسين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "معلق فموي"),
            iconType = "tablet",
            primaryUse = "مضاد حيوي ماكروليدي لإنتانات الجهاز التنفسي والتهابات الحلق.",
            practicalNote = "يؤخذ عادة مرة واحدة يومياً لمدة 3 إلى 5 أيام بسبب طول عمره النصفى."
        ),
        ActiveIngredient(
            id = 19,
            activeIngredientEn = "Ciprofloxacin",
            activeIngredientAr = "سيبروفلوكساسين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "قطرات عينية", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "مضاد حيوي فلوروكينولوني لإنتانات البول والجهاز الهضمي.",
            practicalNote = "يُحذر من استخدامه للأطفال والحوامل؛ يتفاعل مع منتجات الألبان ومضادات الحموضة."
        ),
        ActiveIngredient(
            id = 20,
            activeIngredientEn = "Levofloxacin",
            activeIngredientAr = "ليفوفلوكساسين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "مضاد حيوي كينولوني واسع الطيف لذات الرئة والإنتانات التنفسية.",
            practicalNote = "جرعة مرة واحدة يومياً غالباً؛ قد يسبب تمزق الأوتار لذا يجب تجنب الرياضة الشاقة."
        ),
        ActiveIngredient(
            id = 21,
            activeIngredientEn = "Doxycycline",
            activeIngredientAr = "دوكسيسيكلين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("كبسولات", "أقراص"),
            iconType = "capsule",
            primaryUse = "مضاد حيوي تيتراسايكلين لعلاج حب الشباب وإنتانات التنفس.",
            practicalNote = "لا يُعطى للأطفال دون 8 سنوات والحوامل لتصبغ الأسنان؛ يُخذ مع كوب ماء كبير جشوساً."
        ),
        ActiveIngredient(
            id = 22,
            activeIngredientEn = "Cephalexin",
            activeIngredientAr = "سيفالكسين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("كبسولات", "معلق فموي"),
            iconType = "capsule",
            primaryUse = "سيفالوسبورين جيل أول لإنتانات الجلد والتهابات البول البسيطة.",
            practicalNote = "تحقق من التحسس التصالبي مع البنسلين (حوالي 10%)."
        ),
        ActiveIngredient(
            id = 23,
            activeIngredientEn = "Cefixime",
            activeIngredientAr = "سيفيكسيم",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "معلق فموي"),
            iconType = "tablet",
            primaryUse = "سيفالوسبورين جيل ثالث للإنتانات التنفسية والبولية.",
            practicalNote = "يُعطى غالباً بجرعة مرة أو مرتين يومياً؛ معلق الفم يُحفظ بالثلاجة بعد الحل."
        ),
        ActiveIngredient(
            id = 24,
            activeIngredientEn = "Cefuroxime",
            activeIngredientAr = "سيفوروكسيم",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "معلق"),
            iconType = "tablet",
            primaryUse = "سيفالوسبورين جيل ثانٍ لإنتانات الأذن والجيوب الأنفية والصدر.",
            practicalNote = "الأقراص يجب بلعها كاملة مع الطعام ولا تكسر لأن طعمها مر جداً."
        ),
        ActiveIngredient(
            id = 25,
            activeIngredientEn = "Metronidazole",
            activeIngredientAr = "ميترونيدازول (فلاجيل)",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "شراب", "حقن وريدية", "تحاميل مهبلية"),
            iconType = "tablet",
            primaryUse = "مضاد جراثيم لاهوائية وطفيليات الأمعاء.",
            practicalNote = "يُمنع منعاً باتاً تناول الكحول خلال العلاج وخلال 48 ساعة من انتهائه لحدوث تأثير ديزولفيرام."
        ),
        ActiveIngredient(
            id = 26,
            activeIngredientEn = "Clarithromycin",
            activeIngredientAr = "كلاريثرومايسين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "معلق"),
            iconType = "tablet",
            primaryUse = "مضاد ماكروليدي للقرحة المعدية (ضمن العلاج الثلاثي لهليكوباكتر) وإنتانات التنفس.",
            practicalNote = "له تفاعلات دوائية عديدة عبر تثبيط إنزيمات الكبد CYP3A4."
        ),
        ActiveIngredient(
            id = 27,
            activeIngredientEn = "Erythromycin",
            activeIngredientAr = "إريثرومايسين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "مرهم موضعي"),
            iconType = "tablet",
            primaryUse = "مضاد ماكروليدي بديل لمن لديهم تحسس للبنسلين.",
            practicalNote = "يسبب اضطرابات هضمية ومغص معدي متكرر؛ يؤخذ مع الوجبة."
        ),
        ActiveIngredient(
            id = 28,
            activeIngredientEn = "Clindamycin",
            activeIngredientAr = "كليندامايцин",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("كبسولات", "جل موضعي", "حقن"),
            iconType = "capsule",
            primaryUse = "مضاد حيوي للإنتانات اللاهوائية والتهابات الأسنان والعظام.",
            practicalNote = "يحذر من خطر التهاب القولون الغشائي الكاذب المرتبط بالصادات؛ راقب الإسهال الشديد."
        ),
        ActiveIngredient(
            id = 29,
            activeIngredientEn = "Nitrofurantoin",
            activeIngredientAr = "نتروفورانتوين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "مطهر بولي خاص بإنتانات المسالك البولية السفلية.",
            practicalNote = "يُؤخذ مع الطعام لزيادة الامتصاص وتقليل الغثيان؛ يلون البول بلون أصفر غامق."
        ),
        ActiveIngredient(
            id = 30,
            activeIngredientEn = "Fluconazole",
            activeIngredientAr = "فلوكونازول",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("كبسولات", "شراب", "حقن وريدية"),
            iconType = "capsule",
            primaryUse = "مضاد فطريات جهازي وموضعي (للكانديدا والفطريات الجلدية).",
            practicalNote = "جرعة واحدة وحيدة غالباً تكفي لالتهابات الفطريات المهبلية."
        ),
        ActiveIngredient(
            id = 31,
            activeIngredientEn = "Nystatin",
            activeIngredientAr = "نيستاتين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("قطرات فموية", "معلق", "مرهم مهبلي"),
            iconType = "drops",
            primaryUse = "مضاد فطري موضعي لعلاج السحاج الفموي (القلاع) عند الرضع.",
            practicalNote = "للقلاع الفموي: يُبقى السائل في الفم لأطول وقت ممكن قبل بلعه."
        ),
        ActiveIngredient(
            id = 32,
            activeIngredientEn = "Acyclovir",
            activeIngredientAr = "أسيكلوفير",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "مرهم موضعي", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "مضاد للفيروسات لعلاج الهربس البسيط والمنطقة (الحزام الناري).",
            practicalNote = "يجب شرب كميات وفيرة من الماء لمنع ترسبه في الكليتين."
        ),
        ActiveIngredient(
            id = 33,
            activeIngredientEn = "Valganciclovir",
            activeIngredientAr = "فالجانسيقلوفير",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد فيروسات متقدم لإنتانات الفيروس المضخم للخلايا (CMV).",
            practicalNote = "يتطلب مراقبة دقيقة لكريات الدم البيضاء وصفائح الدم."
        ),
        ActiveIngredient(
            id = 34,
            activeIngredientEn = "Trimethoprim + Sulfamethoxazole",
            activeIngredientAr = "ترايميثوبريم + سلفاميثوكسازول (كوتريموكسازول)",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "مضاد بكتيري مركب لإنتانات البول والتهاب القصبات.",
            practicalNote = "تجنب في الأشهر الأخيرة من الحمل؛ يسبب حساسية جلدية ضوئية."
        ),
        ActiveIngredient(
            id = 35,
            activeIngredientEn = "Fosfomycin",
            activeIngredientAr = "فوسفومايسين",
            category = "المضادات الحيوية ومضادات العدوى",
            dosageForms = listOf("أكياس فوارة"),
            iconType = "tablet",
            primaryUse = "مضاد بكتيري وحيد الجرعة لإنتانات المسالك البولية غير المعقدة.",
            practicalNote = "يُذاب محتوى الكيس في نصف كوب ماء ويُشرب ليلاً على معدة فارغة بعد إفراغ المثانة."
        ),

        // ==========================================
        // 3. أدوية الجهاز الهضمي (36-55)
        // ==========================================
        ActiveIngredient(
            id = 36,
            activeIngredientEn = "Omeprazole",
            activeIngredientAr = "أوميبرازول",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("كبسولات معوية"),
            iconType = "capsule",
            primaryUse = "مثبط مضخة البروتون (PPI) لتقليل حموضة المعدة وقرحة الاثني عشر.",
            practicalNote = "يؤخذ صباحاً على معدة فارغة قبل الوجبة بـ 30 دقيقة؛ الكبسولات لا تكسر."
        ),
        ActiveIngredient(
            id = 37,
            activeIngredientEn = "Pantoprazole",
            activeIngredientAr = "بانتوبرازول",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص معوية", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "مثبط مضخة البروتون لعلاج الارتجاع المعدي المريئي (GERD).",
            practicalNote = "يفضل قبل الإفطار؛ الحقن الوريدية تحل بماء المبرر المرفق حصراً."
        ),
        ActiveIngredient(
            id = 38,
            activeIngredientEn = "Esomeprazole",
            activeIngredientAr = "إيزوميبرازول",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص معوية", "أكياس معلقة"),
            iconType = "tablet",
            primaryUse = "مثبط حموضة قوي لتقرحات المعدة والارتجاع.",
            practicalNote = "يؤخذ قبل وجبة الإفطار؛ الأكياس تُذاب في الماء وتُحرك جيداً قبل الشرب."
        ),
        ActiveIngredient(
            id = 39,
            activeIngredientEn = "Ranitidine (Historical / Famotidine)",
            activeIngredientAr = "فاموتيدين (مضاد مستقبلات H2)",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "تقليل إفراز الحمض المعدي وعسر الهضم.",
            practicalNote = "أقل قوة من الـ PPIs؛ يؤخذ عند اللزوم أو قبل النوم."
        ),
        ActiveIngredient(
            id = 40,
            activeIngredientEn = "Metoclopramide",
            activeIngredientAr = "ميتوكلوبراميد",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص", "شراب", "حقن عضلية/وريدية"),
            iconType = "tablet",
            primaryUse = "مضاد إقياء ومنشط لحركة الجهاز الهضمي العلوي.",
            practicalNote = "قد يسبب أعراضاً خارج هرمية (تشنجات وجهية وحركات لاإرادية) خصوصاً عند الأطفال والشباب."
        ),
        ActiveIngredient(
            id = 41,
            activeIngredientEn = "Ondansetron",
            activeIngredientAr = "أوندانسترون",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص تذوب بالفم", "شراب", "حقن"),
            iconType = "tablet",
            primaryUse = "مضاد إقياء قوي جداً (خاصة للغثيان الناجم عن العلاج الكيميائي والجراحة).",
            practicalNote = "لا يسبب النعاس أو التشنجات العصبية الخاصة بالميتوكلوبراميد."
        ),
        ActiveIngredient(
            id = 42,
            activeIngredientEn = "Domperidone",
            activeIngredientAr = "دومبيريدون",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص", "معلق فموي"),
            iconType = "tablet",
            primaryUse = "مضاد إقياء ومنظم لحركة المعدة لا يعبر الحاجز الدماغي بسهولة.",
            practicalNote = "يُنصح بالحذر مع مرضى القلب لاحتمال تأثيره على نظم القلب (QT prolongation)."
        ),
        ActiveIngredient(
            id = 43,
            activeIngredientEn = "Loperamide",
            activeIngredientAr = "لوبيراميد",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "مضاد إسهال حاد عبر إبطاء حركة الأمعاء.",
            practicalNote = "يُمنع في حالات الإسهال الدموي أو الناجم عن عدوى بكتيرية غازية."
        ),
        ActiveIngredient(
            id = 44,
            activeIngredientEn = "Racecadotril",
            activeIngredientAr = "ريسيكادوتريل",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أكياس حبيبات", "كبسولات"),
            iconType = "tablet",
            primaryUse = "مضاد إسهال إفرازي آمن للأطفال والكبار.",
            practicalNote = "لا يبطئ حركة الأمعاء بل يقلل إفراز السوائل في لمعة الأمعاء."
        ),
        ActiveIngredient(
            id = 45,
            activeIngredientEn = "Lactulose",
            activeIngredientAr = "لاكتولوز",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("شراب"),
            iconType = "syrup",
            primaryUse = "ملين تناضحي لعلاج الإمساك المزمن واعتلال الدماغ الكبدي.",
            practicalNote = "قد يسبب غازات واضطرابات بطنية في الأيام الأولى للاستخدام."
        ),
        ActiveIngredient(
            id = 46,
            activeIngredientEn = "Bisacodyl",
            activeIngredientAr = "بيساكوديل",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص ملبسة معوية", "تحاميل"),
            iconType = "tablet",
            primaryUse = "ملين منبه لحركة الأمعاء للإمساك وتحضير التنظير.",
            practicalNote = "الأقراص تؤخذ ليلاً وتُبلع كاملة بدون مضغ وبدون أدوية حموضة حولها."
        ),
        ActiveIngredient(
            id = 47,
            activeIngredientEn = "Polyethylene Glycol (PEG)",
            activeIngredientAr = "بولي إيثيلين جلايكول (ماكروغول)",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أكياس مسحوق للحل"),
            iconType = "tablet",
            primaryUse = "ملين تناضحي آمن وطويل الأمد للإمساك.",
            practicalNote = "يُذاب محتوى الكيس في كوب ماء ويشرب؛ يحتاج عدة أيام للوصول للأثر الكامل."
        ),
        ActiveIngredient(
            id = 48,
            activeIngredientEn = "Hyoscine Butylbromide",
            activeIngredientAr = "هيوسين بوتيل بروميد (بوسكوبان)",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص", "حقن", "تحاميل"),
            iconType = "tablet",
            primaryUse = "مضاد تشنج ومغص معوي وبولي.",
            practicalNote = "يسبب جفاف فم وتغؤش رؤية خفيف كآثار مضادة للكولين."
        ),
        ActiveIngredient(
            id = 49,
            activeIngredientEn = "Mebeverine",
            activeIngredientAr = "ميبيفرين",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص ممتدة المفعول"),
            iconType = "tablet",
            primaryUse = "مضاد تشنج عضلي مخصص لعلاج متلازمة القولون العصبي.",
            practicalNote = "يؤخذ قبل الوجبات الرئيسية بـ 20 دقيقة لتقليل آلام المغص والنفخة."
        ),
        ActiveIngredient(
            id = 50,
            activeIngredientEn = "Simethicone",
            activeIngredientAr = "سيميثيكون",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص للمضغ", "قطرات", "كبسولات"),
            iconType = "drops",
            primaryUse = "مضاد للغازات والانتفاخ عبر تكسير فقاعات الهواء.",
            practicalNote = "آمن جداً حتى للرضع (على شكل قطرات)؛ يؤخذ بعد الوجبات."
        ),
        ActiveIngredient(
            id = 51,
            activeIngredientEn = "Ursodeoxycholic Acid",
            activeIngredientAr = "حامض أورسوديوكسيكوليك",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("كبسولات", "أقراص"),
            iconType = "capsule",
            primaryUse = "إذابة حصى المرارة الكولسترولي وتحسين وظائف الكبد.",
            practicalNote = "يؤخذ مع الوجبات بانتظام؛ يحتاج لشهر أو أكثر لملاحظة التحسن."
        ),
        ActiveIngredient(
            id = 52,
            activeIngredientEn = "Mesalazine",
            activeIngredientAr = "ميسالازين (ميزاالامين)",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص معوية", "حقن شرجية", "تحاميل"),
            iconType = "tablet",
            primaryUse = "مضاد التهاب معوي لأمراض الأمعاء الالتهابية (كرون والتهاب القولون التقرحي).",
            practicalNote = "الأقراص ذات تحرير مديد؛ لا تمضغ أو تسحق."
        ),
        ActiveIngredient(
            id = 53,
            activeIngredientEn = "Sucralfate",
            activeIngredientAr = "سوكرالفات",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "حماية قرحة المعدة عبر تشكيل طبقة واقية عازلة.",
            practicalNote = "يؤخذ على معدة فارغة قبل الأكل بساعة؛ يفصل ساعتين عن الأدوية الأخرى."
        ),
        ActiveIngredient(
            id = 54,
            activeIngredientEn = "Aluminum + Magnesium Hydroxide",
            activeIngredientAr = "هيدروكسيد الألومنيوم والمغنيسيوم (مضاد حموضة)",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("شراب معلق", "أقراص للمضغ"),
            iconType = "syrup",
            primaryUse = "معادل سريع لحموضة المعدة وحرقة الفؤاد.",
            practicalNote = "الألومنيوم يسبب إمساكاً والمغنيسيوم يسبب إسهالاً (لذا غُلما يُكْمَلا معاً)."
        ),
        ActiveIngredient(
            id = 55,
            activeIngredientEn = "Pancreatin",
            activeIngredientAr = "بانكرياتين (إنزيمات هاضمة)",
            category = "أدوية الجهاز الهضمي",
            dosageForms = listOf("كبسولات معوية"),
            iconType = "capsule",
            primaryUse = "تعويض إنزيمات البنكرياس الهاضمة لسوء الهضم والتهاب البنكرياس المزمن.",
            practicalNote = "تُבלع الكبسولات كاملة مع أو مباشرة بعد الوجبات الغذائية."
        ),

        // ==========================================
        // 4. أدوية الجهاز التنفسي ومضادات التحسس (56-75)
        // ==========================================
        ActiveIngredient(
            id = 56,
            activeIngredientEn = "Salbutamol",
            activeIngredientAr = "سالبوتامول (ألبيروتيرول)",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("بخاخ استنشاق (MDI)", "محلول للإبنشاق", "شراب", "أقراص"),
            iconType = "inhaler",
            primaryUse = "موسع قصبات سريع الإسعاف لنوبات الربو وضيق التنفس.",
            practicalNote = "الاستخدام المفرط (> 4 مرات يومياً) يدل على عدم السيطرة على الربو ويستدعي مراجعة الطبيب."
        ),
        ActiveIngredient(
            id = 57,
            activeIngredientEn = "Budesonide",
            activeIngredientAr = "بوديزونيد",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("بخاخ استنشاقي", "محلول للنبولايزر", "بخاخ أنفي"),
            iconType = "inhaler",
            primaryUse = "كورتيكوستيرويد استنشاقي مضاد للالتهاب الوقائي للربو والتحسس.",
            practicalNote = "يجب مضمضة الفم بالماء وبتصريفه بعد كل استخدام استنشاقي لمنع حدوث القلاع الفموي."
        ),
        ActiveIngredient(
            id = 58,
            activeIngredientEn = "Fluticasone Propionate",
            activeIngredientAr = "فلوتيكازون",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("بخاخ استنشاقي", "بخاخ أنفي"),
            iconType = "inhaler",
            primaryUse = "كورتيزون استنشاقي طويل الأمد للسيطرة على الربو والتهاب الحساسية الأنفية.",
            practicalNote = "للاستخدام المنتظم اليومي وليس كمنقذ إسعافي نوبات ضيق النفس."
        ),
        ActiveIngredient(
            id = 59,
            activeIngredientEn = "Montelukast",
            activeIngredientAr = "مونتيلوكاست",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أقراص", "حبيبات فموية للأطفال"),
            iconType = "tablet",
            primaryUse = "مضاد لمستقبلات اللوكوترين للوقاية من نوبات الربو والتحسس التحسسي.",
            practicalNote = "يُؤخذ مرة واحدة يومياً ليلاً."
        ),
        ActiveIngredient(
            id = 60,
            activeIngredientEn = "Cetirizine",
            activeIngredientAr = "ستيريزين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "مضاد هيستامين جيل ثانٍ لحساسية الأنف والجلد (الرتيكاريا).",
            practicalNote = "أقل تسبيباً للنعاس مقارنة بالجيل الأول، لكنه قد يسبب نعاساً خفيفاً لدى بعض الأشخاص."
        ),
        ActiveIngredient(
            id = 61,
            activeIngredientEn = "Loratadine",
            activeIngredientAr = "لوراتادين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "مضاد هيستامين غير منهد (لا يسبب نعاساً غالباً) لحساسية الموسم.",
            practicalNote = "جرعة مرة واحدة يومياً؛ خيار ممتاز للمهن التي تتطلب تركيزاً نهارياً."
        ),
        ActiveIngredient(
            id = 62,
            activeIngredientEn = "Levocetirizine",
            activeIngredientAr = "ليفوستيريزين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أقراص", "قطرات/شراب"),
            iconType = "tablet",
            primaryUse = "مضاد هيستامين قوي لحساسية الأنف والتهاب الملتحمة التحسسي.",
            practicalNote = "المتزوم النشط للستيريزين بفعالية عالية ونعاس منخفض."
        ),
        ActiveIngredient(
            id = 63,
            activeIngredientEn = "Fexofenadine",
            activeIngredientAr = "فيكسوفينادين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد هيستامين لا يسبب أي نعاس نهائياً لحساسية الأنف.",
            practicalNote = "تجنب تناوله مع عصير الفواكه (كالبرتقال والتفاح) لأنه يقلل امتصاصه."
        ),
        ActiveIngredient(
            id = 64,
            activeIngredientEn = "Chlorphenamine Maleate",
            activeIngredientAr = "كلورفينامين مالييت (تشلورفينيرامين)",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أقراص", "شراب", "حقن"),
            iconType = "tablet",
            primaryUse = "مضاد هيستامين جيل أول لنزلات البرد والتحسس الحاد.",
            practicalNote = "يسبب نعاساً شديداً وجفاف فم واضح؛ يُحذر قيادة السيارات بعده."
        ),
        ActiveIngredient(
            id = 65,
            activeIngredientEn = "Dextromethorphan",
            activeIngredientAr = "ديكستروميثورفان",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("شراب", "أقراص مص"),
            iconType = "syrup",
            primaryUse = "ماد مسكن للسعال الجاف غير المنتج للبلغم.",
            practicalNote = "لا يستخدم للسعال المنتج للبلغم لئلا يتراكم المخاط في القصبات."
        ),
        ActiveIngredient(
            id = 66,
            activeIngredientEn = "Ambroxol",
            activeIngredientAr = "أمبروكسول",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("شراب", "أقراص", "محلول إستنشاق"),
            iconType = "syrup",
            primaryUse = "مذيب ومقشع للبلغم لتسهيل إخراجه.",
            practicalNote = "يُفضل شرب كمية وفيرة من الماء السائل معه لزيادة فعالية تسييل البلغم."
        ),
        ActiveIngredient(
            id = 67,
            activeIngredientEn = "Acetylcysteine",
            activeIngredientAr = "أسيتيل سيستئین",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أكياس فوارة", "فوار أقراص", "محلول استنشاق"),
            iconType = "tablet",
            primaryUse = "مذيب قوي للبلغم ومضاد للأكسدة (ومضاد لتسمم الباراسيتامول).",
            practicalNote = "يُذاب الفوار في نصف كوب ماء ويشرب؛ له رائحة كبريتية مميزة."
        ),
        ActiveIngredient(
            id = 68,
            activeIngredientEn = "Bromhexine",
            activeIngredientAr = "برومهكسين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("شراب", "أقراص"),
            iconType = "syrup",
            primaryUse = "طارد ومميع للبلغم المخاطي اللزج.",
            practicalNote = "يزيد إفراز المخاط الرقيق في الأيام الأولى لذا قد يلاحظ المريض زيادة السعال المؤقتة."
        ),
        ActiveIngredient(
            id = 69,
            activeIngredientEn = "Pseudoephedrine",
            activeIngredientAr = "سودوإيفيدرين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("أقراص", "شراب مركب"),
            iconType = "tablet",
            primaryUse = "مقبض للأوعية الدموية ومزيل للاحتقان الأنفي والجيوب.",
            practicalNote = "يرفع ضغط الدم ومعدل ضربات القلب؛ يمنع لمريض ارتفاع الضغط الشديد والسكري غير المنضبط."
        ),
        ActiveIngredient(
            id = 70,
            activeIngredientEn = "Xylometazoline",
            activeIngredientAr = "زيلوميتازولين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("قطرات/بخاخ أنفي"),
            iconType = "drops",
            primaryUse = "مزيل احتقان أنفي موضعي سريع النتيجة للرشح والجيوب.",
            practicalNote = "لا تزيد مدة الاستخدام عن 5 أيام متتالية تفادياً لحدوث الاحتقان الارتدادي (Rhinitis Medicamentosa)."
        ),
        ActiveIngredient(
            id = 71,
            activeIngredientEn = "Ipratropium Bromide",
            activeIngredientAr = "إيبراتروبيوم بروميد",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("بخاخ استنشاق", "محلول نبولايزر"),
            iconType = "inhaler",
            primaryUse = "موسع قصبات مضاد للكولين للربو ومرض الانسداد الرئوي المزمن (COPD).",
            practicalNote = "تجنب وصول الرذاذ للعينين لأنه يسبب اتساع حدقة العين وزيادة ضغط العين لدى مرضى الجلوكوما."
        ),
        ActiveIngredient(
            id = 72,
            activeIngredientEn = "Tiotropium",
            activeIngredientAr = "تيوتروبيوم",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("كפסولات استنشاق جافة (HandiHaler)"),
            iconType = "inhaler",
            primaryUse = "موسع قصبات مديد المفعول (مرة يومياً) لـ COPD.",
            practicalNote = "الكبسولات توضع في الجهاز المخصص وتثقب ولا تُبلع فموياً أبداً."
        ),
        ActiveIngredient(
            id = 73,
            activeIngredientEn = "Beclometasone",
            activeIngredientAr = "بيكلوميتازون",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("بخاخ استنشاق", "بخاخ أنفي"),
            iconType = "inhaler",
            primaryUse = "كورتيكوستيرويد وقائي لالتهاب القصبات والتحسس.",
            practicalNote = "الانتظام اليومي ضروري للحصول على التأثير الوقائي الكامل."
        ),
        ActiveIngredient(
            id = 74,
            activeIngredientEn = "Guaifenesin",
            activeIngredientAr = "غوايفينيسين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("شراب", "أقراص"),
            iconType = "syrup",
            primaryUse = "مقشع ومميع لإفرازات الجهاز التنفسي.",
            practicalNote = "يساعد على جعل السعال أكثر إنتاجية لسهولة طرد البلغم."
        ),
        ActiveIngredient(
            id = 75,
            activeIngredientEn = "Oxymetazoline",
            activeIngredientAr = "أوكسي ميتازولين",
            category = "أدوية الجهاز التنفسي والتحسس",
            dosageForms = listOf("بخاخ أنفي"),
            iconType = "drops",
            primaryUse = "مزيل احتقان أنفي مديد المفعول (حتى 12 ساعة).",
            practicalNote = "كغيره من مضيق الأوعية الموضعية، لا يستخدم أكثر من 5 أيام لتجنب الاعتماد واحتقان الأنف الارتدادي."
        ),

        // ==========================================
        // 5. أدوية القلب والأوعية الدموية والضغط والدهون (76-95)
        // ==========================================
        ActiveIngredient(
            id = 76,
            activeIngredientEn = "Amlodipine",
            activeIngredientAr = "أملوديبين",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب قنوات كالسيوم لعلاج ارتفاع ضغط الدم والذبحة الصدرية.",
            practicalNote = "أثر جانبي شائع جداً: تورم واحتباس سوائل في الكاحلين والقدمين."
        ),
        ActiveIngredient(
            id = 77,
            activeIngredientEn = "Lisinopril",
            activeIngredientAr = "ليسينوبريل",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط إنزيم تحويل الأنجيوتنسين (ACE inhibitor) للضغط وقصور القلب.",
            practicalNote = "يسبب سعالاً جافاً مزعجاً لدى نسبة من المرضى يستدعي استبداله بمضاد مستقبلات ARB."
        ),
        ActiveIngredient(
            id = 78,
            activeIngredientEn = "Losartan Potassium",
            activeIngredientAr = "لوسارتان بوتاسيوم",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد مستقبلات الأنجيوتنسين (ARB) لارتفاع الضغط وحماية الكلى لمرضى السكري.",
            practicalNote = "لا يسبب السعال الجاف المرافق للـ ACE inhibitors؛ يمنع في الحمل تماماً."
        ),
        ActiveIngredient(
            id = 79,
            activeIngredientEn = "Atorvastatin",
            activeIngredientAr = "أتورفاستاتين",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "خافض لكولسترول الدم والدهون الثلاثية (من عائلة الستاتين).",
            practicalNote = "يُؤخذ غالباً ليلاً لأن تصنيع الكبد للكولسترول يكون أقصى ما يمكن ليلاً؛ راقب آلام العضلات."
        ),
        ActiveIngredient(
            id = 80,
            activeIngredientEn = "Rosuvastatin",
            activeIngredientAr = "رويستاتين",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "ستاتين فائق الفعالية لخفض الكولسترول وحماية شرايين القلب.",
            practicalNote = "أكثر قوة من الأتورفاستاتين بجرعات أصغر؛ يؤخذ في أي وقت بغض النظر عن الوجبات."
        ),
        ActiveIngredient(
            id = 81,
            activeIngredientEn = "Bisoprolol",
            activeIngredientAr = "بيزوبرولول",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب بيتا انتقائي لارتفاع الضغط وقصور القلب وتسارع النبض.",
            practicalNote = "لا يُوقف فجأة أبداً بل يُسحب تدريجياً لئلا يحدث ارتفاع ارتدادي حاد للضغط وتسارع ضربات القلب."
        ),
        ActiveIngredient(
            id = 82,
            activeIngredientEn = "Metoprolol",
            activeIngredientAr = "ميتروبرولول",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص عادية", "أقراص ممتدة المفعول"),
            iconType = "tablet",
            primaryUse = "حاجب بيتا لارتفاع الضغط وأمراض الشريان التاجي.",
            practicalNote = "الأقراص الممتدة المفعول تؤخذ صباحاً مع الطعام وتُבלع كاملة."
        ),
        ActiveIngredient(
            id = 83,
            activeIngredientEn = "Clopidogrel",
            activeIngredientAr = "كلوبيدوغريل (بلافيكس)",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مانع لتجمع الصفائح الدموية لمنع الجلطات والجلطات القلبية والدماغية.",
            practicalNote = "يُوقف قبل العمليات الجراحية الكبرى بحوالي 5 إلى 7 أيام بعد استشارة الطبيب."
        ),
        ActiveIngredient(
            id = 84,
            activeIngredientEn = "Furosemide",
            activeIngredientAr = "فوروسيمايد (لازيكس)",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص", "حقن وريدية/عضلية"),
            iconType = "tablet",
            primaryUse = "مدر بول عروي قوي لتورم الوذمات وقصور القلب وارتفاع الضغط المقاوم.",
            practicalNote = "يسبب طرح البوتاسيوم بكثافة لذا قد يتطلب تعويض بوتاسيوم أو مراقبته."
        ),
        ActiveIngredient(
            id = 85,
            activeIngredientEn = "Hydrochlorothiazide",
            activeIngredientAr = "هيدروكلوروثيازيد",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مدر بول ثيازايدي لارتفاع ضغط الدم والوذمات البسيطة.",
            practicalNote = "يُؤخذ صباحاً لتجنب استيقاظ المريض ليلاً للتبول؛ قد يرفع حمض البول والسكري قليلاً."
        ),
        ActiveIngredient(
            id = 86,
            activeIngredientEn = "Spironolactone",
            activeIngredientAr = "سبيرونولاكتون",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مدر بول حافظ للبوتاسيوم، لعلاج قصور القلب وتليف الكبد وحب الشباب الهرموني.",
            practicalNote = "يحذر من تناول مكملات البوتاسيوم معه لخطورة فرط بوتاسيوم الدم القاتل."
        ),
        ActiveIngredient(
            id = 87,
            activeIngredientEn = "Valsartan",
            activeIngredientAr = "فالسارتان",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد مستقبلات أنجيوتنسين (ARB) لارتفاع الضغط وقصور القلب.",
            practicalNote = "آمن وفعال وخالٍ من السعال الجاف المميز لمثبطات الـ ACE."
        ),
        ActiveIngredient(
            id = 88,
            activeIngredientEn = "Ramipril",
            activeIngredientAr = "راميبريل",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص", "كبسولات"),
            iconType = "capsule",
            primaryUse = "مثبط ACE لحماية القلب وضغط الدم.",
            practicalNote = "أول جرعة يُفضل أخذها قبل النوم تفادياً لحدوث هبوط ضغط انتصابي مفاجئ."
        ),
        ActiveIngredient(
            id = 89,
            activeIngredientEn = "Digoxin",
            activeIngredientAr = "ديجوكسين",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص", "شراب", "حقن"),
            iconType = "tablet",
            primaryUse = "تقوية تقلص عضلة القلب وتنظيم الرجفان الأذيني.",
            practicalNote = "له هامش أمان ضيق جداً؛ راقب علامات التسمم (غثيان، رؤية صفراء، تباطؤ نبض)."
        ),
        ActiveIngredient(
            id = 90,
            activeIngredientEn = "Nitroglycerin",
            activeIngredientAr = "نيتروجليسرين",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص تحت اللسان", "بخاخ تحت اللسان", "لصقات جلدية"),
            iconType = "tablet",
            primaryUse = "إسعاف نوبات الذبحة الصدرية وتوسيع الأوعية الإكليلية.",
            practicalNote = "الأقراص تحت اللسان لا تُבלع بل تترك لتذوب؛ تحذير صارم من أخذه مع أدوية ضعف الانتصاب (مثل سيلدينافيل)."
        ),
        ActiveIngredient(
            id = 91,
            activeIngredientEn = "Isosorbide Dinitrate",
            activeIngredientAr = "إيزوسوربايد دينيترات",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص تحت اللسان", "أقراص فموية عادية"),
            iconType = "tablet",
            primaryUse = "وقاية وعلاج الذبحة الصدرية وقصور القلب.",
            practicalNote = "يسبب صداعاً وعائيًّا شائعاً في بداية العلاج يزول بالاستمرار."
        ),
        ActiveIngredient(
            id = 92,
            activeIngredientEn = "Warfarin",
            activeIngredientAr = "وارفارين",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد تخثر فموي (مُميع دم) للوقاية من الجلطات والانسداد الرئوي.",
            practicalNote = "يتطلب مراقبة دورية لفحص سيولة الدم (INR) وتجنب الأغذية الغنية بفيتامين K (الخضار الورقية الداكنة)."
        ),
        ActiveIngredient(
            id = 93,
            activeIngredientEn = "Rivaroxaban",
            activeIngredientAr = "ريفاروكسابان",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد تخثر فموي مباشر (DOAC) للجلطات بدون الحاجة لفحص INR دوري.",
            practicalNote = "يُؤخذ مع وجبة الطعام الرئيسية (خاصة عيار 15 و 20 ملغ) لضمان الامتصاص الأمثل."
        ),
        ActiveIngredient(
            id = 94,
            activeIngredientEn = "Fenofibrate",
            activeIngredientAr = "فينوفيبرات",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("كبسولات", "أقراص"),
            iconType = "capsule",
            primaryUse = "خافض للدهون الثلاثية وزيادة شحوم الدم.",
            practicalNote = "يؤخذ مع وجبة الطعام الرئيسية؛ يقلل خطر التهاب البنكرياس الناجم عن الدهون الثلاثية العالية."
        ),
        ActiveIngredient(
            id = 95,
            activeIngredientEn = "Methyldopa",
            activeIngredientAr = "ميثيل دوبا",
            category = "أدوية القلب والضغط والدهون",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "خافض ضغط دم آمن ومفضل خلال فترة الحمل.",
            practicalNote = "قد يسبب نعاساً وجفاف فم واكتئاباً خفيفاً عند الاستخدام طويل الأمد."
        ),

        // ==========================================
        // 6. أدوية السكري والغدد (96-105)
        // ==========================================
        ActiveIngredient(
            id = 96,
            activeIngredientEn = "Metformin",
            activeIngredientAr = "ميتفورمين (غلوكوفاج)",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص عادية", "أقراص مديدة المفعول (XR)"),
            iconType = "tablet",
            primaryUse = "الخط العلاجي الأول للسكري من النوع الثاني لتقليل إنتاج الكبد للجلوكوز.",
            practicalNote = "يؤخذ أثناء أو بعد الوجبة مباشرة لتقليل الاضطرابات الهضمية والغثيان؛ لا يسبب هبوط سكر بمفرده."
        ),
        ActiveIngredient(
            id = 97,
            activeIngredientEn = "Gliclazide",
            activeIngredientAr = "غليكلازيد",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص", "أقراص ممتدة المفعول"),
            iconType = "tablet",
            primaryUse = "محفز لإفراز الإنسولين من البنكرياس (سلفونيل يوريا) لعلاج السكري 2.",
            practicalNote = "يُحذر من خطر حدوث هبوط سكر الدم (Hypoglycemia) إذا أهمل المريض وجبة طعام."
        ),
        ActiveIngredient(
            id = 98,
            activeIngredientEn = "Glimepiride",
            activeIngredientAr = "غليميبيريد",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "خافض سكر دم من عائلة سلفونيل يوريا (جرعة مرة يومياً).",
            practicalNote = "يؤخذ قبل وجبة الإفطار أو أول وجبة رئيسية بنصف ساعة."
        ),
        ActiveIngredient(
            id = 99,
            activeIngredientEn = "Sitagliptin",
            activeIngredientAr = "سيتاغليبتين",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط إنزيم DPP-4 لزيادة الإنسولين وخفض السكر بدون زيادة الوزن.",
            practicalNote = "لا يسبب هبوط سكر الدم عند استخدامه بمفرده؛ وزن أقراصه آمن كلوياً."
        ),
        ActiveIngredient(
            id = 100,
            activeIngredientEn = "Empagliflozin",
            activeIngredientAr = "إمباغليفلوزين",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط ناقل SGLT2 لطرح السكر الزائد عبر البول (مع فوائد قلبية وكلوية جبارة).",
            practicalNote = "يشجع على شرب الماء بكثرة؛ قد يرفع خطر الالتهابات الفطرية التناسلية بسبب طرح السكر بالبول."
        ),
        ActiveIngredient(
            id = 101,
            activeIngredientEn = "Dapagliflozin",
            activeIngredientAr = "داباغليفلوزين",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "خافض سكر وحامي للقلب والكلى من عائلة SGLT2i.",
            practicalNote = "يُؤخذ صباحاً بغض النظر عن الوجبات؛ راقب وظائف الكلى وضغط الدم."
        ),
        ActiveIngredient(
            id = 102,
            activeIngredientEn = "Insulin Glargine",
            activeIngredientAr = "إنسولين غلارجين (لانتوس)",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقلام حقن", "فياضانات حقن"),
            iconType = "injection",
            primaryUse = "إنسولين قاعدي طويل المفعول (24 ساعة) للسيطرة على سكر الدم.",
            practicalNote = "يُحقن تحت الجلد مرة واحدة يومياً في نفس الموعد تماماً؛ لا يُعطى في الوريد أبداً."
        ),
        ActiveIngredient(
            id = 103,
            activeIngredientEn = "Insulin Aspart / Lispro",
            activeIngredientAr = "إنسولين أسبارت / ليسبرو (سريع المفعول)",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقلام حقن", "فياضانات"),
            iconType = "injection",
            primaryUse = "إنسولين سريع جداً يُحقن قبل الوجبات بـ 5-15 دقيقة.",
            practicalNote = "يجب تناول وجبة الطعام مباشرة بعد الحقن بـ 15 دقيقة تفادياً لهبوط السكر."
        ),
        ActiveIngredient(
            id = 104,
            activeIngredientEn = "Levothyroxine",
            activeIngredientAr = "ليفوتيروكسين (هرمون الغدة الدرقية)",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "تعويض هرمون الغدة الدرقية في حالات قصورها.",
            practicalNote = "يؤخذ صباحاً على معدة فارغة تماماً قبل الإفطار بساعة كاملة مع الماء حصراً، ويفصل عن الشاي والكالسيوم."
        ),
        ActiveIngredient(
            id = 105,
            activeIngredientEn = "Carbimazole",
            activeIngredientAr = "كاربيمازول",
            category = "أدوية السكري والغدد",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط لإنتاج هرمونات الغدة الدرقية في حالات فرط النشاط (الدراق المرعب).",
            practicalNote = "يُحذر المريض من ضرورة مراجعة الطبيب فوراً عند حدوث التهاب حلق أو حمى (للكشف المبكر عن نقص المحببات)."
        ),

        // ==========================================
        // 7. الأدوية الجلدية والموضعية (106-112)
        // ==========================================
        ActiveIngredient(
            id = 106,
            activeIngredientEn = "Hydrocortisone Topical",
            activeIngredientAr = "هيدروكورتيزون موضعي",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة", "مرهم"),
            iconType = "cream",
            primaryUse = "كورتيكوستيرويد موضعي خفيف للحكة، الأكزيما، والتهابات الجلد التحسسية.",
            practicalNote = "لا يُستخدم على الوجه لفترات طويلة أو تحت الضماد العازل لئلا يسبب ترقق الجلد."
        ),
        ActiveIngredient(
            id = 107,
            activeIngredientEn = "Mometasone Furoate",
            activeIngredientAr = "موميتازون فيوروات",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة", "مرهم", "لوشن"),
            iconType = "cream",
            primaryUse = "كورتيزون موضعي متوسط إلى قوي لالتهاب الجلد والأكزيما والصدفية.",
            practicalNote = "يُدهن مرة واحدة يومياً طبقة رقيقة على المناطق المصابة فقط."
        ),
        ActiveIngredient(
            id = 108,
            activeIngredientEn = "Clotrimazole",
            activeIngredientAr = "كلوтримаزول",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة", "بودرة", "تحاميل مهبلية"),
            iconType = "cream",
            primaryUse = "مضاد فطري موضعي للفطريات الجلدية (سعفة القدم، المبيضات).",
            practicalNote = "يُستمر في دهنه لمدة أسبوعين بعد اختفاء الأعراض تماماً لمنع النكس."
        ),
        ActiveIngredient(
            id = 109,
            activeIngredientEn = "Fusidic Acid",
            activeIngredientAr = "حمض الفوسيبيك (فوسيبريد)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة", "مرهم", "قطرات عينية"),
            iconType = "cream",
            primaryUse = "مضاد حيوي موضعي للإنتانات الجلدية البكتيرية والقوباء.",
            practicalNote = "ممتاز لالتهابات الجلد البكتيرية الموضعية؛ لا يُفرط في استخدامه لتجنب المقاومة."
        ),
        ActiveIngredient(
            id = 110,
            activeIngredientEn = "Adapalene",
            activeIngredientAr = "أدابالين (ريتينويد موضعي)",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("جل", "كريمة"),
            iconType = "cream",
            primaryUse = "علاج حب الشباب وتجديد خلايا البشرة المسدودة.",
            practicalNote = "يُستخدم ليلاً فقط؛ يسبب جفاف واحمرار خفيف في الأسابيع الأولى، ويجب استخدام واقي شمس نهاراً."
        ),
        ActiveIngredient(
            id = 111,
            activeIngredientEn = "Permethrin",
            activeIngredientAr = "بيرميثرين",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة / غسول 5%"),
            iconType = "cream",
            primaryUse = "مبيد طفيلي موضعي لعلاج الجرب والقمل.",
            practicalNote = "يُدهن الجسم من الرأس لأخمص القدمين ويُترك لمدة 8-14 ساعة ثم يُغسل جيداً."
        ),
        ActiveIngredient(
            id = 112,
            activeIngredientEn = "Silver Sulfadiazine",
            activeIngredientAr = "سلفاديازين الفضة",
            category = "الأدوية الجلدية والموضعية",
            dosageForms = listOf("كريمة حروق"),
            iconType = "cream",
            primaryUse = "مضاد بكتيري موضعي واسع الطيف للوقاية وعلاج التهابات الحروق والجروح.",
            practicalNote = "يوضع بطبقة سميكة نسبياً فوق الحروق وتُغطى بشاش معقم؛ يلون الجلد بلون رمادي مؤقت."
        ),

        // ==========================================
        // 8. الفيتامينات والمعادن (113-120)
        // ==========================================
        ActiveIngredient(
            id = 113,
            activeIngredientEn = "Cholecalciferol (Vitamin D3)",
            activeIngredientAr = "فيتامين د3 (كوليكالسيفيرول)",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("كبسولات جيلاتينية", "قطرات", "حقن عضلية"),
            iconType = "capsule",
            primaryUse = "دعم امتصاص الكالسيوم وصحة العظام والمناعة.",
            practicalNote = "يُؤخذ مع وجبة تحتوي على دهون صحية لضمان الامتصاص الأمثل لأنه ذائب في الدهون."
        ),
        ActiveIngredient(
            id = 114,
            activeIngredientEn = "Ascorbic Acid (Vitamin C)",
            activeIngredientAr = "فيتامين سي (حامض الأسكوربيك)",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("أقراص", "أقراص فوارة", "شراب"),
            iconType = "tablet",
            primaryUse = "مضاد أكسدة قوي، داعم للمناعة وتصنيع الكولاجين.",
            practicalNote = "الجرعات العالية جداً قد تسبب اضطرابات هضمية وحصى ككلية لدى المستعدين."
        ),
        ActiveIngredient(
            id = 115,
            activeIngredientEn = "Cyanocobalamin (Vitamin B12)",
            activeIngredientAr = "فيتامين ب12 (سيانوكوبالامين / ميثيل كوبالامين)",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("أقراص تحت اللسان", "حقن عضلية", "بخاخ أنفي"),
            iconType = "injection",
            primaryUse = "دعم الأعصاب وتكوين كريات الدم الحمراء وعلاج فقر الدم.",
            practicalNote = "الحقن العضلية تعطى بانتظام حسب وصفة الطبيب لعلاج النقص الشديد أو اعتلال الأعصاب."
        ),
        ActiveIngredient(
            id = 116,
            activeIngredientEn = "Ferrous Sulfate / Fumarate",
            activeIngredientAr = "حديد (كبريتات الحديدوز / فيومرات)",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("أقراص", "شراب", "قطرات"),
            iconType = "tablet",
            primaryUse = "علاج والوقاية من فقر الدم الناجم عن نقص الحديد (الأنيميا).",
            practicalNote = "يلون البراز بلون أسود داكن (طبيعي وغير مقلق)؛ يفضل أخذه على معدة فارغة أو مع عصير ليمون لتحسين الامتصاص."
        ),
        ActiveIngredient(
            id = 117,
            activeIngredientEn = "Calcium Carbonate + Vit D3",
            activeIngredientAr = "كربونات الكالسيوم + فيتامين د",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("أقراص للمضغ", "أقراص فموية"),
            iconType = "tablet",
            primaryUse = "دعم كثافة العظام والوقاية من هشاشة العظام.",
            practicalNote = "يُؤخذ مقسماً على جرعات (أقل من 500 مغ للجرعة الواحدة) لضمان أقصى امتصاص معوي."
        ),
        ActiveIngredient(
            id = 118,
            activeIngredientEn = "Folic Acid (Vitamin B9)",
            activeIngredientAr = "حمض الفوليك (فيتامين ب9)",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "ضروري لانقسام الخلايا وتكوين الدم، وأساسي قبل وأثناء الحمل لتشوهات الأنبوب العصبي.",
            practicalNote = "جرعة 400 ميكروغرام أساسية للنساء الحوامل أو المخططات للحمل."
        ),
        ActiveIngredient(
            id = 119,
            activeIngredientEn = "Zinc Sulfate",
            activeIngredientAr = "كبريتات الزنك",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("أقراص", "شراب", "قطرات"),
            iconType = "tablet",
            primaryUse = "دعم المناعة، التئام الجروح، وتقليل مدة نزلات البرد والإسهال عند الأطفال.",
            practicalNote = "قد يسبب غثيان خفيف إذا أُخذ على معدة فارغة؛ يُفضل بعد الطعام."
        ),
        ActiveIngredient(
            id = 120,
            activeIngredientEn = "Multivitamin Complex",
            activeIngredientAr = "مجموعة الفيتامينات المتعددة (مัลتي فيتامين)",
            category = "الفيتامينات والمعادن",
            dosageForms = listOf("أقراص", "كبسولات", "شراب"),
            iconType = "capsule",
            primaryUse = "تعويض النقص الغذائي العام ودعم الحيوية والنشاط اليومي.",
            practicalNote = "تُؤخذ صباحاً مع وجبة الإفطار لتعزيز الامتصاص وإمداد الجسم بالطاقة طوال اليوم."
        )
    )
}
