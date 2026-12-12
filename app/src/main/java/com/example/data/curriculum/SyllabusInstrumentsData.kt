package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 10: Laboratory Instruments (11 chapters).
 */
object SyllabusInstrumentsData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "inst_microscope_photometry_centrifuge",
            subjectId = "lab_instruments",
            unitName = "Unit 1: Microscopy & Optical Instruments",
            order = 1,
            titleEn = "Compound, Dark-Field, Phase-Contrast, Fluorescence & Electron Microscopes",
            titleHi = "कंपाउंड, डार्क-फील्ड, फेज-कॉन्ट्रास्ट, फ्लोरोसेंस एवं इलेक्ट्रॉन माइक्रोस्कोप",
            summaryEn = "Compound Light Microscope (eyepiece 10x, objectives 10x/40x/100x oil immersion, Abbe condenser, Numerical Aperture, Resolving Power d = 0.61*lambda/NA ~ 0.2 um), Cedarwood oil (RI 1.515), Dark-Field (Treponema pallidum), Phase-Contrast (unstained live cells), Fluorescence (Auramine AFB, ANA), and TEM/SEM Electron Microscopy.",
            summaryHi = "कंपाउंड माइक्रोस्कोप (रिज़ॉल्यूशन 0.2 um, ऑयल इमर्शन RI 1.515), डार्क-फील्ड (सिफलिस), फेज-कॉन्ट्रास्ट, फ्लोरोसेंस (ऑरामीन TB) एवं इलेक्ट्रॉन माइक्रोस्कोप (TEM/SEM)।",
            principleEn = "Resolving Power d = 0.61 x lambda / NA (smaller d = sharper resolution). Immersion oil (RI = 1.515, matches glass 1.52) prevents light refraction loss at 100x objective.",
            principleHi = "रिज़ॉल्यूशन d = 0.61*lambda/NA है। इमर्शन ऑयल (RI 1.515) कांच के समान अपवर्तनांक रखकर प्रकाश का अपवर्तन रोकता है।",
            procedureEn = "Focus under 10x (low condenser for wet mounts), switch to 40x, add 1 drop immersion oil for 100x (condenser UP, iris OPEN). Clean oil objective ONLY with lens paper + xylene/ethanol lens cleaner after use.",
            procedureHi = "10x पर फोकस कर 100x के लिए 1 बूंद इमर्शन ऑयल (कंडेनसर ऊपर, आइरिस खुला) उपयोग करें और बाद में लेंस पेपर से साफ करें।",
            topicPairs = listOf(
                Triple("Light Microscopy Optics & Oil Immersion", "लाइट माइक्रोस्कोपी एवं ऑयल इमर्शन", listOf("Total Magnification = Eyepiece (10x) x Objective (100x) = 1000x" to "कुल आवर्धन = आईपीस (10x) x ऑब्जेक्टिव (100x) = 1000x", "Cedarwood/Immersion Oil RI = 1.515; Light resolution ~ 0.2 um" to "इमर्शन ऑयल RI = 1.515; लाइट माइक्रोस्कोप रिज़ॉल्यूशन ~ 0.2 um")),
                Triple("Specialized Microscopes", "विशेष सूक्ष्मदर्शी (डार्क-फील्ड, फ्लोरोसेंस, EM)", listOf("Dark-Field: Unstained spirochetes (T. pallidum, Leptospira)" to "डार्क-फील्ड: स्पाइरोकीट्स (सिफलिस, लेप्टोस्पाइरा)", "Fluorescence: Auramine-O AFB, FITC; TEM (2D internal) vs SEM (3D surface)" to "फ्लोरोसेंस: ऑरामीन TB; TEM (आंतरिक) बनाम SEM (सतह 3D)"))
            ),
            headers = listOf("Microscope", "Resolution", "Primary MLT Application"),
            rows = listOf(
                ComparisonTableRow("Bright-Field Compound", "~0.2 um (200 nm)", "Routine Gram, ZN, Leishman, H&E, Urine/Stool"),
                ComparisonTableRow("Dark-Field", "~0.2 um", "Live Treponema pallidum & Leptospira"),
                ComparisonTableRow("Fluorescence (LED)", "~0.2 um", "Auramine-Rhodamine AFB, ANA HEp-2, DIF"),
                ComparisonTableRow("Electron (TEM / SEM)", "~0.2 nm (1000x better)", "Viral particles, Renal glomerular ultrastructure")
            ),
            hyEn = listOf("Refractive Index of Cedarwood / Immersion oil is ~1.515 (matches glass coverslip 1.52).", "Dark-field microscopy is ideal for thin unstained spirochetes like Treponema pallidum.", "TEM shows 2D internal ultrastructure; SEM shows 3D surface topography."),
            hyHi = listOf("इमर्शन ऑयल का अपवर्तनांक 1.515 होता है।", "डार्क-फील्ड माइक्रोस्कोप ट्रेपोनिमा पैलिडम (सिफलिस) देखने हेतु श्रेष्ठ है।"),
            revEn = listOf("Total magnification = Ocular x Objective (10x x 100x = 1000x).", "Always carry microscope with both hands (one on arm, one under base)."),
            revHi = listOf("10x आईपीस और 100x ऑयल ऑब्जेक्टिव से 1000x आवर्धन मिलता है।")
        ),
        quickChapter(
            id = "inst_centrifuges",
            subjectId = "lab_instruments",
            unitName = "Unit 2: Separation & Analytical Equipment",
            order = 2,
            titleEn = "Centrifuges, RCF Calculation, Balancing & Maintenance",
            titleHi = "सेंट्रीफ्यूज, RCF गणना, बैलेंसिंग एवं रखरखाव",
            summaryEn = "Types of Centrifuges (Swing-out horizontal head vs Fixed-angle rotor, Microhematocrit 10,000-12,000 rpm, Refrigerated Blood Bank centrifuge, Cytospin, Ultracentrifuge), Relative Centrifugal Force formula RCF (g) = 1.118 x 10^-5 x r x (RPM)^2, tube balancing, and Tachometer calibration.",
            summaryHi = "सेंट्रीफ्यूज के प्रकार (स्विंग-आउट, फिक्स्ड-एंगल, माइक्रोहीमेटोक्रिट, रेफ्रिजरेटेड, साइटोस्पिन), RCF सूत्र, ट्यूब बैलेंसिंग एवं टैकोमीटर कैलिब्रेशन।",
            principleEn = "Centrifugal force separates particles by density and size: RCF (x g) = 1.118 x 10^-5 x r(cm) x (RPM)^2. Because RCF depends on rotor radius, SOPs specify RCF (g) rather than RPM alone.",
            principleHi = "RCF (g) = 1.118 x 10^-5 x r x (RPM)^2। ट्यूबों को हमेशा बराबर वजन के साथ विपरीत खांचों में बैलेंस करके चलाया जाता है।",
            procedureEn = "Cap all infectious tubes tightly, balance opposite tubes by equal weight (use water balance tube), NEVER open lid before rotor stops completely (prevents aerosols), and disinfect weekly with non-corrosive disinfectant.",
            procedureHi = "सभी ट्यूबों पर ढक्कन लगाएं, विपरीत खांचों में बराबर वजन रखें और रोटर पूरी तरह रुकने से पहले ढक्कन कभी न खोलें।",
            topicPairs = listOf(
                Triple("Centrifuge Types & RCF Formula", "सेंट्रीफ्यूज के प्रकार एवं RCF सूत्र", listOf("RCF (g) = 1.118 x 10^-5 x r(cm) x RPM^2" to "RCF सूत्र = 1.118 x 10^-5 x r x RPM^2", "Swing-out rotor (flat sediment, gel tubes) vs Fixed-angle (faster)" to "स्विंग-आउट (समतल अवसाद, SST जेल) बनाम फिक्स्ड-एंगल")),
                Triple("Safety, Balancing & Calibration", "सुरक्षा, बैलेंसिंग एवं कैलिब्रेशन", listOf("Tachometer checks RPM accuracy every 6 months" to "टैकोमीटर से RPM सटीकता की जांच होती है", "Wait 30 min after broken infectious tube before opening lid" to "अंदर ट्यूब टूटने पर एरोसोल बैठने हेतु 30 मिनट रुकें"))
            ),
            hyEn = listOf("Tachometer is the instrument used to verify Centrifuge RPM speed.", "Swing-out (horizontal) rotor is mandatory for Serum Separator (SST) gel tubes to form an even horizontal gel barrier.", "NEVER brake a centrifuge rotor manually by hand or open the lid while spinning."),
            hyHi = listOf("सेंट्रीफ्यूज की गति (RPM) की जांच टैकोमीटर से की जाती है।", "SST जेल ट्यूब के लिए स्विंग-आउट रोटर आवश्यक है।"),
            revEn = listOf("Urine microscopy spin = 1500-2000 rpm for 5 min (~400g); Serum separation = 3000 rpm for 10 min.", "Microhematocrit centrifuge runs at 10,000-12,000 rpm for 5 min."),
            revHi = listOf("मूत्र अवसाद के लिए 1500-2000 rpm पर 5 मिनट सेंट्रीफ्यूज करते हैं।")
        ),
        quickChapter(
            id = "inst_balances_glassware_pipettes",
            subjectId = "lab_instruments",
            unitName = "Unit 2: Separation & Analytical Equipment",
            order = 3,
            titleEn = "Analytical Balances, Lab Glassware (Borosilicate) & Micropipettes",
            titleHi = "एनालिटिकल बैलेंस, लैब ग्लासवेयर (बोरोसिलिकेट) एवं माइक्रोपिपेट",
            summaryEn = "Electronic analytical balance (0.1 mg sensitivity, draft shield, leveling bubble), Borosilicate glass (Pyrex/Borosil — low thermal expansion), Class A vs Class B volumetric glassware, TD (To Deliver) vs TC (To Contain), Blow-out frosted ring pipettes, and Variable Micropipettes (Forward vs Reverse pipetting, gravimetric calibration).",
            summaryHi = "एनालिटिकल बैलेंस (0.1 mg), बोरोसिलिकेट ग्लास, क्लास A/B ग्लासवेयर, TD बनाम TC पिपेट तथा माइक्रोपिपेट (फॉरवर्ड व रिवर्स पिपेटिंग एवं कैलिब्रेशन)।",
            principleEn = "Borosilicate glass resists thermal shock and chemical corrosion. Micropipettes use air-displacement pistons calibrated gravimetrically by weighing pure distilled water (1.000 mL = 1.000 g at 20 C).",
            principleHi = "बोरोसिलिकेट ग्लास ताप व रसायन प्रतिरोधी होता है। माइक्रोपिपेट का कैलिब्रेशन शुद्ध आसुत जल को तौलकर (ग्रेविमेट्रिक विधि: 1 mL = 1 g) किया जाता है।",
            procedureEn = "Forward pipetting (aqueous solutions): press to 1st stop -> aspirate -> dispense to 2nd stop. Reverse pipetting (viscous serum/reagents): press to 2nd stop -> aspirate -> dispense to 1st stop. NEVER mouth pipette!",
            procedureHi = "फॉरवर्ड पिपेटिंग (जलीय विलयन): प्रथम स्टॉप से भरें व द्वितीय स्टॉप तक छोड़ें। रिवर्स पिपेटिंग गाढ़े सीरम के लिए करें। मुंह से पिपेटिंग सख्त वर्जित है।",
            topicPairs = listOf(
                Triple("Glassware Markings (TD, TC, Blow-Out)", "ग्लासवेयर चिह्न (TD, TC, ब्लो-आउट)", listOf("TD = To Deliver; TC = To Contain (rinse out — Sahli/Hb pipette)" to "TD = डिलीवर करने हेतु; TC = धारण करने हेतु (साहली पिपेट)", "Frosted etched ring near top = Blow-out pipette (Serological)" to "ऊपरी सिरे पर फ्रॉस्टेड रिंग = ब्लो-आउट पिपेट")),
                Triple("Micropipette Handling & Calibration", "माइक्रोपिपेट संचालन एवं कैलिब्रेशन", listOf("Forward pipetting (aqueous) vs Reverse pipetting (viscous/foaming)" to "फॉरवर्ड (पानी जैसा) बनाम रिवर्स (गाढ़ा सीरम) पिपेटिंग", "Gravimetric Calibration: Weigh distilled water on analytical balance" to "ग्रेविमेट्रिक कैलिब्रेशन: आसुत जल को तौलकर सटीकता जांचना"))
            ),
            hyEn = listOf("A frosted/etched band near the mouthpiece of a glass pipette indicates a 'Blow-out' pipette.", "Sahli's 20 uL hemoglobin pipette is a 'TC' (To Contain) pipette — rinse it in HCl.", "Gravimetric method (weighing distilled water) is the standard way to calibrate micropipettes."),
            hyHi = listOf("पिपेट के ऊपरी सिरे पर फ्रॉस्टेड रिंग का अर्थ 'ब्लो-आउट' पिपेट होता है।", "माइक्रोपिपेट का कैलिब्रेशन ग्रेविमेट्रिक विधि (आसुत जल तौलकर) से किया जाता है।"),
            revEn = listOf("Class A glassware has highest precision & tolerance certificate.", "Never lay a loaded micropipette horizontally (liquid enters shaft & corrodes piston)."),
            revHi = listOf("भरी हुई माइक्रोपिपेट को कभी क्षैतिज (लेटाकर) न रखें।")
        ),
        quickChapter(
            id = "inst_water_ph_incubators",
            subjectId = "lab_instruments",
            unitName = "Unit 2: Separation & Analytical Equipment",
            order = 4,
            titleEn = "Water Purification, pH Meter, Water Bath, Incubator & Hot Air Oven",
            titleHi = "जल शुद्धिकरण, pH मीटर, वाटर बाथ, इनक्यूबेटर एवं हॉट एयर ओवन",
            summaryEn = "CLSI Reagent Grade Water (Type I ultrapure >= 10-18 MOhm-cm for HPLC/PCR, Type II routine analyzers, Type III glassware rinse), RO + Deionization + Distillation, Glass Electrode pH Meter (2-point calibration pH 4.0/7.0/10.0), Bacteriological Incubator (37 C), CO2 Incubator (5%), Water Bath (37 C / 56 C), and Hot Air Oven (160 C 2 hr).",
            summaryHi = "रीएजेंट ग्रेड जल (टाइप I, II, III), pH मीटर (ग्लास इलेक्ट्रोड व बफर कैलिब्रेशन), इनक्यूबेटर (37 C), वाटर बाथ तथा हॉट एयर ओवन।",
            principleEn = "pH meter measures potential difference (Nernst equation) between a pH-sensitive Glass Indicator Electrode and an Ag/AgCl Reference Electrode. Type I ultrapure water has resistivity >= 10-18.2 Megaohm-cm.",
            principleHi = "pH मीटर ग्लास इलेक्ट्रोड व रेफरेंस इलेक्ट्रोड के बीच विभवांतर (नर्नस्ट समीकरण) मापता है। टाइप I जल की प्रतिरोधकता >= 10-18 MOhm-cm होती है।",
            procedureEn = "Calibrate pH meter daily with pH 7.0 + pH 4.0/10.0 standard buffers and store glass bulb in 3M KCl (NEVER dry or in distilled water!). Record incubator & refrigerator temperatures twice daily.",
            procedureHi = "pH मीटर को pH 7.0 व 4.0/10.0 बफर से कैलिब्रेट करें और इलेक्ट्रोड को 3M KCl में रखें। इनक्यूबेटर का तापमान दिन में दो बार दर्ज करें।",
            topicPairs = listOf(
                Triple("Reagent Water Grades & pH Meter", "रीएजेंट जल ग्रेड एवं pH मीटर", listOf("Type I (Ultrapure: PCR/HPLC/Electrolytes), Type II (Routine), Type III (Rinse)" to "टाइप I (अतिशुद्ध), टाइप II (रूटीन), टाइप III (धुलाई)", "Store pH glass electrode in 3M KCl solution (never distilled water)" to "pH इलेक्ट्रोड को 3M KCl में संग्रहीत करें")),
                Triple("Thermal Equipment (Incubator, Water Bath, Oven)", "तापीय उपकरण (इनक्यूबेटर, वाटर बाथ, ओवन)", listOf("Bacteriological Incubator = 37 C; CO2 Incubator = 5% CO2 (Neisseria)" to "इनक्यूबेटर = 37 C; CO2 इनक्यूबेटर = 5% CO2", "Water Bath = 37 C (serology/enzymes) & 56 C (complement inactivation)" to "वाटर बाथ = 37 C व 56 C (कॉम्प्लीमेंट निष्क्रियण)"))
            ),
            hyEn = listOf("CLSI Type I Ultrapure water (resistivity 10-18.2 MOhm-cm) is required for Molecular/PCR, HPLC & trace metals.", "Always store pH meter glass electrode in 3M KCl storage solution (NEVER dry or in distilled water).", "Use distilled water (not tap water) in Water Baths to prevent mineral scaling & bacterial algae."),
            hyHi = listOf("PCR व HPLC के लिए टाइप I अल्ट्राप्योर जल (18 MOhm-cm) आवश्यक है।", "pH इलेक्ट्रोड को हमेशा 3M KCl विलयन में रखा जाता है।"),
            revEn = listOf("BOD Incubator maintains cool 20-25 C for fungal cultures & water testing.", "Autoclave requires 121 C at 15 psi for 15 minutes."),
            revHi = listOf("कवक (फंगल) कल्चर के लिए BOD इनक्यूबेटर 25 C पर उपयोग होता है।")
        ),
        quickChapter(
            id = "inst_autoanalyzers_biochem",
            subjectId = "lab_instruments",
            unitName = "Unit 3: Automated Clinical Analyzers",
            order = 5,
            titleEn = "Semi-Automated & Fully Automated Clinical Chemistry Analyzers",
            titleHi = "सेमी-ऑटो एवं फुली ऑटोमेटेड क्लिनिकल केमिस्ट्री एनालाइजर",
            summaryEn = "Semi-auto analyzer (Flow-through quartz cuvette, sipper pump, filter wheel) vs Fully Automated Random-Access Discrete Analyzers (Sample probe with liquid-level sensor, Reagent carousel 2-8 C, Reaction rotor, Wash station, Photometer + ISE module), Dry Chemistry (Vitros reflectance), Carryover prevention, and Routine Preventive Maintenance.",
            summaryHi = "सेमी-ऑटो एनालाइजर (फ्लो-सेल) बनाम फुली ऑटोमेटेड रैंडम-एक्सेस एनालाइजर (सैंपल प्रोब, रीएजेंट कूलिंग, रिएक्शन रोटर, ISE मॉड्यूल) व रखरखाव।",
            principleEn = "Discrete Random-Access analyzers process each patient test in separate cuvettes without cross-mixing, performing Endpoint, Fixed-Time (Two-point), and Kinetic (Rate) absorbance readings simultaneously.",
            principleHi = "रैंडम-एक्सेस डिस्क्रीट एनालाइजर हर टेस्ट को अलग क्यूवेट में एंडपॉइंट, टू-पॉइंट या काइनेटिक विधि से मापता है।",
            procedureEn = "Daily startup: Prime water, inspect probes, run Cuvette Cell Blank (water blank), run Calibration if lot changed, verify 2-level IQC (Westgard) before loading patient barcoded samples; daily end-of-day alkali/acid wash.",
            procedureHi = "प्रतिदिन सेल ब्लैंक, प्रोब जांच और 2-लेवल IQC के बाद ही रोगी नमूने चलाएं; दिन के अंत में अल्कली/एसिड वाश करें।",
            topicPairs = listOf(
                Triple("Analyzer Architecture & Assay Modes", "एनालाइजर संरचना एवं परीक्षण मोड", listOf("Endpoint (Glucose/Cholesterol), Fixed-Time (Creatinine), Kinetic (AST/ALT)" to "एंडपॉइंट (ग्लूकोज), फिक्स्ड-टाइम (क्रिएटिनिन), काइनेटिक (AST/ALT)", "Dry Chemistry slides (Vitros): Reflectance photometry (no liquid water needed)" to "ड्राई केमिस्ट्री: रिफ्लेक्टेंस फोटोमेट्री")),
                Triple("Preventive Maintenance & Troubleshooting", "दैनिक रखरखाव एवं समस्या निवारण", listOf("Cuvette Blank check, Probe alignment, Lamp intensity check" to "क्यूवेट ब्लैंक, प्रोब एलाइनमेंट एवं लैंप जांच", "Sample clot/bubble detectors prevent short-sampling errors" to "क्लॉट व बबल सेंसर कम सैंपलिंग की त्रुटि रोकते हैं"))
            ),
            hyEn = listOf("Modern clinical chemistry analyzers are 'Discrete Random-Access' (each reaction runs in its own cuvette).", "Dry chemistry analyzers (e.g., Ortho Vitros) measure color by Reflectance Spectrophotometry.", "Kinetic assays (AST, ALT, ALP, LDH) measure change in absorbance per minute (delta A/min)."),
            hyHi = listOf("आधुनिक बायोकेमिस्ट्री एनालाइजर 'डिस्क्रीट रैंडम-एक्सेस' सिद्धांत पर कार्य करते हैं।", "ड्राई केमिस्ट्री एनालाइजर रिफ्लेक्टेंस फोटोमेट्री का उपयोग करते हैं।"),
            revEn = listOf("Run Acid/Alkali wash daily to prevent protein buildup inside quartz cuvettes.", "Barcode positive sample ID eliminates manual sample cup mix-ups."),
            revHi = listOf("क्यूवेट में प्रोटीन जमाव रोकने हेतु दैनिक एसिड/अल्कली वाश अनिवार्य है।")
        ),
        quickChapter(
            id = "inst_hematology_coag_analyzers",
            subjectId = "lab_instruments",
            unitName = "Unit 3: Automated Clinical Analyzers",
            order = 6,
            titleEn = "3-Part & 5-Part Hematology Analyzers, Coagulometers & Flow Cytometry",
            titleHi = "3-पार्ट व 5-पार्ट हेमेटोलॉजी एनालाइजर, कोगुलोमीटर एवं फ्लो साइटोमेट्री",
            summaryEn = "Coulter Electrical Impedance principle (aperture voltage pulse = cell count & volume), Optical Laser Light Scatter (FSC = cell size, SSC = internal granularity/complexity) + Cytochemical/Fluorescence for 5-Part Diff (Neut, Lymph, Mono, Eos, Baso), Histograms & Scattergrams, Automated Coagulometers (Optical vs Mechanical), and Flow Cytometry (CD markers).",
            summaryHi = "कॉल्टर इलेक्ट्रिकल इम्पीडेंस सिद्धांत, लेजर लाइट स्कैटर (FSC आकार, SSC ग्रैन्युलैरिटी) द्वारा 5-पार्ट CBC, हिस्टोग्राम, कोगुलोमीटर एवं फ्लो साइटोमेट्री।",
            principleEn = "Coulter Principle: Non-conducting blood cells pass through a narrow aperture carrying electric current -> each cell generates an impedance pulse (Number of pulses = Count; Pulse height = Cell Volume/MCV).",
            principleHi = "कॉल्टर सिद्धांत में अपर्चर से गुजरने वाली प्रत्येक कोशिका विद्युत पल्स उत्पन्न करती है (पल्स संख्या = काउंट; पल्स ऊंचाई = कोशिका का आकार/MCV)।",
            procedureEn = "Review CBC flags (Blast, NRBC, Platelet clump, Cold agglutinin) and ALWAYS verify abnormal counts or flags with a manual Leishman peripheral blood smear before releasing.",
            procedureHi = "CBC मशीन में फ्लैग (प्लेटलेट क्लंप, ब्लास्ट, NRBC) आने पर रिपोर्ट जारी करने से पहले हमेशा मैनुअल ब्लड स्मीयर की जांच करें।",
            topicPairs = listOf(
                Triple("Coulter Impedance vs Laser Scatter (5-Part)", "कॉल्टर इम्पीडेंस बनाम लेजर स्कैटर (5-पार्ट)", listOf("3-Part (Impedance): Lymphocytes, Mid-cells (Mono/Eo/Baso), Granulocytes" to "3-पार्ट: लिम्फोसाइट, मिड-सेल व ग्रैनुलोसाइट", "5-Part (Laser Flow): FSC = Cell Size; SSC = Cytoplasmic Granularity" to "5-पार्ट लेजर: FSC = आकार; SSC = आंतरिक कणिकाएं (ग्रैन्युलैरिटी)")),
                Triple("Coagulometers & Flow Cytometry", "कोगुलोमीटर एवं फ्लो साइटोमेट्री", listOf("Mechanical clot detection (ball oscillation) unaffected by lipemic/icteric plasma" to "मैकेनिकल कोगुलोमीटर लिपेमिक/पीले प्लाज्मा से प्रभावित नहीं होता", "Flow Cytometry immunophenotyping: Leukemia blasts, HIV CD4 count" to "फ्लो साइटोमेट्री: ल्यूकेमिया इम्यूनोफिनोटाइपिंग व CD4 काउंट"))
            ),
            hyEn = listOf("Coulter Principle uses Electrical Impedance: pulse count = cell number, pulse amplitude = cell volume (MCV).", "In Laser Flow Cytometry: Forward Scatter (FSC) measures CELL SIZE; Side Scatter (SSC) measures INTERNAL COMPLEXITY / GRANULARITY.", "Mechanical coagulometers are preferred over optical coagulometers for turbid, lipemic, or icteric plasma."),
            hyHi = listOf("कॉल्टर सिद्धांत इलेक्ट्रिकल इम्पीडेंस पर आधारित है (पल्स की ऊंचाई = कोशिका आयतन/MCV)।", "फ्लो साइटोमेट्री में FSC कोशिका का आकार और SSC आंतरिक ग्रैन्युलैरिटी मापता है।"),
            revEn = listOf("EDTA-induced platelet clumping causes falsely LOW platelet count -> verify on smear & redraw in Sodium Citrate.", "Cold agglutinins cause falsely low RBC & high MCHC -> warm sample at 37 C for 15-30 min."),
            revHi = listOf("कोल्ड एग्लूटिनिन में सैंपल को 37 C पर गर्म करके दोबारा CBC चलाएं।")
        ),
        quickChapter(
            id = "inst_ise_abg_osmometer",
            subjectId = "lab_instruments",
            unitName = "Unit 3: Automated Clinical Analyzers",
            order = 7,
            titleEn = "Electrolyte Analyzer (ISE), ABG Analyzer, Flame Photometer & Osmometer",
            titleHi = "इलेक्ट्रोलाइट (ISE), ABG एनालाइजर, फ्लेम फोटोमीटर एवं ऑस्मोमीटर",
            summaryEn = "Direct vs Indirect Ion-Selective Electrodes (ISE — Valinomycin membrane for K+, Glass membrane for Na+, AgCl for Cl-), Blood Gas Electrodes (Clark pO2 polarographic, Severinghaus pCO2, Sanz glass pH), Flame Emission Photometry (Na+ yellow 589 nm, K+ violet 766 nm, Lithium internal standard), and Freezing-Point Depression Osmometer.",
            summaryHi = "डायरेक्ट बनाम इनडायरेक्ट ISE (K+ हेतु वैलिनोमाइसिन), ABG इलेक्ट्रोड (क्लार्क pO2, सेवरिंगहॉस pCO2), फ्लेम फोटोमीटर एवं ऑस्मोमीटर।",
            principleEn = "ISE Potentiometry measures voltage proportional to log ion activity (Nernst equation). Direct ISE (undiluted blood — ABG/standalone) is unaffected by pseudohyponatremia from hyperlipidemia/hyperproteinemia, unlike Indirect ISE (pre-diluted).",
            principleHi = "डायरेक्ट ISE बिना तनुकरण के मापन करता है, अतः लिपेमिया में स्यूडोहाइपोनेट्रेमिया नहीं देता। क्लार्क इलेक्ट्रोड pO2 और सेवरिंगहॉस इलेक्ट्रोड pCO2 मापता है।",
            procedureEn = "Flush ABG analyzer with heparinized arterial blood free of air bubbles (within 15-30 min); perform automatic 1-point & 2-point gas/buffer calibrations regularly.",
            procedureHi = "हवा के बुलबुलों से मुक्त हेपरिनाइज्ड आर्टेरियल रक्त को 15-30 मिनट में ABG मशीन पर चलाएं।",
            topicPairs = listOf(
                Triple("ISE Electrodes & Flame Photometry", "ISE इलेक्ट्रोड एवं फ्लेम फोटोमेट्री", listOf("K+ ISE = Valinomycin membrane; Na+ ISE = Aluminosilicate glass" to "K+ = वैलिनोमाइसिन झिल्ली; Na+ = ग्लास इलेक्ट्रोड", "Flame Photometer: Na+ Yellow (589 nm), K+ Violet (766 nm), Li Internal Std" to "फ्लेम फोटोमीटर: Na+ पीला (589 nm), K+ बैंगनी (766 nm)")),
                Triple("ABG Electrodes & Osmometer", "ABG इलेक्ट्रोड एवं ऑस्मोमीटर", listOf("Clark = pO2 (Amperometry); Severinghaus = pCO2; Sanz = pH" to "क्लार्क = pO2; सेवरिंगहॉस = pCO2; सैन्ज = pH", "Freezing-point depression osmometer (1 Osm/kg lowers FP by 1.86 C)" to "फ्रीजिंग-पॉइंट डिप्रेशन ऑस्मोमीटर (1.86 C/Osm)"))
            ),
            hyEn = listOf("Valinomycin neutral carrier membrane is used in the Potassium (K+) Ion-Selective Electrode.", "ABG Electrodes: Clark = pO2, Severinghaus = pCO2, Glass/Sanz = pH.", "Direct ISE avoids pseudohyponatremia caused by severe hyperlipidemia or multiple myeloma (unlike Indirect ISE)."),
            hyHi = listOf("पोटैशियम (K+) ISE में वैलिनोमाइसिन झिल्ली उपयोग होती है।", "ABG में क्लार्क इलेक्ट्रोड pO2 और सेवरिंगहॉस इलेक्ट्रोड pCO2 मापता है।"),
            revEn = listOf("Flame emission colors: Sodium = Yellow (589 nm), Potassium = Violet (766 nm), Lithium = Red (671 nm).", "Serum Osmolality = 2(Na) + Glucose/18 + BUN/2.8 (Normal: 275-295 mOsm/kg)."),
            revHi = listOf("सामान्य सीरम ऑस्मोलैलिटी 275-295 mOsm/kg होती है।")
        ),
        quickChapter(
            id = "inst_elisa_clia_pcr_machines",
            subjectId = "lab_instruments",
            unitName = "Unit 4: Immunodiagnostic, Molecular & Histopathology Equipment",
            order = 8,
            titleEn = "ELISA Reader/Washer, CLIA Analyzer, Thermal Cycler (PCR) & Electrophoresis",
            titleHi = "ELISA रीडर/वाशर, CLIA एनालाइजर, थर्मल साइक्लर (PCR) एवं इलेक्ट्रोफोरेसिस",
            summaryEn = "96-well Microplate ELISA Reader (dual wavelength 450/620 nm) & Automated Plate Washer, Automated CLIA/ECLIA Immunoassay Analyzers, Conventional & Real-Time PCR Thermal Cyclers (Peltier heating/cooling block + fluorescence optical detector), and Horizontal/Vertical Gel Electrophoresis + UV Transilluminator.",
            summaryHi = "96-वेल ELISA रीडर (450/620 nm) व वाशर, CLIA एनालाइजर, PCR थर्मल साइक्लर (पेल्टियर ब्लॉक) एवं जेल इलेक्ट्रोफोरेसिस।",
            principleEn = "Real-Time PCR thermal cyclers combine a rapid Peltier heating/cooling block (cycles between 95 C, 60 C, 72 C) with optical channels (FAM, VIC, ROX, Cy5) measuring fluorescence every cycle.",
            principleHi = "रियल-टाइम PCR मशीन में पेल्टियर ब्लॉक तेजी से तापमान बदलता है और ऑप्टिकल सेंसर हर चक्र में फ्लोरोसेंस मापता है।",
            procedureEn = "Clean ELISA washer manifold needles daily with distilled water to prevent salt clogging (incomplete washing causes high background OD); verify thermal cycler block uniformity annually.",
            procedureHi = "ELISA वाशर की सुइयों को रोज आसुत जल से साफ करें ताकि नमक न जमे; थर्मल साइक्लर का वार्षिक तापमान कैलिब्रेशन कराएं।",
            topicPairs = listOf(
                Triple("ELISA Reader/Washer & CLIA", "ELISA रीडर/वाशर एवं CLIA", listOf("ELISA 96-well reader: Primary filter 450 nm, Reference filter 620-630 nm" to "ELISA रीडर: प्राइमरी 450 nm, रेफरेंस 620 nm", "CLIA/ECLIA uses photomultiplier tube (PMT) to detect chemiluminescent photons" to "CLIA फोटोमल्टीप्लायर ट्यूब (PMT) से प्रकाश कण मापता है")),
                Triple("Thermal Cycler (PCR) & Gel Electrophoresis", "थर्मल साइक्लर (PCR) एवं जेल इलेक्ट्रोफोरेसिस", listOf("Peltier semiconductor block controls rapid heating/cooling in PCR" to "PCR मशीन में पेल्टियर ब्लॉक तापमान नियंत्रित करता है", "Agarose gel separates DNA by size (moves toward Anode +)" to "एगारोज जेल में DNA ऋणावेशित होने से एनोड (+) की ओर जाता है"))
            ),
            hyEn = listOf("DNA is negatively charged (phosphate backbone) and migrates toward the POSITIVE electrode (Anode) in agarose gel electrophoresis.", "Peltier thermal block enables rapid temperature ramping in PCR Thermal Cyclers.", "Reference filter (620-630 nm) in ELISA readers subtracts optical imperfections, scratches, and bubbles."),
            hyHi = listOf("DNA ऋणावेशित होने के कारण इलेक्ट्रोफोरेसिस में एनोड (+) की ओर चलता है।", "PCR मशीन में तापमान बदलने हेतु पेल्टियर ब्लॉक होता है।"),
            revEn = listOf("Incomplete ELISA washing leads to false-positive / high background OD.", "Ethidium Bromide (EtBr) or SYBR Safe visualizes DNA bands under UV light."),
            revHi = listOf("अधूरी ELISA वाशिंग से बैकग्राउंड OD बढ़ता है और फॉल्स-पॉजिटिव आ सकता है।")
        ),
        quickChapter(
            id = "inst_histo_micro_equipment",
            subjectId = "lab_instruments",
            unitName = "Unit 4: Immunodiagnostic, Molecular & Histopathology Equipment",
            order = 9,
            titleEn = "Histopathology & Microbiology Instruments (Tissue Processor, Autoclave, BSC)",
            titleHi = "हिस्टोपैथोलॉजी व माइक्रोबायोलॉजी उपकरण (टिश्यू प्रोसेसर, ऑटोक्लेव, BSC)",
            summaryEn = "Automated Tissue Processor (Carousel vs Enclosed Vacuum), Paraffin Embedding Station (hot plate + wax dispenser + cold plate), Rotary Microtome & Cryostat, Autoclave (steam jacket, safety valve, pressure gauge, Bowie-Dick test), Laminar Air Flow (LAF) vs Biosafety Cabinet (BSC), and Anaerobic Jar (McIntosh-Fildes / GasPak).",
            summaryHi = "ऑटोमेटेड टिश्यू प्रोसेसर, एम्बेडिंग स्टेशन, माइक्रोटोम, ऑटोक्लेव (बोवी-डिक टेस्ट), लैमिनार एयर फ्लो (LAF) बनाम बायोसेफ्टी कैबिनेट (BSC) व एनएरोबिक जार।",
            principleEn = "Laminar Air Flow (LAF) blows sterile air TOWARD the operator (protects sample ONLY — NEVER use for infectious clinical specimens!). Class II BSC pulls air inward through front grille + HEPA filtration (protects operator + sample + environment).",
            principleHi = "लैमिनार एयर फ्लो (LAF) केवल नमूने की सुरक्षा करता है (संक्रामक नमूनों में कभी न उपयोग करें)। क्लास II BSC कर्मी, नमूने व पर्यावरण तीनों की सुरक्षा करता है।",
            procedureEn = "Perform daily Bowie-Dick air-removal test on vacuum autoclaves, weekly spore strip (Geobacillus stearothermophilus) check, and annual HEPA filter integrity & airflow certification on Class II BSCs.",
            procedureHi = "ऑटोक्लेव में साप्ताहिक स्पोर स्ट्रिप जांच व BSC के HEPA फिल्टर का वार्षिक प्रमाणन कराएं।",
            topicPairs = listOf(
                Triple("LAF vs Biosafety Cabinet & Autoclave", "LAF बनाम बायोसेफ्टी कैबिनेट एवं ऑटोक्लेव", listOf("NEVER process sputum/infectious samples in horizontal LAF (blows aerosols at face!)" to "संक्रामक नमूनों के लिए कभी LAF उपयोग न करें — केवल BSC उपयोग करें", "Bowie-Dick test checks vacuum autoclave steam penetration / air removal" to "बोवी-डिक टेस्ट ऑटोक्लेव में वायु निष्कासन की जांच करता है")),
                Triple("Histopathology Lab Equipment", "हिस्टोपैथोलॉजी प्रयोगशाला उपकरण", listOf("Enclosed vacuum tissue processor reduces Xylene/Formalin fume exposure" to "वैक्यूम टिश्यू प्रोसेसर जाइलीन/फॉर्मेलिन धुएं से बचाता है", "Flotation Water Bath (45 C) & Slide Warmer (60 C)" to "फ्लोटेशन वाटर बाथ (45 C) एवं स्लाइड वार्मर (60 C)"))
            ),
            hyEn = listOf("Horizontal Laminar Air Flow (LAF) protects ONLY the product (media pouring) — NEVER use it for infectious clinical specimens.", "Bowie-Dick test checks air removal and steam penetration in pre-vacuum autoclaves.", "Methylene blue indicator strip in an Anaerobic Jar turns COLORLESS under strict anaerobic conditions."),
            hyHi = listOf("LAF केवल मीडिया पोरिंग के लिए है; संक्रामक नमूनों के लिए हमेशा क्लास II BSC उपयोग करें।", "एनएरोबिक जार में मेथिलीन ब्लू इंडिकेटर अवायवीय स्थिति में रंगहीन हो जाता है।"),
            revEn = listOf("Autoclave pressure gauge: 15 psi = 121 C; 30 psi = 134 C (Prions: 134 C 18 min).", "Class II BSC HEPA filter captures 99.97% of 0.3 um particles."),
            revHi = listOf("ऑटोक्लेव में 15 psi पर 121 C तापमान प्राप्त होता है।")
        ),
        quickChapter(
            id = "inst_poct_urine_esr",
            subjectId = "lab_instruments",
            unitName = "Unit 5: POCT, Calibration & Equipment Management",
            order = 10,
            titleEn = "POCT Devices (Glucometer, Urine Strip Reader, Automated ESR, HbA1c)",
            titleHi = "POCT उपकरण (ग्लूकोमीटर, यूरिन स्ट्रिप रीडर, ऑटोमेटेड ESR, HbA1c)",
            summaryEn = "Point-of-Care Testing (POCT) principles & QC: Capillary Glucometers (Glucose Oxidase / Glucose Dehydrogenase amperometry, whole blood vs plasma calibration), Reflectance Urine Dipstick Readers, Automated ESR analyzers (infrared optical tracking in 20-30 min), and Point-of-care HbA1c (Boronate affinity / Immunoturbidimetry) & HemoCue.",
            summaryHi = "POCT उपकरण: ग्लूकोमीटर (एम्पेरोमेट्री), यूरिन डिपस्टिक रिफ्लेक्टेंस रीडर, ऑटोमेटेड ESR एनालाइजर, हीमोक्यू (HemoCue) एवं POCT HbA1c।",
            principleEn = "Capillary glucometers use electrochemical test strips (enzyme generates current proportional to glucose) calibrated to report PLASMA-equivalent glucose (~11% higher than whole blood).",
            principleHi = "ग्लूकोमीटर इलेक्ट्रोकेमिकल स्ट्रिप द्वारा प्लाज्मा-समतुल्य ग्लूकोज मापते हैं। यूरिन रीडर रिफ्लेक्टेंस फोटोमेट्री से डिपस्टिक पैड पढ़ते हैं।",
            procedureEn = "Run liquid QC on POCT glucometers & urine strip readers daily/each new strip lot, verify strip expiry, and wipe off the FIRST capillary blood drop before testing.",
            procedureHi = "POCT ग्लूकोमीटर पर रोज लिक्विड QC चलाएं, स्ट्रिप की एक्सपायरी जांचें और उंगली की पहली बूंद पोंछकर दूसरी बूंद लें।",
            topicPairs = listOf(
                Triple("Glucometer & HemoCue Principles", "ग्लूकोमीटर एवं हीमोक्यू सिद्धांत", listOf("Glucometer: Amperometric Enzyme Strip; discard 1st capillary drop" to "ग्लूकोमीटर: पहली बूंद पोंछें, दूसरी बूंद उपयोग करें", "HemoCue: Azidemethemoglobin dual-wavelength photometry (570 & 880 nm)" to "हीमोक्यू: एजाइडमेटहीमोग्लोबिन (570 व 880 nm)")),
                Triple("Urine Strip Reader & Automated ESR", "यूरिन स्ट्रिप रीडर एवं ऑटोमेटेड ESR", listOf("Urine Reader eliminates human color-vision bias using Reflectance" to "यूरिन रीडर रिफ्लेक्टेंस से सटीक परिणाम देता है", "Automated ESR uses infrared sensors giving Westergren-correlated result in 20-30 min" to "ऑटोमेटेड ESR इन्फ्रारेड सेंसर से 20-30 मिनट में परिणाम देता है"))
            ),
            hyEn = listOf("Always wipe away the FIRST drop of capillary blood (contains tissue fluid) when using a glucometer or HemoCue.", "HemoCue measures Hemoglobin via Azidemethemoglobin at 570 nm (with 880 nm turbidity compensation).", "POCT devices require daily IQC, operator competency, and lot verification just like central lab analyzers."),
            hyHi = listOf("कैपिलरी ग्लूकोमीटर जांच में पहली बूंद (टिश्यू फ्लूइड युक्त) हमेशा पोंछ दें।", "हीमोक्यू एजाइडमेटहीमोग्लोबिन विधि (570 व 880 nm) पर कार्य करता है।"),
            revEn = listOf("Keep urine dipstick & glucometer canisters tightly closed (humidity ruins reagent pads).", "Severe anemia (low Hct) can falsely elevate certain older glucometer readings."),
            revHi = listOf("डिपस्टिक व ग्लूकोमीटर स्ट्रिप की डिब्बी हमेशा कसकर बंद रखें (नमी से खराब होती हैं)।")
        ),
        quickChapter(
            id = "inst_calibration_pm_amc",
            subjectId = "lab_instruments",
            unitName = "Unit 5: POCT, Calibration & Equipment Management",
            order = 11,
            titleEn = "Equipment Calibration, Preventive Maintenance, IQ/OQ/PQ & AMC/CMC",
            titleHi = "उपकरण कैलिब्रेशन, प्रिवेंटिव मेंटेनेंस, IQ/OQ/PQ एवं AMC/CMC",
            summaryEn = "Equipment lifecycle (Selection -> Installation Qualification IQ -> Operational Qualification OQ -> Performance Qualification PQ), Calibration vs Verification, NIST/NABL Metrological Traceability, Preventive Maintenance (Daily/Weekly/Monthly), Breakdown logs, UPS/Earthing protection, and AMC (Annual Maintenance Contract) vs CMC (Comprehensive Maintenance Contract).",
            summaryHi = "उपकरण योग्यता (IQ, OQ, PQ), कैलिब्रेशन बनाम सत्यापन, प्रिवेंटिव मेंटेनेंस शेड्यूल, ब्रेकडाउन लॉग, UPS/अर्थिंग तथा AMC बनाम CMC अनुबंध।",
            principleEn = "Calibration adjusts an instrument against known traceable standards; Verification confirms performance specifications. CMC includes BOTH service visits AND spare parts; AMC covers labor/visits only (parts billed separately).",
            principleHi = "कैलिब्रेशन ज्ञात मानकों से मशीन को सेट करता है। CMC में सर्विस व स्पेयर पार्ट्स दोनों शामिल होते हैं, जबकि AMC में केवल सर्विस शामिल होती है।",
            procedureEn = "Maintain an Equipment Master Register & individual Logbook recording serial number, calibration due date sticker (NABL traceable), daily PM checklist, breakdown downtime, and service engineer reports.",
            procedureHi = "हर उपकरण की लॉगबुक, कैलिब्रेशन स्टिकर (अगली तिथि सहित), दैनिक रखरखाव चेकलिस्ट और सर्विस रिपोर्ट सुरक्षित रखें।",
            topicPairs = listOf(
                Triple("IQ / OQ / PQ & Calibration Traceability", "IQ / OQ / PQ एवं कैलिब्रेशन ट्रेसबिलिटी", listOf("IQ (Installation) -> OQ (Operational) -> PQ (Performance Qualification)" to "IQ (स्थापना) -> OQ (संचालन) -> PQ (प्रदर्शन योग्यता)", "Calibrate pipettes, thermometers, centrifuges & balances annually (NABL)" to "पिपेट, थर्मामीटर, सेंट्रीफ्यूज व बैलेंस का वार्षिक NABL कैलिब्रेशन")),
                Triple("Preventive Maintenance & AMC vs CMC", "प्रिवेंटिव मेंटेनेंस एवं AMC बनाम CMC", listOf("AMC = Labor/PM visits only | CMC = Service + Replacement Spare Parts" to "AMC = केवल सर्विस | CMC = सर्विस + स्पेयर पार्ट्स", "Online UPS + Stabilizer + Proper Earthing (< 2V Neutral-Earth)" to "ऑनलाइन UPS व उचित अर्थिंग से इलेक्ट्रॉनिक सुरक्षा"))
            ),
            hyEn = listOf("Equipment validation sequence: IQ (Installation) -> OQ (Operational) -> PQ (Performance Qualification).", "CMC (Comprehensive Maintenance Contract) covers both labor AND spare parts; AMC covers labor/service only.", "Calibration of thermometers, pipettes, weights & timers must be traceable to National/International standards (NPL/NIST)."),
            hyHi = listOf("उपकरण वैलिडेशन का सही क्रम IQ -> OQ -> PQ है।", "CMC में सर्विस और स्पेयर पार्ट्स दोनों शामिल होते हैं, जबकि AMC में केवल सर्विस।"),
            revEn = listOf("Tag any faulty analyzer 'OUT OF SERVICE' immediately to prevent erroneous patient reporting.", "Always verify IQC after ANY repair, lamp replacement, or preventive maintenance."),
            revHi = listOf("किसी भी मरम्मत या लैंप बदलने के बाद IQC चलाना अनिवार्य है।")
        )
    )
}
