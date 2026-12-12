package com.example.data.curriculum

import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete Hematology Master Syllabus — Part 3 (Chapters 21 to 30):
 * 21. ESR and CRP
 * 22. Reticulocyte Count
 * 23. Absolute Eosinophil Count
 * 24. Peripheral Blood Smear Examination
 * 25. Complete Blood Count (CBC) — preserves legacy ID `heme_cbc_anticoagulants`
 * 26. RBC Indices: MCV, MCH, MCHC and RDW
 * 27. Hematology Laboratory Instruments
 * 28. Automated Hematology Analyzers
 * 29. Quality Control in Hematology
 * 30. Special Hematological Investigations
 */
object SyllabusHematologyPart3Data {

    val chapters: List<SyllabusChapter> = listOf(
        // =====================================================================
        // CHAPTER 21: ESR and CRP
        // =====================================================================
        masterChapter(
            id = "heme_21_esr_crp",
            subjectId = "hematology",
            unitName = "Unit IV: Diagnostic Hematology Tests",
            orderIndex = 21,
            titleEn = "ESR and CRP",
            titleHi = "ईएसआर (ESR) और सीआरपी (CRP)",
            summaryEn = "Erythrocyte Sedimentation Rate (ESR) measures the rate (mm/1st hour) at which RBCs settle in anticoagulated whole blood standing vertically in a calibrated tube. It is a non-specific acute-phase inflammatory marker influenced by plasma proteins (especially fibrinogen and immunoglobulins) that reduce RBC negative zeta potential and promote rouleaux formation. C-Reactive Protein (CRP) is a liver-synthesized pentameric acute-phase reactant that rises rapidly within 6–8 hours of inflammation or bacterial infection and normalizes quickly after resolution.",
            summaryHi = "एरिथ्रोसाइट सेडिमेंटेशन रेट (ESR) यह मापता है कि एंटीकोएगुलेटेड संपूर्ण रक्त को ऊर्ध्वाधर ट्यूब में रखने पर पहले एक घंटे में RBC कितनी तेजी से नीचे बैठते हैं (mm/hr)। यह एक गैर-विशिष्ट सूजन सूचक है जो प्लाज्मा प्रोटीन (फाइब्रिनोजेन और इम्यूनोग्लोबुलिन) से प्रभावित होता है। C-रिएक्टिव प्रोटीन (CRP) यकृत द्वारा निर्मित एक्यूट-फेज प्रोटीन है जो सूजन या जीवाणु संक्रमण के 6–8 घंटे के भीतर तेजी से बढ़ता है।",
            principleEn = "ESR occurs in three distinct stages over 60 minutes: (1) Lag/Aggregation phase (first 10 min) — rouleaux formation; (2) Decantation/Rapid settling phase (next 40 min) — constant rapid fall of rouleaux; (3) Packing phase (final 10 min) — slowing and packing at tube bottom. Westergren is the ICSH reference method (3.8% trisodium citrate 1:4 blood). CRP is detected by latex agglutination (qualitative/semi-quantitative, cutoff ~6 mg/L) or immunoturbidimetry/nephelometry (quantitative hs-CRP).",
            principleHi = "ESR 60 मिनट में तीन चरणों में होता है: (1) लैग/रूलॉक्स निर्माण चरण (प्रथम 10 मिनट); (2) तीव्र अवसादन चरण (अगले 40 मिनट); (3) पैकिंग चरण (अंतिम 10 मिनट)। वेस्टरग्रेन विधि ICSH संदर्भ मानक है (3.8% ट्राईसोडियम साइट्रेट 1:4 अनुपात)। CRP का परीक्षण लेटेक्स एग्लूटिनेशन या इम्यूनोटर्बिडिमेट्री द्वारा किया जाता है।",
            procedureEn = "Westergren Method: Mix 0.4 mL of 3.8% trisodium citrate with 1.6 mL venous blood (ratio 1:4; black-top vacutainer). Fill Westergren pipette (300 mm long, 2.5 mm internal bore, graduated 0–200 mm) up to the '0' mark. Mount strictly vertical on Westergren stand at room temperature (18–25°C) away from vibration and direct sunlight. Read clear plasma column height in mm after exactly 60 minutes. Wintrobe Method: Use EDTA/double oxalate blood in Wintrobe tube (110 mm long, 2.5 mm bore, graduated 0–100 mm); same tube can later be centrifuged for PCV. CRP Latex Test: Mix 1 drop serum with 1 drop anti-CRP latex reagent on black slide, rock for 2 minutes, observe visible agglutination.",
            procedureHi = "वेस्टरग्रेन विधि: 0.4 mL (3.8% ट्राईसोडियम साइट्रेट) को 1.6 mL रक्त (1:4 अनुपात) के साथ मिलाएं। वेस्टरग्रेन पिपेट (300 mm लंबी, 0–200 mm अंशांकित) को '0' निशान तक भरें और बिल्कुल सीधा (90°) स्टैंड पर कमरे के तापमान पर रखें। ठीक 60 मिनट बाद प्लाज्मा स्तंभ की ऊंचाई mm में पढ़ें। विंट्रोब विधि में 110 mm लंबी ट्यूब में EDTA रक्त भरते हैं। CRP लेटेक्स टेस्ट में सीरम और लेटेक्स अभिकर्मक को मिलाकर 2 मिनट हिलाते हैं।",
            topics = listOf(
                topicNode(
                    id = "topic_esr_mechanisms",
                    titleEn = "Stages and Physiological/Technical Factors Affecting ESR",
                    titleHi = "ESR के चरण और इसे प्रभावित करने वाले कारक",
                    summaryEn = "Factors accelerating ESR include elevated fibrinogen/globulins, anemia, macrocytosis, female sex, pregnancy, old age, and tube tilting (>3° tilt falsely raises ESR up to 30%). Factors decreasing ESR include polycythemia, sickle cells, spherocytes, acanthocytes, microcytosis, hypofibrinogenemia, high bile salts, and delayed testing >2 hours.",
                    summaryHi = "ESR बढ़ाने वाले कारक: उच्च फाइब्रिनोजेन/ग्लोबुलिन, एनीमिया, मैक्रोसाइटोसिस, गर्भावस्था, वृद्धावस्था और ट्यूब का झुकना (>3° झुकाव ESR को 30% तक बढ़ा सकता है)। ESR घटाने वाले कारक: पॉलीसिथेमिया, सिकल सेल, स्फेरोसाइट्स, माइक्रोसाइटोसिस और 2 घंटे से अधिक देरी।",
                    subtopics = listOf(
                        "Three stages: Rouleaux (10 min) -> Rapid fall (40 min) -> Packing (10 min)" to "तीन चरण: रूलॉक्स (10 मिनट) -> तीव्र अवसादन (40 मिनट) -> पैकिंग (10 मिनट)",
                        "Tube tilt >3° causes marked false elevation of ESR" to "ट्यूब का >3° झुकाव ESR को कृत्रिम रूप से काफी बढ़ा देता है",
                        "Low ESR (<2 mm/hr): Polycythemia vera, sickle cell anemia, hereditary spherocytosis" to "कम ESR: पॉलीसिथेमिया वेरा, सिकल सेल एनीमिया, स्फेरोसाइटोसिस"
                    )
                ),
                topicNode(
                    id = "topic_esr_methods",
                    titleEn = "Westergren vs Wintrobe vs Automated ESR Methods",
                    titleHi = "वेस्टरग्रेन बनाम विंट्रोब और ऑटोमेटेड ESR विधियां",
                    summaryEn = "Westergren uses 300 mm open-ended tube (0–200 mm) and 3.8% citrate (1:4), making it more sensitive for high ESR values. Wintrobe uses 110 mm closed-bottom tube (0–100 mm) with undiluted EDTA blood and allows PCV measurement, but saturates early in severe inflammation. Automated analyzers use optical infrared reading (e.g., Roller/Test1, Alifax) giving results in 20 seconds to 20 minutes.",
                    summaryHi = "वेस्टरग्रेन में 300 mm खुली ट्यूब (0–200 mm) और 1:4 साइट्रेट रक्त होता है जो उच्च ESR के लिए अधिक संवेदनशील है। विंट्रोब में 110 mm बंद-तली वाली ट्यूब में बिना पतला किया EDTA रक्त उपयोग होता है और इससे PCV भी मापा जा सकता है।",
                    subtopics = listOf(
                        "Westergren: ICSH gold standard; 300 mm length, 2.5 mm bore, 0–200 mm scale" to "वेस्टरग्रेन: ICSH मानक विधि; लंबाई 300 mm, व्यास 2.5 mm, स्केल 0–200 mm",
                        "Wintrobe: 110 mm length, 2.5 mm bore; dual-purpose ESR + Hematocrit (PCV)" to "विंट्रोब: लंबाई 110 mm, व्यास 2.5 mm; ESR और PCV दोनों के लिए उपयोगी",
                        "ESR >100 mm/hr causes: Multiple myeloma, TB, temporal arteritis, metastatic cancer" to "ESR >100 mm/hr के कारण: मल्टीपल मायलोमा, टीबी, टेम्पोरल आर्टराइटिस, कैंसर"
                    )
                ),
                topicNode(
                    id = "topic_crp_hscrp",
                    titleEn = "C-Reactive Protein (CRP) & High-Sensitivity CRP (hs-CRP)",
                    titleHi = "सी-रिएक्टिव प्रोटीन (CRP) और उच्च-संवेदनशीलता CRP (hs-CRP)",
                    summaryEn = "CRP binds phosphocholine on microbial surfaces and damaged cells, activating the classical complement pathway and opsonization. Unlike ESR, CRP is unaffected by anemia, polycythemia, or RBC shape, rises faster (6–8 hr, peaks at 48 hr), and has a short half-life (~19 hr). hs-CRP stratifies cardiovascular risk (<1 mg/L low, 1–3 moderate, >3 mg/L high risk).",
                    summaryHi = "CRP सूक्ष्मजीवों की सतह पर फॉस्फोकोलीन से जुड़कर कॉम्प्लीमेंट पाथवे सक्रिय करता है। ESR के विपरीत, CRP एनीमिया या RBC आकार से प्रभावित नहीं होता और 6–8 घंटे में तेजी से बढ़ता है। hs-CRP हृदय रोग जोखिम का मूल्यांकन करता है (<1 कम, 1–3 मध्यम, >3 उच्च जोखिम)।",
                    subtopics = listOf(
                        "CRP half-life ~19 hours; rapidly tracks antibiotic response" to "CRP का अर्ध-आयु काल ~19 घंटे; एंटीबायोटिक प्रतिक्रिया की शीघ्र निगरानी",
                        "hs-CRP cardiovascular risk: <1 low, 1–3 average, >3 mg/L high risk" to "hs-CRP हृदय जोखिम: <1 कम, 1–3 मध्यम, >3 mg/L उच्च जोखिम",
                        "CRP markedly elevated in bacterial sepsis; normal/mildly raised in uncomplicated viral infections" to "जीवाणु संक्रमण में CRP अत्यधिक बढ़ता है; वायरल में सामान्य या हल्का बढ़ा"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("ESR Westergren (Male <50 yr)", "0–15 mm/1st hr", "Male >50 yr: 0–20 mm/hr (Age / 2 rule)"),
                ReferenceRangeRow("ESR Westergren (Female <50 yr)", "0–20 mm/1st hr", "Female >50 yr: 0–30 mm/hr ((Age + 10) / 2 rule)"),
                ReferenceRangeRow("ESR Wintrobe (Male / Female)", "Male: 0–9; Female: 0–20 mm/hr", "Undiluted EDTA blood; shorter 100 mm column"),
                ReferenceRangeRow("Serum CRP (Standard)", "<5 or <6 mg/L (<0.5 mg/dL)", "Rises >100 mg/L in acute bacterial infection/sepsis"),
                ReferenceRangeRow("hs-CRP (Cardiac Risk)", "<1.0 mg/L (Low); >3.0 mg/L (High)", "Used for atherosclerotic cardiovascular risk stratification")
            ),
            tableHeaders = listOf("Feature", "Westergren ESR", "Wintrobe ESR", "Serum CRP"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Anticoagulant / Sample", "3.8% Trisodium citrate (1:4)", "EDTA / Double oxalate (undiluted)", "Serum / Heparin plasma")),
                ComparisonTableRow(listOf("Tube Length & Scale", "300 mm (graduated 0–200 mm)", "110 mm (graduated 0–100 mm)", "Latex slide / Immunoturbidimetry")),
                ComparisonTableRow(listOf("Speed of Rise", "Slow (24–48 hours)", "Slow (24–48 hours)", "Rapid (6–8 hours; peak 48 hr)")),
                ComparisonTableRow(listOf("Affected by Anemia/RBC Shape", "Yes (anemia raises; sickle lowers)", "Yes (markedly affected)", "No (independent of RBCs)")),
                ComparisonTableRow(listOf("Best Clinical Use", "Chronic inflammation, TB, Myeloma", "Screening + simultaneous PCV", "Acute infection, post-op sepsis, cardiac risk"))
            ),
            flowchartSteps = listOf(
                "Acute/Chronic Inflammation -> IL-6 Stimulates Hepatocytes -> Increased Fibrinogen & CRP",
                "Fibrinogen Neutralizes RBC Negative Zeta Potential -> RBCs Stack as Rouleaux",
                "Westergren Tube Vertical (90°) for 60 min -> Measure Plasma Column (mm/hr)",
                "CRP Measured Directly by Latex Agglutination or Immunoturbidimetry (mg/L)"
            ),
            peripheralSmearEn = "Markedly elevated ESR (>80–100 mm/hr) correlates on peripheral blood smear with prominent rouleaux formation (coin-like stacking of RBCs seen in multiple myeloma and chronic inflammation) and bluish background protein staining. Conversely, sickle cells (drepanocytes), spherocytes, or extreme microcytosis prevent rouleaux and keep ESR paradoxically low even during infection.",
            peripheralSmearHi = "अत्यधिक उच्च ESR (>80–100 mm/hr) में पेरिफेरल स्मियर पर स्पष्ट रूलॉक्स निर्माण (सिक्कों की तरह सजे RBC, जैसे मल्टीपल मायलोमा में) और हल्का नीला बैकग्राउंड दिखाई देता है। इसके विपरीत, सिकल सेल या स्फेरोसाइट्स रूलॉक्स नहीं बनने देते जिससे संक्रमण में भी ESR कम रहता है।",
            highYieldPointsEn = listOf(
                "ICSH recommended reference method for ESR is the Westergren method using 3.8% trisodium citrate in 1:4 ratio.",
                "Black-top vacutainer contains 3.8% (0.109 M) trisodium citrate specifically for Westergren ESR.",
                "Upper limit of normal Westergren ESR formula: Men = Age / 2; Women = (Age + 10) / 2.",
                "A tube tilt of just 3° from vertical can falsely elevate ESR by up to 30%.",
                "Sickle cell anemia and polycythemia vera show very low (near zero) ESR despite inflammation.",
                "CRP is superior to ESR for monitoring acute bacterial infections because it rises within 6–8 hours and is unaffected by anemia."
            ),
            highYieldPointsHi = listOf(
                "ESR की ICSH संदर्भ विधि वेस्टरग्रेन है जिसमें 3.8% ट्राईसोडियम साइट्रेट 1:4 अनुपात में उपयोग होता है।",
                "ब्लैक-टॉप वैक्यूटेनर विशेष रूप से वेस्टरग्रेन ESR के लिए होता है।",
                "सामान्य अधिकतम ESR सूत्र: पुरुष = आयु/2; महिला = (आयु+10)/2।",
                "ट्यूब का केवल 3° झुकना ESR को 30% तक कृत्रिम रूप से बढ़ा सकता है।",
                "सिकल सेल एनीमिया और पॉलीसिथेमिया में ESR अत्यंत कम रहता है।"
            ),
            revisionNotesEn = listOf(
                "Westergren: 300 mm tube, 2.5 mm bore, 0–200 mm, 3.8% citrate 1:4 (black cap), read at 1 hr.",
                "Wintrobe: 110 mm tube, 0–100 mm, EDTA blood, also measures PCV (hematocrit).",
                "3 Stages of ESR: Aggregation/Rouleaux (10 min) -> Rapid Settling (40 min) -> Packing (10 min).",
                "Falsely High ESR: Tilted tube, high temp, anemia, vibration. Falsely Low: >2 hr delay, cold, clots, polycythemia, sickle cells.",
                "CRP: Liver acute-phase protein, normal <5–6 mg/L; hs-CRP >3 mg/L = high cardiovascular risk."
            ),
            revisionNotesHi = listOf(
                "वेस्टरग्रेन: 300 mm ट्यूब, 0–200 mm, 3.8% साइट्रेट (1:4), ब्लैक कैप, 1 घंटे में रीडिंग।",
                "विंट्रोब: 110 mm ट्यूब, 0–100 mm, EDTA रक्त, ESR + PCV दोनों।",
                "ESR के 3 चरण: रूलॉक्स (10 min) -> तीव्र अवसादन (40 min) -> पैकिंग (10 min)।",
                "CRP सामान्य <5–6 mg/L; जीवाणु संक्रमण में 6–8 घंटे में तेजी से बढ़ता है।"
            )
        ),

        // =====================================================================
        // CHAPTER 22: Reticulocyte Count
        // =====================================================================
        masterChapter(
            id = "heme_22_reticulocyte_count",
            subjectId = "hematology",
            unitName = "Unit IV: Diagnostic Hematology Tests",
            orderIndex = 22,
            titleEn = "Reticulocyte Count",
            titleHi = "रेटिकुलोसाइट काउंट (Reticulocyte Count)",
            summaryEn = "Reticulocytes are immature, non-nucleated red blood cells newly released from bone marrow that still contain residual ribosomal RNA (reticulin) and mitochondria for 1–2 days before maturing into adult erythrocytes. Reticulocyte count is the single most important laboratory indicator of bone marrow erythropoietic activity, differentiating hyperproliferative anemias (hemolysis, acute hemorrhage) from hypoproliferative anemias (aplastic, IDA, megaloblastic).",
            summaryHi = "रेटिकुलोसाइट्स अस्थि मज्जा से नव-निर्मित अपरिपक्व, केंद्रक-रहित लाल रक्त कोशिकाएं हैं जिनमें परिपक्व RBC बनने से पहले 1–2 दिनों तक अवशिष्ट राइबोसोमल RNA मौजूद रहता है। रेटिकुलोसाइट काउंट अस्थि मज्जा की एरिथ्रोपोएटिक सक्रियता का सबसे प्रमुख सूचक है, जो हीमोलिटिक/रक्तस्रावी एनीमिया को हाइपोप्रोलिफरेटिव (एप्लास्टिक/IDA) एनीमिया से अलग करता है।",
            principleEn = "Supravital Staining Principle: Living (unfixed) reticulocytes are incubated with basic supravital dyes — New Methylene Blue (NMB, preferred ICSH dye) or Brilliant Cresyl Blue (BCB) — which penetrate intact cell membranes and precipitate residual ribosomal RNA as dark blue-violet reticular threads or granules. Romanowsky stains cannot specifically precipitate this RNA, showing only diffuse bluish polychromasia.",
            principleHi = "सुप्रावाइटल स्टेनिंग सिद्धांत: जीवित (अस्थिर) रेटिकुलोसाइट्स को बेसिक सुप्रावाइटल डाई — न्यू मेथिलीन ब्लू (NMB, ICSH मानक) या ब्रिलियंट क्रेसिल ब्लू (BCB) — के साथ इनक्यूबेट करने पर कोशिका के भीतर बचा हुआ राइबोसोमल RNA गहरे नीले जाल या कणिकाओं के रूप में अवक्षेपित हो जाता है।",
            procedureEn = "Manual Supravital Method: Mix equal volumes (e.g., 100 µL + 100 µL) of EDTA whole blood and filtered 1% New Methylene Blue (or 1% Brilliant Cresyl Blue in citrate-saline) in a small glass tube. Incubate at 37°C for 15–20 minutes (or room temperature 20–30 min). Gently resuspend, make thin wedge smears on clean slides, air-dry without heat/methanol fixation, and examine under oil immersion (100x) using a Miller ocular disc. Count at least 1,000 RBCs across well-spread fields and record all cells showing ≥2 dark blue RNA granules/filaments. Calculate Retic % = (Reticulocytes / 1000 RBCs) × 100. Automated analyzers use fluorescent RNA dyes (thiazole orange, auramine O, polymethine) via flow cytometry.",
            procedureHi = "मैनुअल सुप्रावाइटल विधि: EDTA रक्त और छने हुए 1% न्यू मेथिलीन ब्लू (या ब्रिलियंट क्रेसिल ब्लू) की बराबर मात्रा (100 µL + 100 µL) मिलाएं। 37°C पर 15–20 मिनट इनक्यूबेट करें। पतला स्मियर बनाकर हवा में सुखाएं (मेथेनॉल से फिक्स न करें) और 100x ऑयल इमर्शन पर मिलर डिस्क से कम से कम 1,000 RBC गिनें। जिनमें ≥2 गहरे नीले कण या जाल दिखे वे रेटिकुलोसाइट हैं।",
            topics = listOf(
                topicNode(
                    id = "topic_retic_calculations",
                    titleEn = "Reticulocyte Calculations: ARC, Corrected Retic & RPI",
                    titleHi = "रेटिकुलोसाइट गणना: ARC, करेक्टेड रेटिक और RPI",
                    summaryEn = "Because raw Retic % is falsely elevated in anemia (fewer total RBCs in denominator), three derived indices are essential: (1) Absolute Reticulocyte Count (ARC) = Retic % × RBC count (/µL) / 100; (2) Corrected Reticulocyte Count (CRC) = Retic % × (Patient Hct / 45); (3) Reticulocyte Production Index (RPI) = CRC / Maturation Time Factor (shift factor: Hct 45% -> 1.0, Hct 35% -> 1.5, Hct 25% -> 2.0, Hct 15% -> 2.5).",
                    summaryHi = "एनीमिया में कच्चा Retic % कृत्रिम रूप से बढ़ा दिखता है, इसलिए तीन सूचकांक आवश्यक हैं: (1) एब्सोल्यूट रेटिक काउंट (ARC) = Retic% × RBC/µL / 100; (2) करेक्टेड रेटिक (CRC) = Retic% × (रोगी PCV / 45); (3) RPI = CRC / परिपक्वता समय कारक (Hct 45%->1.0, 35%->1.5, 25%->2.0, 15%->2.5)।",
                    subtopics = listOf(
                        "RPI > 2.0–3.0: Adequate marrow response (hemolysis, acute blood loss, post-treatment response)" to "RPI > 2.0–3.0: अस्थि मज्जा की उचित प्रतिक्रिया (हीमोलिसिस, तीव्र रक्तस्राव)",
                        "RPI < 2.0: Hypoproliferative marrow (IDA, B12/folate deficiency, aplastic anemia, CKD)" to "RPI < 2.0: कमजोर मज्जा प्रतिक्रिया (एप्लास्टिक एनीमिया, IDA, मेगालोब्लास्टिक)",
                        "Miller ocular disc: Large square (A) counts reticulocytes; small square (B = 1/9th of A) counts RBCs" to "मिलर डिस्क: बड़े वर्ग में रेटिकुलोसाइट्स और छोटे वर्ग (1/9 भाग) में RBC गिने जाते हैं"
                    )
                ),
                topicNode(
                    id = "topic_retic_clinical",
                    titleEn = "Clinical Significance: Reticulocytosis vs Reticulocytopenia",
                    titleHi = "नैदानिक महत्व: रेटिकुलोसाइटोसिस बनाम रेटिकुलोसाइटोपेनिया",
                    summaryEn = "Reticulocytosis indicates active marrow regeneration: hemolytic anemias (sickle cell, hereditary spherocytosis, AIHA, G6PD), acute hemorrhage (peaks 7–10 days), and therapeutic reticulocyte response (peaks day 5–10 after Iron, Vitamin B12, or Folate therapy). Reticulocytopenia occurs in aplastic anemia, parvovirus B19 aplastic crisis, untreated IDA/megaloblastic anemia, leukemia marrow infiltration, and renal failure (low EPO).",
                    summaryHi = "रेटिकुलोसाइटोसिस सक्रिय अस्थि मज्जा पुनर्जनन दर्शाता है: हीमोलिटिक एनीमिया, तीव्र रक्तस्राव और आयरन/विटामिन B12 उपचार के 5–10 दिन बाद। रेटिकुलोसाइटोपेनिया एप्लास्टिक एनीमिया, पार्वोवायरस B19 क्राइसिस, ल्यूकेमिया और क्रोनिक किडनी रोग में मिलता है।",
                    subtopics = listOf(
                        "Early treatment response: Retic rises within 3–5 days, peaks at 7–10 days after B12/iron" to "उपचार प्रतिक्रिया: B12/आयरन शुरू करने के 5–10 दिन में रेटिक शिखर पर पहुंचता है",
                        "Immature Reticulocyte Fraction (IRF): Automated earliest predictor of marrow engraftment" to "IRF (इममैच्योर रेटिकुलोसाइट फ्रैक्शन): बोन मैरो रिकवरी का सबसे प्रारंभिक ऑटोमेटेड सूचक",
                        "Reticulocyte Hemoglobin Content (CHr / Ret-He): Early indicator of functional iron deficiency" to "Ret-He / CHr: कार्यात्मक आयरन की कमी का प्रारंभिक सूचक"
                    )
                ),
                topicNode(
                    id = "topic_retic_artifacts",
                    titleEn = "Differentiating Reticulocytes from Other RBC Inclusions",
                    titleHi = "रेटिकुलोसाइट्स को अन्य RBC अंतर्वेशनों से अलग करना",
                    summaryEn = "True reticulocytes display filamentous or granular dark blue-violet precipitated RNA inside pale greenish-blue RBCs. False positives can arise from Heinz bodies (denatured Hb, round pale-blue inclusions attached to cell periphery, stained by crystal violet/NMB), Howell-Jolly bodies (single dense purple nuclear DNA dot), Pappenheimer bodies (iron granules), and HbH golf-ball inclusions.",
                    summaryHi = "सच्चे रेटिकुलोसाइट्स में हल्के हरे-नीले RBC के भीतर गहरे नीले जाल या कण होते हैं। इन्हें हेंज बॉडीज (परिधि से जुड़े हल्के नीले गोले), हॉवेल-जॉली बॉडीज (एकल गहरा DNA बिंदु), और पैपेनहाइमर बॉडीज (आयरन कण) से अलग पहचानना आवश्यक है।",
                    subtopics = listOf(
                        "HbH inclusions: 'Golf-ball' pattern after prolonged 1-hour incubation with Brilliant Cresyl Blue" to "HbH अंतर्वेशन: BCB के साथ 1 घंटे इनक्यूबेशन पर 'गोल्फ-बॉल' पैटर्न",
                        "Heinz bodies: Stain pale blue-green at cell margin with methyl violet/supravital dyes; invisible on Wright stain" to "हेंज बॉडीज: सुप्रावाइटल डाई से कोशिका किनारे पर दिखते हैं; राइट स्टेन पर नहीं दिखते",
                        "Anemic blood requires higher blood-to-stain ratio (e.g., 2:1) for readable smears" to "गंभीर एनीमिया में रक्त-से-स्टेन अनुपात (2:1) बढ़ाना चाहिए"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Adult Reticulocyte %", "0.5% – 2.5% (typical 0.5–1.5%)", "Reflects daily ~1% replacement of senescent RBCs"),
                ReferenceRangeRow("Newborn Reticulocyte %", "2.0% – 6.0%", "Drops to adult levels within 2 weeks of birth"),
                ReferenceRangeRow("Absolute Reticulocyte Count (ARC)", "25,000 – 85,000 /µL (25–85 × 10⁹/L)", "More reliable than percentage alone"),
                ReferenceRangeRow("Reticulocyte Production Index (RPI)", "Normal ~1.0; Anemia response >2.0", "RPI <2 in anemia confirms marrow hypoproliferation"),
                ReferenceRangeRow("Ret-He / CHr (Automated)", "28 – 35 pg", "<28 pg indicates iron-restricted erythropoiesis")
            ),
            tableHeaders = listOf("Parameter", "Formula / Method", "Interpretation in Anemia"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Reticulocyte %", "(Retics / 1000 RBCs) × 100", "Can appear falsely high if total RBC count is low")),
                ComparisonTableRow(listOf("Corrected Retic (CRC)", "Retic % × (Patient Hct / 45)", "Corrects for degree of anemia (dilution effect)")),
                ComparisonTableRow(listOf("RPI", "CRC / Maturation Factor (1.0–2.5)", ">2.0 = Hemolysis/bleed; <2.0 = Marrow failure/deficiency")),
                ComparisonTableRow(listOf("Absolute Retic (ARC)", "(Retic % × RBC count) / 100", ">100,000/µL = hyperproliferative; <25,000 = hypoproliferative")),
                ComparisonTableRow(listOf("Supravital Stain", "1% New Methylene Blue (ICSH)", "Precipitates residual ribosomal RNA in unfixed living RBCs"))
            ),
            flowchartSteps = listOf(
                "Mix Equal Volumes EDTA Blood + 1% New Methylene Blue (No Fixation)",
                "Incubate at 37°C for 15–20 Minutes -> RNA Precipitates as Blue Reticulum",
                "Prepare Thin Wedge Smear -> Air Dry -> Examine Under 100x Oil Immersion (Miller Disc)",
                "Count Retics per 1,000 RBCs -> Compute CRC and RPI -> Classify Anemia"
            ),
            peripheralSmearEn = "On Romanowsky (Leishman/Wright) peripheral smears, reticulocytes appear as slightly larger, grayish-blue or purplish-pink erythrocytes called polychromatophilic macrocytes ('shift cells') due to simultaneous staining of acidophilic hemoglobin (pink) and basophilic ribosomal RNA (blue). On supravital New Methylene Blue smears, they appear pale greenish-blue containing dark blue reticular networks or ≥2 discrete granules.",
            peripheralSmearHi = "रोमानोव्स्की (लीशमैन/राइट) पेरिफेरल स्मियर पर रेटिकुलोसाइट्स सामान्य से थोड़े बड़े, हल्के नीले-स्लेटी या बैंगनी-गुलाबी RBC ('पॉलीक्रोमेशिया / शिफ्ट सेल्स') के रूप में दिखते हैं। सुप्रावाइटल न्यू मेथिलीन ब्लू स्मियर पर इनमें गहरे नीले जाल या ≥2 कणिकाएं स्पष्ट दिखती हैं।",
            highYieldPointsEn = listOf(
                "New Methylene Blue (1%) is the ICSH-recommended supravital stain (chemically distinct from ordinary methylene blue).",
                "Supravital staining stains LIVING unfixed cells; methanol fixation before staining prevents RNA precipitation.",
                "Miller ocular disc reduces counting error: small square B is 1/9th the area of large square A.",
                "RPI > 2.0–3.0 denotes effective marrow response (hemolytic anemia, acute hemorrhage); RPI < 2.0 denotes hypoproliferative marrow.",
                "Reticulocytes appear as 'polychromatophilic RBCs' on routine Leishman/Wright peripheral smear.",
                "Earliest laboratory sign of response to Iron or Vitamin B12 therapy is a rise in Reticulocyte count (peaks days 5–10)."
            ),
            highYieldPointsHi = listOf(
                "1% न्यू मेथिलीन ब्लू ICSH द्वारा अनुशंसित सुप्रावाइटल स्टेन है।",
                "सुप्रावाइटल स्टेनिंग जीवित, अनफिक्स्ड कोशिकाओं में होती है; पहले मेथेनॉल फिक्सेशन नहीं करते।",
                "मिलर डिस्क में छोटा वर्ग बड़े वर्ग का 1/9वां भाग होता है।",
                "RPI > 2.0 हीमोलिसिस/रक्तस्राव दर्शाता है; RPI < 2.0 मज्जा विफलता या पोषण कमी दर्शाता है।",
                "आयरन या B12 उपचार का सबसे पहला प्रयोगशाला संकेत रेटिकुलोसाइट काउंट का बढ़ना है।"
            ),
            revisionNotesEn = listOf(
                "Stains: New Methylene Blue (preferred) or Brilliant Cresyl Blue — supravital dyes for ribosomal RNA.",
                "Incubation: Equal blood + stain at 37°C for 15–20 min -> thin air-dried smear -> 100x oil.",
                "Normal Adult: 0.5–2.5% (ARC 25,000–85,000/µL); Newborn: 2–6%.",
                "CRC = Retic% × (Hct/45); RPI = CRC / Maturation factor (Hct 45=1, 35=1.5, 25=2, 15=2.5).",
                "Increased: Hemolysis, bleeding, recovery. Decreased: Aplastic anemia, untreated IDA/B12, parvovirus B19."
            ),
            revisionNotesHi = listOf(
                "स्टेन: न्यू मेथिलीन ब्लू या ब्रिलियंट क्रेसिल ब्लू (राइबोसोमल RNA के लिए सुप्रावाइटल)।",
                "सामान्य वयस्क: 0.5–2.5%; नवजात: 2–6%; ARC: 25,000–85,000/µL।",
                "CRC = Retic% × (Hct/45); RPI = CRC / परिपक्वता कारक।",
                "उच्च: हीमोलिसिस, तीव्र रक्तस्राव; निम्न: एप्लास्टिक एनीमिया, अनुपचारित IDA/मेगालोब्लास्टिक।"
            )
        ),

        // =====================================================================
        // CHAPTER 23: Absolute Eosinophil Count
        // =====================================================================
        masterChapter(
            id = "heme_23_aec",
            subjectId = "hematology",
            unitName = "Unit IV: Diagnostic Hematology Tests",
            orderIndex = 23,
            titleEn = "Absolute Eosinophil Count",
            titleHi = "एब्सोल्यूट इओसिनोफिल काउंट (AEC)",
            summaryEn = "Absolute Eosinophil Count (AEC) measures the exact number of circulating eosinophils per microliter (cells/µL or ×10⁹/L) of peripheral blood. Because differential percentage (1–6%) can be misleading when total WBC count fluctuates, direct chamber counting (Dungar's, Pilot's, or Hinkleman's fluid) or automated 5-part hematology analyzers provide accurate assessment for allergic diseases, parasitic helminth infections, tropical pulmonary eosinophilia, drug reactions, and hypereosinophilic syndromes.",
            summaryHi = "एब्सोल्यूट इओसिनोफिल काउंट (AEC) प्रति माइक्रोलीटर रक्त में मौजूद इओसिनोफिल्स की सटीक संख्या (cells/µL) को दर्शाता है। चूंकि कुल WBC बदलने पर प्रतिशत भ्रामक हो सकता है, इसलिए डंगर (Dungar's), पायलट या हिंकलमैन फ्लूइड से डायरेक्ट चैंबर काउंटिंग या 5-पार्ट ऑटोमेटेड एनालाइज़र द्वारा एलर्जी, परजीवी संक्रमण और ट्रॉपिकल पल्मोनरी इओसिनोफिलिया का मूल्यांकन किया जाता है।",
            principleEn = "Direct Chamber Method Principle: Whole blood is diluted (typically 1:10 or 1:20) in a specialized eosinophil diluting fluid (Dungar's, Pilot's, or Hinkleman's fluid) containing: (1) Eosin Y or Phloxine B — stains eosinophil basic protein granules bright red-orange; (2) Acetone or Propylene glycol — lyses RBCs and preserves eosinophils; (3) Sodium carbonate or water — disrupts other WBCs/RBCs so only bright red eosinophils stand out in a Fuchs-Rosenthal or Improved Neubauer counting chamber.",
            principleHi = "डायरेक्ट चैंबर सिद्धांत: रक्त को विशेष डाइल्यूटिंग फ्लूइड (डंगर, पायलट या हिंकलमैन फ्लूइड) में 1:10 या 1:20 पतला किया जाता है। इसमें मौजूद इओसिन/फ्लॉक्सिन इओसिनोफिल कणिकाओं को चमकीला लाल-नारंगी रंगता है, एसीटोन/प्रोपिलीन ग्लाइकॉल RBC को तोड़ता है और अन्य WBC को फीका कर देता है।",
            procedureEn = "Direct Method (Dungar's Fluid & Fuchs-Rosenthal / Neubauer Chamber): Draw EDTA blood to 1.0 mark (or 0.5 mark for 1:20) in WBC pipette and Dungar's fluid (1% aqueous Eosin Y 10 mL + Acetone 10 mL + Distilled water 80 mL) to 11 mark (1:10 dilution). Mix gently for 2–3 minutes (avoid vigorous shaking — eosinophils are fragile). Discard first 2–3 drops, charge Fuchs-Rosenthal chamber (depth 0.2 mm, total area 16 mm², volume 3.2 µL) or Improved Neubauer chamber (all 9 squares = 0.9 µL). Place in moist Petri dish for 10–15 minutes to settle and stain. Count bright red-orange eosinophils under 10x/40x. Calculation (Neubauer, 9 squares, 1:10 dilution): AEC = (N × 10) / 0.9 = N × 11.1 cells/µL. Indirect Method: AEC = (Eosinophil % × Total WBC count/µL) / 100.",
            procedureHi = "डायरेक्ट विधि (डंगर फ्लूइड): WBC पिपेट में 1.0 निशान तक रक्त और 11 निशान तक डंगर फ्लूइड (1% इओसिन Y + एसीटोन + आसुत जल) लें (1:10 तनुकरण)। धीरे-धीरे 2–3 मिनट मिलाएं। फ्यूक्स-रोसेन्थल चैंबर (आयतन 3.2 µL) या इम्प्रूव्ड न्यूबॉयर चैंबर (सभी 9 वर्ग = 0.9 µL) चार्ज करें और नम पेट्री डिश में 10–15 मिनट रखें। 10x/40x पर चमकीले लाल इओसिनोफिल्स गिनें। न्यूबॉयर सूत्र (1:10): AEC = (N × 10) / 0.9। अप्रत्यक्ष सूत्र: AEC = (इओसिनोफिल % × कुल WBC) / 100।",
            topics = listOf(
                topicNode(
                    id = "topic_aec_fluids",
                    titleEn = "Eosinophil Diluting Fluids & Counting Chambers",
                    titleHi = "इओसिनोफिल डाइल्यूटिंग फ्लूइड और काउंटिंग चैंबर",
                    summaryEn = "Three classic fluids are frequently asked in MLT exams: (1) Dungar's fluid — Eosin Y + Acetone + Distilled water (must count within 30 min because acetone eventually disintegrates eosinophils); (2) Pilot's fluid — Propylene glycol + Phloxine + Sodium carbonate + Heparin (more stable, cells intact for hours); (3) Hinkleman's fluid — Eosin Y + Formalin + Phenol (preserves eosinophils best). Fuchs-Rosenthal chamber (depth 0.2 mm, 16 large squares = 3.2 µL) is preferred over Neubauer (0.9 µL) for low counts.",
                    summaryHi = "प्रमुख डाइल्यूटिंग फ्लूइड: (1) डंगर फ्लूइड — इओसिन Y + एसीटोन + जल (30 मिनट के भीतर गिनें); (2) पायलट फ्लूइड — प्रोपिलीन ग्लाइकॉल + फ्लॉक्सिन + सोडियम कार्बोनेट (अधिक स्थिर); (3) हिंकलमैन फ्लूइड — इओसिन Y + फॉर्मेलिन + फिनोल। कम संख्या के लिए फ्यूक्स-रोसेन्थल चैंबर (3.2 µL) न्यूबॉयर (0.9 µL) से बेहतर है।",
                    subtopics = listOf(
                        "Dungar's fluid: 1% Eosin Y + Acetone + Water; count within 30 minutes" to "डंगर फ्लूइड: 1% इओसिन Y + एसीटोन + जल; 30 मिनट के अंदर काउंटिंग करें",
                        "Pilot's fluid: Propylene glycol (lyses RBCs) + Phloxine (stains granules) + Na₂CO₃ (lyses other WBCs)" to "पायलट फ्लूइड: प्रोपिलीन ग्लाइकॉल + फ्लॉक्सिन + सोडियम कार्बोनेट",
                        "Fuchs-Rosenthal chamber: 4×4 mm = 16 mm² area, depth 0.2 mm -> volume 3.2 µL" to "फ्यूक्स-रोसेन्थल चैंबर: क्षेत्रफल 16 mm², गहराई 0.2 mm -> आयतन 3.2 µL"
                    )
                ),
                topicNode(
                    id = "topic_aec_clinical",
                    titleEn = "Severity Grading & Causes of Eosinophilia / Eosinopenia",
                    titleHi = "इओसिनोफिलिया की गंभीरता और कारण",
                    summaryEn = "Eosinophilia (>500 cells/µL) is graded as Mild (500–1,500), Moderate (1,500–5,000), and Severe (>5,000 cells/µL). Classic mnemonic NAACP: Neoplasms (Hodgkin lymphoma, CML), Allergy/Asthma/Atopic dermatitis, Addison's disease, Collagen vascular diseases (EGPA/Churg-Strauss), and Parasites (helminths — Ascaris, Hookworm, Strongyloides, Filaria/Tropical Pulmonary Eosinophilia). Eosinopenia (<40/µL) occurs in acute stress, corticosteroid therapy, Cushing's syndrome, and acute bacterial infections (typhoid).",
                    summaryHi = "इओसिनोफिलिया (>500/µL): हल्का (500–1,500), मध्यम (1,500–5,000), गंभीर (>5,000/µL)। मुख्य कारण: एलर्जी/अस्थमा, कृमि परजीवी संक्रमण (एस्केरिस, हुकवर्म, फाइलेरिया/TPE), दवा प्रतिक्रिया, हॉजकिन लिंफोमा और एडिसन रोग। इओसिनोपेनिया: स्टेरॉयड उपचार, कुशिंग सिंड्रोम, तीव्र तनाव और टाइफाइड।",
                    subtopics = listOf(
                        "Tropical Pulmonary Eosinophilia (Wuchereria bancrofti): AEC typically >3,000 cells/µL" to "ट्रॉपिकल पल्मोनरी इओसिनोफिलिया (फाइलेरिया): AEC प्रायः >3,000/µL",
                        "Hypereosinophilic Syndrome (HES): Persistent AEC >1,500/µL for >6 months with organ damage" to "हाइपरइओसिनोफिलिक सिंड्रोम: 6 माह से अधिक समय तक AEC >1,500/µL",
                        "Diurnal variation: Lowest in morning (high cortisol), highest at night (sample early morning consistently)" to "दैनिक उतार-चढ़ाव: सुबह सबसे कम (उच्च कॉर्टिसोल), रात में अधिकतम"
                    )
                ),
                topicNode(
                    id = "topic_aec_physiology",
                    titleEn = "Eosinophil Granule Proteins & Diurnal Variation",
                    titleHi = "इओसिनोफिल कणिका प्रोटीन और दैनिक परिवर्तन",
                    summaryEn = "Eosinophils have bilobed nuclei and large bright refractile red-orange specific granules containing Major Basic Protein (MBP), Eosinophil Cationic Protein (ECP), Eosinophil Peroxidase (EPO), and Charcot-Leyden crystal protein (galectin-10). Glucocorticoids rapidly drive eosinophils out of circulation into marrow/tissues, explaining both the morning nadir and steroid-induced eosinopenia.",
                    summaryHi = "इओसिनोफिल में द्वि-पालित (bilobed) केंद्रक और चमकीली लाल-नारंगी कणिकाएं होती हैं जिनमें मेजर बेसिक प्रोटीन (MBP), ECP, EPO और शार्को-लीडेन क्रिस्टल प्रोटीन होता है। ग्लूकोकॉर्टिकॉइड्स के कारण सुबह इनका स्तर सबसे कम होता है।",
                    subtopics = listOf(
                        "Major Basic Protein (MBP) damages helminth larvae and respiratory epithelium in asthma" to "मेजर बेसिक प्रोटीन (MBP) परजीवी लार्वा को नष्ट करता है",
                        "Charcot-Leyden crystals: Hexagonal bipyramidal crystals in sputum/stool from eosinophil breakdown" to "शार्को-लीडेन क्रिस्टल: इओसिनोफिल टूटने से बलगम/मल में बने षट्कोणीय क्रिस्टल",
                        "Thorn's ACTH test historically used 50% fall in AEC to assess adrenal cortex function" to "थॉर्न ACTH परीक्षण: एड्रीनल कॉर्टेक्स कार्य हेतु AEC में 50% गिरावट"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Normal Adult AEC", "40 – 440 cells/µL (0.04–0.44 × 10⁹/L)", "Some labs use upper limit 500 cells/µL"),
                ReferenceRangeRow("Mild Eosinophilia", "500 – 1,500 cells/µL", "Allergic rhinitis, mild asthma, drug allergy"),
                ReferenceRangeRow("Moderate Eosinophilia", "1,500 – 5,000 cells/µL", "Helminthiasis, atopic dermatitis, drug hypersensitivity"),
                ReferenceRangeRow("Severe Eosinophilia", ">5,000 cells/µL", "Tropical pulmonary eosinophilia, HES, visceral larva migrans")
            ),
            tableHeaders = listOf("Diluting Fluid", "Key Stain", "Lysing / Preserving Agent", "Stability / Key Note"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Dungar's Fluid", "Eosin Y (1%)", "Acetone + Distilled water", "Count within 30 min (acetone lyses cells on standing)")),
                ComparisonTableRow(listOf("Pilot's Fluid", "Phloxine B", "Propylene glycol + Na₂CO₃", "Stable for hours; preferred in modern manual labs")),
                ComparisonTableRow(listOf("Hinkleman's Fluid", "Eosin Y", "Formalin + 95% Phenol", "Best preservation; prevents cell disintegration")),
                ComparisonTableRow(listOf("Randolph's Fluid", "Phloxine + Methylene blue", "Propylene glycol", "Differentiates eosinophils (red) from other WBCs (blue)"))
            ),
            flowchartSteps = listOf(
                "Collect Early-Morning EDTA Blood (Standardize Diurnal Cortisol Variation)",
                "Dilute 1:10 in Dungar's or Pilot's Fluid -> Mix Gently 2–3 Minutes",
                "Charge Fuchs-Rosenthal (3.2 µL) or Neubauer (0.9 µL) -> Rest 15 min in Moist Chamber",
                "Count Bright Red-Orange Eosinophils -> AEC = (N × Dilution) / Volume (µL)"
            ),
            peripheralSmearEn = "On Leishman/Wright peripheral blood smear, eosinophils (12–17 µm) display a classic spectacle-shaped bilobed nucleus and densely packed, uniform, refractile bright orange-red cytoplasmic granules that do not obscure the nucleus. Marked eosinophilia with degranulation, cytoplasmic vacuoles, or >2 nuclear lobes raises suspicion for hypereosinophilic syndrome or clonal myeloid neoplasm.",
            peripheralSmearHi = "लीशमैन/राइट पेरिफेरल स्मियर पर इओसिनोफिल्स (12–17 µm) में चश्मे जैसा द्वि-पालित केंद्रक और चमकीली नारंगी-लाल एकसमान कणिकाएं दिखती हैं जो केंद्रक को ढकती नहीं हैं। अत्यधिक इओसिनोफिलिया के साथ डीग्रैनुलेशन या वैक्यूल्स हाइपरइओसिनोफिलिक सिंड्रोम का संकेत हो सकते हैं।",
            highYieldPointsEn = listOf(
                "Dungar's fluid contains Eosin Y, Acetone, and Distilled water — count within 30 minutes before eosinophils disintegrate.",
                "Pilot's fluid uses Phloxine B and Propylene glycol (does not evaporate or lyse eosinophils rapidly).",
                "Fuchs-Rosenthal counting chamber has depth 0.2 mm and total volume 3.2 µL (preferred over Neubauer 0.9 µL for AEC).",
                "Indirect AEC formula: AEC = (Eosinophil % × Total Leukocyte Count /µL) ÷ 100.",
                "AEC exhibits marked diurnal variation: lowest in the morning (peak endogenous cortisol) and highest around midnight.",
                "Tropical Pulmonary Eosinophilia (filariasis) characteristically presents with AEC >3,000 cells/µL."
            ),
            highYieldPointsHi = listOf(
                "डंगर फ्लूइड में इओसिन Y, एसीटोन और आसुत जल होता है; 30 मिनट में काउंटिंग आवश्यक है।",
                "पायलट फ्लूइड में फ्लॉक्सिन B और प्रोपिलीन ग्लाइकॉल होता है।",
                "फ्यूक्स-रोसेन्थल चैंबर की गहराई 0.2 mm और कुल आयतन 3.2 µL होता है।",
                "अप्रत्यक्ष AEC = (इओसिनोफिल % × TLC) / 100।",
                "कॉर्टिसोल के कारण सुबह AEC सबसे कम और रात में सबसे अधिक होता है।"
            ),
            revisionNotesEn = listOf(
                "Normal AEC: 40–440 cells/µL (<500/µL). Mild 500–1500, Moderate 1500–5000, Severe >5000.",
                "Fluids: Dungar (Eosin + Acetone), Pilot (Phloxine + Propylene glycol), Hinkleman (Eosin + Formalin).",
                "Chamber Volumes: Fuchs-Rosenthal = 3.2 µL (depth 0.2 mm); Neubauer 9 squares = 0.9 µL (depth 0.1 mm).",
                "High AEC: Allergy/asthma, helminths, TPE (>3000), Hodgkin lymphoma, Churg-Strauss, HES.",
                "Low AEC: Corticosteroids, Cushing's syndrome, acute stress, typhoid fever."
            ),
            revisionNotesHi = listOf(
                "सामान्य AEC: 40–440/µL; हल्का 500–1500, मध्यम 1500–5000, गंभीर >5000।",
                "फ्लूइड: डंगर (इओसिन + एसीटोन), पायलट (फ्लॉक्सिन + प्रोपिलीन ग्लाइकॉल), हिंकलमैन।",
                "फ्यूक्स-रोसेन्थल आयतन = 3.2 µL (गहराई 0.2 mm); न्यूबॉयर = 0.9 µL।",
                "उच्च AEC: एलर्जी, कृमि, फाइलेरिया; निम्न AEC: स्टेरॉयड, कुशिंग, टाइफाइड।"
            )
        ),

        // =====================================================================
        // CHAPTER 24: Peripheral Blood Smear Examination
        // =====================================================================
        masterChapter(
            id = "heme_24_pbs_examination",
            subjectId = "hematology",
            unitName = "Unit IV: Diagnostic Hematology Tests",
            orderIndex = 24,
            titleEn = "Peripheral Blood Smear Examination",
            titleHi = "पेरिफेरल ब्लड स्मियर परीक्षण (PBS)",
            summaryEn = "Peripheral Blood Smear (PBS) examination is the cornerstone morphological diagnostic test in hematology. A well-prepared, properly stained wedge smear allows direct visual evaluation of RBC size, shape, hemoglobinization, inclusions, WBC differential and toxic/blast changes, platelet number/clumping, and hemoparasites (Malaria, Microfilaria, Leishmania).",
            summaryHi = "पेरिफेरल ब्लड स्मियर (PBS) परीक्षण हीमेटोलॉजी का आधारभूत आकारिकीय (morphological) परीक्षण है। सही तरीके से बने और स्टेन किए गए स्मियर से RBC का आकार-रंग, WBC डिफरेंशियल और ब्लास्ट कोशिकाएं, प्लेटलेट संख्या/क्लम्पिंग तथा रक्त परजीवियों (मलेरिया, माइक्रोफाइलेरिया) का प्रत्यक्ष मूल्यांकन किया जाता है।",
            principleEn = "Romanowsky Staining Principle: Romanowsky stains (Leishman, Wright, Giemsa, Jenner, Field, May-Grünwald-Giemsa) contain two complementary dyes dissolved in water-free methanol (which fixes cells): (1) Polychromed Methylene Blue / Azure B (basic cationic dye) — binds acidic negatively charged components (DNA, RNA, basophil granules) staining them purple-blue; (2) Eosin Y (acidic anionic dye) — binds basic positively charged components (hemoglobin, eosinophil granules) staining them pink-orange. Buffered water (pH 6.8; pH 7.2 for malaria) ionizes both dyes for optimal Romanowsky effect.",
            principleHi = "रोमानोव्स्की स्टेनिंग सिद्धांत: इनमें मेथेनॉल में घुले दो पूरक रंग होते हैं: (1) मेथिलीन ब्लू/एज़्योर B (क्षारीय डाई) जो अम्लीय DNA/RNA को बैंगनी-नीला रंगता है; (2) इओसिन Y (अम्लीय डाई) जो क्षारीय हीमोग्लोबिन और इओसिनोफिल कणिकाओं को गुलाबी-नारंगी रंगता है। pH 6.8 बफर (मलेरिया के लिए pH 7.2) रंगों का आयनीकरण करता है।",
            procedureEn = "Wedge Smear Preparation: Place a 2–3 mm drop of fresh K₂-EDTA blood (within 2 hours) 1 cm from frosted end of a clean, grease-free slide. Hold spreader slide at 30–45° angle (lower angle for polycythemia, steeper for anemia), touch drop to spread along edge, and push smoothly forward in one rapid motion to create a tongue-shaped smear covering 2/3 of slide with Head, Body, and Feathered Tail. Air-dry immediately. Leishman Staining: Flood air-dried smear with undiluted Leishman stain for 2 minutes (methanol fixation). Add double volume of pH 6.8 phosphate buffer, mix gently by blowing until metallic greenish sheen appears, and stain 8–10 minutes. Wash with tap/buffered water, wipe back, air-dry vertically. Microscopy: Scan at 10x (distribution, rouleaux, fibrin, platelet clumps, microfilaria), 40x (monolayer selection, WBC/platelet estimate), and 100x oil immersion in the feathered monolayer zone (battlement pattern) for 100-cell DLC and RBC morphology.",
            procedureHi = "वेज स्मियर बनाना: साफ स्लाइड पर 2–3 mm रक्त की बूंद रखें, स्प्रेडर स्लाइड को 30–45° कोण पर रखकर एक सहज गति में आगे बढ़ाएं ताकि जीभ के आकार (Head, Body, Feathered Tail) का स्मियर बने। हवा में सुखाएं। लीशमैन स्टेन: 2 मिनट अनडाइल्यूटेड स्टेन (फिक्सेशन), फिर दोगुना pH 6.8 बफर मिलाकर 8–10 मिनट रखें (धात्विक हरी चमक दिखने तक), धोकर सुखाएं। माइक्रोस्कोपी: 10x पर समग्र जांच, 40x पर मोनोलेयर चयन, और 100x ऑयल इमर्शन पर 'बैटलमेंट पैटर्न' में 100-WBC DLC व RBC मॉर्फोलॉजी जांचें।",
            topics = listOf(
                topicNode(
                    id = "topic_pbs_smear_quality",
                    titleEn = "Ideal Smear Characteristics & Preparation Errors",
                    titleHi = "आदर्श स्मियर के गुण और निर्माण त्रुटियां",
                    summaryEn = "An ideal wedge smear is 2.5–4 cm long, tongue-shaped, smooth without ridges or holes, with gradual transition from thick head to monolayer body to feathered tail where RBCs barely touch without overlapping. High hematocrit (>55%) requires a smaller drop and narrower spreader angle (20–25°); severe anemia requires a larger drop and steeper angle (45–50°).",
                    summaryHi = "आदर्श स्मियर 2.5–4 cm लंबा, जीभ के आकार का, बिना धारियों या छेद का होता है जिसमें मोनोलेयर क्षेत्र में RBC एक-दूसरे को हल्का छूते हैं। पॉलीसिथेमिया में कम कोण (20–25°) और गंभीर एनीमिया में अधिक कोण (45–50°) उपयोग करें।",
                    subtopics = listOf(
                        "Holes/vacuoles in film: Dirty/greasy slide or moisture contamination" to "स्मियर में छेद: गंदी/चिकनी स्लाइड या नमी",
                        "Transverse ridges/waves: Hesitant jerky pushing motion of spreader" to "आड़ी धारियां: स्प्रेडर को झटके से चलाना",
                        "Long streaks at tail: Chipped/dirty spreader edge or delayed spreading (clotting)" to "टेल पर लंबी लकीरें: टूटा हुआ या गंदा स्प्रेडर किनारा"
                    )
                ),
                topicNode(
                    id = "topic_pbs_romanowsky",
                    titleEn = "Romanowsky Stains & Staining Troubleshooting",
                    titleHi = "रोमानोव्स्की स्टेन और स्टेनिंग त्रुटियों का निवारण",
                    summaryEn = "Leishman and Wright stains are methanol-based self-fixing stains (fixation + staining in one reagent). Giemsa stain requires prior absolute methanol fixation (2–3 min) and is the gold standard for blood parasites (malaria Schüffner's dots at pH 7.2). Field's stain is a rapid aqueous stain (seconds) used for thick malaria smears.",
                    summaryHi = "लीशमैन और राइट स्टेन मेथेनॉल आधारित सेल्फ-फिक्सिंग स्टेन हैं। जिम्सा स्टेन के लिए पहले मेथेनॉल फिक्सेशन आवश्यक है और यह मलेरिया परजीवी (pH 7.2) के लिए सर्वश्रेष्ठ है। फील्ड स्टेन थिक मलेरिया स्मियर की त्वरित विधि है।",
                    subtopics = listOf(
                        "Excessively Pink/Red smear: Buffer too acidic (<6.4), over-washing, or under-staining" to "अत्यधिक गुलाबी स्मियर: अम्लीय बफर (<6.4) या अधिक धुलाई",
                        "Excessively Blue/Dark smear: Buffer too alkaline (>7.2), thick film, over-staining, or heparin sample" to "अत्यधिक नीला स्मियर: क्षारीय बफर (>7.2), मोटा स्मियर या हेपरिन सैंपल",
                        "Stain precipitate (black dots): Unfiltered stain, evaporation/drying on slide during staining" to "स्टेन अवक्षेप (काले कण): अनछना स्टेन या स्लाइड पर स्टेन का सूखना"
                    )
                ),
                topicNode(
                    id = "topic_pbs_reporting",
                    titleEn = "Systematic Microscopy & Quantitative Estimates",
                    titleHi = "व्यवस्थित माइक्रोस्कोपी और मात्रात्मक अनुमान",
                    summaryEn = "Always examine PBS systematically in the zone of morphology (monolayer where RBCs are single-layered with intact central pallor). Use the 'battlement' (crenellation) track across margins and center for 100-cell DLC because larger monocytes/neutrophils marginate toward edges while lymphocytes concentrate centrally. Rough platelet estimate = Average platelets per 100x oil field × 15,000–20,000 /µL (normal 7–20 platelets/OIF).",
                    summaryHi = "हमेशा मोनोलेयर क्षेत्र (जहां RBC अलग-अलग दिखें) में जांच करें। 100-WBC DLC के लिए 'बैटलमेंट' (किनारे-से-केंद्र) पैटर्न अपनाएं। प्लेटलेट अनुमान = प्रति 100x ऑयल फील्ड औसत प्लेटलेट्स × 15,000–20,000/µL (सामान्य 7–20/OIF)।",
                    subtopics = listOf(
                        "Platelet estimate: Mean platelets per 100x field × 15,000 (or 20,000) /µL" to "प्लेटलेट अनुमान: प्रति 100x फील्ड औसत प्लेटलेट्स × 15,000–20,000/µL",
                        "Check feathered edge at 10x for EDTA-induced platelet satellitism/clumping (pseudothrombocytopenia)" to "10x पर फेदर्ड एज में प्लेटलेट क्लम्पिंग (स्यूडोथ्रोम्बोसाइटोपेनिया) जांचें",
                        "Corrected WBC for NRBCs (>5/100 WBC): True WBC = Observed WBC × 100 / (100 + NRBCs)" to "NRBC सुधार: वास्तविक WBC = प्राप्त WBC × 100 / (100 + NRBC)"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Optimal Romanowsky Buffer pH", "6.8 (Routine); 7.2 (Malaria/Giemsa)", "Prevents excessive eosinophilia or basophilia"),
                ReferenceRangeRow("Normal RBC Diameter on PBS", "7.0 – 8.0 µm (matches small lymphocyte nucleus)", "Central pallor = 1/3rd of RBC diameter"),
                ReferenceRangeRow("Platelets per 100x Oil Field", "7 – 20 platelets / OIF", "Corresponds to ~150,000–400,000 /µL"),
                ReferenceRangeRow("Maximum EDTA Delay for PBS", "<2 hours at room temperature", "Prolonged EDTA causes crenation, vacuolation, nuclear pyknosis")
            ),
            tableHeaders = listOf("Stain", "Fixation Required?", "Optimal pH", "Primary Laboratory Use"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Leishman Stain", "Self-fixing (in methanol)", "6.8", "Routine PBS morphology & DLC in India")),
                ComparisonTableRow(listOf("Wright / Wright-Giemsa", "Self-fixing (in methanol)", "6.8", "Routine PBS & bone marrow smears")),
                ComparisonTableRow(listOf("Giemsa Stain", "Separate methanol fix (2–3 min)", "6.8–7.2", "Malaria parasites, bone marrow, cytogenetics")),
                ComparisonTableRow(listOf("Field's Stain (A & B)", "No (for thick film)", "Neutral", "Rapid thick smear screening for malaria")),
                ComparisonTableRow(listOf("MGG (May-Grünwald-Giemsa)", "May-Grünwald fixes", "6.8", "Superior nuclear & cytoplasmic granule detail"))
            ),
            flowchartSteps = listOf(
                "Fresh K₂-EDTA Blood (<2 hr) -> 30–45° Wedge Smear -> Rapid Air Drying",
                "Leishman Stain 2 min (Fixation) -> Double Volume pH 6.8 Buffer 8–10 min -> Rinse & Dry",
                "10x Scan (Quality, Rouleaux, Clumps, Parasites) -> 40x Locate Monolayer Zone",
                "100x Oil Immersion (Battlement Track) -> Report RBC, 100-Cell WBC DLC, Platelets & Parasites"
            ),
            peripheralSmearEn = "A normal peripheral blood smear shows normocytic, normochromic RBCs (size equal to a small lymphocyte nucleus, central pallor ~1/3 diameter), mature segmented neutrophils (40–70%), lymphocytes (20–40%), monocytes (2–8%), eosinophils (1–6%), basophils (0–1%), and 7–20 evenly distributed violet-granular platelets per 100x oil-immersion field without clumping or parasites.",
            peripheralSmearHi = "सामान्य पेरिफेरल स्मियर में नॉर्मोसाइटिक, नॉर्मोक्रोमिक RBC (छोटे लिंफोसाइट केंद्रक के बराबर आकार, 1/3 केंद्रीय पीलापन), सामान्य WBC अनुपात और प्रति 100x फील्ड 7–20 समान रूप से फैली प्लेटलेट्स बिना क्लम्पिंग के दिखती हैं।",
            highYieldPointsEn = listOf(
                "Optimal spreader angle is 30–45°; lower angle makes a longer thinner smear (for polycythemia), steeper makes shorter thicker smear (for anemia).",
                "Leishman stain fixes the smear during the initial 2 minutes because it is prepared in acetone-free absolute methanol.",
                "Optimal buffer pH is 6.8 for routine hematology and 7.2 for malarial parasite (Schüffner's stippling) demonstration.",
                "Small mature lymphocyte nucleus (~7–8 µm) serves as the built-in internal ruler for judging RBC size on PBS.",
                "Heparinized blood causes a diffuse bluish background staining artifact and platelet clumping — avoid for PBS.",
                "Thick blood smear (dehemoglobinized) is 10–20× more sensitive for detecting malaria; thin smear identifies the Plasmodium species."
            ),
            highYieldPointsHi = listOf(
                "आदर्श स्प्रेडर कोण 30–45° है; पॉलीसिथेमिया में कम कोण और एनीमिया में अधिक कोण उपयोग करें।",
                "लीशमैन स्टेन में एसीटोन-मुक्त मेथेनॉल होने से प्रथम 2 मिनट में स्व-फिक्सेशन हो जाता है।",
                "सामान्य हीमेटोलॉजी के लिए बफर pH 6.8 और मलेरिया के लिए pH 7.2 आदर्श है।",
                "छोटे लिंफोसाइट का केंद्रक (~7–8 µm) RBC के आकार का आंतरिक मानक (ruler) है।",
                "थिक स्मियर मलेरिया की पहचान में अधिक संवेदनशील है; थिन स्मियर प्रजाति पहचानता है।"
            ),
            revisionNotesEn = listOf(
                "3 Smear Zones: Head (too thick) -> Body/Monolayer (EXAMINE HERE) -> Feathered Tail (check clumps/microfilaria).",
                "Romanowsky dyes: Basic Azure B/Methylene Blue (DNA/RNA = purple-blue) + Acidic Eosin (Hb = pink).",
                "Too Pink = Acidic pH (<6.4); Too Blue = Alkaline pH (>7.2) or thick smear or heparin.",
                "Battlement pattern prevents WBC distribution bias during 100-cell DLC.",
                "Platelet estimate = Average per 100x OIF × 15,000–20,000 /µL."
            ),
            revisionNotesHi = listOf(
                "स्मियर के 3 भाग: हेड -> बॉडी/मोनोलेयर (जांच क्षेत्र) -> फेदर्ड टेल (क्लम्पिंग जांचें)।",
                "अत्यधिक गुलाबी = अम्लीय pH (<6.4); अत्यधिक नीला = क्षारीय pH (>7.2) या मोटा स्मियर।",
                "100-WBC DLC के लिए बैटलमेंट पैटर्न अनिवार्य है।",
                "प्लेटलेट अनुमान = प्रति 100x फील्ड औसत × 15,000–20,000/µL।"
            )
        ),

        // =====================================================================
        // CHAPTER 25: Complete Blood Count (CBC) — PRESERVES LEGACY ID!
        // =====================================================================
        masterChapter(
            id = "heme_cbc_anticoagulants",
            subjectId = "hematology",
            unitName = "Unit IV: Diagnostic Hematology Tests",
            orderIndex = 25,
            titleEn = "Complete Blood Count (CBC)",
            titleHi = "कम्प्लीट ब्लड काउंट (CBC) एवं एंटीकोएगुलेंट्स",
            summaryEn = "Complete Blood Count (CBC / Hemogram) is the most frequently ordered laboratory screening panel evaluating all three hematopoietic lineages: Red Blood Cells (RBC count, Hemoglobin, Hematocrit/PCV, MCV, MCH, MCHC, RDW), White Blood Cells (Total Leukocyte Count + 5-part Differential), and Platelets (Platelet count, MPV, PDW, PCT). Accurate CBC starts with proper K₂-EDTA anticoagulation, complete gentle inversion mixing, and correct manual or automated counting.",
            summaryHi = "कम्प्लीट ब्लड काउंट (CBC / हीमोग्राम) सबसे अधिक किया जाने वाला रक्त परीक्षण है जो तीनों रक्त कोशिका श्रृंखलाओं का मूल्यांकन करता है: RBC (संख्या, Hb, PCV/हेमेटोक्रिट, MCV, MCH, MCHC, RDW), WBC (कुल ल्यूकोसाइट काउंट व 5-पार्ट डिफरेंशियल) और प्लेटलेट्स (काउंट, MPV, PDW)। सटीक CBC के लिए K₂-EDTA एंटीकोएगुलेंट और सही मिश्रण आवश्यक है।",
            principleEn = "Anticoagulation Principle: K₂-EDTA (ICSH recommended, 1.5–2.2 mg/mL blood, lavender/purple top) chelates free Ca²⁺ ions, halting coagulation while preserving cellular morphology and preventing platelet clumping. Manual CBC uses Cyanmethemoglobin (Drabkin's) for Hb, Microhematocrit/Wintrobe centrifugation for PCV, and Improved Neubauer chamber hemocytometry with Turk's fluid (WBC, 1:20), Hayem's/Dacie's fluid (RBC, 1:200), and 1% Ammonium oxalate (Platelets, 1:20 or 1:100).",
            principleHi = "एंटीकोएगुलेशन सिद्धांत: K₂-EDTA (ICSH मानक, 1.5–2.2 mg/mL, लैवेंडर कैप) मुक्त Ca²⁺ आयनों को बांधकर थक्का रोकता है और कोशिका आकृति सुरक्षित रखता है। मैनुअल CBC में Hb हेतु सायनमेथेमोग्लोबिन, PCV हेतु सेंट्रीफ्यूगेशन और न्यूबॉयर चैंबर में टर्क (WBC), हेयम/डेसी (RBC) तथा 1% अमोनियम ऑक्सालेट (प्लेटलेट्स) उपयोग होते हैं।",
            procedureEn = "Specimen Collection: Draw venous blood cleanly into lavender K₂-EDTA tube to the exact fill line; invert gently 8–10 times (never shake — causes hemolysis). Process within 4–6 hours at room temperature (or 24 hours at 4°C). Manual Hemocytometry (Improved Neubauer chamber, depth 0.1 mm): (1) WBC Count: Dilute 1:20 in Turk's fluid (2% glacial acetic acid lyses RBCs + gentian violet stains WBC nuclei); count 4 corner large squares (4 × 1 mm² × 0.1 mm = 0.4 µL); TLC = N × 50 /µL. (2) RBC Count: Dilute 1:200 in Hayem's or Dacie's (formol-citrate) fluid; count 5 small squares in central grid (0.2 mm² × 0.1 mm = 0.02 µL); RBC = N × 10,000 /µL. (3) Platelet Count: Dilute 1:20 or 1:100 in 1% Ammonium oxalate (lyses RBCs); settle 15 min in moist chamber; count central 1 mm² (0.1 µL) or 5 small squares. (4) Microhematocrit (PCV): Centrifuge capillary tube at 10,000–12,000 rpm for 5 min; read packed RBC column % (excludes buffy coat).",
            procedureHi = "सैंपल संग्रह: लैवेंडर K₂-EDTA ट्यूब को सही निशान तक भरें और धीरे-धीरे 8–10 बार उलटें। मैनुअल हीमोसाइटोमेट्री (न्यूबॉयर चैंबर, गहराई 0.1 mm): (1) WBC: टर्क फ्लूइड (1:20) से 4 कोनों के बड़े वर्ग गिनें, TLC = N × 50 /µL; (2) RBC: हेयम/डेसी फ्लूइड (1:200) से केंद्रीय ग्रिड के 5 छोटे वर्ग गिनें, RBC = N × 10,000 /µL; (3) प्लेटलेट्स: 1% अमोनियम ऑक्सालेट से RBC लाइसिस कर गिनें; (4) माइक्रोहेमेटोक्रिट (PCV): केपिलरी ट्यूब को 10,000–12,000 rpm पर 5 मिनट घुमाकर पैक्ड RBC % पढ़ें।",
            topics = listOf(
                topicNode(
                    id = "topic_cbc_anticoagulants",
                    titleEn = "Hematology Anticoagulants & Vacutainer Order of Draw",
                    titleHi = "हीमेटोलॉजी एंटीकोएगुलेंट्स और ऑर्डर ऑफ ड्रॉ",
                    summaryEn = "ICSH recommends spray-dried K₂-EDTA over liquid K₃-EDTA because K₃-EDTA causes slight dilution (1–2%) and greater RBC shrinkage at high concentration (falsely lowering PCV/MCV). Excessive EDTA (>2.5 mg/mL — underfilled tube) shrinks RBCs, lowers PCV/MCV, raises MCHC, and degenerates WBCs. Correct CLSI Order of Draw: Blood Culture -> Light Blue (Citrate) -> Red/Gold (Serum) -> Green (Heparin) -> Lavender (EDTA) -> Gray (NaF-Oxalate).",
                    summaryHi = "ICSH लिक्विड K₃-EDTA की तुलना में स्प्रे-ड्राइड K₂-EDTA को प्राथमिकता देता है। कम भरी ट्यूब (अधिक EDTA) से RBC सिकुड़ते हैं, जिससे PCV/MCV कम और MCHC कृत्रिम रूप से बढ़ता है। CLSI ऑर्डर ऑफ ड्रॉ: ब्लड कल्चर -> लाइट ब्लू (साइट्रेट) -> रेड/गोल्ड -> ग्रीन (हेपरिन) -> लैवेंडर (EDTA) -> ग्रे (फ्लोराइड)।",
                    subtopics = listOf(
                        "K₂-EDTA (Lavender): 1.5–2.2 mg/mL; chelates Ca²⁺; best for CBC & PBS" to "K₂-EDTA (लैवेंडर): 1.5–2.2 mg/mL; Ca²⁺ चिलेशन; CBC और PBS हेतु सर्वश्रेष्ठ",
                        "3.2% Trisodium Citrate (Light Blue): 1:9 ratio for PT/APTT; 3.8% (Black) 1:4 for ESR" to "3.2% साइट्रेट (लाइट ब्लू 1:9) PT/APTT हेतु; 3.8% (ब्लैक 1:4) ESR हेतु",
                        "EDTA-induced pseudothrombocytopenia: Confirm on PBS; redraw in 3.2% sodium citrate (multiply count × 1.1)" to "EDTA स्यूडोथ्रोम्बोसाइटोपेनिया: PBS पर जांचें और साइट्रेट ट्यूब में दोहराएं (× 1.1)"
                    )
                ),
                topicNode(
                    id = "topic_cbc_manual_fluids",
                    titleEn = "Hemocytometry Diluting Fluids & Chamber Geometry",
                    titleHi = "हीमोसाइटोमेट्री डाइल्यूटिंग फ्लूइड और चैंबर ज्यामिति",
                    summaryEn = "Improved Neubauer chamber has a 3×3 mm ruled area (9 large squares of 1 mm² each) and depth 0.1 mm (volume per large square = 0.1 µL). Central 1 mm² is divided into 25 medium squares (each 0.2×0.2 mm = 0.04 mm²), and 5 of these (4 corners + center) are counted for RBCs (total volume 0.02 µL). Rule of 3 sanity check on normal normocytic blood: RBC × 3 ≈ Hb (g/dL); Hb × 3 ≈ PCV (% ± 3%).",
                    summaryHi = "इम्प्रूव्ड न्यूबॉयर चैंबर में 3×3 mm का ग्रिड (9 बड़े वर्ग, प्रत्येक 1 mm²) और 0.1 mm गहराई होती है। केंद्रीय वर्ग में 25 मध्यम वर्ग होते हैं जिनमें से 5 में RBC गिने जाते हैं (आयतन 0.02 µL)। रूल ऑफ 3: RBC × 3 ≈ Hb; Hb × 3 ≈ PCV (±3%)।",
                    subtopics = listOf(
                        "Turk's fluid (WBC): 2% Glacial acetic acid + Gentian violet + Water" to "टर्क फ्लूइड (WBC): 2% ग्लेशियल एसिटिक एसिड + जेंशियन वायलेट",
                        "Hayem's fluid (RBC): HgCl₂ + Na₂SO₄ + NaCl + Water; Dacie's fluid: Formol-citrate" to "हेयम फ्लूइड (RBC): HgCl₂ + Na₂SO₄ + NaCl; डेसी फ्लूइड: फॉर्मोल-साइट्रेट",
                        "Rees-Ecker fluid (Platelets): Brilliant cresyl blue + Sodium citrate + Formalin; or 1% Ammonium oxalate" to "रीस-एकर या 1% अमोनियम ऑक्सालेट (प्लेटलेट्स)"
                    )
                ),
                topicNode(
                    id = "topic_cbc_interferences",
                    titleEn = "Spurious CBC Results & Pre-Analytical Errors",
                    titleHi = "भ्रामक (Spurious) CBC परिणाम और प्री-एनालिटिकल त्रुटियां",
                    summaryEn = "Recognizing spurious automated CBC errors is heavily tested in AIIMS CRE and MP Group 5: (1) Cold agglutinins -> falsely low RBC, markedly high MCV, impossibly high MCHC (>36 g/dL) — fix by warming sample to 37°C for 15–30 min; (2) Lipemia / Extreme leukocytosis (>50,000/µL) -> falsely high Hb & MCHC (turbidity) — fix by plasma replacement; (3) Microclots -> falsely low platelets & WBCs; (4) NRBCs -> falsely elevated WBC count.",
                    summaryHi = "भ्रामक CBC त्रुटियां: (1) कोल्ड एग्लूटिनिन्स -> कम RBC, अत्यधिक उच्च MCV व MCHC (>36 g/dL) — 37°C पर 15–30 मिनट गर्म करके ठीक करें; (2) लाइपीमिया/अत्यधिक WBC -> उच्च Hb/MCHC; (3) माइक्रोक्लॉट्स -> कम प्लेटलेट्स/WBC; (4) NRBC -> बढ़ा हुआ WBC।",
                    subtopics = listOf(
                        "Cold agglutinins: MCHC >36 g/dL + low RBC -> Incubate EDTA tube at 37°C and rerun" to "कोल्ड एग्लूटिनिन्स: MCHC >36 g/dL -> ट्यूब को 37°C पर गर्म कर पुनः चलाएं",
                        "Rule of Three check: Hb ≈ 3 × RBC; Hct ≈ 3 × Hb (±3%) in normocytic normochromic blood" to "रूल ऑफ 3 जांच: Hb ≈ 3 × RBC; Hct ≈ 3 × Hb (±3%)",
                        "Buffy coat layer in Wintrobe tube: 1 mm buffy coat ≈ 10,000 WBCs/µL" to "विंट्रोब ट्यूब में बफी कोट: 1 mm मोटाई ≈ 10,000 WBC/µL"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Hemoglobin (Adult M / F)", "M: 13.5–17.5 g/dL; F: 12.0–15.5 g/dL", "Newborn: 14–20 g/dL; Pregnancy >11.0 g/dL"),
                ReferenceRangeRow("RBC Count (Adult M / F)", "M: 4.5–5.9; F: 4.0–5.2 × 10⁶/µL", "Decreased in anemia; increased in polycythemia"),
                ReferenceRangeRow("Hematocrit / PCV (M / F)", "M: 41–50%; F: 36–44%", "Newborn: 45–65%; trapped plasma ~1–3% in spun PCV"),
                ReferenceRangeRow("Total WBC Count (TLC)", "4,000 – 11,000 /µL (4.0–11.0 × 10⁹/L)", "Newborn: 9,000–30,000 /µL"),
                ReferenceRangeRow("Platelet Count", "150,000 – 450,000 /µL (150–450 × 10⁹/L)", "Critical low <20,000–50,000 /µL (bleeding risk)")
            ),
            tableHeaders = listOf("Manual Count", "Diluting Fluid", "Dilution", "Area Counted (Neubauer)", "Multiplication Factor"),
            tableRows = listOf(
                ComparisonTableRow(listOf("WBC (TLC)", "Turk's Fluid", "1:20", "4 corner 1 mm² squares (0.4 µL)", "N × 50 /µL")),
                ComparisonTableRow(listOf("RBC Count", "Hayem's / Dacie's", "1:200", "5 central small squares (0.02 µL)", "N × 10,000 /µL")),
                ComparisonTableRow(listOf("Platelet Count", "1% Ammonium Oxalate", "1:20", "Central 1 mm² (25 sq = 0.1 µL)", "N × 200 /µL")),
                ComparisonTableRow(listOf("Platelet Count (1:100)", "1% Ammonium Oxalate", "1:100", "Central 1 mm² (0.1 µL)", "N × 1,000 /µL")),
                ComparisonTableRow(listOf("AEC (Direct)", "Dungar's / Pilot's", "1:10", "9 squares (0.9 µL) / F-R (3.2 µL)", "N × 11.1 / N × 3.125"))
            ),
            flowchartSteps = listOf(
                "Draw Lavender K₂-EDTA Tube to Exact Volume -> Gentle 8–10 Inversions -> Check for Clots",
                "Run Automated CBC (or Manual Hb, PCV, Hemocytometer Counts)",
                "Apply Rule of 3 Sanity Check (Hb ≈ 3×RBC; Hct ≈ 3×Hb) & Check MCHC (<36 g/dL)",
                "Flagged/Abnormal CBC -> Mandatory Peripheral Blood Smear Verification Before Release"
            ),
            peripheralSmearEn = "Whenever an automated CBC triggers analyzer flags (platelet clumps, blasts, NRBCs, MCHC >36 g/dL, extreme leukocytosis, or unexplained cytopenias), a Leishman-stained peripheral smear must be examined immediately to rule out pseudothrombocytopenia (EDTA clumps/satellitism), cold agglutinin RBC clumping, or acute leukemia blasts before releasing results.",
            peripheralSmearHi = "जब भी ऑटोमेटेड CBC में फ्लैग आए (प्लेटलेट क्लम्पिंग, ब्लास्ट्स, NRBC, MCHC >36 g/dL या साइटोपेनिया), रिपोर्ट जारी करने से पहले लीशमैन-स्टेंड पेरिफेरल स्मियर द्वारा स्यूडोथ्रोम्बोसाइटोपेनिया, कोल्ड एग्लूटिनिन क्लम्पिंग या ल्यूकेमिया की पुष्टि अनिवार्य है।",
            highYieldPointsEn = listOf(
                "K₂-EDTA (spray-dried, 1.5–2.2 mg/mL, lavender cap) is the ICSH anticoagulant of choice for CBC.",
                "Underfilling an EDTA tube causes excess EDTA -> RBC shrinkage -> falsely low PCV/MCV and falsely high MCHC.",
                "Improved Neubauer depth is 0.1 mm; WBC factor (1:20, 4 squares) = ×50; RBC factor (1:200, 5 small squares) = ×10,000.",
                "Rule of 3 (valid for normocytic normochromic blood): Hb ≈ 3 × RBC; PCV ≈ 3 × Hb (±3%).",
                "Cold agglutinins produce MCHC >36 g/dL with low RBC & high MCV — resolved by warming tube at 37°C.",
                "EDTA-induced pseudothrombocytopenia is confirmed by platelet clumps on PBS and corrected by redrawing in 3.2% sodium citrate (×1.1 dilution correction)."
            ),
            highYieldPointsHi = listOf(
                "K₂-EDTA (1.5–2.2 mg/mL, लैवेंडर कैप) CBC के लिए ICSH का मानक एंटीकोएगुलेंट है।",
                "EDTA ट्यूब कम भरने से RBC सिकुड़ते हैं -> PCV/MCV कम और MCHC अधिक आता है।",
                "न्यूबॉयर चैंबर गहराई 0.1 mm; WBC गुणांक = ×50; RBC गुणांक = ×10,000।",
                "रूल ऑफ 3: Hb ≈ 3 × RBC; PCV ≈ 3 × Hb (±3%)।",
                "कोल्ड एग्लूटिनिन में MCHC >36 g/dL आता है जिसे 37°C पर गर्म कर ठीक किया जाता है।"
            ),
            revisionNotesEn = listOf(
                "CBC = RBC + Hb + PCV + Indices (MCV/MCH/MCHC/RDW) + TLC + DLC + Platelets + MPV.",
                "Best anticoagulant: K₂-EDTA (lavender); avoid heparin for PBS (blue background & clumping).",
                "Neubauer Factors: WBC = N × 50; RBC = N × 10,000; Platelets (1:100, 1 mm²) = N × 1,000.",
                "Spurious MCHC >36 g/dL -> Check cold agglutinins (warm 37°C), lipemia, hemolysis, or spherocytosis.",
                "Always inspect tube for microclots if platelets & WBCs drop unexpectedly."
            ),
            revisionNotesHi = listOf(
                "CBC के घटक: RBC, Hb, PCV, इंडाइसेस, TLC, DLC, प्लेटलेट्स।",
                "सर्वश्रेष्ठ एंटीकोएगुलेंट: K₂-EDTA (लैवेंडर कैप)।",
                "न्यूबॉयर गुणांक: WBC = N × 50; RBC = N × 10,000।",
                "MCHC >36 g/dL होने पर कोल्ड एग्लूटिनिन, लाइपीमिया या हीमोलिसिस की जांच करें।"
            )
        ),

        // =====================================================================
        // CHAPTER 26: RBC Indices: MCV, MCH, MCHC and RDW
        // =====================================================================
        masterChapter(
            id = "heme_26_rbc_indices",
            subjectId = "hematology",
            unitName = "Unit IV: Diagnostic Hematology Tests",
            orderIndex = 26,
            titleEn = "RBC Indices: MCV, MCH, MCHC and RDW",
            titleHi = "RBC इंडाइसेस: MCV, MCH, MCHC और RDW",
            summaryEn = "Introduced by Maxwell Wintrobe in 1929, Red Blood Cell (RBC) indices mathematically define average red cell volume (MCV), average hemoglobin mass per cell (MCH), average hemoglobin concentration within RBCs (MCHC), and variation in red cell size (RDW). Together, MCV and RDW provide the primary morphological classification of anemia and help distinguish iron deficiency anemia from thalassemia trait.",
            summaryHi = "मैक्सवेल विंट्रोब (1929) द्वारा प्रतिपादित RBC इंडाइसेस लाल रक्त कोशिकाओं के औसत आयतन (MCV), प्रति कोशिका औसत हीमोग्लोबिन भार (MCH), कोशिका के भीतर हीमोग्लोबिन सांद्रता (MCHC) और आकार में विविधता (RDW) को मापते हैं। MCV और RDW मिलकर एनीमिया का वर्गीकरण करते हैं और IDA को थैलेसीमिया ट्रेट से अलग करते हैं।",
            principleEn = "Wintrobe's Mathematical Formulas & Automated Measurement: (1) MCV (fL) = (PCV % × 10) / RBC count (million/µL) — directly measured by electrical impedance pulse height on automated analyzers; (2) MCH (pg) = (Hb g/dL × 10) / RBC count (million/µL); (3) MCHC (g/dL or %) = (Hb g/dL × 100) / PCV %; (4) RDW-CV (%) = (SD of RBC volume / Mean MCV) × 100; RDW-SD (fL) = direct width of RBC histogram at 20% peak height.",
            principleHi = "विंट्रोब के गणितीय सूत्र: (1) MCV (fL) = (PCV % × 10) / RBC (मिलियन/µL); (2) MCH (pg) = (Hb × 10) / RBC (मिलियन/µL); (3) MCHC (g/dL) = (Hb × 100) / PCV %; (4) RDW-CV (%) = (RBC आयतन का SD / MCV) × 100; RDW-SD (fL) = हिस्टोग्राम की 20% ऊंचाई पर चौड़ाई।",
            procedureEn = "Calculation Walkthrough Example: Given Hb = 10.0 g/dL, PCV = 32%, RBC = 4.0 × 10⁶/µL -> MCV = (32 × 10) / 4.0 = 80 fL (borderline normocytic); MCH = (10.0 × 10) / 4.0 = 25 pg (low); MCHC = (10.0 × 100) / 32 = 31.25 g/dL (low-normal). Mentzer Index (Microcytic screening): Mentzer Index = MCV (fL) / RBC count (million/µL). Value >13 favors Iron Deficiency Anemia (IDA); value <13 favors Beta-Thalassemia Trait. Always correlate indices with PBS morphology and RBC volume histogram.",
            procedureHi = "गणना उदाहरण: यदि Hb = 10.0 g/dL, PCV = 32%, RBC = 4.0 मिलियन/µL हो, तो MCV = (32×10)/4 = 80 fL; MCH = (10×10)/4 = 25 pg; MCHC = (10×100)/32 = 31.25 g/dL। मेंट्ज़र इंडेक्स = MCV / RBC (मिलियन/µL): >13 आयरन की कमी (IDA) और <13 बीटा-थैलेसीमिया ट्रेट दर्शाता है।",
            topics = listOf(
                topicNode(
                    id = "topic_indices_mcv_mch_mchc",
                    titleEn = "MCV, MCH & MCHC: Clinical Classification & Limits",
                    titleHi = "MCV, MCH और MCHC का नैदानिक वर्गीकरण",
                    summaryEn = "MCV classifies anemias into Microcytic (<80 fL: IDA, thalassemia, sideroblastic, ACD/lead), Normocytic (80–100 fL: acute blood loss, CKD, aplastic, hemolysis), and Macrocytic (>100 fL: B12/folate deficiency, liver disease, alcoholism, reticulocytosis, hypothyroidism). Because hemoglobin cannot exceed its physiological solubility (~36 g/dL inside a normal RBC), true MCHC >36 g/dL occurs ONLY in Hereditary Spherocytosis, xerocytosis, or HbC disease; otherwise it flags a pre-analytical/analytical error!",
                    summaryHi = "MCV के आधार पर एनीमिया: माइक्रोसाइटिक (<80 fL: IDA, थैलेसीमिया), नॉर्मोसाइटिक (80–100 fL: रक्तस्राव, CKD, एप्लास्टिक), मैक्रोसाइटिक (>100 fL: B12/फोलेट कमी, यकृत रोग, रेटिकुलोसाइटोसिस)। वास्तविक MCHC >36 g/dL केवल हेरेडिटरी स्फेरोसाइटोसिस या HbC रोग में होता है, अन्यथा यह तकनीकी त्रुटि दर्शाता है।",
                    subtopics = listOf(
                        "MCV <80 fL = Microcytic; 80–100 fL = Normocytic; >100 fL = Macrocytic" to "MCV <80 = माइक्रोसाइटिक; 80–100 = नॉर्मोसाइटिक; >100 = मैक्रोसाइटिक",
                        "MCHC >36 g/dL: True in Hereditary Spherocytosis; False in cold agglutinins, lipemia, hemolysis" to "MCHC >36 g/dL: स्फेरोसाइटोसिस में सत्य; कोल्ड एग्लूटिनिन/लाइपीमिया में भ्रामक",
                        "MCHC is the best single index for automated hematology analyzer calibration/QC check" to "MCHC ऑटोमेटेड एनालाइज़र के QC और त्रुटि पकड़ने का सर्वश्रेष्ठ सूचकांक है"
                    )
                ),
                topicNode(
                    id = "topic_indices_rdw",
                    titleEn = "RDW (Red Cell Distribution Width) & Bessman Classification",
                    titleHi = "RDW और बेसमैन (Bessman) एनीमिया वर्गीकरण",
                    summaryEn = "RDW quantifies anisocytosis (degree of RBC size variation) directly from the RBC volume histogram. Combining MCV and RDW differentiates key disorders: Low MCV + High RDW = Iron Deficiency Anemia; Low MCV + Normal RDW = Thalassemia trait (uniformly small RBCs) or Anemia of Chronic Disease; High MCV + High RDW = Megaloblastic anemia (B12/folate); High MCV + Normal RDW = Aplastic anemia or chronic liver disease.",
                    summaryHi = "RDW लाल रक्त कोशिकाओं के आकार में असमानता (एनिसोसाइटोसिस) को मापता है। कम MCV + उच्च RDW = IDA; कम MCV + सामान्य RDW = थैलेसीमिया ट्रेट; उच्च MCV + उच्च RDW = मेगालोब्लास्टिक एनीमिया; उच्च MCV + सामान्य RDW = एप्लास्टिक एनीमिया।",
                    subtopics = listOf(
                        "High RDW is the EARLIEST CBC parameter to rise in developing Iron Deficiency Anemia" to "उच्च RDW आयरन की कमी के शुरुआती दौर में सबसे पहले बढ़ने वाला CBC पैरामीटर है",
                        "RDW-SD (39–46 fL) is independent of MCV, unlike RDW-CV (11.5–14.5%)" to "RDW-SD (39–46 fL) MCV से स्वतंत्र होता है, जबकि RDW-CV MCV पर निर्भर करता है",
                        "Dimorphic anemia (treated IDA or transfusion): Markedly high RDW with bimodal RBC histogram" to "डायमॉर्फिक एनीमिया: अत्यधिक उच्च RDW और द्वि-शिखर (bimodal) हिस्टोग्राम"
                    )
                ),
                topicNode(
                    id = "topic_indices_mentzer",
                    titleEn = "Mentzer Index & Discriminant Formulas",
                    titleHi = "मेंट्ज़र इंडेक्स और विभेदक सूत्र",
                    summaryEn = "In microcytic hypochromic anemia, Mentzer Index (MCV / RBC count in millions) is a rapid bedside screening tool: in Thalassemia trait, marrow compensates by producing very high RBC counts (>5.0 million/µL) despite low MCV (<70 fL), giving Mentzer <13; in IDA, marrow cannot produce RBCs efficiently so RBC count drops, giving Mentzer >13. Confirm with Serum Ferritin and Hb HPLC.",
                    summaryHi = "माइक्रोसाइटिक एनीमिया में मेंट्ज़र इंडेक्स (MCV / RBC मिलियन में) त्वरित स्क्रीनिंग सूत्र है: थैलेसीमिया ट्रेट में RBC संख्या उच्च होने से मान <13 आता है, जबकि IDA में RBC कम होने से मान >13 आता है।",
                    subtopics = listOf(
                        "Mentzer Index = MCV (fL) ÷ RBC (×10⁶/µL): >13 favors IDA; <13 favors Thalassemia trait" to "मेंट्ज़र इंडेक्स >13 = IDA; <13 = थैलेसीमिया ट्रेट",
                        "Hyperglycemia (>600 mg/dL) causes osmotic RBC swelling in diluent -> falsely high MCV & low MCHC" to "अत्यधिक हाइपरग्लाइसेमिया (>600 mg/dL) से कृत्रिम रूप से उच्च MCV",
                        "Aged EDTA blood (>24 hr at RT) swells RBCs -> falsely high MCV & PCV, low MCHC" to "24 घंटे पुराने EDTA रक्त में RBC फूलने से MCV/PCV बढ़ता है"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("MCV (Mean Corpuscular Volume)", "80 – 100 fL (femtoliters)", "Newborn: 98–118 fL; Child (1–6 yr): 75–87 fL"),
                ReferenceRangeRow("MCH (Mean Corpuscular Hemoglobin)", "27 – 32 pg (picograms)", "Parallels MCV in most anemias"),
                ReferenceRangeRow("MCHC (Mean Corpuscular Hb Conc.)", "32 – 36 g/dL (%)", "Best QC indicator; physiological ceiling ~36–37 g/dL"),
                ReferenceRangeRow("RDW-CV", "11.5% – 14.5%", "Measures anisocytosis (size variability)"),
                ReferenceRangeRow("RDW-SD", "39 – 46 fL", "Direct width of RBC histogram at 20% height")
            ),
            tableHeaders = listOf("Condition", "MCV", "MCHC", "RDW", "Mentzer Index"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Iron Deficiency Anemia (IDA)", "Low (<80 fL)", "Low (<32 g/dL)", "High (>14.5%)", ">13")),
                ComparisonTableRow(listOf("Beta-Thalassemia Trait", "Very Low (<75 fL)", "Normal / Mildly Low", "Normal (11.5–14.5%)", "<13")),
                ComparisonTableRow(listOf("Megaloblastic Anemia", "Very High (>105 fL)", "Normal (32–36)", "High (>14.5%)", "Not applicable")),
                ComparisonTableRow(listOf("Hereditary Spherocytosis", "Normal / Mildly Low", "HIGH (>36 g/dL)", "High", "Not applicable")),
                ComparisonTableRow(listOf("Aplastic Anemia / CKD", "Normal (or slightly high)", "Normal", "Normal", "Not applicable"))
            ),
            flowchartSteps = listOf(
                "Measure Hb (g/dL), PCV/Hct (%), and RBC Count (×10⁶/µL)",
                "Calculate MCV = (PCV×10)/RBC, MCH = (Hb×10)/RBC, MCHC = (Hb×100)/PCV",
                "Classify by MCV (<80 Microcytic, 80–100 Normocytic, >100 Macrocytic)",
                "Apply RDW & Mentzer Index + Confirm MCHC (<36 g/dL) on Peripheral Smear"
            ),
            peripheralSmearEn = "RBC indices directly correlate with PBS appearance: Low MCV & low MCHC appear as microcytic hypochromic cells (diameter <7 µm, central pallor >1/2 cell diameter); High RDW appears as prominent anisocytosis (mix of microcytes, normocytes, and macrocytes); High MCHC (>36 g/dL) corresponds to dense, dark, round spherocytes lacking central pallor — or RBC agglutinates if spurious.",
            peripheralSmearHi = "RBC इंडाइसेस सीधे PBS से मेल खाते हैं: कम MCV व कम MCHC में माइक्रोसाइटिक हाइपोक्रोमिक कोशिकाएं (केंद्रीय पीलापन >1/2 व्यास); उच्च RDW में स्पष्ट एनिसोसाइटोसिस (असमान आकार); और उच्च MCHC (>36 g/dL) में गहरे गोल स्फेरोसाइट्स (बिना केंद्रीय पीलापन) दिखते हैं।",
            highYieldPointsEn = listOf(
                "MCV formula = (PCV × 10) / RBC (millions); unit is femtoliter (fL = 10⁻¹⁵ L); normal 80–100 fL.",
                "MCH formula = (Hb × 10) / RBC (millions); unit is picogram (pg = 10⁻¹² g); normal 27–32 pg.",
                "MCHC formula = (Hb × 100) / PCV; unit is g/dL (or %); normal 32–36 g/dL.",
                "Elevated RDW (>14.5%) is the earliest hematological index to change in Iron Deficiency Anemia.",
                "IDA shows Low MCV + High RDW + Mentzer >13; Thalassemia Trait shows Low MCV + Normal RDW + Mentzer <13.",
                "True MCHC >36 g/dL is characteristic of Hereditary Spherocytosis; otherwise suspect cold agglutinins or lipemia."
            ),
            highYieldPointsHi = listOf(
                "MCV = (PCV × 10) / RBC (इकाई: fL, सामान्य 80–100 fL)।",
                "MCH = (Hb × 10) / RBC (इकाई: pg, सामान्य 27–32 pg)।",
                "MCHC = (Hb × 100) / PCV (इकाई: g/dL, सामान्य 32–36 g/dL)।",
                "IDA में कम MCV + उच्च RDW + मेंट्ज़र >13; थैलेसीमिया ट्रेट में कम MCV + सामान्य RDW + मेंट्ज़र <13।",
                "हेरेडिटरी स्फेरोसाइटोसिस में MCHC >36 g/dL मिलता है।"
            ),
            revisionNotesEn = listOf(
                "MCV = (PCV × 10)/RBC [80–100 fL]; MCH = (Hb × 10)/RBC [27–32 pg]; MCHC = (Hb × 100)/PCV [32–36 g/dL].",
                "RDW-CV = (SD/MCV) × 100 [11.5–14.5%]; measures anisocytosis.",
                "IDA vs Thalassemia Trait: IDA (High RDW, Mentzer >13); Thalassemia (Normal RDW, Mentzer <13).",
                "MCHC >36 g/dL -> Spherocytosis (true) OR Cold agglutinins/Lipemia/Hemolysis (artifact).",
                "1 femtoliter (fL) = 10⁻¹⁵ L = 1 µm³; 1 picogram (pg) = 10⁻¹² g."
            ),
            revisionNotesHi = listOf(
                "MCV = (PCV×10)/RBC [80–100 fL]; MCH = (Hb×10)/RBC [27–32 pg]; MCHC = (Hb×100)/PCV [32–36 g/dL]।",
                "RDW-CV [11.5–14.5%] एनिसोसाइटोसिस मापता है।",
                "IDA: उच्च RDW, मेंट्ज़र >13; थैलेसीमिया ट्रेट: सामान्य RDW, मेंट्ज़र <13।"
            )
        ),

        // =====================================================================
        // CHAPTER 27: Hematology Laboratory Instruments
        // =====================================================================
        masterChapter(
            id = "heme_27_lab_instruments",
            subjectId = "hematology",
            unitName = "Unit V: Instrumentation, QC & Special Tests",
            orderIndex = 27,
            titleEn = "Hematology Laboratory Instruments",
            titleHi = "हीमेटोलॉजी प्रयोगशाला उपकरण (Hematology Lab Instruments)",
            summaryEn = "Core manual and semi-automated hematology instruments remain foundational in Indian government hospital laboratories and high-frequency exam topics in MP Group 5, AIIMS CRE, RRB, and ESIC. Key instruments include the Compound Binocular Microscope, Improved Neubauer & Fuchs-Rosenthal Hemocytometers, Sahli's Hemoglobinometer, Photoelectric Colorimeter/Spectrophotometer, Microhematocrit Centrifuge, Westergren/Wintrobe ESR apparatus, Roller Mixer, and Coagulometer.",
            summaryHi = "भारतीय सरकारी अस्पतालों और MLT परीक्षाओं (MP Group 5, AIIMS CRE, RRB, ESIC) में हीमेटोलॉजी के प्रमुख उपकरण अत्यंत महत्वपूर्ण हैं: कंपाउंड बाइनोकुलर माइक्रोस्कोप, इम्प्रूव्ड न्यूबॉयर व फ्यूक्स-रोसेन्थल हीमोसाइटोमीटर, साहली हीमोग्लोबिनोमीटर, कलरीमीटर, माइक्रोहेमेटोक्रिट सेंट्रीफ्यूज, वेस्टरग्रेन/विंट्रोब ट्यूब, ब्लड रोलर मिक्सर और कोएगुलोमीटर।",
            principleEn = "Optical & Mechanical Principles: (1) Brightfield Compound Microscope magnifies via Objective × Eyepiece (10x×100x = 1000x); Cedarwood/synthetic immersion oil (RI 1.515, matching crown glass) prevents light refraction loss at 100x to maximize Numerical Aperture (NA ~1.25) and resolution (d = 0.61λ / NA). (2) Centrifugation separates components by Relative Centrifugal Force: RCF (g) = 1.118 × 10⁻⁵ × r (cm) × (RPM)². (3) Colorimetry follows Beer-Lambert Law (A = εcl) at 540 nm for cyanmethemoglobin.",
            principleHi = "प्रकाशीय एवं यांत्रिक सिद्धांत: (1) बाइनोकुलर माइक्रोस्कोप का कुल आवर्धन = ऑब्जेक्टिव × आईपीस (100x × 10x = 1000x); इमर्शन ऑयल (अपवर्तनांक 1.515) प्रकाश अपवर्तन रोककर रिज़ॉल्यूशन बढ़ाता है। (2) सेंट्रीफ्यूगेशन RCF (g) = 1.118 × 10⁻⁵ × r × (RPM)² पर आधारित है। (3) कलरीमेट्री 540 nm पर बीयर-लैम्बर्ट नियम का पालन करती है।",
            procedureEn = "Key Instrument Operation & Maintenance: (1) Microscope Köhler Illumination & Care: Raise Abbe condenser fully and open iris diaphragm for 100x oil immersion; lower condenser/close diaphragm for wet unstained hemocytometer counts (increase contrast). Clean oil lens immediately after use with lens tissue + xylene-free lens cleaner (never alcohol on cemented lenses). (2) Microhematocrit Centrifuge: Fill plain (for EDTA blood) or heparinized (for capillary blood) capillary tubes 3/4 full, seal dry end with plasticine clay, place sealed end OUTWARD against rubber gasket, balance symmetrically, spin 10,000–12,000 rpm for 5 min. (3) Blood Pipettes (Thoma): RBC pipette has red bead (0.5, 1, 101 marks -> 1:200 dilution); WBC pipette has white bead (0.5, 1, 11 marks -> 1:20 dilution); Sahli pipette is calibrated to 20 µL (0.02 mL). (4) Automated Coagulometer: Uses photo-optical (turbidity increase) or electromechanical (steel ball oscillation arrest) clot detection at strictly maintained 37.0 ± 0.2°C.",
            procedureHi = "उपकरण संचालन व रखरखाव: (1) माइक्रोस्कोप: 100x ऑयल इमर्शन पर कंडेनसर ऊपर और आइरिस खुला रखें; अनस्टेंड न्यूबॉयर चैंबर के लिए कंडेनसर नीचे रखें। उपयोग के तुरंत बाद लेंस पेपर से ऑयल साफ करें। (2) माइक्रोहेमेटोक्रिट सेंट्रीफ्यूज: केपिलरी ट्यूब 3/4 भरकर क्ले से सील करें, सील सिरा बाहर की ओर रखकर 10,000–12,000 rpm पर 5 मिनट घुमाएं। (3) थॉमा पिपेट: RBC पिपेट में लाल मनका (101 निशान, 1:200); WBC पिपेट में सफेद मनका (11 निशान, 1:20); साहली पिपेट = 20 µL।",
            topics = listOf(
                topicNode(
                    id = "topic_inst_microscope",
                    titleEn = "Compound Microscope Optics, Resolution & Care",
                    titleHi = "कंपाउंड माइक्रोस्कोप प्रकाशिकी, रिज़ॉल्यूशन और देखभाल",
                    summaryEn = "Abbe's resolution limit is d = 0.61λ / NA (~0.2 µm for visible light at 550 nm with NA 1.25). Standard objective color-coding: 4x (Red, scanning), 10x (Yellow, low power), 40x (Blue, high dry), 100x (White/Black ring, oil immersion). Immersion oil has refractive index 1.515 matching glass, preventing total internal reflection. Always use fine adjustment only at 40x and 100x to prevent cracking slides.",
                    summaryHi = "माइक्रोस्कोप की विभेदन सीमा ~0.2 µm है। ऑब्जेक्टिव कलर कोड: 4x (लाल), 10x (पीला), 40x (नीला), 100x (सफेद/काला, ऑयल इमर्शन)। इमर्शन ऑयल का अपवर्तनांक 1.515 कांच के बराबर होता है। 40x व 100x पर केवल फाइन एडजस्टमेंट घुमाएं।",
                    subtopics = listOf(
                        "Objective color codes: 4x Red, 10x Yellow, 40x Blue, 100x White (Oil)" to "ऑब्जेक्टिव कलर कोड: 4x लाल, 10x पीला, 40x नीला, 100x सफेद",
                        "Immersion oil Refractive Index = 1.515 (matches glass slide & objective lens)" to "इमर्शन ऑयल का अपवर्तनांक = 1.515 (कांच के समान)",
                        "Unstained wet mounts (Neubauer chamber): Lower condenser & partially close iris for contrast" to "अनस्टेंड न्यूबॉयर चैंबर: कॉन्ट्रास्ट हेतु कंडेनसर नीचे व आइरिस आंशिक बंद"
                    )
                ),
                topicNode(
                    id = "topic_inst_pipettes_chambers",
                    titleEn = "Hemocytometers, Thoma Pipettes & Micropipettes",
                    titleHi = "हीमोसाइटोमीटर, थॉमा पिपेट और माइक्रोपिपेट",
                    summaryEn = "Thoma RBC pipette (red glass bead, 0.5–1.0–101, bulb volume = 100 parts, stem = 1 part) gives 1:200 dilution when blood is drawn to 0.5 and diluent to 101 (stem fluid does not mix in bulb). Thoma WBC pipette (white bead, 0.5–1.0–11, bulb volume = 10 parts) gives 1:20 dilution. Improved Neubauer chamber requires a special thick, optically flat hemocytometer coverslip (0.4 mm thick) — ordinary thin coverslips bow and alter the 0.1 mm depth! Air-displacement micropipettes must be calibrated gravimetrically every 3–6 months.",
                    summaryHi = "थॉमा RBC पिपेट (लाल मनका, 0.5-1-101) में 0.5 तक रक्त व 101 तक फ्लूइड लेने पर 1:200 तनुकरण मिलता है (बल्ब आयतन = 100 भाग)। WBC पिपेट (सफेद मनका, 0.5-1-11) 1:20 तनुकरण देता है। न्यूबॉयर चैंबर पर विशेष मोटी समतल कवरस्लिप (0.4 mm) ही उपयोग करें।",
                    subtopics = listOf(
                        "RBC Pipette: Red bead, marks 0.5, 1, 101; bulb = 100 units (1:200 at 0.5 mark)" to "RBC पिपेट: लाल मनका, 0.5, 1, 101 निशान; बल्ब = 100 इकाई",
                        "WBC Pipette: White bead, marks 0.5, 1, 11; bulb = 10 units (1:20 at 0.5 mark)" to "WBC पिपेट: सफेद मनका, 0.5, 1, 11 निशान; बल्ब = 10 इकाई",
                        "Sahli Hemoglobin pipette: Single mark at 20 µL (0.02 mL) — 'To Contain' (TC) pipette, rinse in diluent" to "साहली पिपेट: 20 µL (0.02 mL) — 'To Contain' (TC) पिपेट"
                    )
                ),
                topicNode(
                    id = "topic_inst_centrifuge_coag",
                    titleEn = "Centrifuges, Roller Mixers, Colorimeters & Coagulometers",
                    titleHi = "सेंट्रीफ्यूज, रोलर मिक्सर, कलरीमीटर और कोएगुलोमीटर",
                    summaryEn = "Routine hematology centrifuges prepare Platelet-Poor Plasma (PPP) for coagulation at 1,500–2,000 × g (~3,000–3,500 rpm) for 15 minutes (platelets <10,000/µL). Microhematocrit centrifuges spin capillary tubes at 10,000–12,000 rpm (~12,000–15,000 g) for 5 minutes (color bands: Red-tipped = heparinized for fingerstick; Blue-tipped = plain for EDTA blood). Roller/rocker mixers keep EDTA samples homogenized without hemolysis. Coagulometers detect fibrin clots by photo-optical absorbance change or electromechanical ball-stop (insensitive to lipemia/icterus).",
                    summaryHi = "कोएगुलेशन हेतु PPP (प्लेटलेट-पुअर प्लाज्मा) 1,500–2,000 g पर 15 मिनट सेंट्रीफ्यूज से बनता है। माइक्रोहेमेटोक्रिट केपिलरी: लाल पट्टी = हेपरिनाइज्ड (फिंगरप्रिक), नीली पट्टी = प्लेन (EDTA रक्त)। इलेक्ट्रोमैकेनिकल कोएगुलोमीटर लाइपीमिया/पीलिया से प्रभावित नहीं होते।",
                    subtopics = listOf(
                        "Microhematocrit capillary tubes: Red band = Heparinized; Blue band = Plain (for EDTA blood)" to "माइक्रोहेमेटोक्रिट ट्यूब: लाल बैंड = हेपरिनाइज्ड; नीला बैंड = प्लेन (EDTA)",
                        "Centrifuge tachometer & timer verification: Every 6 months for NABL/QC compliance" to "सेंट्रीफ्यूज टैकोमीटर व टाइमर कैलिब्रेशन: प्रति 6 माह",
                        "Electromechanical coagulometer (steel ball) avoids interference from lipemic/icteric plasma" to "इलेक्ट्रोमैकेनिकल कोएगुलोमीटर में लाइपीमिक/पीलिया प्लाज्मा का हस्तक्षेप नहीं होता"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Immersion Oil Refractive Index", "1.515", "Matches crown glass; maximizes 100x NA (~1.25)"),
                ReferenceRangeRow("Brightfield Microscope Resolution", "~0.2 µm", "d = 0.61λ / NA; max useful magnification 1000x"),
                ReferenceRangeRow("Improved Neubauer Depth", "0.1 mm (100 µm)", "Requires rigid 0.4 mm thick optically flat coverslip"),
                ReferenceRangeRow("Microhematocrit Spin Spec", "10,000–12,000 rpm for 5 min", "RCF ~12,000–15,000 × g; minimal trapped plasma"),
                ReferenceRangeRow("Coagulometer Incubation Temp", "37.0 ± 0.2°C", "Deviation >0.5°C significantly alters PT/APTT")
            ),
            tableHeaders = listOf("Instrument", "Key Specification", "Primary Test", "Critical Maintenance / Precaution"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Binocular Microscope", "10x Eyepiece; 4x/10x/40x/100x", "PBS, DLC, Malaria, Retics", "Wipe oil off 100x lens immediately; dust cover")),
                ComparisonTableRow(listOf("Improved Neubauer", "3×3 mm grid; depth 0.1 mm", "Manual RBC, WBC, Platelet", "Use thick special coverslip; never use abrasives")),
                ComparisonTableRow(listOf("Thoma RBC / WBC Pipette", "Red bead (101) / White bead (11)", "1:200 RBC / 1:20 WBC", "Discard first 2–3 stem drops (unmixed diluent)")),
                ComparisonTableRow(listOf("Microhematocrit Centrifuge", "10,000–12,000 rpm (5 min)", "Spun PCV (Hematocrit)", "Sealed clay end MUST face outward; balance tubes")),
                ComparisonTableRow(listOf("Photoelectric Colorimeter", "540 nm green filter", "Cyanmethemoglobin Hb", "Warm up 10 min; zero with Drabkin's blank"))
            ),
            flowchartSteps = listOf(
                "Preventive Pre-Use Check (Temp 37°C, Clean Optics, Balanced Rotor, Calibrated Pipettes)",
                "Gentle Sample Homogenization on Roller Mixer (Avoid Mechanical Hemolysis)",
                "Perform Measurement Following SOP (Exact Volume, Angle, RPM, Wavelength)",
                "Post-Use Decontamination, Lens Cleaning & Maintenance Log Entry"
            ),
            peripheralSmearEn = "Microscope optical alignment directly determines PBS diagnostic accuracy: a dirty 100x objective or dried immersion oil creates hazy images that obscure delicate malarial ring forms, Auer rods, Howell-Jolly bodies, and toxic granulations. Always adjust interpupillary distance, diopter ring, and Abbe condenser before reporting any peripheral smear.",
            peripheralSmearHi = "माइक्रोस्कोप का सही ऑप्टिकल संरेखण PBS रिपोर्ट की सटीकता तय करता है: गंदा 100x लेंस या सूखा इमर्शन ऑयल धुंधली छवि बनाता है जिससे मलेरिया रिंग, ऑर रॉड्स, हॉवेल-जॉली बॉडीज और टॉक्सिक ग्रैन्यूल्स छूट सकते हैं।",
            highYieldPointsEn = listOf(
                "Total magnification = Objective × Eyepiece (100x × 10x = 1000x); Immersion oil refractive index = 1.515.",
                "Thoma RBC pipette has a RED bead (101 mark, 1:200); WBC pipette has a WHITE bead (11 mark, 1:20); Sahli pipette = 20 µL.",
                "Microhematocrit capillary tubes: RED tip = Heparinized (fingerstick); BLUE tip = Plain (for EDTA blood); sealed end placed OUTWARD.",
                "Cyanmethemoglobin Hb is read at 540 nm (green filter) in a colorimeter/spectrophotometer.",
                "RCF formula: RCF (g) = 1.118 × 10⁻⁵ × r (cm) × (RPM)² — always report centrifugation in g-force (RCF), not just RPM.",
                "Electromechanical coagulometers (steel ball) are unaffected by lipemia, hemolysis, or icterus unlike photo-optical coagulometers."
            ),
            highYieldPointsHi = listOf(
                "कुल आवर्धन = ऑब्जेक्टिव × आईपीस (1000x); इमर्शन ऑयल अपवर्तनांक = 1.515।",
                "RBC पिपेट = लाल मनका (101); WBC पिपेट = सफेद मनका (11); साहली पिपेट = 20 µL।",
                "माइक्रोहेमेटोक्रिट ट्यूब: लाल सिरा = हेपरिनाइज्ड; नीला सिरा = प्लेन; सील सिरा बाहर की ओर रखें।",
                "सायनमेथेमोग्लोबिन 540 nm (हरा फिल्टर) पर मापा जाता है।",
                "RCF = 1.118 × 10⁻⁵ × r × (RPM)²।"
            ),
            revisionNotesEn = listOf(
                "Microscope Objectives: 4x Red, 10x Yellow, 40x Blue, 100x White (Oil, RI 1.515, resolution 0.2 µm).",
                "Thoma Pipettes: RBC (red bead, 101, 1:200); WBC (white bead, 11, 1:20); Sahli (20 µL, TC).",
                "Microhematocrit: Red band = heparinized, Blue band = plain; 10,000–12,000 rpm × 5 min, clay end outward.",
                "Colorimeter for Drabkin's Hb: 540 nm green filter (Beer-Lambert law).",
                "Coagulometer: Strictly 37°C; electromechanical detects ball arrest, optical detects turbidity."
            ),
            revisionNotesHi = listOf(
                "माइक्रोस्कोप: 4x लाल, 10x पीला, 40x नीला, 100x सफेद (ऑयल RI 1.515)।",
                "थॉमा पिपेट: RBC (लाल मनका, 101), WBC (सफेद मनका, 11), साहली (20 µL)।",
                "माइक्रोहेमेटोक्रिट: लाल = हेपरिन, नीला = प्लेन; 10,000–12,000 rpm, 5 मिनट।",
                "कलरीमीटर (Hb): 540 nm हरा फिल्टर; कोएगुलोमीटर तापमान: 37°C।"
            )
        ),

        // =====================================================================
        // CHAPTER 28: Automated Hematology Analyzers
        // =====================================================================
        masterChapter(
            id = "heme_28_automated_analyzers",
            subjectId = "hematology",
            unitName = "Unit V: Instrumentation, QC & Special Tests",
            orderIndex = 28,
            titleEn = "Automated Hematology Analyzers",
            titleHi = "ऑटोमेटेड हीमेटोलॉजी एनालाइज़र (Automated Hematology Analyzers)",
            summaryEn = "Modern 3-part, 5-part, and 6-part automated hematology analyzers count tens of thousands of blood cells in under 60 seconds with superior precision (CV <1–2% vs 10–15% manual). They combine Electrical Impedance (Coulter Principle), Optical Laser Light Scatter, Radiofrequency (RF) Conductivity, Cytochemistry (Myeloperoxidase), Fluorescence Flow Cytometry, and Cyanide-free Hemoglobin Photometry (SLS-Hb) to generate CBC parameters, histograms, scattergrams, and morphological suspect flags.",
            summaryHi = "आधुनिक 3-पार्ट, 5-पार्ट और 6-पार्ट ऑटोमेटेड हीमेटोलॉजी एनालाइज़र 60 सेकंड से कम समय में हजारों कोशिकाओं की अत्यंत सटीक गणना करते हैं (CV <1–2%)। ये इलेक्ट्रिकल इम्पीडेंस (कूल्टर सिद्धांत), ऑप्टिकल लेज़र लाइट स्कैटर, रेडियोफ्रीक्वेंसी, फ्लोरोसेंस फ्लो साइटोमेट्री और साइनाइड-मुक्त SLS-Hb फोटोमेट्री का संयोजन करते हैं।",
            principleEn = "Core Detection Principles: (1) Coulter Electrical Impedance: Cells suspended in conductive isotonic electrolyte pass single-file through a microscopic aperture between two electrodes; because cells are poor conductors, each cell causes a momentary rise in electrical resistance (voltage pulse). Number of pulses = Cell count; Height (amplitude) of pulse = Cell volume (MCV, MPV). (2) Optical Laser Scatter (Flow Cytometry with Hydrodynamic Focusing): Forward Scatter (FSC, 0–10°) measures cell SIZE; Side Scatter (SSC, 90°) measures internal GRANULARITY & nuclear complexity. (3) Radiofrequency (RF) Conductivity (VCS technology — Volume, Conductivity, Scatter): High-frequency RF penetrates membranes to measure nuclear-to-cytoplasmic ratio and chromatin density. (4) Fluorescence Flow Cytometry (Sysmex): Polymethine dyes bind nucleic acids (DNA/RNA) to separate WBCs, immature granulocytes, NRBCs, and reticulocytes. (5) Hemoglobin: Sodium Lauryl Sulfate (SLS) cyanide-free spectrophotometry at ~535–555 nm.",
            principleHi = "मुख्य सिद्धांत: (1) कूल्टर इलेक्ट्रिकल इम्पीडेंस: संवाहक द्रव में कोशिकाएं सूक्ष्म छिद्र से गुजरती हैं और प्रतिरोध (वोल्टेज पल्स) उत्पन्न करती हैं — पल्स की संख्या = कोशिका संख्या; पल्स की ऊंचाई = कोशिका आयतन (MCV)। (2) ऑप्टिकल लेज़र स्कैटर: फॉरवर्ड स्कैटर (FSC) = कोशिका का आकार; साइड स्कैटर (SSC, 90°) = कणिकाएं व केंद्रक जटिलता। (3) रेडियोफ्रीक्वेंसी (RF / VCS): केंद्रक-से-साइटोप्लाज्म अनुपात। (4) फ्लोरोसेंस: न्यूक्लिक एसिड रंजन (NRBC व रेटिक)। (5) हीमोग्लोबिन: साइनाइड-मुक्त SLS विधि।",
            procedureEn = "Analyzer Workflow & Interpretation: EDTA blood is aspirated and split into channels: (1) RBC/Platelet impedance bath (cells 2–20 fL counted as Platelets; 36–360 fL counted as RBCs; hydrodynamic focusing + sweep flow prevents recirculation); (2) WBC/Hb bath (lytic reagent strips RBCs, converts Hb to SLS-Hb or cyanmethemoglobin, counts WBCs); (3) 5-Part Diff / Retic optical-fluorescence channel. Threshold Discriminators & Histograms: Inspect RBC histogram (normal bell curve 80–100 fL; left shift = microcytosis, right shift = macrocytosis, bimodal = dimorphic/transfusion), Platelet histogram (right-skewed log-normal 2–20 fL; failed baseline return at 20 fL = giant platelets or microcytic RBC interference), and 3-part WBC histogram (Lymphocytes 35–90 fL, Mid/MXD [Monocytes+Eosinophils+Basophils] 90–160 fL, Granulocytes/Neutrophils 160–450 fL).",
            procedureHi = "एनालाइज़र कार्यप्रणाली: रक्त को चैनलों में विभाजित किया जाता है — (1) RBC/प्लेटलेट बाथ (2–20 fL = प्लेटलेट्स; 36–360 fL = RBC); (2) WBC/Hb बाथ (लाइसिंग रीजेंट RBC को घोलकर WBC व Hb मापता है); (3) 5-पार्ट डिफरेंशियल/रेटिक फ्लोरोसेंस चैनल। हिस्टोग्राम जांच: RBC वक्र बाईं ओर खिसकना = माइक्रोसाइटोसिस, दाईं ओर = मैक्रोसाइटोसिस, दो शिखर = डायमॉर्फिक; 3-पार्ट WBC वक्र में लिंफोसाइट (35–90 fL), मिड (90–160 fL) और ग्रैन्यूलोसाइट (160–450 fL)।",
            topics = listOf(
                topicNode(
                    id = "topic_auto_3part_vs_5part",
                    titleEn = "3-Part vs 5-Part vs 6-Part Analyzers",
                    titleHi = "3-पार्ट बनाम 5-पार्ट और 6-पार्ट एनालाइज़र",
                    summaryEn = "3-Part Analyzers use electrical impedance alone to group WBCs into 3 populations by shrunk volume: Lymphocytes (small, 35–90 fL), Mid-cells (Monocytes + Eosinophils + Basophils, 90–160 fL), and Granulocytes/Neutrophils (large, 160–450 fL). 5-Part Analyzers add optical laser scatter, RF conductivity, cytochemistry, or fluorescence to separate all 5 WBC types individually (Neutrophils, Lymphocytes, Monocytes, Eosinophils, Basophils). 6-Part Analyzers further quantify Immature Granulocytes (IG% / IG#).",
                    summaryHi = "3-पार्ट एनालाइज़र केवल इम्पीडेंस से WBC को 3 समूहों में बांटते हैं: लिंफोसाइट्स, मिड-सेल्स (मोनो+इओसिनो+बेसो) और ग्रैन्यूलोसाइट्स। 5-पार्ट एनालाइज़र लेज़र स्कैटर/फ्लोरोसेंस से सभी पांचों WBC को अलग-अलग मापते हैं। 6-पार्ट एनालाइज़र अपरिपक्व ग्रैन्यूलोसाइट्स (IG) भी मापते हैं।",
                    subtopics = listOf(
                        "3-Part WBC Histogram peaks: 1st = Lymphocytes, 2nd = Mid (Mono/Eo/Baso), 3rd = Neutrophils" to "3-पार्ट WBC हिस्टोग्राम: प्रथम = लिंफोसाइट, द्वितीय = मिड, तृतीय = न्यूट्रोफिल",
                        "Hydrodynamic focusing (sheath fluid) forces cells single-file, eliminating coincidence error" to "हाइड्रोडायनामिक फोकसिंग कोशिकाओं को एक पंक्ति में लाकर कोइन्सिडेंस त्रुटि रोकती है",
                        "Aperture clog/bubble: Causes sudden drop in counts and erratic baseline -> run aperture burn/backflush" to "एपर्चर क्लॉग/बुलबुला: काउंट अचानक गिरता है -> बैकफ्लश/बर्न चलाएं"
                    )
                ),
                topicNode(
                    id = "topic_auto_histograms_scattergrams",
                    titleEn = "Reading Histograms, Scattergrams & Flag Rules",
                    titleHi = "हिस्टोग्राम, स्कैटरग्राम और फ्लैग नियमों की व्याख्या",
                    summaryEn = "Histograms plot Cell Size/Volume (X-axis, fL) against Relative Frequency (Y-axis). Scattergrams (cytograms) are 2D/3D plots (e.g., SSC vs Fluorescence or FSC vs SSC) separating distinct WBC clouds. Key diagnostic patterns: Bimodal RBC curve = Post-transfusion or treated IDA (dimorphic); Elevated WBC left tail (<35 fL) = NRBCs, platelet clumps, or unlysed RBCs (sickle/target cells); Elevated platelet right tail (>20 fL) = Giant platelets or severe microcytosis/schistocytes.",
                    summaryHi = "हिस्टोग्राम में X-अक्ष पर कोशिका आकार (fL) और Y-अक्ष पर संख्या होती है। स्कैटरग्राम 2D/3D ग्राफ है जो विभिन्न WBC समूहों को अलग दिखाता है। द्वि-शिखर RBC हिस्टोग्राम = डायमॉर्फिक एनीमिया/रक्त आधान; WBC बाईं पूंछ उठना = NRBC या प्लेटलेट क्लम्प।",
                    subtopics = listOf(
                        "RBC Histogram left shift = Microcytosis; Right shift = Macrocytosis; Broad base = High RDW" to "RBC हिस्टोग्राम बायां झुकाव = माइक्रोसाइटोसिस; दायां = मैक्रोसाइटोसिस; चौड़ा आधार = उच्च RDW",
                        "Platelet Histogram high right tail (at 20 fL): Microcytic RBCs/schistocytes or giant platelets" to "प्लेटलेट हिस्टोग्राम का दायां सिरा ऊपर उठना: माइक्रोसाइट्स या जाइंट प्लेटलेट्स",
                        "Coincidence error: Two cells passing aperture simultaneously counted as one larger cell (corrected mathematically)" to "कोइन्सिडेंस त्रुटि: दो कोशिकाओं का एक साथ गुजरना (गणितीय रूप से सुधारा जाता है)"
                    )
                ),
                topicNode(
                    id = "topic_auto_interferences",
                    titleEn = "Automated Interferences & Corrective Actions",
                    titleHi = "ऑटोमेटेड हस्तक्षेप और सुधारात्मक उपाय",
                    summaryEn = "Every MLT must know analyzer interference troubleshooting: (1) Giant platelets -> falsely low impedance platelet count (confirm by PBS or optical/fluorescence platelet channel PLT-O/PLT-F); (2) Schistocytes / Microcytes (<36 fL) -> falsely HIGH impedance platelet count; (3) NRBCs -> falsely high WBC on 3-part analyzer (correct manually: Corrected WBC = WBC × 100 / [100 + NRBC]); (4) Cryoglobulins / Fibrin strands -> falsely high WBC & platelets.",
                    summaryHi = "हस्तक्षेप निवारण: (1) जाइंट प्लेटलेट्स -> इम्पीडेंस में कम प्लेटलेट (ऑप्टिकल/PBS से पुष्टि करें); (2) शिस्टोसाइट्स/अत्यधिक माइक्रोसाइट्स -> कृत्रिम उच्च प्लेटलेट; (3) NRBC -> 3-पार्ट में उच्च WBC (सूत्र से सुधारें); (4) क्रायोग्लोबुलिन -> उच्च WBC/प्लेटलेट।",
                    subtopics = listOf(
                        "Measured directly: WBC, RBC, Hb, MCV (impedance), Plt; Calculated: Hct = (RBC×MCV)/10, MCH, MCHC" to "प्रत्यक्ष माप: WBC, RBC, Hb, MCV, Plt; गणितीय गणना: Hct, MCH, MCHC",
                        "SLS-Hemoglobin method (Sodium Lauryl Sulfate): Cyanide-free, eco-friendly, rapid" to "SLS-हीमोग्लोबिन विधि: साइनाइड-मुक्त, सुरक्षित और त्वरित",
                        "Optical/Fluorescence Platelet (PLT-O/PLT-F) accurately counts giant platelets & avoids microcyte error" to "ऑप्टिकल/फ्लोरोसेंस प्लेटलेट चैनल जाइंट प्लेटलेट व माइक्रोसाइट त्रुटि से बचाता है"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Platelet Impedance Window", "2 – 20 fL (up to 30 fL floating)", "Normal MPV: 7.5 – 11.5 fL"),
                ReferenceRangeRow("RBC Impedance Window", "36 – 360 fL", "Normal curve peak lies between 80–100 fL"),
                ReferenceRangeRow("3-Part WBC Windows", "Lymph 35–90; Mid 90–160; Gran 160–450 fL", "Lytic reagent shrinks cytoplasm around nucleus"),
                ReferenceRangeRow("Automated Precision (CV%)", "WBC/RBC/Hb <1.5–2%; Plt <3–4%", "Far superior to manual hemocytometry (CV 10–20%)")
            ),
            tableHeaders = listOf("Technology", "Physical Principle", "Cellular Property Measured", "Key Example Platform"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Electrical Impedance", "Coulter Principle (DC resistance)", "Cell Count (pulses) & Volume (height)", "All 3-part & 5-part (Coulter, Sysmex, Mindray)")),
                ComparisonTableRow(listOf("Forward Scatter (FSC)", "Low-angle laser light diffraction", "Cell Size / Volume", "5-part Optical Analyzers")),
                ComparisonTableRow(listOf("Side Scatter (SSC, 90°)", "High-angle laser reflection/refraction", "Internal Granularity & Nuclear Lobularity", "Sysmex, Mindray, Abbott")),
                ComparisonTableRow(listOf("RF Conductivity (VCS)", "High-frequency AC current", "Nuclear/Cytoplasmic ratio, internal density", "Beckman Coulter DxH / LH")),
                ComparisonTableRow(listOf("Fluorescence Flow Cytometry", "Polymethine dye + Diode laser", "DNA/RNA content (Diff, NRBC, Retics, PLT-F)", "Sysmex XN / XT series"))
            ),
            flowchartSteps = listOf(
                "Sample Aspiration -> Hydrodynamic Focusing into Single-File Cell Stream",
                "Impedance Aperture Counts & Sizes RBCs (36–360 fL) & Platelets (2–20 fL)",
                "Lytic Chamber Measures SLS-Hb (535–555 nm) + Laser/Fluorescence 5-Part WBC Diff",
                "Generate Numerical CBC + Histograms/Scattergrams + Suspect Flags -> PBS Review if Flagged"
            ),
            peripheralSmearEn = "Automated analyzers never replace peripheral blood smear review for flagged samples. When an analyzer displays 'Blasts?', 'Immature Granulocytes', 'Platelet Clumps', 'NRBC?', 'Dimorphic Population', or 'RBC Agglutination', the technician must immediately inspect a stained PBS to confirm morphology, verify platelet count, and perform a manual 100-cell differential.",
            peripheralSmearHi = "ऑटोमेटेड एनालाइज़र कभी भी फ्लैग्ड सैंपल में पेरिफेरल स्मियर की जगह नहीं ले सकते। 'Blasts?', 'Platelet Clumps', 'NRBC?' या 'Dimorphic' फ्लैग आने पर तुरंत स्टेंड PBS से पुष्टि और मैनुअल 100-सेल DLC करना अनिवार्य है।",
            highYieldPointsEn = listOf(
                "Coulter Electrical Impedance Principle: Number of voltage pulses = cell count; Amplitude (height) of pulse = cell volume (MCV/MPV).",
                "In laser flow cytometry: Forward Scatter (FSC) = Cell Size; Side Scatter (SSC, 90°) = Internal Granularity/Complexity.",
                "On automated analyzers, MCV is measured DIRECTLY and Hematocrit (Hct) is CALCULATED: Hct = (RBC × MCV) / 10.",
                "VCS technology stands for Volume (DC impedance), Conductivity (RF), and Scatter (laser light).",
                "SLS (Sodium Lauryl Sulfate) hemoglobin method is the modern cyanide-free automated replacement for Drabkin's method.",
                "Bimodal (double-peaked) RBC histogram indicates a dimorphic red cell population (recent RBC transfusion or treated IDA)."
            ),
            highYieldPointsHi = listOf(
                "कूल्टर सिद्धांत: पल्स की संख्या = कोशिका संख्या; पल्स की ऊंचाई = कोशिका आयतन (MCV/MPV)।",
                "लेज़र फ्लो साइटोमेट्री: फॉरवर्ड स्कैटर (FSC) = आकार; साइड स्कैटर (SSC) = कणिकाएं/जटिलता।",
                "ऑटोमेटेड एनालाइज़र में MCV सीधे मापा जाता है और Hct की गणना (RBC × MCV)/10 से होती है।",
                "VCS का पूरा नाम: वॉल्यूम (Volume), कंडक्टिविटी (Conductivity), स्कैटर (Scatter)।",
                "SLS विधि साइनाइड-मुक्त आधुनिक हीमोग्लोबिन मापन तकनीक है।"
            ),
            revisionNotesEn = listOf(
                "Impedance (Coulter): Pulse count = Number; Pulse height = Size (MCV). Thresholds: Plt 2–20 fL, RBC 36–360 fL.",
                "Laser Scatter: FSC = Size; SSC (90°) = Granularity. RF = Nuclear/internal density. Fluorescence = DNA/RNA.",
                "3-Part WBC: Lymph (35–90), Mid/MXD (90–160), Granulocytes (160–450 fL).",
                "Measured vs Calculated: MCV measured -> Hct calculated (RBC×MCV/10). MCH & MCHC calculated.",
                "Flags requiring PBS: Blasts, Platelet clumps, NRBC, MCHC >36, Bimodal RBC histogram."
            ),
            revisionNotesHi = listOf(
                "इम्पीडेंस (कूल्टर): संख्या = पल्स गिनती; आकार = पल्स ऊंचाई। Plt: 2–20 fL, RBC: 36–360 fL।",
                "लेज़र: FSC = आकार, SSC = कणिकाएं; फ्लोरोसेंस = DNA/RNA।",
                "3-पार्ट WBC: लिंफोसाइट, मिड, ग्रैन्यूलोसाइट; 5-पार्ट सभी 5 WBC अलग करता है।",
                "ऑटोमेटेड में Hct = (RBC × MCV)/10 से परिकलित होता है।"
            )
        ),

        // =====================================================================
        // CHAPTER 29: Quality Control in Hematology
        // =====================================================================
        masterChapter(
            id = "heme_29_quality_control",
            subjectId = "hematology",
            unitName = "Unit V: Instrumentation, QC & Special Tests",
            orderIndex = 29,
            titleEn = "Quality Control in Hematology",
            titleHi = "हीमेटोलॉजी में गुणवत्ता नियंत्रण (Quality Control in Hematology)",
            summaryEn = "Quality Assurance (QA) and Quality Control (QC) in hematology guarantee accurate, precise, and timely patient results across all three phases of the total testing process: Pre-Analytical (60–70% of all errors), Analytical, and Post-Analytical. Essential hematology QC tools include 3-level Commercial Whole Blood Controls (Low, Normal, High), Levey-Jennings (L-J) charts, Westgard Multi-Rules, Bull's Moving Average (X̄B), Delta Checks, and External Quality Assessment Schemes (EQAS).",
            summaryHi = "हीमेटोलॉजी में गुणवत्ता आश्वासन (QA) और गुणवत्ता नियंत्रण (QC) परीक्षण के तीनों चरणों — प्री-एनालिटिकल (60–70% त्रुटियां), एनालिटिकल और पोस्ट-एनालिटिकल — में सटीक और विश्वसनीय रिपोर्ट सुनिश्चित करते हैं। इसके प्रमुख उपकरण हैं: 3-लेवल कमर्शियल कंट्रोल, लेवी-जेनिंग्स (L-J) चार्ट, वेस्टगार्ड नियम, बुल मूविंग एवरेज (X̄B), डेल्टा चेक और EQAS।",
            principleEn = "Statistical QC Principles: Precision (reproducibility) is quantified by Standard Deviation (SD) and Coefficient of Variation: CV% = (SD / Mean) × 100. Accuracy (trueness) is closeness to the true target value, assessed via Bias % and EQAS SDI (Standard Deviation Index = [Lab Value - Peer Mean] / Peer SD; acceptable within ±2.0). Random errors (imprecision — bubbles, pipetting variance) are detected by 1₃s and R₄s Westgard rules; Systematic errors (shifts/trends — reagent degradation, calibration drift) are detected by 2₂s, 4₁s, and 10ₓ rules.",
            principleHi = "सांख्यिकीय QC सिद्धांत: परिशुद्धता (Precision) को SD और CV% = (SD / Mean) × 100 से मापा जाता है। सटीकता (Accuracy) को बायस और EQAS SDI से मापा जाता है (±2.0 के भीतर स्वीकार्य)। यादृच्छिक त्रुटि (Random error) 1₃s व R₄s नियम से और व्यवस्थित त्रुटि (Systematic error — शिफ्ट/ट्रेंड) 2₂s, 4₁s व 10ₓ नियम से पकड़ी जाती है।",
            procedureEn = "Daily Hematology QC Protocol: (1) Run daily Background Count (diluent blank: WBC ≤0.1, RBC ≤0.02, Hb ≤0.1, Plt ≤5) after startup/cleaning. (2) Bring stabilized 3-level commercial whole blood controls (Low, Normal, High — stored at 2–8°C, never frozen!) to room temperature for 15 min, roll gently between palms (never vortex/shake), run before patient testing. (3) Plot values on Levey-Jennings chart and apply Westgard rules: 1₂s = Warning; 1₃s, 2₂s, R₄s, 4₁s, 10ₓ = REJECT run (hold patient reports, investigate root cause, recalibrate/replace reagent, re-run QC). (4) Monitor Bull's Moving Average (X̄B) of MCV, MCH, and MCHC across batches of 20 patient samples (RBC indices are biologically stable; shifts >3% indicate analyzer calibration drift). (5) Apply Delta Checks comparing a patient's current CBC against previous results (e.g., MCV change >5 fL in 24 hr flags specimen misidentification/wrong patient!).",
            procedureHi = "दैनिक हीमेटोलॉजी QC प्रक्रिया: (1) स्टार्टअप पर बैकग्राउंड चेक चलाएं। (2) 2–8°C पर रखे 3-लेवल कंट्रोल (Low, Normal, High) को 15 मिनट कमरे के तापमान पर लाएं, हथेलियों में धीरे से रोल करें (झटकें नहीं) और रोगी सैंपल से पहले चलाएं। (3) L-J चार्ट पर प्लॉट कर वेस्टगार्ड नियम लागू करें: 1₂s = चेतावनी; 1₃s, 2₂s, R₄s, 4₁s, 10ₓ = अस्वीकृति (रिपोर्ट रोकें व सुधार करें)। (4) 20 रोगी सैंपल के बैच पर बुल मूविंग एवरेज (MCV, MCH, MCHC) और डेल्टा चेक (गलत रोगी पहचान पकड़ने हेतु) की निगरानी करें।",
            topics = listOf(
                topicNode(
                    id = "topic_qc_three_phases",
                    titleEn = "Total Testing Process: Pre-, Analytical & Post-Analytical Errors",
                    titleHi = "संपूर्ण परीक्षण प्रक्रिया: तीन चरणों की त्रुटियां",
                    summaryEn = "Pre-analytical errors account for ~60–70% of all laboratory mistakes: wrong patient ID, clotted EDTA sample, underfilled citrate/EDTA tube, prolonged tourniquet (>1 min causing hemoconcentration), IV-line dilution, hemolysis, and delayed transport. Analytical errors (~10–15%) include reagent expiration, calibration drift, aperture clog, and carryover. Post-analytical errors (~15–20%) include transcription errors, missed critical value call-back (e.g., Hb <6 g/dL, Plt <20,000/µL, WBC <1,000 or >50,000/µL), and delayed reporting.",
                    summaryHi = "प्री-एनालिटिकल त्रुटियां (60–70%): गलत रोगी पहचान, क्लॉटेड EDTA सैंपल, कम भरी ट्यूब, >1 मिनट टूर्निकेट, हीमोलिसिस। एनालिटिकल त्रुटियां (10–15%): रीजेंट एक्सपायरी, कैलिब्रेशन ड्रिफ्ट, क्लॉग। पोस्ट-एनालिटिकल (15–20%): टाइपिंग गलती, क्रिटिकल वैल्यू (Hb <6, Plt <20,000) की सूचना न देना।",
                    subtopics = listOf(
                        "Pre-analytical phase causes the highest proportion (60–70%) of lab errors" to "प्री-एनालिटिकल चरण में सर्वाधिक (60–70%) प्रयोगशाला त्रुटियां होती हैं",
                        "Critical / Panic Values in Hematology: Hb <6 or >20 g/dL, Plt <20,000/µL, ANC <500/µL, INR >5.0, new blasts" to "क्रिटिकल वैल्यू: Hb <6 या >20, Plt <20,000, ANC <500, INR >5.0, नए ब्लास्ट",
                        "Carryover check: High-count sample followed by 3 blanks/low samples to verify <1% carryover" to "कैरीओवर जांच: उच्च काउंट सैंपल के बाद ब्लैंक चलाकर <1% कैरीओवर पुष्टि"
                    )
                ),
                topicNode(
                    id = "topic_qc_lj_westgard",
                    titleEn = "Levey-Jennings Chart, Westgard Rules, Shift vs Trend",
                    titleHi = "लेवी-जेनिंग्स चार्ट, वेस्टगार्ड नियम, शिफ्ट और ट्रेंड",
                    summaryEn = "On a Levey-Jennings chart (Mean ±1SD, ±2SD, ±3SD), 95% of valid QC points fall within ±2SD and 99.7% within ±3SD. A 'Shift' is an abrupt, sustained change to one side of the mean (6+ points) caused by new reagent lot, new calibrator, or lamp change. A 'Trend' is a gradual continuous drift in one direction (6+ points) caused by slow reagent deterioration, aging light source, or dirty aperture. Westgard summary: 1₂s (warning), 1₃s & R₄s (random error rejection), 2₂s, 4₁s & 10ₓ (systematic error rejection).",
                    summaryHi = "L-J चार्ट पर 95% मान ±2SD और 99.7% मान ±3SD के भीतर रहते हैं। 'शिफ्ट' = माध्य के एक ओर अचानक स्थायी बदलाव (नया रीजेंट लॉट/कैलिब्रेटर)। 'ट्रेंड' = एक दिशा में धीरे-धीरे लगातार झुकाव (रीजेंट का पुराना होना/खराब लैंप)।",
                    subtopics = listOf(
                        "1₂s = Warning rule (triggers inspection of other rules); NOT an automatic rejection" to "1₂s = केवल चेतावनी नियम (स्वतः अस्वीकृति नहीं)",
                        "1₃s & R₄s = Random error (imprecision); 2₂s, 4₁s & 10ₓ = Systematic error (bias/drift)" to "1₃s व R₄s = रैंडम त्रुटि; 2₂s, 4₁s व 10ₓ = सिस्टमैटिक त्रुटि",
                        "Shift = Abrupt jump (new lot/calibrator); Trend = Gradual drift (aging reagent/lamp)" to "शिफ्ट = अचानक बदलाव; ट्रेंड = क्रमिक गिरावट/बढ़ाव"
                    )
                ),
                topicNode(
                    id = "topic_qc_bull_delta_eqas",
                    titleEn = "Bull's Moving Average (X̄B), Delta Check & EQAS/NABL",
                    titleHi = "बुल मूविंग एवरेज (X̄B), डेल्टा चेक और EQAS/NABL",
                    summaryEn = "Because commercial stabilized hematology controls have short shelf-life (~30–90 days, 7–14 days open-vial) and differ slightly from fresh human cells, patient-based QC is vital: (1) Bull's Algorithm (X̄B) tracks trimmed moving averages of MCV, MCH, and MCHC in batches of 20 patients (tolerance ±3%); (2) Delta Check compares current vs prior patient results (MCV is most stable — sudden MCV jump >5 fL detects sample swap!); (3) EQAS (External Quality Assessment — e.g., AIIMS-ISHTM EQAS, CMC Vellore, CAP) sends blinded samples periodically to verify inter-laboratory accuracy (ISO 15189 / NABL mandatory).",
                    summaryHi = "कमर्शियल कंट्रोल की सीमित शेल्फ-लाइफ के कारण रोगी-आधारित QC अत्यंत उपयोगी है: (1) बुल मूविंग एवरेज (20 रोगियों के बैच पर MCV/MCH/MCHC, ±3% सीमा); (2) डेल्टा चेक (अचानक MCV >5 fL बदलना = सैंपल अदला-बदली की पहचान); (3) EQAS (जैसे AIIMS-ISHTM EQAS) अंतर-प्रयोगशाला सटीकता जांचता है (ISO 15189 / NABL अनिवार्य)।",
                    subtopics = listOf(
                        "Bull's Moving Average (X̄B): Batches of 20 patients monitoring MCV, MCH, MCHC (±3%)" to "बुल मूविंग एवरेज: 20 रोगियों के बैच पर MCV, MCH, MCHC (±3%)",
                        "Delta Check on MCV: Best tool to catch pre-analytical specimen mislabeling / wrong patient" to "MCV डेल्टा चेक: गलत रोगी के सैंपल की अदला-बदली पकड़ने का सर्वोत्तम उपाय",
                        "ISO 15189: International standard for Medical Laboratories (NABL accreditation in India)" to "ISO 15189: चिकित्सा प्रयोगशालाओं का अंतर्राष्ट्रीय मानक (भारत में NABL)"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Gaussian Distribution Limits", "±1SD = 68.3%; ±2SD = 95.5%; ±3SD = 99.7%", "Basis of Levey-Jennings control limits"),
                ReferenceRangeRow("Acceptable EQAS SDI / Z-Score", "-2.0 to +2.0", ">±3.0 requires formal Root Cause Analysis (CAPA)"),
                ReferenceRangeRow("Bull's X̄B Tolerance", "±3% of target mean", "Sensitive to calibration drift in RBC/Hb/MCV"),
                ReferenceRangeRow("Hematology Control Storage", "2 – 8°C (Never freeze!)", "Freezing lyses stabilized RBCs immediately")
            ),
            tableHeaders = listOf("Westgard Rule", "Definition", "Error Type Detected", "Action"),
            tableRows = listOf(
                ComparisonTableRow(listOf("1₂s", "1 control exceeds ±2SD", "Warning only", "Inspect other rules; do not auto-reject")),
                ComparisonTableRow(listOf("1₃s", "1 control exceeds ±3SD", "Random error", "REJECT run; check bubbles/clots/pipetting")),
                ComparisonTableRow(listOf("2₂s", "2 consecutive controls > +2SD or < -2SD", "Systematic error", "REJECT run; check calibration/reagent")),
                ComparisonTableRow(listOf("R₄s", "Range between 2 controls > 4SD (e.g. +2.2 & -2.1)", "Random error", "REJECT run; check precision/mixing")),
                ComparisonTableRow(listOf("4₁s / 10ₓ", "4 consecutive >1SD (same side) / 10 on same side", "Systematic (Shift/Trend)", "REJECT run; recalibrate / change reagent lot"))
            ),
            flowchartSteps = listOf(
                "Startup Background Blank Check -> Warm & Roll 3-Level Commercial Controls (Low/Norm/High)",
                "Plot on Levey-Jennings Chart -> Evaluate Westgard Multi-Rules (Pass vs Reject)",
                "During Patient Testing: Monitor Bull's X̄B (20-Sample Batches) & Patient Delta Checks",
                "Monthly IQC Review (CV%, Bias) + Periodic Blind EQAS Submission (ISO 15189 / NABL)"
            ),
            peripheralSmearEn = "Quality Control in PBS morphology includes daily stain QC (verifying balanced pink RBCs and purple-blue WBC nuclei with zero precipitate), blinded inter-observer duplicate smear reviews among technicians, and participation in digital/glass-slide morphology EQAS programs (e.g., AIIMS-ISHTM EQAS) to standardize blast, parasite, and abnormal RBC recognition.",
            peripheralSmearHi = "PBS मॉर्फोलॉजी QC में दैनिक स्टेन जांच (संतुलित गुलाबी RBC व बैंगनी WBC केंद्रक, शून्य अवक्षेप), तकनीशियनों के बीच ब्लाइंड डबल-चेक और स्लाइड EQAS (जैसे AIIMS-ISHTM) में भागीदारी शामिल है।",
            highYieldPointsEn = listOf(
                "Pre-analytical errors make up 60–70% of all hematology laboratory errors (clotted samples, wrong ID, underfilled tubes).",
                "Precision = closeness of repeated measurements to each other (measured by SD & CV%); Accuracy = closeness to true value (EQAS/Bias).",
                "CV% = (Standard Deviation / Mean) × 100 — lower CV% indicates better precision.",
                "Westgard 1₂s is a WARNING rule; 1₃s & R₄s detect RANDOM errors; 2₂s, 4₁s & 10ₓ detect SYSTEMATIC errors.",
                "Bull's Moving Average (X̄B) uses batches of 20 patient MCV, MCH, and MCHC values to detect analyzer drift.",
                "Delta Check (especially MCV change >5 fL in 24 hr) is the most effective safeguard against mislabeled/swapped patient samples.",
                "ISO 15189 is the accreditation standard for medical laboratories (NABL in India); IQC monitors precision, EQAS monitors accuracy."
            ),
            highYieldPointsHi = listOf(
                "प्री-एनालिटिकल चरण में 60–70% प्रयोगशाला त्रुटियां होती हैं।",
                "Precision (परिशुद्धता) = SD/CV% (IQC द्वारा); Accuracy (सटीकता) = वास्तविक मान से निकटता (EQAS द्वारा)।",
                "वेस्टगार्ड 1₂s = चेतावनी; 1₃s व R₄s = रैंडम त्रुटि; 2₂s, 4₁s व 10ₓ = सिस्टमैटिक त्रुटि।",
                "बुल मूविंग एवरेज (20 रोगी सैंपल) MCV/MCH/MCHC से कैलिब्रेशन ड्रिफ्ट पकड़ता है।",
                "MCV डेल्टा चेक गलत रोगी के सैंपल की अदला-बदली पकड़ता है; ISO 15189 चिकित्सा प्रयोगशाला मानक है।"
            ),
            revisionNotesEn = listOf(
                "IQC = Precision (daily 3-level controls, L-J chart); EQAS = Accuracy (blind peer comparison, SDI ±2).",
                "CV% = (SD/Mean) × 100. Gaussian limits: 1SD=68%, 2SD=95%, 3SD=99.7%.",
                "Shift = sudden jump (new lot/calibrator); Trend = gradual drift (aging reagent/lamp).",
                "Bull's X̄B = 20-patient moving average of MCV, MCH, MCHC (±3%).",
                "Delta check on MCV catches specimen swap; ISO 15189 = NABL medical lab standard."
            ),
            revisionNotesHi = listOf(
                "IQC = परिशुद्धता (Precision); EQAS = सटीकता (Accuracy, SDI ±2)।",
                "CV% = (SD/Mean) × 100। शिफ्ट = अचानक बदलाव; ट्रेंड = क्रमिक झुकाव।",
                "बुल X̄B = 20 रोगियों का MCV/MCH/MCHC औसत; डेल्टा चेक = सैंपल स्वैप पहचान।",
                "ISO 15189 = चिकित्सा प्रयोगशाला (NABL) मानक।"
            )
        ),

        // =====================================================================
        // CHAPTER 30: Special Hematological Investigations
        // =====================================================================
        masterChapter(
            id = "heme_30_special_investigations",
            subjectId = "hematology",
            unitName = "Unit V: Instrumentation, QC & Special Tests",
            orderIndex = 30,
            titleEn = "Special Hematological Investigations",
            titleHi = "विशेष हीमेटोलॉजिकल परीक्षण (Special Hematological Investigations)",
            summaryEn = "Special hematological investigations establish definitive diagnoses for inherited and acquired red cell membrane defects, enzymopathies, hemoglobinopathies, paroxysmal nocturnal hemoglobinuria (PNH), and autoimmune/lupus disorders. Essential tests include Osmotic Fragility Test (OFT), NESTROFT, G6PD Screening & Quantitative Assay, Sickling & HbS Solubility Tests, Hb Electrophoresis & HPLC, Fetal Hemoglobin (Kleihauer-Betke & Singer Alkali Denaturation), Ham's / Sucrose Lysis & FLAER Flow Cytometry for PNH, Direct/Indirect Coombs Tests, and LE Cell Phenomenon.",
            summaryHi = "विशेष हीमेटोलॉजिकल परीक्षण वंशानुगत और अर्जित RBC झिल्ली दोष, एंजाइम की कमी, हीमोग्लोबिनोपैथी, PNH और ऑटोइम्यून रोगों की अंतिम पुष्टि करते हैं। इनमें ऑस्मोटिक फ्रैजिलिटी टेस्ट (OFT), NESTROFT, G6PD परीक्षण, सिकलिंग व सॉल्युबिलिटी टेस्ट, Hb इलेक्ट्रोफोरेसिस/HPLC, क्लेहॉयर-बेटके टेस्ट, हैम/सुक्रोज लाइसिस व FLAER (PNH), कूम्ब्स टेस्ट और LE सेल परीक्षण शामिल हैं।",
            principleEn = "Key Diagnostic Principles: (1) Osmotic Fragility Test (OFT): RBCs placed in hypotonic NaCl solutions (0.85% down to 0.10%) imbibe water and lyse; spherocytes have decreased surface-area-to-volume ratio and lyse earlier (increased OFT), whereas target/sickle/thalassemia cells resist lysis (decreased OFT). (2) G6PD Fluorescent Spot Test (Beutler): G6PD generates NADPH which fluoresces bright blue under UV (365 nm); deficient blood shows NO fluorescence. (3) Ham's Acidified Serum Test & FLAER: PNH RBCs lack GPI-anchored CD55/CD59 complement regulators, causing lysis in acidified serum (pH 6.5–7.0) and failure to bind fluorescent aerolysin (FLAER — modern gold standard). (4) Kleihauer-Betke Acid Elution: Citric acid-phosphate buffer (pH 3.3) elutes adult HbA leaving 'ghost' maternal cells, while acid-resistant HbF stains bright pink-red.",
            principleHi = "मुख्य सिद्धांत: (1) ऑस्मोटिक फ्रैजिलिटी (OFT): हाइपोटोनिक NaCl (0.85%–0.10%) में स्फेरोसाइट्स जल्दी फटते हैं (बढ़ा OFT), जबकि थैलेसीमिया/टारगेट सेल देर से फटते हैं (घटा OFT)। (2) G6PD फ्लोरोसेंट स्पॉट टेस्ट: NADPH UV प्रकाश में चमकता है; कमी में चमक नहीं आती। (3) PNH (हैम टेस्ट/FLAER): CD55/CD59 की कमी से अम्लीय सीरम में लाइसिस; FLAER फ्लो साइटोमेट्री आधुनिक गोल्ड स्टैंडर्ड है। (4) क्लेहॉयर-बेटके टेस्ट: pH 3.3 बफर HbA को धो देता है जबकि HbF वाली भ्रूण कोशिकाएं चमकीली गुलाबी रहती हैं।",
            procedureEn = "Core Procedures: (1) OFT (Dacie's method): Prepare 12–14 serial buffered NaCl dilutions from 0.85% to 0.10% (+ 0.0% water = 100% lysis control). Add 0.05 mL heparinized/defibrinated blood to 5 mL each tube, incubate 30 min at RT (or 24 hr at 37°C for incubated OFT — enhances sensitivity in mild spherocytosis), centrifuge, read supernatant absorbance at 540 nm. (2) NESTROFT (Naked Eye Single Tube Red Cell Osmotic Fragility Test): Add 20 µL blood to 2 mL of 0.36% buffered saline, rest 20–30 min, hold against black line on white paper — clear/visible line = Negative (normal lysis); turbid/obscured line = Positive (Beta-thalassemia trait screening). (3) G6PD Methemoglobin Reduction (Brewer's) Test: Nitrite converts Hb to brown MetHb; methylene blue + glucose reduces MetHb back to red Hb via G6PD/NADPH — stays brown in G6PD deficiency. (4) EMA Binding Test: Eosin-5-maleimide binds Band-3 membrane protein via flow cytometry — modern gold standard for Hereditary Spherocytosis (reduced fluorescence). (5) LE Cell Test: Incubate defibrinated/clotted blood at 37°C, force through wire mesh, centrifuge buffy coat, stain smear — LE cell = neutrophil containing homogeneous pale purple phagocytosed nuclear body pushing nucleus to periphery.",
            procedureHi = "प्रमुख प्रक्रियाएं: (1) OFT: 0.85% से 0.10% NaCl की क्रमिक ट्यूबों में रक्त मिलाकर 30 मिनट बाद 540 nm पर हीमोलिसिस % मापें (हल्के स्फेरोसाइटोसिस में 24 घंटे 37°C इनक्यूबेटेड OFT)। (2) NESTROFT: 0.36% बफर्ड सेलाइन (2 mL) में 20 µL रक्त — काली रेखा धुंधली (टर्बिड) दिखे तो पॉज़िटिव (बीटा-थैलेसीमिया स्क्रीनिंग)। (3) ब्रेवर G6PD टेस्ट: कमी होने पर रंग भूरा बना रहता है। (4) EMA बाइंडिंग टेस्ट: हेरेडिटरी स्फेरोसाइटोसिस का आधुनिक फ्लो साइटोमेट्री गोल्ड स्टैंडर्ड। (5) LE सेल टेस्ट: न्यूट्रोफिल के भीतर निगला हुआ एकसमान बैंगनी केंद्रक पिंड (SLE)।",
            topics = listOf(
                topicNode(
                    id = "topic_special_oft_ema",
                    titleEn = "Osmotic Fragility, NESTROFT & EMA Binding (Membrane Defects)",
                    titleHi = "ऑस्मोटिक फ्रैजिलिटी, NESTROFT और EMA बाइंडिंग",
                    summaryEn = "Normal RBCs begin lysing at 0.45–0.50% NaCl (MCF — Mean Corpuscular Fragility 50% lysis = 0.40–0.445% NaCl) and complete lysis at 0.30–0.35% NaCl. Increased OFT (curve shifts RIGHT) occurs in Hereditary Spherocytosis (HS) and AIHA. Decreased OFT (curve shifts LEFT) occurs in Thalassemia, IDA, Sickle cell disease, and obstructive jaundice (target cells). EMA (Eosin-5-maleimide) flow cytometry has largely replaced OFT as the gold standard for HS.",
                    summaryHi = "सामान्य RBC 0.45–0.50% NaCl पर लाइसिस शुरू करते हैं (50% लाइसिस = 0.40–0.445%) और 0.30–0.35% पर पूर्ण लाइसिस। बढ़ा OFT (दायां शिफ्ट): हेरेडिटरी स्फेरोसाइटोसिस व AIHA। घटा OFT (बायां शिफ्ट): थैलेसीमिया, IDA, सिकल सेल। EMA बाइंडिंग HS का आधुनिक गोल्ड स्टैंडर्ड है।",
                    subtopics = listOf(
                        "NESTROFT uses 0.36% buffered saline — low-cost mass screening for Beta-Thalassemia trait in India" to "NESTROFT में 0.36% बफर्ड सेलाइन का उपयोग (बीटा-थैलेसीमिया ट्रेट स्क्रीनिंग)",
                        "EMA (Eosin-5-maleimide) binding test: Gold standard for Hereditary Spherocytosis (binds Band 3)" to "EMA बाइंडिंग टेस्ट: हेरेडिटरी स्फेरोसाइटोसिस का आधुनिक गोल्ड स्टैंडर्ड",
                        "Incubated OFT (37°C for 24 hr) unmasks mild Hereditary Spherocytosis cases" to "इनक्यूबेटेड OFT (37°C पर 24 घंटे) हल्के स्फेरोसाइटोसिस को उजागर करता है"
                    )
                ),
                topicNode(
                    id = "topic_special_g6pd_pnh",
                    titleEn = "G6PD Assays & Paroxysmal Nocturnal Hemoglobinuria (PNH)",
                    titleHi = "G6PD परीक्षण और पैरोक्सिस्मल नॉक्टर्नल हीमोग्लोबिनुरिया (PNH)",
                    summaryEn = "G6PD (X-linked recessive) tests should NEVER be performed immediately after an acute hemolytic crisis because old deficient RBCs have lysed while young reticulocytes have high G6PD — causing false-normal results; retest 6–8 weeks later. PNH is an acquired clonal PIGA gene mutation causing loss of GPI-anchored CD55 (DAF) and CD59 (MIRL). Classical tests are Sucrose Lysis (screening) and Ham's Acidified Serum Test (specific); modern gold standard is FLAER (Fluorescent Aerolysin) + CD55/CD59 flow cytometry.",
                    summaryHi = "तीव्र हीमोलिटिक क्राइसिस के तुरंत बाद G6PD टेस्ट भ्रामक रूप से सामान्य आ सकता है (क्योंकि रेटिकुलोसाइट्स में G6PD अधिक होता है), इसलिए 6–8 सप्ताह बाद दोहराएं। PNH में PIGA म्यूटेशन से CD55/CD59 की कमी होती है; आधुनिक गोल्ड स्टैंडर्ड FLAER फ्लो साइटोमेट्री है।",
                    subtopics = listOf(
                        "G6PD tests: Beutler Fluorescent Spot (ICSH screen), Brewer's MetHb reduction, Quantitative UV (340 nm)" to "G6PD परीक्षण: ब्यूटलर फ्लोरोसेंट स्पॉट, ब्रेवर MetHb रिडक्शन, क्वांटिटेटिव (340 nm)",
                        "PNH Screening: Sucrose Lysis Test (Sugar water test); Classic confirmatory: Ham's Acidified Serum Test" to "PNH स्क्रीनिंग: सुक्रोज लाइसिस टेस्ट; पारंपरिक पुष्टिकरण: हैम एसिडिफाइड सीरम टेस्ट",
                        "PNH Modern Gold Standard: FLAER Flow Cytometry detecting loss of CD55 & CD59 on granulocytes/RBCs" to "PNH आधुनिक गोल्ड स्टैंडर्ड: FLAER फ्लो साइटोमेट्री (CD55 व CD59 की कमी)"
                    )
                ),
                topicNode(
                    id = "topic_special_hbf_coombs_le",
                    titleEn = "Fetal Hb (Kleihauer-Betke), Coombs (DAT/IAT) & LE Cell Test",
                    titleHi = "फीटल Hb (क्लेहॉयर-बेटके), कूम्ब्स (DAT/IAT) और LE सेल टेस्ट",
                    summaryEn = "Kleihauer-Betke acid elution quantifies fetomaternal hemorrhage (FMH) in Rh-negative mothers to calculate exact Anti-D (RhoGAM) dose (1 vial = 300 µg covers 30 mL fetal whole blood or 15 mL packed RBCs). Singer's 1-minute alkali denaturation (NaOH) measures % HbF (HbF resists alkali). Direct Antiglobulin Test (DAT/Direct Coombs) detects in-vivo IgG/C3d coated on patient RBCs (AIHA, HDN, transfusion reaction); Indirect Coombs (IAT) detects free alloantibodies in serum. LE cell test (SLE) is largely replaced by ANA (IF) and anti-dsDNA, but remains a frequent exam question (differentiate LE cell from Tart cell = monocyte engulfing intact chromatin-retaining nucleus).",
                    summaryHi = "क्लेहॉयर-बेटके टेस्ट Rh-नेगेटिव माताओं में फीटोमैटरनल हेमरेज मापकर एंटी-D खुराक तय करता है। सिंगर एल्कली डिनेचुरेशन (NaOH) HbF % मापता है। डायरेक्ट कूम्ब्स (DAT) RBC सतह पर चिपके एंटीबॉडी (AIHA, HDN) और इनडायरेक्ट कूम्ब्स (IAT) सीरम में मुक्त एंटीबॉडी जांचता है।",
                    subtopics = listOf(
                        "Kleihauer-Betke (pH 3.3 acid elution): Maternal RBCs = pale ghosts; Fetal RBCs (HbF) = bright pink" to "क्लेहॉयर-बेटके (pH 3.3): मातृ RBC = फीके घोस्ट; भ्रूण RBC (HbF) = चमकीले गुलाबी",
                        "DAT (Direct Coombs): Positive in AIHA, HDN, HTR; IAT (Indirect): Crossmatching, prenatal antibody screen" to "DAT (डायरेक्ट कूम्ब्स): AIHA, HDN; IAT: क्रॉसमैचिंग व एंटीबॉडी स्क्रीनिंग",
                        "LE Cell (SLE): Neutrophil with homogeneous basophilic body vs Tart Cell (monocyte with intact nuclear chromatin)" to "LE सेल (SLE): एकसमान पिंड वाला न्यूट्रोफिल बनाम टार्ट सेल (मोनोसाइट)"
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Normal OFT Onset / Complete Lysis", "Starts: 0.45–0.50%; Complete: 0.30–0.35% NaCl", "50% lysis (MCF): 0.40–0.445% NaCl"),
                ReferenceRangeRow("NESTROFT (0.36% Saline)", "Negative (clear, line visible)", "Positive (turbid) in Beta-thalassemia trait & IDA"),
                ReferenceRangeRow("G6PD Quantitative Activity", "7.0 – 20.5 U/g Hb (37°C)", "Deficiency <30% normal; avoid testing during acute crisis"),
                ReferenceRangeRow("Adult HbF (Alkali Denaturation / HPLC)", "<1.0% (<2% normal)", "Elevated in Beta-thalassemia major, HPFH, hydroxyurea"),
                ReferenceRangeRow("Direct & Indirect Coombs (DAT/IAT)", "Negative (0 agglutination)", "Positive DAT = immune-mediated RBC destruction")
            ),
            tableHeaders = listOf("Special Test", "Target Disorder", "Key Reagent / Principle", "Gold Standard / Exam Fact"),
            tableRows = listOf(
                ComparisonTableRow(listOf("OFT / EMA Binding", "Hereditary Spherocytosis", "Hypotonic NaCl / Eosin-5-maleimide", "Increased OFT (right shift); EMA is modern gold standard")),
                ComparisonTableRow(listOf("NESTROFT", "Beta-Thalassemia Trait", "0.36% Buffered NaCl", "Turbid = Positive; cheap Indian mass screening")),
                ComparisonTableRow(listOf("Beutler / Brewer Test", "G6PD Deficiency", "UV NADPH fluorescence / Nitrite + MB", "Retest 6–8 wks post-crisis; Heinz bodies & bite cells")),
                ComparisonTableRow(listOf("Ham's / Sucrose / FLAER", "PNH (CD55/CD59 loss)", "Acidified serum / Sucrose / Aerolysin", "FLAER flow cytometry is modern gold standard")),
                ComparisonTableRow(listOf("Kleihauer-Betke Test", "Fetomaternal Hemorrhage", "Citric acid-phosphate pH 3.3", "Fetal RBCs stay pink (HbF acid-resistant); doses Anti-D")),
                ComparisonTableRow(listOf("DAT / Direct Coombs", "AIHA, HDN, HTR", "Polyspecific AHG (anti-IgG + C3d)", "Detects in-vivo antibody/complement on patient RBCs"))
            ),
            flowchartSteps = listOf(
                "Suspected Hemolysis / Hemoglobinopathy / Autoimmune Disorder on CBC & PBS",
                "Spherocytes + DAT(-) -> OFT / EMA Binding; DAT(+) -> Warm/Cold AIHA Workup",
                "Bite/Blister Cells -> G6PD Screen + Heinz Body Stain; Target Cells -> NESTROFT -> HPLC",
                "Intravascular Hemolysis + Pancytopenia -> FLAER Flow Cytometry (CD55/CD59) for PNH"
            ),
            peripheralSmearEn = "Special hematology tests are directly guided by peripheral smear clues: Spherocytes -> OFT/EMA & DAT; Bite cells & Blister cells (plus Heinz bodies on supravital crystal violet) -> G6PD assay; Target cells & microcytosis -> NESTROFT & Hb HPLC; Sickle cells -> Metabisulfite sickling & HPLC; LE cell preparation smear shows characteristic neutrophils distended by a smooth homogeneous purple nuclear mass pushing the host nucleus to the rim.",
            peripheralSmearHi = "विशेष परीक्षण सीधे पेरिफेरल स्मियर के संकेतों पर आधारित होते हैं: स्फेरोसाइट्स -> OFT/EMA व DAT; बाइट/ब्लिस्टर सेल्स व हेंज बॉडीज -> G6PD; टारगेट सेल्स -> NESTROFT व HPLC; सिकल सेल्स -> सिकलिंग टेस्ट; LE सेल स्मियर में न्यूट्रोफिल के अंदर चिकना बैंगनी केंद्रक पिंड दिखता है।",
            highYieldPointsEn = listOf(
                "Osmotic Fragility is INCREASED in Hereditary Spherocytosis & AIHA; DECREASED in Thalassemia, IDA & Sickle cell disease.",
                "NESTROFT uses 0.36% buffered saline to screen for Beta-Thalassemia trait (turbid/opaque = positive).",
                "EMA (Eosin-5-maleimide) flow cytometry binding to Band-3 is the modern gold standard for Hereditary Spherocytosis.",
                "FLAER (Fluorescent Aerolysin) + CD55/CD59 flow cytometry has replaced Ham's & Sucrose Lysis tests as the PNH gold standard.",
                "Never rely on a normal G6PD test immediately after an acute hemolytic episode (high reticulocytes mask deficiency); retest in 6–8 weeks.",
                "Kleihauer-Betke acid elution (pH 3.3) stains fetal HbF RBCs bright pink while adult HbA maternal RBCs appear as pale ghosts.",
                "Direct Coombs (DAT) detects in-vivo sensitized RBCs (AIHA, HDN); Indirect Coombs (IAT) detects free serum antibodies (crossmatch)."
            ),
            highYieldPointsHi = listOf(
                "ऑस्मोटिक फ्रैजिलिटी हेरेडिटरी स्फेरोसाइटोसिस में बढ़ती है और थैलेसीमिया/IDA/सिकल सेल में घटती है।",
                "NESTROFT में 0.36% बफर्ड सेलाइन उपयोग होता है (टर्बिड = बीटा-थैलेसीमिया ट्रेट स्क्रीनिंग पॉज़िटिव)।",
                "EMA बाइंडिंग टेस्ट HS का और FLAER फ्लो साइटोमेट्री (CD55/CD59) PNH का आधुनिक गोल्ड स्टैंडर्ड है।",
                "तीव्र हीमोलिसिस के तुरंत बाद G6PD टेस्ट भ्रामक सामान्य आ सकता है; 6–8 सप्ताह बाद दोहराएं।",
                "क्लेहॉयर-बेटके टेस्ट (pH 3.3) में भ्रूण की HbF कोशिकाएं गुलाबी और मातृ कोशिकाएं घोस्ट दिखती हैं।"
            ),
            revisionNotesEn = listOf(
                "OFT: Normal lysis 0.45–0.30% NaCl (50% at 0.40–0.445%). High = HS/AIHA; Low = Thalassemia/IDA/Sickle.",
                "NESTROFT = 0.36% NaCl (Beta-thalassemia screen). EMA binding = HS gold standard.",
                "G6PD: Beutler UV spot (no fluorescence = deficient), Brewer MetHb (stays brown). Retest 6–8 wks post-crisis.",
                "PNH: CD55 & CD59 deficiency (PIGA); Sucrose screen -> Ham's test -> FLAER flow cytometry (gold standard).",
                "HbF: Kleihauer-Betke (pH 3.3 acid elution -> FMH / Anti-D dose); Singer (NaOH alkali denaturation).",
                "DAT = RBC-bound Ab (AIHA/HDN); IAT = Serum Ab (crossmatch); LE cell = SLE neutrophil."
            ),
            revisionNotesHi = listOf(
                "OFT: सामान्य 0.45–0.30% NaCl; उच्च = स्फेरोसाइटोसिस; निम्न = थैलेसीमिया/IDA।",
                "NESTROFT = 0.36% सेलाइन; EMA = HS गोल्ड स्टैंडर्ड; FLAER (CD55/CD59) = PNH गोल्ड स्टैंडर्ड।",
                "G6PD: ब्यूटलर UV स्पॉट / ब्रेवर टेस्ट (क्राइसिस के 6–8 सप्ताह बाद दोहराएं)।",
                "क्लेहॉयर-बेटके (pH 3.3): फीटोमैटरनल हेमरेज; DAT = RBC पर एंटीबॉडी; IAT = सीरम में एंटीबॉडी।"
            )
        )
    )
}
