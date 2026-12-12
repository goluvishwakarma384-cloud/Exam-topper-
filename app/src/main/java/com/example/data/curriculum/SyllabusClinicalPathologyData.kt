package com.example.data.curriculum

import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 3: Clinical Pathology (10 chapters).
 */
object SyllabusClinicalPathologyData {

    internal fun quickChapter(
        id: String,
        subjectId: String,
        unitName: String,
        order: Int,
        titleEn: String,
        titleHi: String,
        summaryEn: String,
        summaryHi: String,
        principleEn: String,
        principleHi: String,
        procedureEn: String,
        procedureHi: String,
        topicPairs: List<Triple<String, String, List<Pair<String, String>>>>,
        ranges: List<ReferenceRangeRow> = emptyList(),
        headers: List<String> = emptyList(),
        rows: List<ComparisonTableRow> = emptyList(),
        flow: List<String> = emptyList(),
        flowchartSteps: List<String> = flow,
        hyEn: List<String>,
        hyHi: List<String>,
        revEn: List<String>,
        revHi: List<String>
    ): SyllabusChapter = masterChapter(
        id = id,
        subjectId = subjectId,
        unitName = unitName,
        orderIndex = order,
        titleEn = titleEn,
        titleHi = titleHi,
        summaryEn = summaryEn,
        summaryHi = summaryHi,
        principleEn = principleEn,
        principleHi = principleHi,
        procedureEn = procedureEn,
        procedureHi = procedureHi,
        topics = topicPairs.mapIndexed { i, (tEn, tHi, subs) ->
            topicNode("${id}_t${i + 1}", tEn, tHi, summaryEn.take(160), summaryHi.take(160), subs)
        },
        normalRanges = ranges,
        tableHeaders = headers,
        tableRows = rows,
        flowchartSteps = flowchartSteps,
        highYieldPointsEn = hyEn,
        highYieldPointsHi = hyHi,
        revisionNotesEn = revEn,
        revisionNotesHi = revHi
    )

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "clinpath_urine_bodyfluids",
            subjectId = "clinical_pathology",
            unitName = "Unit 1: Urinalysis",
            order = 1,
            titleEn = "Routine Urine Physical & Chemical Examination",
            titleHi = "रूटीन मूत्र का भौतिक एवं रासायनिक परीक्षण",
            summaryEn = "Urine collection types (first morning, midstream clean-catch, 24-hr), preservatives (Toluene, Thymol, 40% Formalin, Boric acid), physical parameters (volume, color, odor, specific gravity, pH), dipstick & chemical tests (Benedict, Heat & Acetic acid, SSA, Rothera, Hay's, Fouchet, Ehrlich).",
            summaryHi = "मूत्र संग्रहण, परिरक्षक (टॉल्यूइन, थायमोल, फॉर्मेलिन), भौतिक जांच (रंग, pH, विशिष्ट गुरुत्व) तथा रासायनिक परीक्षण (बेनेडिक्ट, रोथेरा, हेज, फौचेट)।",
            principleEn = "Specific Gravity measures solute density via Urinometer (calibrate at 15-20 C; +/-0.001 per 3 C) or Refractometer. Dipstick Glucose uses Glucose Oxidase; Benedict's detects ALL reducing sugars.",
            principleHi = "यूरिनोमीटर/रिफ्रैक्टोमीटर से विशिष्ट गुरुत्व मापते हैं। डिपस्टिक केवल ग्लूकोज पकड़ता है जबकि बेनेडिक्ट सभी रिड्यूसिंग शुगर जांचता है।",
            procedureEn = "Examine fresh urine within 1-2 hours (standing urine turns alkaline as bacteria convert urea to ammonia). Perform physical check, dipstick immersion, and confirmatory chemical assays.",
            procedureHi = "ताजे मूत्र की जांच 1-2 घंटे में करें। भौतिक जांच, डिपस्टिक व रासायनिक परीक्षण करें।",
            topicPairs = listOf(
                Triple("Collection, Preservatives & Physical Exam", "संग्रहण, परिरक्षक व भौतिक जांच", listOf("Toluene = Best general chemical preservative" to "टॉल्यूइन: सर्वोत्तम सामान्य परिरक्षक", "40% Formalin = Preserves casts & cells" to "40% फॉर्मेलिन: कास्ट्स व कोशिका संरक्षण")),
                Triple("Chemical Examination & Dipstick", "रासायनिक परीक्षण एवं डिपस्टिक", listOf("Heat & Acetic Acid / SSA (Protein)" to "हीट एवं एसिटिक एसिड (प्रोटीन)", "Rothera (Ketones), Hay's (Bile Salts), Fouchet (Bile Pigments)" to "रोथेरा, हेज और फौचेट टेस्ट"))
            ),
            ranges = listOf(
                ReferenceRangeRow("24-Hr Urine Volume", "800 - 2000 mL/day (Adult)", "Polyuria > 2500 mL; Oliguria < 400 mL; Anuria < 100 mL"),
                ReferenceRangeRow("Specific Gravity", "1.005 - 1.030", "Fixed at 1.010 in Chronic Renal Failure (Isosthenuria)"),
                ReferenceRangeRow("Urine pH", "4.6 - 8.0 (avg 6.0)", "Alkaline in Proteus UTI & vegetarian diet")
            ),
            headers = listOf("Constituent", "Classic Test", "Positive Finding"),
            rows = listOf(
                ComparisonTableRow("Glucose", "Benedict's / Dipstick", "Green -> Yellow -> Orange -> Brick-red"),
                ComparisonTableRow("Protein", "Heat & Acetic Acid / SSA", "Persistent white cloudiness"),
                ComparisonTableRow("Ketones", "Rothera's Nitroprusside", "Purple permanganate ring"),
                ComparisonTableRow("Bile Salts / Pigments", "Hay's Sulfur / Fouchet", "Sulfur sinks / Blue-green filter paper")
            ),
            hyEn = listOf("Fixed Specific Gravity at 1.010 (Isosthenuria) is classic for Chronic Renal Failure.", "Toluene is best chemical preservative; 40% Formalin best preserves casts & cells.", "Boric acid preserves urine for bacterial culture."),
            hyHi = listOf("क्रॉनिक रीनल फेल्योर में विशिष्ट गुरुत्व 1.010 पर स्थिर (आइसोस्थेन्यूरिया) हो जाता है।", "टॉल्यूइन सामान्य परिरक्षक और 40% फॉर्मेलिन कास्ट्स के लिए सर्वोत्तम है।"),
            revEn = listOf("First morning urine is most concentrated (ideal for pregnancy hCG & casts).", "Ehrlich's aldehyde test detects Urobilinogen (cherry red)."),
            revHi = listOf("सुबह का पहला मूत्र सबसे सघन होता है।")
        ),
        quickChapter(
            id = "clinpath_urine_microscopy",
            subjectId = "clinical_pathology",
            unitName = "Unit 1: Urinalysis",
            order = 2,
            titleEn = "Urine Microscopy (Casts, Crystals & Cells)",
            titleHi = "मूत्र सूक्ष्मदर्शी परीक्षण (कास्ट्स, क्रिस्टल एवं कोशिकाएं)",
            summaryEn = "Centrifugation of 10-12 mL urine at 1500-2000 rpm for 5 min, RBCs, Pus cells, Epithelial cells, Tamm-Horsfall mucoprotein casts (Hyaline, RBC, WBC, Granular, Waxy, Fatty), and Acidic vs Alkaline crystals.",
            summaryHi = "मूत्र अवसाद में RBC, पस सेल्स, एपिथीलियल सेल्स, कास्ट्स (हायलिन, RBC, WBC, ग्रैनुलर, वैक्सी) और अम्लीय/क्षारीय क्रिस्टल की पहचान।",
            principleEn = "Urinary casts are cylindrical molds of renal tubules formed from Tamm-Horsfall mucoprotein (Uromodulin). Cast type identifies exact renal pathology.",
            principleHi = "यूरिनरी कास्ट्स टैम-हॉर्सफॉल म्यूकोप्रोटीन से किडनी की नलिकाओं में बनते हैं।",
            procedureEn = "Centrifuge 10 mL fresh urine at 1500 rpm for 5 min, resuspend 0.5 mL sediment, place 1 drop on slide with coverslip, inspect under 10x (lowered condenser) then 40x.",
            procedureHi = "10 mL मूत्र को 1500 rpm पर 5 मिनट सेंट्रीफ्यूज कर अवसाद की 1 बूंद 10x व 40x पर जांचें।",
            topicPairs = listOf(
                Triple("Urinary Casts & Clinical Meaning", "यूरिनरी कास्ट्स व नैदानिक अर्थ", listOf("RBC Cast = Acute Glomerulonephritis" to "RBC कास्ट: ग्लोमेरुलोनेफ्राइटिस", "WBC Cast = Pyelonephritis; Waxy = CRF" to "WBC: पायलोनेफ्राइटिस; वैक्सी: CRF")),
                Triple("Normal & Abnormal Crystals", "सामान्य एवं असामान्य क्रिस्टल", listOf("Acidic: Calcium Oxalate (Envelope), Uric Acid, Cystine (Hexagonal)" to "अम्लीय: कैल्शियम ऑक्सालेट (लिफाफा), सिस्टीन", "Alkaline: Triple Phosphate (Coffin-lid)" to "क्षारीय: ट्रिपल फॉस्फेट (कॉफिन-लिड)"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Urine RBCs / Pus Cells", "RBC: 0-2 /HPF | WBC: 0-5 /HPF", "Pyuria (>5 WBC/HPF) suggests UTI"),
                ReferenceRangeRow("Hyaline Casts", "0 - 2 /LPF (Normal after exercise)", "All cellular/waxy/broad casts are pathological")
            ),
            hyEn = listOf("Tamm-Horsfall protein (Uromodulin) forms the matrix of ALL urinary casts.", "Calcium oxalate = Envelope/Dumbbell; Triple phosphate = Coffin-lid; Cystine = Hexagonal (always abnormal)."),
            hyHi = listOf("सभी कास्ट्स टैम-हॉर्सफॉल प्रोटीन से बनते हैं।", "कैल्शियम ऑक्सालेट लिफाफे के आकार के तथा ट्रिपल फॉस्फेट कॉफिन-लिड आकार के होते हैं।"),
            revEn = listOf("RBC Cast = Glomerulonephritis; WBC Cast = Pyelonephritis; Fatty Cast (Maltese cross) = Nephrotic Syndrome.", "Broad Waxy Cast = Renal failure cast."),
            revHi = listOf("वैक्सी/ब्रॉड कास्ट क्रॉनिक रीनल फेल्योर दर्शाते हैं।")
        ),
        quickChapter(
            id = "clinpath_special_urine",
            subjectId = "clinical_pathology",
            unitName = "Unit 1: Urinalysis",
            order = 3,
            titleEn = "Special Urine Tests (Bence-Jones, Porphyrins & Microalbumin)",
            titleHi = "विशेष मूत्र परीक्षण (बेंस-जोन्स प्रोटीन, पॉर्फिरिन व माइक्रोएल्ब्यूमिन)",
            summaryEn = "Thermal precipitation test for Bence-Jones protein (Multiple Myeloma), Watson-Schwartz test for Porphobilinogen, Hemosiderin (Prussian blue), Esbach albuminometer, and 24-hr urine protein/ACR.",
            summaryHi = "बेंस-जोन्स प्रोटीन (40-60 C अवक्षेपण), पॉर्फोबिलिनोजेन (वाटसन-श्वार्ट्ज), हीमोसिडेरिन और 24-घंटे मूत्र प्रोटीन जांच।",
            principleEn = "Bence-Jones proteins (monoclonal light chains) precipitate uniquely at 40-60 C, redissolve on boiling (100 C), and reappear on cooling back to 60 C.",
            principleHi = "बेंस-जोन्स प्रोटीन 40-60 C पर अवक्षेपित होते हैं, 100 C पर घुल जाते हैं और ठंडा होने पर पुनः दिखते हैं।",
            procedureEn = "Heat filtered acidic urine (pH 4.9) slowly in a water bath with thermometer: observe turbidity appearing at 40-60 C and clearing at 100 C.",
            procedureHi = "अम्लीय छने मूत्र को वाटर बाथ में धीरे-धीरे गर्म कर 40-60 C पर धुंधलापन व 100 C पर साफ होना देखें।",
            topicPairs = listOf(
                Triple("Bence-Jones & Proteinuria", "बेंस-जोन्स एवं प्रोटीनुरिया", listOf("Dipstick MISSES Bence-Jones (detects albumin only)" to "डिपस्टिक बेंस-जोन्स नहीं पकड़ता", "Nephrotic Proteinuria > 3.5 g/24 hrs" to "नेफ्रोटिक प्रोटीनुरिया > 3.5 ग्राम/दिन")),
                Triple("Porphyrins & Hemosiderin", "पॉर्फिरिन एवं हीमोसिडेरिन", listOf("Watson-Schwartz Test -> Acute Intermittent Porphyria" to "वाटसन-श्वार्ट्ज: पॉर्फिरिया", "Prussian Blue -> Hemosiderinuria (Intravascular hemolysis)" to "हीमोसिडेरिन्यूरिया"))
            ),
            hyEn = listOf("Routine urine dipstick does NOT detect Bence-Jones proteins; use SSA or Heat test.", "Watson-Schwartz test detects Porphobilinogen (insoluble in chloroform/butanol)."),
            hyHi = listOf("मूत्र डिपस्टिक बेंस-जोन्स प्रोटीन नहीं पकड़ता; इसके लिए हीट टेस्ट या SSA उपयोग करें।"),
            revEn = listOf("Bence-Jones temp: Precipitates 40-60 C, Dissolves 100 C."),
            revHi = listOf("बेंस-जोन्स 40-60 C पर अवक्षेपित और 100 C पर घुलता है।")
        ),
        quickChapter(
            id = "clinpath_stool_exam",
            subjectId = "clinical_pathology",
            unitName = "Unit 2: Stool, Semen & Sputum",
            order = 4,
            titleEn = "Stool Routine, Occult Blood & Parasite Examination",
            titleHi = "मल का रूटीन, ऑकल्ट ब्लड एवं परजीवी परीक्षण",
            summaryEn = "Macroscopic clues (rice-water in Cholera, pea-soup in Typhoid, clay-colored in Obstructive jaundice, melena), Saline & Lugol's Iodine wet mounts, Concentration methods (ZnSO4 flotation, Formalin-ether sedimentation), Occult blood (Guaiac/FIT), and Sudan III fat.",
            summaryHi = "मल का स्थूल परीक्षण (चावल-पानी मल हैजा में, मिट्टी जैसा ऑब्सट्रक्टिव पीलिया में), सेलाइन व आयोडीन माउंट, कंसंट्रेशन विधियां और ऑकल्ट ब्लड (FIT/ग्वैक)।",
            principleEn = "Saline mount detects motile trophozoites & helminth eggs; Lugol's Iodine stains cyst nuclei & glycogen. FIT (Immunochemical occult blood) specifically detects human globin without diet restrictions.",
            principleHi = "सेलाइन माउंट गतिशील ट्रोफोजोइट्स दिखाता है; आयोडीन सिस्ट के केंद्रक रंगता है। FIT मानव हीमोग्लोबिन के लिए विशिष्ट है।",
            procedureEn = "Place 1 drop Normal Saline on left and 1 drop Lugol's Iodine on right of slide; emulsify stool mucus/blood flecks, apply coverslips, scan 10x then 40x.",
            procedureHi = "स्लाइड के बाएं भाग में सेलाइन व दाएं में आयोडीन की 1-1 बूंद लेकर मल मिलाएं और 10x व 40x पर जांचें।",
            topicPairs = listOf(
                Triple("Wet Mounts & Concentration", "वेट माउंट एवं कंसंट्रेशन", listOf("Zinc Sulfate Flotation (SG 1.18)" to "जिंक सल्फेट फ्लोटेशन", "Formalin-Ether Sedimentation (Best overall)" to "फॉर्मेलिन-ईथर सेडिमेंटेशन")),
                Triple("Occult Blood & Steatorrhea", "ऑकल्ट ब्लड एवं स्टियटोरिया", listOf("FIT requires NO meat/diet restriction unlike Guaiac" to "FIT में आहार प्रतिबंध नहीं", "Sudan III Stain -> Steatorrhea" to "सुडान-III: वसा जांच"))
            ),
            hyEn = listOf("Rice-water stool = Vibrio cholerae; Red currant jelly = Intussusception; Clay-colored = Obstructive jaundice.", "Examine liquid stool within 30 minutes for motile Entamoeba histolytica trophozoites (never refrigerate).", "Charcot-Leyden crystals in stool indicate eosinophil breakdown / parasitic infection."),
            hyHi = listOf("चावल के पानी जैसा मल हैजा (Vibrio cholerae) की पहचान है।", "अमीबा ट्रोफोजोइट जांच हेतु मल को 30 मिनट में जांचें।"),
            revEn = listOf("Kato-Katz thick smear quantifies helminth egg load (eggs/gram).", "FIT > Guaiac for colorectal cancer screening."),
            revHi = listOf("मल में शार्कोट-लेडेन क्रिस्टल परजीवी संक्रमण दर्शाते हैं।")
        ),
        quickChapter(
            id = "clinpath_semen_analysis",
            subjectId = "clinical_pathology",
            unitName = "Unit 2: Stool, Semen & Sputum",
            order = 5,
            titleEn = "Semen Analysis (WHO 6th Edition Criteria)",
            titleHi = "वीर्य विश्लेषण (WHO 6th Edition मानदंड)",
            summaryEn = "Abstinence (2-7 days), liquefaction time, volume, pH, Neubauer sperm concentration (1:20 formalin-bicarbonate), motility grading, Kruger morphology, vitality (Eosin-Nigrosin), and seminal fructose.",
            summaryHi = "2-7 दिन का संयम, द्रवीकरण समय, आयतन, pH, शुक्राणु गणना (न्यूबॉयर चैंबर), गतिशीलता, आकृति, जीवितता (इओसिन-नाइग्रोसिन) एवं फ्रक्टोज परीक्षण।",
            principleEn = "Eosin-Nigrosin vitality stain: Live sperm exclude Eosin (remain WHITE); Dead sperm stain PINK/RED. Seminal fructose (Resorcinol-HCl) assesses seminal vesicle patency.",
            principleHi = "इओसिन-नाइग्रोसिन में जीवित शुक्राणु सफेद तथा मृत शुक्राणु गुलाबी-लाल दिखते हैं। फ्रक्टोज सेमिनल वेसिकल की कार्यक्षमता बताता है।",
            procedureEn = "Incubate sample at 37 C for 20-30 min for liquefaction -> assess wet motility within 60 min -> dilute 1:20 in sodium bicarbonate-formalin -> count in Neubauer chamber.",
            procedureHi = "37 C पर द्रवीकरण -> 60 मिनट के भीतर गतिशीलता जांच -> 1:20 तनुकरण से न्यूबॉयर चैंबर में गणना।",
            topicPairs = listOf(
                Triple("WHO Reference Limits", "WHO मानक मान", listOf("Azoospermia (0), Oligozoospermia (<16 M/mL), Asthenozoospermia" to "एजोस्पर्मिया, ओलिगोजोस्पर्मिया", "Teratozoospermia (<4% normal morphology)" to "टेराटोजोस्पर्मिया (<4% सामान्य आकृति)")),
                Triple("Vitality & Fructose", "जीवितता एवं फ्रक्टोज", listOf("Eosin-Nigrosin: Live = White, Dead = Pink" to "इओसिन-नाइग्रोसिन स्टेन", "Absent Fructose = Vas deferens / Ejaculatory duct block" to "फ्रक्टोज अनुपस्थित: वास अवरोध"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Semen Volume & pH", ">= 1.4 mL | pH >= 7.2", "Liquefaction: 15 - 60 minutes"),
                ReferenceRangeRow("Sperm Concentration", ">= 16 million/mL (>= 39M total)", "WHO 6th edition (2021)"),
                ReferenceRangeRow("Motility / Vitality / Morph", "Total >= 42% (PR >= 30%) | Vitality >= 54% | Normal >= 4%", "Check within 1 hr")
            ),
            hyEn = listOf("Optimal sexual abstinence is 2 - 7 days; never use spermicidal latex condoms.", "In Eosin-Nigrosin stain: Dead sperms stain PINK; Live sperms remain UNSTAINED/WHITE.", "Seminal fructose is secreted by the Seminal Vesicles."),
            hyHi = listOf("वीर्य जांच हेतु 2-7 दिन का संयम आवश्यक है।", "इओसिन-नाइग्रोसिन में मृत शुक्राणु गुलाबी और जीवित सफेद रहते हैं।"),
            revEn = listOf("WHO 6th Edition: Vol >= 1.4 mL, Conc >= 16 M/mL, PR >= 30%, Morph >= 4%."),
            revHi = listOf("वीर्य का सामान्य pH >= 7.2 (क्षारीय) होता है।")
        ),
        quickChapter(
            id = "clinpath_sputum_exam",
            subjectId = "clinical_pathology",
            unitName = "Unit 2: Stool, Semen & Sputum",
            order = 6,
            titleEn = "Sputum Examination & NTEP AFB Grading",
            titleHi = "बलगम (Sputum) परीक्षण एवं NTEP AFB ग्रेडिंग",
            summaryEn = "NTEP 2-sample protocol (Spot + Early Morning), Bartlett quality criteria (<10 squamous epithelial cells, >25 PMNs/LPF), macroscopic clues (rusty, currant jelly, pink frothy), ZN AFB microscopy & grading, and Petroff's 4% NaOH concentration.",
            summaryHi = "NTEP 2-सैंपल नियम, गुणवत्ता मानदंड, रंग के संकेत (रस्टी-निमोनिया), ZN AFB ग्रेडिंग तथा पेट्रॉफ (4% NaOH) कंसंट्रेशन विधि।",
            principleEn = "Good sputum has <10 squamous epithelial cells/LPF (rules out saliva). Petroff's 4% NaOH digests mucus and kills non-AFB flora before concentration.",
            principleHi = "उत्तम बलगम में स्क्वैमस सेल <10/LPF होनी चाहिए। पेट्रॉफ विधि में 4% NaOH म्यूकस घोलता है।",
            procedureEn = "Pick purulent fleck with stick -> make 2x3 cm oval smear -> air dry & heat fix -> ZN stain (20% H2SO4) or Auramine-O fluorescence -> grade under 100x oil.",
            procedureHi = "बलगम से 2x3 सेमी स्मीयर बनाकर ZN स्टेन (20% H2SO4) करें और 100x पर AFB ग्रेडिंग करें।",
            topicPairs = listOf(
                Triple("Macroscopic & Asthma Elements", "भौतिक संकेत एवं अस्थमा तत्व", listOf("Rusty = S. pneumoniae; Currant jelly = Klebsiella" to "रस्टी: न्यूमोकोकस; करंट जेली: क्लेबसिएला", "Curschmann spirals & Charcot-Leyden = Asthma" to "अस्थमा: कर्षमैन स्पाइरल")),
                Triple("NTEP Grading & Concentration", "NTEP ग्रेडिंग व कंसंट्रेशन", listOf("Scanty (1-9/100), 1+, 2+, 3+ (>10/OIF)" to "AFB ग्रेडिंग (स्केन्टी से 3+)", "Petroff (4% NaOH) & NALC-NaOH" to "पेट्रॉफ (4% NaOH)"))
            ),
            hyEn = listOf("Rusty sputum = Pneumococcal pneumonia; Red currant jelly = Klebsiella; Pink frothy = Pulmonary edema.", "Curschmann spirals, Creola bodies, and Charcot-Leyden crystals are classic for Bronchial Asthma.", "3+ AFB grade = >10 AFB per oil immersion field (examine 20 fields)."),
            hyHi = listOf("जंग जैसा बलगम न्यूमोकोकल निमोनिया और गुलाबी झागदार बलगम पल्मोनरी एडिमा में मिलता है।"),
            revEn = listOf("Spot + Early Morning sputum required under NTEP.", "Good sputum: <10 epithelial cells and >25 pus cells per LPF."),
            revHi = listOf("3+ AFB = प्रति ऑयल इमर्शन फील्ड 10 से अधिक AFB।")
        ),
        quickChapter(
            id = "clinpath_csf_analysis",
            subjectId = "clinical_pathology",
            unitName = "Unit 3: Body Fluids & POCT",
            order = 7,
            titleEn = "CSF Analysis & Meningitis Differentiation",
            titleHi = "सेरेब्रोस्पाइनल फ्लूइड (CSF) विश्लेषण एवं मेनिन्जाइटिस",
            summaryEn = "Lumbar puncture (L3-L4/L4-L5), 3-tube protocol (Chemistry, Microbiology, Hematology), Traumatic tap vs Subarachnoid hemorrhage (Xanthochromia), Fuchs-Rosenthal chamber, Pandy's globulin test, and Bacterial vs Viral vs Tuberculous Meningitis.",
            summaryHi = "लम्बर पंक्चर (L3-L4/L4-L5), 3-ट्यूब नियम, जैन्थोक्रोमिया, फुक्स-रोसेन्थल चैंबर तथा बैक्टीरियल, वायरल व TB मेनिन्जाइटिस में अंतर।",
            principleEn = "Process CSF STAT (<1 hr) before WBC lysis. Xanthochromia (pink/yellow supernatant) confirms true Subarachnoid Hemorrhage vs traumatic tap.",
            principleHi = "CSF की जांच 1 घंटे में करें। पीला सुपरनैटेंट (जैन्थोक्रोमिया) सबएराक्नॉइड रक्तस्राव की पुष्टि करता है।",
            procedureEn = "Tube 1: Protein/Glucose/ADA; Tube 2: Gram stain, India Ink (Cryptococcus), Culture; Tube 3: Fuchs-Rosenthal / Neubauer WBC count + cytospin DLC.",
            procedureHi = "ट्यूब 1: प्रोटीन/ग्लूकोज; ट्यूब 2: ग्राम/इंडिया इंक/कल्चर; ट्यूब 3: सेल काउंट व DLC।",
            topicPairs = listOf(
                Triple("3-Tube Protocol & Cell Count", "3-ट्यूब प्रोटोकॉल व सेल गणना", listOf("Tube 1 Chem, Tube 2 Micro, Tube 3 Cell Count" to "ट्यूब 1 केमिस्ट्री, 2 माइक्रो, 3 सेल काउंट", "Fuchs-Rosenthal Chamber (Depth 0.2 mm, Vol 3.2 uL)" to "फुक्स-रोसेन्थल चैंबर")),
                Triple("Meningitis Differential", "मेनिन्जाइटिस अंतर", listOf("Bacterial: Turbid, Neutrophils, High Prot, Very Low Glucose" to "बैक्टीरियल: न्यूट्रोफिल, बहुत कम ग्लूकोज", "TB: Cobweb clot, Lymphocytes, High ADA" to "TB: कॉबवेब क्लॉट व उच्च ADA"))
            ),
            ranges = listOf(
                ReferenceRangeRow("CSF Appearance & WBC", "Crystal Clear | 0 - 5 Lymphocytes/uL", "Opening pressure: 60-180 mm H2O"),
                ReferenceRangeRow("CSF Protein & Glucose", "Protein 15-45 mg/dL | Glucose 45-80 mg/dL", "CSF glucose ~60-70% of blood glucose")
            ),
            headers = listOf("CSF Feature", "Bacterial Meningitis", "Tuberculous Meningitis"),
            rows = listOf(
                ComparisonTableRow("Appearance", "Turbid / Purulent", "Opalescent + Cobweb coagulum"),
                ComparisonTableRow("Predominant Cells", "Neutrophils (1000-10,000/uL)", "Lymphocytes (100-500/uL)"),
                ComparisonTableRow("Protein / Glucose", "Markedly HIGH / VERY LOW", "HIGH / LOW; High ADA")
            ),
            hyEn = listOf("Cobweb coagulum (pellicle) on standing CSF is classic for Tuberculous Meningitis.", "India Ink wet mount detects encapsulated Cryptococcus neoformans.", "Pandy's test (saturated phenol) detects elevated CSF Globulins."),
            hyHi = listOf("CSF में कॉबवेब क्लॉट TB मेनिन्जाइटिस की पहचान है।", "इंडिया इंक माउंट क्रिप्टोकोकस दर्शाता है।"),
            revEn = listOf("Adult LP site: L3-L4 or L4-L5.", "Always draw simultaneous blood glucose with CSF glucose."),
            revHi = listOf("वयस्कों में लम्बर पंक्चर L3-L4 या L4-L5 पर किया जाता है।")
        ),
        quickChapter(
            id = "clinpath_serous_synovial",
            subjectId = "clinical_pathology",
            unitName = "Unit 3: Body Fluids & POCT",
            order = 8,
            titleEn = "Serous (Pleural/Ascitic) & Synovial Body Fluids",
            titleHi = "सिनोवियल, प्लूरल एवं पेरिटोनियल (बॉडी फ्लूइड) विश्लेषण",
            summaryEn = "Transudate vs Exudate via Light's Criteria (Pleural fluid) & SAAG >= 1.1 g/dL (Ascitic fluid), Rivalta test, Pleural ADA, and Synovial fluid analysis (Mucin clot, String test, Polarized microscopy for Gout MSU vs Pseudogout CPPD).",
            summaryHi = "लाइट्स मानदंड (ट्रांस्यूडेट बनाम एक्स्यूडेट), जलोदर में SAAG (>=1.1 g/dL), प्लूरल ADA तथा सिनोवियल द्रव में गाउट (MSU) व स्यूडोगाउट (CPPD) क्रिस्टल।",
            principleEn = "Light's Criteria for Exudate: Fluid/Serum Protein > 0.5 OR Fluid/Serum LDH > 0.6 OR Fluid LDH > 2/3 ULN. SAAG = Serum Albumin - Ascitic Albumin (>= 1.1 g/dL = Portal Hypertension).",
            principleHi = "लाइट्स मानदंड में प्रोटीन अनुपात > 0.5 या LDH अनुपात > 0.6 एक्स्यूडेट दर्शाता है। SAAG >= 1.1 पोर्टल हाइपरटेंशन बताता है।",
            procedureEn = "Use Sodium Heparin/EDTA for synovial fluid (NEVER oxalate/lithium heparin whose crystals mimic MSU/CPPD!). Examine under polarized light with red compensator.",
            procedureHi = "सिनोवियल द्रव में ऑक्सालेट से बचें; ध्रुवीकृत माइक्रोस्कोप से क्रिस्टल जांचें।",
            topicPairs = listOf(
                Triple("Light's Criteria & SAAG", "लाइट्स मानदंड एवं SAAG", listOf("Transudate: SG < 1.015, Protein < 3 g/dL" to "ट्रांस्यूडेट: प्रोटीन < 3 g/dL", "Pleural ADA > 40 U/L = TB Pleural Effusion" to "प्लूरल ADA > 40 U/L = TB")),
                Triple("Synovial Fluid Crystals", "सिनोवियल क्रिस्टल जांच", listOf("Gout (MSU): Needle-shaped, NEGATIVELY birefringent" to "गाउट (MSU): सुई जैसा क्रिस्टल", "Pseudogout (CPPD): Rhomboid, POSITIVELY birefringent" to "स्यूडोगाउट (CPPD): रोम्बॉइड क्रिस्टल"))
            ),
            hyEn = listOf("Gout = MSU needle-shaped negatively birefringent crystals; Pseudogout = CPPD rhomboid positively birefringent crystals.", "Normal synovial fluid string test = 4-6 cm (Hyaluronic acid).", "SAAG >= 1.1 g/dL indicates Portal Hypertension (Cirrhosis)."),
            hyHi = listOf("गाउट में सुई जैसे MSU क्रिस्टल तथा स्यूडोगाउट में रोम्बॉइड CPPD क्रिस्टल मिलते हैं।"),
            revEn = listOf("Light's criteria: Protein ratio > 0.5 or LDH ratio > 0.6 = Exudate."),
            revHi = listOf("प्लूरल द्रव में ADA > 40 U/L टीबी का संकेत है।")
        ),
        quickChapter(
            id = "clinpath_gastric_juice",
            subjectId = "clinical_pathology",
            unitName = "Unit 3: Body Fluids & POCT",
            order = 9,
            titleEn = "Gastric & Duodenal Juice Analysis",
            titleHi = "गैस्ट्रिक एवं ड्यूओडेनल जूस विश्लेषण",
            summaryEn = "Gastric secretion (Parietal cells -> HCl & Intrinsic Factor; Chief cells -> Pepsinogen), BAO, MAO after Pentagastrin, Achlorhydria, Zollinger-Ellison syndrome, Topfer's reagent, and H. pylori Rapid Urease Test.",
            summaryHi = "आमाशय रस (HCl व इंट्रिंसिक फैक्टर), BAO/MAO, पेंटागैस्ट्रिन परीक्षण, एक्लोरहाइड्रिया, जोलिंगर-एलिसन सिंड्रोम और H. pylori जांच।",
            principleEn = "Free HCl (pH 1.5-2.0) is titrated with N/10 NaOH using Topfer's indicator; Total acidity uses Phenolphthalein.",
            principleHi = "मुक्त HCl का अनुमापन N/10 NaOH व टॉपफर इंडिकेटर द्वारा किया जाता है।",
            procedureEn = "Collect fasting aspirate via Ryle's tube for BAO (1 hr), inject Pentagastrin (6 ug/kg), collect MAO samples. Screen H. pylori by Rapid Urease Test (RUT) / Urea Breath Test.",
            procedureHi = "राइल्स ट्यूब से BAO व पेंटागैस्ट्रिन के बाद MAO लें; H. pylori हेतु रैपिड यूरिएज टेस्ट करें।",
            topicPairs = listOf(
                Triple("Gastric Acidity & Zollinger-Ellison", "गैस्ट्रिक अम्लता व जोलिंगर-एलिसन", listOf("Topfer's Reagent -> Free HCl" to "टॉपफर रिएजेंट: मुक्त HCl", "BAO/MAO > 0.6 = Zollinger-Ellison Syndrome" to "BAO/MAO > 0.6: जोलिंगर-एलिसन")),
                Triple("Achlorhydria & H. pylori", "एक्लोरहाइड्रिया एवं H. pylori", listOf("True Achlorhydria = Pernicious Anemia" to "पर्निशियस एनीमिया", "Boas-Oppler bacilli in Gastric Carcinoma" to "बोआस-ऑपलर बैसिलाई"))
            ),
            hyEn = listOf("Parietal (oxyntic) cells secrete both HCl and Intrinsic Factor.", "Pentagastrin is the preferred stimulant for MAO; BAO/MAO > 0.6 diagnoses Zollinger-Ellison."),
            hyHi = listOf("पैरिएटल कोशिकाएं HCl तथा इंट्रिंसिक फैक्टर दोनों स्रावित करती हैं।"),
            revEn = listOf("Normal fasting gastric pH: 1.5 - 2.5."),
            revHi = listOf("सामान्य गैस्ट्रिक pH: 1.5 से 2.5।")
        ),
        quickChapter(
            id = "clinpath_pregnancy_poct",
            subjectId = "clinical_pathology",
            unitName = "Unit 3: Body Fluids & POCT",
            order = 10,
            titleEn = "Pregnancy Tests (UPT / Beta-hCG) & POCT",
            titleHi = "गर्भावस्था परीक्षण (UPT / Beta-hCG) एवं POCT",
            summaryEn = "hCG alpha/beta subunits, lateral flow sandwich UPT card (20-25 mIU/mL sensitivity), High-dose Hook effect in molar pregnancy, Ectopic pregnancy doubling time, and Point-of-Care Testing (POCT) QC.",
            summaryHi = "बीटा-hCG संरचना, सैंडविच इम्यूनोक्रोमैटोग्राफी (UPT कार्ड), संवेदनशीलता (25 mIU/mL), हुक इफेक्ट और POCT गुणवत्ता नियंत्रण।",
            principleEn = "Lateral Flow Sandwich Assay captures Beta-hCG at Test (T) line with colloidal gold anti-beta-hCG antibodies; Control (C) line validates reagent migration.",
            principleHi = "UPT कार्ड में सैंडविच इम्यूनोक्रोमैटोग्राफी द्वारा बीटा-hCG को टेस्ट (T) व कंट्रोल (C) लाइन से पहचाना जाता है।",
            procedureEn = "Add 3 drops first morning urine to sample well, read strictly at 3-5 min (never >10 min). Confirm C line is present.",
            procedureHi = "सुबह के पहले मूत्र की 3 बूंदें कार्ड में डालकर 3-5 मिनट में पढ़ें; कंट्रोल लाइन (C) अनिवार्य है।",
            topicPairs = listOf(
                Triple("hCG Biology & UPT Cards", "hCG जीवविज्ञान व UPT कार्ड", listOf("Beta-subunit unique; Alpha shared with LH/FSH/TSH" to "बीटा-सबयूनिट विशिष्ट है", "Doubles every 48 hrs in early pregnancy" to "हर 48 घंटे में दोगुना होता है")),
                Triple("Hook Effect & POCT QC", "हुक इफेक्ट एवं POCT QC", listOf("High-dose Hook Effect in Molar Pregnancy -> Dilute urine 1:10" to "मोलर गर्भावस्था में हुक इफेक्ट", "Invalid if Control (C) band missing" to "कंट्रोल लाइन न होने पर टेस्ट अमान्य"))
            ),
            hyEn = listOf("Beta-hCG doubles every 48 hrs in normal early pregnancy; peaks at 8-10 weeks.", "High-dose Hook Effect causes false-negative UPT in Hydatidiform Mole (resolved by 1:10 urine dilution)."),
            hyHi = listOf("सामान्य गर्भावस्था में बीटा-hCG हर 48 घंटे में दोगुना होता है।", "कंट्रोल लाइन (C) न दिखने पर परीक्षण अमान्य होता है।"),
            revEn = listOf("UPT sensitivity: 20 - 25 mIU/mL."),
            revHi = listOf("UPT कार्ड की संवेदनशीलता 20-25 mIU/mL होती है।")
        )
    )
}
