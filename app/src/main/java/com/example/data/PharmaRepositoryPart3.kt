package com.example.data

import com.example.model.ActiveIngredient

object PharmaRepositoryPart3 {
    val extraCategoriesPart3 = listOf(
        "أدوية المسالك والبروستات والنقرس",
        "أدوية الغدد والهرمونات الإضافية",
        "أدوية العصبية والنفسية الإضافية",
        "أدوية القلب والضغط والمميعات المتقدمة"
    )

    val ingredientsPart3 = listOf(
        // ==========================================
        // أدوية المسالك والبروستات والنقرس والمرخيات العضلية (236 - 265)
        // ==========================================
        ActiveIngredient(
            id = 236,
            activeIngredientEn = "Allopurinol",
            activeIngredientAr = "ألوبيورينول",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط لإنزيم أوكسيديز الكزانتين لخفض حمض البول في الدم والوقاية من نوبات النقرس.",
            practicalNote = "يُؤخذ بعد الطعام مع شرب وفير من الماء؛ لا يُعالج النوبة الحادة مباشرة بل يمنع تكرارها."
        ),
        ActiveIngredient(
            id = 237,
            activeIngredientEn = "Febuxostat",
            activeIngredientAr = "تيبوكسوستات",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط انتقائي لإنزيم أوكسيديز الكزانتين لخفض حمض البول والتهاب المفاصل النقري.",
            practicalNote = "أكثر انتقائية من الألوبيورينول وأقل تسبباً للحساسية الجلدية."
        ),
        ActiveIngredient(
            id = 238,
            activeIngredientEn = "Colchicine",
            activeIngredientAr = "كولشيسين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد التهاب نوعي لعلاج والوقاية من نوبات النقرس الحادة.",
            practicalNote = "عند ظهور أول علامات النوبة الحادة تُأخذ الجرعة بحذر؛ يسبب إسهالاً كأثر جانبي مبكر."
        ),
        ActiveIngredient(
            id = 239,
            activeIngredientEn = "Tamsulosin",
            activeIngredientAr = "تامسولوسين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("كبسولات مديدة المفعول"),
            iconType = "capsule",
            primaryUse = "حاجب انتقائي لمستقبلات ألفا-1 لإرخاء عضلات البروستاتا وعنق المثانة وتسهيل التبول.",
            practicalNote = "يُؤخذ بعد وجبة الإفطار بثلاثين دقيقة؛ قد يسبب هبوط ضغط انتصابي خفيف."
        ),
        ActiveIngredient(
            id = 240,
            activeIngredientEn = "Finasteride",
            activeIngredientAr = "فيناستريد",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط إنزيم 5-ألفا ريداكتاز لعلاج تضخم البروستاتا الحميد وتساقط الشعر الوراثي.",
            practicalNote = "يُحذر على النساء الحوامل لمس الأقراص المكسورة لخطورتها على الجنين الذكر."
        ),
        ActiveIngredient(
            id = 241,
            activeIngredientEn = "Dutasteride",
            activeIngredientAr = "دوتاستريد",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("كبسولات رخوة"),
            iconType = "capsule",
            primaryUse = "مثبط مزدوج لإنزيم 5-ألفا ريداكتاز (نوع 1 و 2) لتضخم البروستاتا.",
            practicalNote = "عمر نصفي طويل جداً في الجسم؛ الكبسولات لا تُفتح أو تمضغ."
        ),
        ActiveIngredient(
            id = 242,
            activeIngredientEn = "Solifenacin Succinate",
            activeIngredientAr = "سوليفيناسين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد لمستقبلات المسكارين لعلاج فرط نشاط المثانة وسلس البول الإلحاحي.",
            practicalNote = "يسبب جفاف فم وإمساك كآثار جانبية مضادة للكولين."
        ),
        ActiveIngredient(
            id = 243,
            activeIngredientEn = "Tolterodine",
            activeIngredientAr = "تولتيرودين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص ممتدة المفعول"),
            iconType = "tablet",
            primaryUse = "إرخاء عضلات المثانة وتقليل التبول اللاإرادي والإلحاحي.",
            practicalNote = "تُبلع الأقراص كاملة دون كسر أو مضغ."
        ),
        ActiveIngredient(
            id = 244,
            activeIngredientEn = "Baclofen",
            activeIngredientAr = "باكلوفين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مرخي عضلات مركزي لعلاج التشنجات العضلية العصبية والتصلب اللويحي.",
            practicalNote = "لا يُوقف فجأة أبداً بل يُسحب تدريجياً لئلا يسبب هلوسة وتشنجات ارتدادية."
        ),
        ActiveIngredient(
            id = 245,
            activeIngredientEn = "Chlorzoxazone + Paracetamol",
            activeIngredientAr = "كلورزوكسازون + باراسيتامول",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "إرخاء العضلات الهيكلية المتشنجة وتسكين الآلام العضلية.",
            practicalNote = "يسبب نعاساً شديداً؛ يُذر قيادة السيارات بعد تناوله."
        ),
        ActiveIngredient(
            id = 246,
            activeIngredientEn = "Orphenadrine + Paracetamol",
            activeIngredientAr = "أورفينادرين + باراسيتامول",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص", "حقن عضلية"),
            iconType = "tablet",
            primaryUse = "تسكين آلام الظهر الحادة وإرخاء التشنجات العضلية.",
            practicalNote = "له خصائص مضادة للكولين (جفاف فم، زوغان بصر خفيف)."
        ),
        ActiveIngredient(
            id = 247,
            activeIngredientEn = "Thiocolchicoside",
            activeIngredientAr = "ثيوكولتشيكوسايد",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص", "حقن عضلية", "مرهم موضعي"),
            iconType = "injection",
            primaryUse = "مرخي عضلات مركزي مشتق من الكولشيسين لآلام العمود الفقري والتشنجات.",
            practicalNote = "يُستخدم لفترات قصيرة؛ يمنع في الحمل والرضاعة."
        ),
        ActiveIngredient(
            id = 248,
            activeIngredientEn = "Potassium Citrate",
            activeIngredientAr = "سترات البوتاسيوم",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص ممتدة المفعول", "أكياس فوارة"),
            iconType = "tablet",
            primaryUse = "قلونة البول للوقاية من تشكل حصوات حمض البول والكالسيوم.",
            practicalNote = "تُؤخذ مع كمية وفيرة من الماء بعد الوجبات لتجنب تهيج المعدة."
        ),
        ActiveIngredient(
            id = 249,
            activeIngredientEn = "Sildenafil",
            activeIngredientAr = "سيلدينافيل",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط إنزيم PDE-5 لعلاج ضعف الانتصاب وارتفاع الشريان الرئوي.",
            practicalNote = "يمنع منعاً باتاً استخدامه مع أي أدوية تحتوي على النيترات."
        ),
        ActiveIngredient(
            id = 250,
            activeIngredientEn = "Tadalafil",
            activeIngredientAr = "تادالافيل",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط PDE-5 طويل المفعول (حتى 36 ساعة) لضعف الانتصاب وتضخم البروستاتا.",
            practicalNote = "يتميز بعمره النصفى الطويل؛ ممنوع مع النيترات."
        ),
        ActiveIngredient(
            id = 251,
            activeIngredientEn = "Vardenafil",
            activeIngredientAr = "فاردينافيل",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص تذوب بالفم"),
            iconType = "tablet",
            primaryUse = "مثبط PDE-5 لضعف الانتصاب يبدأ مفعوله سريعاً.",
            practicalNote = "الأقراص الذابلة لا تحتاج ماء؛ تتفاعل خطراً مع النيترات."
        ),
        ActiveIngredient(
            id = 252,
            activeIngredientEn = "Mirabegron",
            activeIngredientAr = "ميرابيغرون",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "محفز مستقبلات بيتا-3 الأدرينالية لإرخاء المثانة وعلاج فرط نشاطها.",
            practicalNote = "بديل ممتاز لمضادات الكولين لمن يعانون من جفاف الفم الشديد؛ راقب ضغط الدم."
        ),
        ActiveIngredient(
            id = 253,
            activeIngredientEn = "Pentosan Polysulfate Sodium",
            activeIngredientAr = "بينتوسان بوليسلفات الصوديوم",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "حماية بطانة المثانة وتسكين آلام التهاب المثانة الخلالي.",
            practicalNote = "يؤخذ بانتظام لعدة أسابيع لملاحظة تحسن الأعراض."
        ),
        ActiveIngredient(
            id = 254,
            activeIngredientEn = "Uro-Vaxom",
            activeIngredientAr = "أورو-فاكسوم",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "تحفيز المناعة الذاتية للوقاية من التهابات المسالك البولية المتكررة.",
            practicalNote = "تُؤخذ كبسولة واحدة صباحاً على معدة فارغة لمدة 3 أشهر متتالية."
        ),
        ActiveIngredient(
            id = 255,
            activeIngredientEn = "Alfuzosin",
            activeIngredientAr = "ألفوزوسين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "حاجب ألفا-1 لإرخاء عضلات البروستاتا وتحسين جريان البول.",
            practicalNote = "يؤخذ بعد الوجبة الرئيسية مباشرة لضمان أفضل امتصاص."
        ),
        ActiveIngredient(
            id = 256,
            activeIngredientEn = "Silodosin",
            activeIngredientAr = "سيلودوسين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "حاجب انتقائي عالي لألفا-1 لعلاج أعراض تضخم البروستاتا.",
            practicalNote = "أكثر انتقالية للبروستاتا وأقل هبوطاً للضغط؛ قد يسبب قذفاً رجوعياً مؤقتاً."
        ),
        ActiveIngredient(
            id = 257,
            activeIngredientEn = "Doxazosin",
            activeIngredientAr = "دوكسازوسين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب ألفا-1 مزدوج الاستطباب لارتفاع ضغط الدم وتضخم البروستاتا.",
            practicalNote = "الجرعة الأولى قد تسبب هبوط ضغط انتصابي حاد لذا تأخذ ليلاً بحذر."
        ),
        ActiveIngredient(
            id = 258,
            activeIngredientEn = "Terazosin",
            activeIngredientAr = "تيرازوسين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب ألفا-1 للضغط وتضخم البروستاتا.",
            practicalNote = "تؤخذ الجرعة الأولى عند النوم لتفادي الدوخة وهبوط الضغط المفاجئ."
        ),
        ActiveIngredient(
            id = 259,
            activeIngredientEn = "Methocarbamol",
            activeIngredientAr = "ميثوكاربامول",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص", "حقن"),
            iconType = "tablet",
            primaryUse = "مرخي عضلات هيكلي مركزي للآلام الحادة والتشنجات.",
            practicalNote = "قد يلون البول بلون أخضر أو أسود داكن (أمر سليم وغير ضار)."
        ),
        ActiveIngredient(
            id = 260,
            activeIngredientEn = "Tizanidine",
            activeIngredientAr = "تيزانيدين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "ناهض مستقبلات ألفا-2 مرخي للعضلات وعلاج التشنج العصبي.",
            practicalNote = "يسبب نعاساً قوياً وانخفاضاً في ضغط الدم؛ تبدأ الجرعة تدريجياً."
        ),
        ActiveIngredient(
            id = 261,
            activeIngredientEn = "Dantrolene",
            activeIngredientAr = "دانترولين",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("كبسولات", "حقن"),
            iconType = "capsule",
            primaryUse = "مرخي عضلات يعمل محيطياً على مستوى الألياف العضلية وارتفاع الحرارة الخبيث.",
            practicalNote = "يتطلب مراقبة وظائف الكبد بدقة أثناء العلاج."
        ),
        ActiveIngredient(
            id = 262,
            activeIngredientEn = "Hyoscine + Paracetamol",
            activeIngredientAr = "هيوسين مركب",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص", "تحاميل"),
            iconType = "tablet",
            primaryUse = "مضاد تشنج معوي ومسكن ألم للمغص الكلوي والمعوي.",
            practicalNote = "يجمع بين تسكين الألم وإرخاء التشنج العضلي الأجوف."
        ),
        ActiveIngredient(
            id = 263,
            activeIngredientEn = "Cranberry + D-Mannose",
            activeIngredientAr = "كرانبيري مركب",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أكياس فوارة", "كبسولات"),
            iconType = "tablet",
            primaryUse = "منع التصاق بكتيريا E. coli بجدار المثانة والوقاية الطبيعية من التهابات البول.",
            practicalNote = "مكمل طبيعي ممتاز للوقاية من تكرار التهابات البول النسائية."
        ),
        ActiveIngredient(
            id = 264,
            activeIngredientEn = "Potassium Sodium Hydrogen Citrate",
            activeIngredientAr = "سترات البوتاسيوم والصوديوم",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("حبيبات فوارة"),
            iconType = "tablet",
            primaryUse = "إذابة حصوات حمض البول ومنع ترسبها في البول وتقليل حموضة البول.",
            practicalNote = "تُذاب في الماء وتُشرب بانتظام مع مراقبة درجة حموضة البول (pH)."
        ),
        ActiveIngredient(
            id = 265,
            activeIngredientEn = "Phloroglucinol",
            activeIngredientAr = "فلوروغلوسينول",
            category = "أدوية المسالك والبروستات والنقرس",
            dosageForms = listOf("أقراص", "حقن", "تحاميل"),
            iconType = "tablet",
            primaryUse = "مضاد تشنج عضلي عاضد لا يملك الآثار الجانبية المضادة للكولين.",
            practicalNote = "آمن جداً حتى في فترة الحمل لإزالة التقلصات الرحمية والمعوية."
        ),

        // ==========================================
        // أدوية الغدد والهرمونات الإضافية (266 - 290)
        // ==========================================
        ActiveIngredient(
            id = 266,
            activeIngredientEn = "Prednisolone",
            activeIngredientAr = "بريدنيزولون",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص", "شراب", "حقن"),
            iconType = "tablet",
            primaryUse = "كورتيكوستيرويد جهازي قوي مضاد للالتهاب ومثبط مناعي للحساسية والربو.",
            practicalNote = "يُؤخذ صباحاً مع الطعام لتشابهه مع إفراز الكورتيزول الطبيعي؛ لا يُوقف فجأة."
        ),
        ActiveIngredient(
            id = 267,
            activeIngredientEn = "Methylprednisolone",
            activeIngredientAr = "ميثيل بريدنيزولون",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص", "حقن وريدية/عضلية"),
            iconType = "tablet",
            primaryUse = "كورتيزون جهازي قوي للحالات الالتهابية والحساسية المفرطة وحقن النبضات.",
            practicalNote = "الحقن الوريدية تعطى بإشراف طبي دقيق للمستشفيات."
        ),
        ActiveIngredient(
            id = 268,
            activeIngredientEn = "Dexamethasone Systemic",
            activeIngredientAr = "ديكساميثازون جهازي",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص", "حقن عضلية/وريدية", "شراب"),
            iconType = "injection",
            primaryUse = "كورتيزون جهازي فائق القوة وطويل المفعول للوذمة الدماغية والحساسية الحادة.",
            practicalNote = "قوي جداً ومثبط مناعي عالي؛ لا يُستعمل طويلاً إلا لضرورة قصوى."
        ),
        ActiveIngredient(
            id = 269,
            activeIngredientEn = "Hydrocortisone Systemic",
            activeIngredientAr = "هيدروكورتيزون جهازي",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("حقن", "أقراص"),
            iconType = "injection",
            primaryUse = "تعويض هرموني لقصور قشر الكظر (مرض أديسون) وحالات صدمة الحساسية.",
            practicalNote = "يحاكي الكورتيزون الطبيعي للجسم بدقة."
        ),
        ActiveIngredient(
            id = 270,
            activeIngredientEn = "Deflazacort",
            activeIngredientAr = "ديفلازاكورت",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص", "معلق"),
            iconType = "tablet",
            primaryUse = "كورتيكوستيرويد خفيف التأثير نسبياً على العظام وتاثيرات الاستقلاب.",
            practicalNote = "يُعتبر مفضلاً أحياناً لتقليل التأثيرات الجانبية على العظام."
        ),
        ActiveIngredient(
            id = 271,
            activeIngredientEn = "Ethinylestradiol + Levonorgestrel",
            activeIngredientAr = "إيثينيل استراديول مركب",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص هرمونية مركبة"),
            iconType = "tablet",
            primaryUse = "منع الحمل الفموي، تنظيم الدورة الشهرية، وعلاج حب الشباب.",
            practicalNote = "تُؤخذ حبة يومياً بانتظام في نفس الساعة تماماً."
        ),
        ActiveIngredient(
            id = 272,
            activeIngredientEn = "Drospirenone + Ethinylestradiol",
            activeIngredientAr = "دросپيرينون مركب (ياسمين)",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مانع حمل فموي لا يسبب احتباس السوائل ويقلل أعراض ما قبل الحيض.",
            practicalNote = "مستحضر هرموني متقدم يحاكي الهرمونات الطبيعية."
        ),
        ActiveIngredient(
            id = 273,
            activeIngredientEn = "Dydrogesterone",
            activeIngredientAr = "ديدروجسترون (دوفاستون)",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "تثبيت الحمل، علاج اضطرابات الدورة، وعلاج بطانة الرحم المهاجرة.",
            practicalNote = "لا يمنع الحمل بل يثبته؛ يُؤخذ بانتظام حسب إرشادات الطبيب."
        ),
        ActiveIngredient(
            id = 274,
            activeIngredientEn = "Progesterone Vaginal",
            activeIngredientAr = "بروجسترون مهبلي",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("جل مهبلي", "تحاميل مهبلية"),
            iconType = "cream",
            primaryUse = "دعم وتثبيت الحمل (خاصة في تقنيات الإخصاب المساعد وأطفال الأنابيب).",
            practicalNote = "تُستعمل مهبلياً بحسب التعليمات الدقيقة؛ قد تسبب إفرازات موضعية."
        ),
        ActiveIngredient(
            id = 275,
            activeIngredientEn = "Clomifene Citrate",
            activeIngredientAr = "كلوميفين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "تحفيز الإباضة وعلاج العقم الناتج عن نقص الإباضة لدى النساء.",
            practicalNote = "يُؤخذ في أيام محددة من الدورة الشهرية."
        ),
        ActiveIngredient(
            id = 276,
            activeIngredientEn = "Cabergoline",
            activeIngredientAr = "كابرجولين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "ناهض دوباميني لخفض هرمون الحليب (البرولاكتين) وعلاج أورام النخامية.",
            practicalNote = "يُؤخذ غالباً مرتين أسبوعياً مع الوجبة لتقليل الغثيان."
        ),
        ActiveIngredient(
            id = 277,
            activeIngredientEn = "Bromocriptine",
            activeIngredientAr = "بروموكريبتين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص", "كبسولات"),
            iconType = "tablet",
            primaryUse = "خفض هرمون الحليب، علاج العقم، وبعض حالات الشلل الرعاش.",
            practicalNote = "يؤخذ مع الوجبة تماماً لتجنب الهبوط الانتصابي والغثيان."
        ),
        ActiveIngredient(
            id = 278,
            activeIngredientEn = "Liothyronine",
            activeIngredientAr = "ليوثايرونين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "هرمون درقي نشط سريع المفعول لقصور الدرق والغيبوبة الدرقية.",
            practicalNote = "له مفعول سريع وقوي مقارنة بالليفوتيروكسين."
        ),
        ActiveIngredient(
            id = 279,
            activeIngredientEn = "Propylthiouracil",
            activeIngredientAr = "بروبيل ثيوراسيل",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "علاج فرط نشاط الغدة الدرقية (ويُفضل في الشهور الأولى من الحمل).",
            practicalNote = "أكثر أماناً في الثلث الأول من الحمل مقارنة بالكاربيمازول."
        ),
        ActiveIngredient(
            id = 280,
            activeIngredientEn = "Alendronate Sodium",
            activeIngredientAr = "الندرونات",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص أسبوعية"),
            iconType = "tablet",
            primaryUse = "بيسفوسفونات لعلاج والوقاية من هشاشة العظام عبر تثبيط هدم العظم.",
            practicalNote = "تُؤخذ صباحاً على معدة فارغة تماماً مع كوب ماء كبير والبقاء واقفاً 30 دقيقة."
        ),
        ActiveIngredient(
            id = 281,
            activeIngredientEn = "Zoledronic Acid",
            activeIngredientAr = "زوليدرونيك أسيد",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("حقن وريدية"),
            iconType = "injection",
            primaryUse = "بيسفوسفونات قوي جداً يُعطى كحقنة وريدية سنوية لعلاج هشاشة العظام.",
            practicalNote = "قد يسبب أعراضاً تشبه الإنفلونزا ليوم أو يومين بعد التسريب."
        ),
        ActiveIngredient(
            id = 282,
            activeIngredientEn = "Ibandronate",
            activeIngredientAr = "إيباندرونات",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص شهرية", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "بيسفوسفونات شهري أو وريدي لعلاج هشاشة العظام بعد اليأس.",
            practicalNote = "الأقراص تؤخذ مرة واحدة شهرياً بنفس الشروط الصارمة."
        ),
        ActiveIngredient(
            id = 283,
            activeIngredientEn = "Calcitonin Nasal",
            activeIngredientAr = "كالسيتونين بخاخ",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("بخاخ أنفي", "حقن"),
            iconType = "inhaler",
            primaryUse = "هرمون لتنظيم الكالسيوم وتقليل آلام كسور هشاشة العظام.",
            practicalNote = "البخاخ الأنفي يُبدل بين فتحتي الأنف يومياً."
        ),
        ActiveIngredient(
            id = 284,
            activeIngredientEn = "Desmopressin",
            activeIngredientAr = "ديزموبريسين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص", "بخاخ أنفي", "حقن"),
            iconType = "tablet",
            primaryUse = "مشابه هرموني مضاد لإدرار البول (للبول السكري الكاذب والتبول الليلي).",
            practicalNote = "يجب تقليل شرب السوائل ليلاً مع أخذه لمنع التسمم بالماء."
        ),
        ActiveIngredient(
            id = 285,
            activeIngredientEn = "Oxytocin Injection",
            activeIngredientAr = "أوكسيتوسين حقن",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("حقن وريدية/عضلية"),
            iconType = "injection",
            primaryUse = "تحريض المخاض والتقلصات الرحمية ومنع النزف التالي للولادة.",
            practicalNote = "يُعطى بتسريب وريدي دقيق تحت مراقبة نبض الجنين والرحم."
        ),
        ActiveIngredient(
            id = 286,
            activeIngredientEn = "Methylergometrine",
            activeIngredientAr = "ميثيل إرغومترين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص", "حقن"),
            iconType = "injection",
            primaryUse = "قبض عضلات الرحم لإيقاف النزف التالي للولادة.",
            practicalNote = "يمنع تماماً أثناء الحمل وقبل خروج رأس الجنين."
        ),
        ActiveIngredient(
            id = 287,
            activeIngredientEn = "Letrozole",
            activeIngredientAr = "ليتروزول",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط إنزيم الأروماتاز لعلاج سرطان الثدي وتحفيز الإباضة.",
            practicalNote = "يقلل تصنيع الاستروجين في الجسم بشكل شبه تام."
        ),
        ActiveIngredient(
            id = 288,
            activeIngredientEn = "Tamoxifen",
            activeIngredientAr = "تاموكسيفين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد انتقائي لمستقبلات الاستروجين لعلاج والوقاية من سرطان الثدي.",
            practicalNote = "يُؤخذ بانتظام لعدة سنوات حسب البروتوكول الأورامي."
        ),
        ActiveIngredient(
            id = 289,
            activeIngredientEn = "Orlistat",
            activeIngredientAr = "أورليستات",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "مثبط لإنزيمات الليباز المعوية لتقليل امتصاص الدهون الغذائية لإنقاص الوزن.",
            practicalNote = "يؤخذ مع الوجبات المحتوية على دهون؛ يسبب إسهال دهني إذا كانت دسمة."
        ),
        ActiveIngredient(
            id = 290,
            activeIngredientEn = "Somatropin",
            activeIngredientAr = "سوماتروبين",
            category = "أدوية الغدد والهرمونات الإضافية",
            dosageForms = listOf("أقلام حقن تحت الجلد"),
            iconType = "injection",
            primaryUse = "علاج قصور النمو لدى الأطفال ونقص هرمون النمو.",
            practicalNote = "يُحفظ في الثلاجة ويُحقن تحت الجلد بانتظام يومياً."
        ),

        // ==========================================
        // أدوية العصبية والنفسية الإضافية (291 - 320)
        // ==========================================
        ActiveIngredient(
            id = 291,
            activeIngredientEn = "Sodium Valproate",
            activeIngredientAr = "فالبروات الصوديوم (ديباكين)",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "شراب", "حقن"),
            iconType = "tablet",
            primaryUse = "مضاد صرع ومثبت للمزاج لعلاج نوبات الصرع واضطراب ثنائي القطب.",
            practicalNote = "يُحذر في الحمل؛ يتطلب مراقبة وظائف الكبد والصفائح."
        ),
        ActiveIngredient(
            id = 292,
            activeIngredientEn = "Oxcarbazepine",
            activeIngredientAr = "أوكسكاربازيبين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "مضاد صرع لعلاج النوبات الجزئية، وهو مشتق أحدث وأفضل تحملاً من الكاربابيمازيبين.",
            practicalNote = "يُراقب مستوى الصوديوم في الدم لاحتمال تسببه بنقص صوديوم الدم."
        ),
        ActiveIngredient(
            id = 293,
            activeIngredientEn = "Levetiracetam",
            activeIngredientAr = "ليفيتيراسيتام",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "شراب", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "مضاد صرع حديث وآمن للسيطرة على مختلف أنواع نوبات الصرع.",
            practicalNote = "قليل التفاعلات الدوائية مع الأدوية الأخرى؛ ممتاز للحوامل."
        ),
        ActiveIngredient(
            id = 294,
            activeIngredientEn = "Lamotrigine",
            activeIngredientAr = "لاموتريجين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص قابلة للمضغ/للتذويب"),
            iconType = "tablet",
            primaryUse = "مضاد صرع ومثبت للمزاج لاضطراب ثنائي القطب.",
            practicalNote = "الجرعة ترفع ببطء شديد لتجنب الطفح الجلدي الخطير."
        ),
        ActiveIngredient(
            id = 295,
            activeIngredientEn = "Topiramate",
            activeIngredientAr = "توبيراميت",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "كبسولات مرشوشة"),
            iconType = "tablet",
            primaryUse = "مضاد صرع، وقاية من الشقيقة، ومساعد لإنقاص الوزن.",
            practicalNote = "يشجع على شرب الماء بكثرة لمنع تشكل حصى الكلى."
        ),
        ActiveIngredient(
            id = 296,
            activeIngredientEn = "Phenytoin",
            activeIngredientAr = "فنيتوين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("كبسولات", "حقن وريدية"),
            iconType = "capsule",
            primaryUse = "مضاد صرع تقليدي للسيطرة على النوبات التوترية الارتجاجية.",
            practicalNote = "له هامش أمان ضيق؛ يسبب تضخماً في اللثة."
        ),
        ActiveIngredient(
            id = 297,
            activeIngredientEn = "Sumatriptan",
            activeIngredientAr = "سوماتريبتان",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "بخاخ أنفي", "حقن تحت الجلد"),
            iconType = "tablet",
            primaryUse = "ناهض مستقبلات تريپتان لإسعاف نوبات الصداع النصفي (الشقيقة) الحادة.",
            practicalNote = "يُؤخذ عند بدء نوبة الشقيقة مباشرة؛ ممنوع لمريض القلب."
        ),
        ActiveIngredient(
            id = 298,
            activeIngredientEn = "Rizatriptan",
            activeIngredientAr = "ريزاتريبتان",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص تذوب بالفم"),
            iconType = "tablet",
            primaryUse = "إسعاف نوبات الشقيقة الحادة بامتصاص سريع تحت اللسان.",
            practicalNote = "الأقراص الذابلة لا تتطلب ماء؛ تؤخذ فور بدء الصداع."
        ),
        ActiveIngredient(
            id = 299,
            activeIngredientEn = "Venlafaxine",
            activeIngredientAr = "فلافاكسين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("كبسولات ممتدة المفعول"),
            iconType = "capsule",
            primaryUse = "علاج الاكتئاب، اضطراب القلق العام، والرهاب الاجتماعي.",
            practicalNote = "قد يرفع ضغط الدم لذا يجب مراقبة الضغط بانتظام."
        ),
        ActiveIngredient(
            id = 300,
            activeIngredientEn = "Duloxetine",
            activeIngredientAr = "دولوكسيتين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("كبسولات معوية"),
            iconType = "capsule",
            primaryUse = "علاج الاكتئاب، آلام الاعتلال العصبي السكري، وفيبروميالغيا.",
            practicalNote = "الكبسولات لا تفتح أو تسحق لئلا تتخرب المادة الفعالة."
        ),
        ActiveIngredient(
            id = 301,
            activeIngredientEn = "Amitriptyline",
            activeIngredientAr = "أميتريبتيلين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد اكتئاب ثلاثي الحلقات، يستخدم للوقاية من الشقيقة وآلام الأعصاب.",
            practicalNote = "يؤخذ ليلاً بسبب تسببه بنعاس قوي؛ له آثار مضادة للكولين."
        ),
        ActiveIngredient(
            id = 302,
            activeIngredientEn = "Citalopram",
            activeIngredientAr = "سيتالوبرام",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "قطرات"),
            iconType = "tablet",
            primaryUse = "مضاد اكتئاب وقلق (SSRI).",
            practicalNote = "جرعة يومية قصوى محددة لتجنب إطالة فترة QT القلبية."
        ),
        ActiveIngredient(
            id = 303,
            activeIngredientEn = "Paroxetine",
            activeIngredientAr = "باروكستين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "علاج الاكتئاب، الرهاب الاجتماعي، واضطراب الهلع.",
            practicalNote = "أعراض الانسحاب عند إيقافه قوية جداً لذا يجب سحبه تدريجياً."
        ),
        ActiveIngredient(
            id = 304,
            activeIngredientEn = "Mirtazapine",
            activeIngredientAr = "ميرتازابين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص تذوب بالفم", "أقراص عادية"),
            iconType = "tablet",
            primaryUse = "مضاد اكتئاب رباعي الحلقات يحسن النوم ويزيد الشهية والوزن.",
            practicalNote = "خيار ممتاز للمرضى الذين يعانون من الأرق ونقص الوزن."
        ),
        ActiveIngredient(
            id = 305,
            activeIngredientEn = "Risperidone",
            activeIngredientAr = "ريسبريدون",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "شراب", "محلول"),
            iconType = "tablet",
            primaryUse = "مضاد ذهان غير نمطي لعلاج الفصام، الهوس، والاضطرابات السلوكية.",
            practicalNote = "قد يرفع هرمون الحليب (البرولاكتين) مسبباً اضطرابات هرمونية."
        ),
        ActiveIngredient(
            id = 306,
            activeIngredientEn = "Haloperidol",
            activeIngredientAr = "هالوبيريدول",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "شراب", "حقن"),
            iconType = "injection",
            primaryUse = "مضاد ذهان تقليدي قوي للحالات الذهانية الحادة والهياج.",
            practicalNote = "يرتبط بحدوث أعراض خارج هرمية وتشنجات عضلية علاجية."
        ),
        ActiveIngredient(
            id = 307,
            activeIngredientEn = "Lorazepam",
            activeIngredientAr = "لورازيبام",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "حقن"),
            iconType = "tablet",
            primaryUse = "مضاد قلق ومهدئ ومانع للصرع الحاد (بنزوديازيبين).",
            practicalNote = "دواء خاضع للرقابة؛ آمن نسبياً كبديل كبدي عند كبار السن."
        ),
        ActiveIngredient(
            id = 308,
            activeIngredientEn = "Bromazepam",
            activeIngredientAr = "برومازيبام",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد قلق وتوتر عضلي واسترخاء عصبي.",
            practicalNote = "دواء خاضع للرقابة الطبية المخدرة؛ يسبب اعتياداً."
        ),
        ActiveIngredient(
            id = 309,
            activeIngredientEn = "Zolpidem",
            activeIngredientAr = "زولبيديم",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "منوم سريع ومقيد لعلاج الأرق قصير الأمد.",
            practicalNote = "يؤخذ مباشرة قبل النوم على معدة فارغة؛ دواء خاضع للرقابة."
        ),
        ActiveIngredient(
            id = 310,
            activeIngredientEn = "Eszopiclone",
            activeIngredientAr = "إسزوبيكلون",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "منوم لعلاج صعوبات النوم والأرق الحاد والمزمن.",
            practicalNote = "قد يترك طعماً مراً في الفم صباح اليوم التالي."
        ),
        ActiveIngredient(
            id = 311,
            activeIngredientEn = "Methylphenidate",
            activeIngredientAr = "ميثيل فينيدات",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "كبسولات مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "منشط عصبي مركزي لعلاج اضطراب نقص الانتباه وفرط الحركة (ADHD).",
            practicalNote = "دواء خاضع لجدول الرقابة الصارم؛ يُعطى صباحاً لئلا يسبب أرقاً."
        ),
        ActiveIngredient(
            id = 312,
            activeIngredientEn = "Rivastigmine",
            activeIngredientAr = "ريفاستيغمين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("كبسولات", "لصقات جلدية"),
            iconType = "capsule",
            primaryUse = "مثبط أستيل كولين إستيراز لعلاج ألزهايمر والخرف المصاحب لباركنسون.",
            practicalNote = "اللصقات الجلدية تبدل يومياً وتوضع على جلد نظيف."
        ),
        ActiveIngredient(
            id = 313,
            activeIngredientEn = "Memantine",
            activeIngredientAr = "ميمانتين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص", "شراب"),
            iconType = "tablet",
            primaryUse = "مضاد مستقبلات NMDA لعلاج حالات ألزهايمر المتوسطة إلى الشديدة.",
            practicalNote = "يحمي الخلايا العصبية من السمية الغلوتاماتية."
        ),
        ActiveIngredient(
            id = 314,
            activeIngredientEn = "Levodopa + Carbidopa",
            activeIngredientAr = "ليفودوبا مركب (سينيميت)",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص عادية و مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "تعويض الدوبامين في الدماغ لعلاج مرض باركنسون (الشلل الرعاش).",
            practicalNote = "يُفضل أخذه قبل الأكل بساعة أو بعده بساعتين."
        ),
        ActiveIngredient(
            id = 315,
            activeIngredientEn = "Pramipexole",
            activeIngredientAr = "براميبكسول",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "ناهض دوباميني لعلاج باركنسون ومتلازمة تململ الساقين.",
            practicalNote = "قد يسبب نوبات نوم مفاجئة نهاراً؛ يحذر قيادة السيارات."
        ),
        ActiveIngredient(
            id = 316,
            activeIngredientEn = "Propranolol",
            activeIngredientAr = "بروبرانولول",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب بيتا غير انتقائي لارتفاع الضغط، تسارع القلب، وقلق الأداء.",
            practicalNote = "يمنع في الربو لتعارضه مع قصبات الهواء."
        ),
        ActiveIngredient(
            id = 317,
            activeIngredientEn = "Flunarizine",
            activeIngredientAr = "فلوناريزين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب كالسيوم وقائي من نوبات الصداع النصفي وعلاج الدوار.",
            practicalNote = "يؤخذ ليلاً؛ قد يسبب زيادة شهية ووزن أحياناً."
        ),
        ActiveIngredient(
            id = 318,
            activeIngredientEn = "Dimenhydrinate",
            activeIngredientAr = "ديمينهيدرينات",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد هيستامين ومضاد إقياء للوقاية من دوار الحركة والسفر والغثيان.",
            practicalNote = "يؤخذ قبل السفر بـ 30 دقيقة؛ يسبب نعاساً واضحاً."
        ),
        ActiveIngredient(
            id = 319,
            activeIngredientEn = "Meclizine",
            activeIngredientAr = "ميكليزين",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص للمضغ"),
            iconType = "tablet",
            primaryUse = "علاج دوار الحركة، دوار المتاهة، وغثيان الحمل.",
            practicalNote = "أقل تسبيباً للنعاس مقارنة ببعض مضادات الهيستامين الأخرى."
        ),
        ActiveIngredient(
            id = 320,
            activeIngredientEn = "Modafinil",
            activeIngredientAr = "مودافينيل",
            category = "أدوية العصبية والنفسية الإضافية",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "منشط عصبي لتحسين اليقظة ومحاربة النعاس المفرط واضطرابات النعاس.",
            practicalNote = "يُؤخذ صباحاً؛ دواء خاضع للرقابة الطبية."
        ),

        // ==========================================
        // أدوية القلب والضغط والمميعات المتقدمة (321 - 350)
        // ==========================================
        ActiveIngredient(
            id = 321,
            activeIngredientEn = "Apixaban",
            activeIngredientAr = "أبيكسابان",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد تخثر فموي مباشر (DOAC) للوقاية من الجلطات والرجفان الأذيني.",
            practicalNote = "لا يحتاج لفحص سيولة دوري (INR)؛ يؤخذ مرتين يومياً."
        ),
        ActiveIngredient(
            id = 322,
            activeIngredientEn = "Dabigatran",
            activeIngredientAr = "دابيغاتران",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("كبسولات"),
            iconType = "capsule",
            primaryUse = "مضاد تثبيط مباشر للثرومبين للوقاية من السكتات والجلطات.",
            practicalNote = "الكبسولات لا تفتح أو تُخرج من الغلاف الأصلي لئلا تتخرب بالرطوبة."
        ),
        ActiveIngredient(
            id = 323,
            activeIngredientEn = "Enoxaparin Sodium",
            activeIngredientAr = "إنوكسابارين",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("حقن معبأة مسبقاً تحت الجلد"),
            iconType = "injection",
            primaryUse = "هيبارين منخفض الوزن الجزيئي للوقاية وعلاج الجلطات.",
            practicalNote = "تُحقن تحت الجلد في جدار البطن بالتناوب؛ لا تفرك مكان الحقن."
        ),
        ActiveIngredient(
            id = 324,
            activeIngredientEn = "Acetylsalicylic Acid Low Dose",
            activeIngredientAr = "أسبرين أطفال (وقاية)",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص ملبسة معوية"),
            iconType = "tablet",
            primaryUse = "مانع لتجمع الصفائح الدموية بجرعة منخفضة للوقاية من الجلطات القلبية.",
            practicalNote = "يؤخذ بعد الوجبة لحماية جدار المعدة."
        ),
        ActiveIngredient(
            id = 325,
            activeIngredientEn = "Ticagrelor",
            activeIngredientAr = "تيكاجريلور",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد تجمع صفائح قوي متطور لمتلازمات الشريان التاجي الحادة.",
            practicalNote = "يُؤخذ مرتين يومياً؛ قد يسبب ضيق تنفس مؤقت عابر."
        ),
        ActiveIngredient(
            id = 326,
            activeIngredientEn = "Valsartan + Sacubitril",
            activeIngredientAr = "فالسارتان + ساكوبيتريل",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "علاج قصور القلب المتقدم عبر دمج ARB مع مثبط نبريليسين.",
            practicalNote = "يُفصل 36 ساعة على الأقل بين إيقاف ACEi وبدء إنترستو."
        ),
        ActiveIngredient(
            id = 327,
            activeIngredientEn = "Perindopril",
            activeIngredientAr = "بيريندوبريل",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط ACE طويل المفعول لارتفاع الضغط وقصور القلب.",
            practicalNote = "جرعة مرة واحدة يومياً صباحاً."
        ),
        ActiveIngredient(
            id = 328,
            activeIngredientEn = "Olmesartan",
            activeIngredientAr = "أولميسارتان",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد مستقبلات أنجيوتنسين (ARB) قوي لخفض ضغط الدم.",
            practicalNote = "فعال جداً في خفض الضغط خلال 24 ساعة."
        ),
        ActiveIngredient(
            id = 329,
            activeIngredientEn = "Nebivolol",
            activeIngredientAr = "نيبيفولول",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب بيتا متطور يحرر أكسيد النيتريك لتوسيع الأوعية وخفض الضغط.",
            practicalNote = "أقل تسبباً ببرودة الأطراف مقارنة بحواجب بيتا التقليدية."
        ),
        ActiveIngredient(
            id = 330,
            activeIngredientEn = "Carvedilol",
            activeIngredientAr = "كارفيديلول",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "حاجب بيتا وألفا مزدوج لقصور القلب وارتفاع الضغط.",
            practicalNote = "يؤخذ مع الوجبة الغذائية تماماً لتقليل هبوط الضغط الانتصابي."
        ),
        ActiveIngredient(
            id = 331,
            activeIngredientEn = "Verapamil",
            activeIngredientAr = "فيراباميل",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "حاجب قنوات كالسيوم لارتفاع الضغط، الذبحة، وتسارع نبض القلب.",
            practicalNote = "يسبب إمساكاً شديداً كأثر جانبي شائع."
        ),
        ActiveIngredient(
            id = 332,
            activeIngredientEn = "Diltiazem",
            activeIngredientAr = "ديلتيازيم",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص", "كبسولات مديدة"),
            iconType = "tablet",
            primaryUse = "حاجب قنوات كالسيوم للضغط، الذبحة الصدرية، وعلاج الشرج.",
            practicalNote = "يؤثر على معدل ضربات القلب؛ يراقب النبض بانتظام."
        ),
        ActiveIngredient(
            id = 333,
            activeIngredientEn = "Hydralazine",
            activeIngredientAr = "هيدرالازين",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص", "حقن"),
            iconType = "tablet",
            primaryUse = "موسع وعائي مباشر لارتفاع ضغط الدم.",
            practicalNote = "قد يسبب تسارع نبض انعكاسي وصداع وعائي."
        ),
        ActiveIngredient(
            id = 334,
            activeIngredientEn = "Eplerenone",
            activeIngredientAr = "إبلرينون",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مدر بول انتقائي حافظ للبوتاسيوم ومضاد لمستقبلات الألدوستيرون لحماية القلب.",
            practicalNote = "أكثر انتقائية من السبيرونولاكتون وأقل تسبباً للآثار الهرمونية الجانبية."
        ),
        ActiveIngredient(
            id = 335,
            activeIngredientEn = "Ezetimibe",
            activeIngredientAr = "إيزيمايب",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "خافض كولسترول عبر منع امتصاصه من الأمعاء.",
            practicalNote = "يمكن مشاركته مع أدوية الستاتين لتعزيز خفض الكولسترول."
        ),
        ActiveIngredient(
            id = 336,
            activeIngredientEn = "Ezetimibe + Atorvastatin",
            activeIngredientAr = "إيزيمايب مركب",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص مركبة"),
            iconType = "tablet",
            primaryUse = "خفض مزدوج للكولسترول (منع امتصاص وتثبيط تصنيع الكبد).",
            practicalNote = "قرص واحد يومياً يجمع القوتين العلاجيتين."
        ),
        ActiveIngredient(
            id = 337,
            activeIngredientEn = "Ivabradine",
            activeIngredientAr = "إيفابرادين",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "إبطاء نبض القلب المنتظم عبر تثبيط العقدة الجيبية لقصور القلب.",
            practicalNote = "يُؤخذ مع الوجبات؛ قد يسبب ومضات ضوئية بصرية مؤقتة."
        ),
        ActiveIngredient(
            id = 338,
            activeIngredientEn = "Amiodarone",
            activeIngredientAr = "أميودارون",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص", "حقن وريدية"),
            iconType = "tablet",
            primaryUse = "مضاد اضطراب نظم قلبي قوي جداً للبطيني وفوق البطيني.",
            practicalNote = "له عمر نصفي طويل جداً وله تأثيرات على الغدة الدرقية."
        ),
        ActiveIngredient(
            id = 339,
            activeIngredientEn = "Propafenone",
            activeIngredientAr = "بروبافينون",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد اضطراب نظم قلبي من الفئة 1C للرجفان والأعراض الأذينية.",
            practicalNote = "يؤخذ بانتظام حسب إرشادات اختصاصي القلبية."
        ),
        ActiveIngredient(
            id = 340,
            activeIngredientEn = "Torasemide",
            activeIngredientAr = "توراسيميد",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص", "حقن"),
            iconType = "tablet",
            primaryUse = "مدر بول عروي طويل المفعول وأكثر توافراً حيوياً لعلاج الوذمات وقصور القلب.",
            practicalNote = "فعال حتى لدى المرضى الذين لديهم مقاومة للفوروسيمايد."
        ),
        ActiveIngredient(
            id = 341,
            activeIngredientEn = "Indapamide",
            activeIngredientAr = "إنداباميد",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "مدر بول شبيه بالثيازيد مع تأثير موسع للشرايين لارتفاع الضغط.",
            practicalNote = "يؤخذ صباحاً لئلا يسبب إزعاجاً بولياً ليلياً."
        ),
        ActiveIngredient(
            id = 342,
            activeIngredientEn = "Chlortalidone",
            activeIngredientAr = "كلورتاليدون",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مدر بول ثيازايدي طويل المفعول وقوي لارتفاع الضغط.",
            practicalNote = "أطول عمراً وأقوى فعالية من الهيدروكلوروثيازيد."
        ),
        ActiveIngredient(
            id = 343,
            activeIngredientEn = "Bumetanide",
            activeIngredientAr = "بوميتانيد",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص", "حقن"),
            iconType = "tablet",
            primaryUse = "مدر بول عروي قوي جداً للوذمات الحادة.",
            practicalNote = "يستخدم بحذر مع مراقبة شوارد الدم."
        ),
        ActiveIngredient(
            id = 344,
            activeIngredientEn = "Isosorbide Mononitrate",
            activeIngredientAr = "إيزوسوربايد مونونيترات",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص ممتدة المفعول"),
            iconType = "tablet",
            primaryUse = "وقاية طويلة الأمد من نوبات الذبحة الصدرية وقصور القلب.",
            practicalNote = "الأقراص مديدة المفعول تؤخذ صباحاً لتوفير فترة خالية من النترات ليلاً."
        ),
        ActiveIngredient(
            id = 345,
            activeIngredientEn = "Aliskiren",
            activeIngredientAr = "أليسكيرين",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مثبط مباشر لرينين الدم لعلاج ارتفاع ضغط الدم.",
            practicalNote = "يمنع منعاً باتاً مشاركته مع ACEi أو ARB لدى مرضى السكري."
        ),
        ActiveIngredient(
            id = 346,
            activeIngredientEn = "Candesartan",
            activeIngredientAr = "كانديسارتان",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد مستقبلات أنجيوتنسين (ARB) لارتفاع الضغط وقصور القلب.",
            practicalNote = "ارتباط قوي بمستقبلات AT1 لتأثير ضاغط ممتد."
        ),
        ActiveIngredient(
            id = 347,
            activeIngredientEn = "Irbesartan",
            activeIngredientAr = "إيربيسارتان",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد مستقبلات أنجيوتنسين (ARB) وحماية الكلى لمرضى السكري.",
            practicalNote = "جرعة مرة يومياً؛ ممتاز للسيطرة على الضغط الكلوي."
        ),
        ActiveIngredient(
            id = 348,
            activeIngredientEn = "Telmisartan",
            activeIngredientAr = "تلبيسارتان",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص"),
            iconType = "tablet",
            primaryUse = "مضاد ARB بأطول عمر نصفي (24 ساعة كاملة) لحماية القلب والضغط.",
            practicalNote = "يحافظ على استقرار ضغط الدم طوال الـ 24 ساعة بدقة عالية."
        ),
        ActiveIngredient(
            id = 349,
            activeIngredientEn = "Trimetazidine",
            activeIngredientAr = "ترييماتازيدين",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص ممتدة المفعول"),
            iconType = "tablet",
            primaryUse = "دعم استقلاب طاقة عضلة القلب والوقاية من نوبات الذبحة الصدرية.",
            practicalNote = "يؤخذ مع الوجبات الرئيسية بانتظام."
        ),
        ActiveIngredient(
            id = 350,
            activeIngredientEn = "Ranolazine",
            activeIngredientAr = "رانولازين",
            category = "أدوية القلب والضغط والمميعات المتقدمة",
            dosageForms = listOf("أقراص مديدة المفعول"),
            iconType = "tablet",
            primaryUse = "مضاد نقص تروية إكليلية لعلاج الذبحة الصدرية المزمنة.",
            practicalNote = "لا يؤثر بشكل مباشر على ضغط الدم أو نبض القلب، بل يحسن كفاءة استخدام خلايا القلب."
        )
    )
}
