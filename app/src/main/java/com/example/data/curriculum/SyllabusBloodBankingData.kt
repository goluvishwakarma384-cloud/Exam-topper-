package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 7: Blood Banking & Transfusion Medicine (10 chapters).
 */
object SyllabusBloodBankingData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "bb_abo_rh_crossmatch",
            subjectId = "blood_banking",
            unitName = "Unit 1: Blood Group Systems",
            order = 1,
            titleEn = "ABO Blood Group System, Bombay (Oh) & Forward/Reverse Grouping",
            titleHi = "ABO रक्त समूह प्रणाली, बॉम्बे (Oh) एवं फॉरवर्ड/रिवर्स ग्रुपिंग",
            summaryEn = "Karl Landsteiner's Law, H antigen precursor (FUT1 gene on Chr 19), A/B transferases (Chr 9), Forward (Cell) vs Reverse (Serum) grouping, Bombay phenotype (hh — Oh, anti-H antibody), Subgroups of A (A1 vs A2 using Dolichos biflorus lectin), and ABO discrepancies.",
            summaryHi = "लैंडस्टीनर नियम, H एंटीजन, फॉरवर्ड (सेल) व रिवर्स (सीरम) ग्रुपिंग, बॉम्बे (Oh) रक्त समूह, A1/A2 उपसमूह (डोलिकोस बाइफ्लोरस लेक्टिन) एवं ग्रुपिंग विसंगतियां।",
            principleEn = "Landsteiner's Law: Corresponding naturally occurring IgM antibodies (Anti-A, Anti-B) are present in plasma whenever the antigen is absent on RBCs. Forward grouping uses known antisera + unknown RBCs; Reverse grouping uses known A1/B/O pooled cells + unknown serum.",
            principleHi = "लैंडस्टीनर नियम के अनुसार RBC पर जो एंटीजन अनुपस्थित होता है, प्लाज्मा में उसका IgM एंटीबॉडी उपस्थित होता है। फॉरवर्ड में ज्ञात एंटीसीरा और रिवर्स में ज्ञात A/B/O सेल उपयोग होते हैं।",
            procedureEn = "Perform BOTH Forward (Anti-A blue, Anti-B yellow, Anti-AB colorless, Anti-D) and Reverse (A1, B, O cells) grouping via tube/gel card method. Always include O-cells in reverse grouping to detect Bombay (Oh) phenotype!",
            procedureHi = "फॉवर्ड (Anti-A नीला, Anti-B पीला, Anti-D) और रिवर्स (A, B, O सेल) दोनों ग्रुपिंग करें; O-सेल बॉम्बे (Oh) पकड़ता है।",
            topicPairs = listOf(
                Triple("ABO Genetics, H Antigen & Bombay (Oh)", "ABO आनुवंशिकी, H एंटीजन एवं बॉम्बे (Oh)", listOf("H antigen (L-Fucose) is precursor for A (N-acetylgalactosamine) & B (D-Galactose)" to "H एंटीजन से A व B एंटीजन बनते हैं", "Bombay (hh/Oh): No H, A, or B; has Anti-H -> reacts with O cells!" to "बॉम्बे (Oh): Anti-H होने से केवल बॉम्बे रक्त ही चढ़ सकता है")),
                Triple("Forward vs Reverse Grouping & Lectins", "फॉवर्ड बनाम रिवर्स ग्रुपिंग एवं लेक्टिन", listOf("Anti-A = Blue dye; Anti-B = Yellow dye; Anti-AB = Colorless" to "Anti-A नीला, Anti-B पीला, Anti-AB रंगहीन", "Dolichos biflorus = Anti-A1; Ulex europaeus = Anti-H" to "डोलिकोस बाइफ्लोरस = Anti-A1; यूलेक्स = Anti-H"))
            ),
            headers = listOf("Blood Group", "RBC Antigen", "Plasma Antibody (IgM)"),
            rows = listOf(
                ComparisonTableRow("Group A", "A (and H)", "Anti-B"),
                ComparisonTableRow("Group B", "B (and H)", "Anti-A"),
                ComparisonTableRow("Group AB", "A & B (Universal RBC Recipient)", "None (Universal Plasma Donor)"),
                ComparisonTableRow("Group O", "H only (Universal RBC Donor)", "Anti-A, Anti-B & Anti-A,B"),
                ComparisonTableRow("Bombay (Oh)", "None (hh)", "Anti-A, Anti-B & Anti-H (Transfuse ONLY Oh)")
            ),
            hyEn = listOf("Bombay phenotype (Oh) lacks H antigen and has potent Anti-H -> MUST receive ONLY Bombay (Oh) blood (NEVER Group O).", "Dolichos biflorus lectin detects A1 cells; Ulex europaeus lectin detects H antigen.", "Anti-A reagent is colored Blue; Anti-B is colored Yellow."),
            hyHi = listOf("बॉम्बे (Oh) रक्त समूह वाले व्यक्ति को केवल बॉम्बे (Oh) रक्त ही दिया जा सकता है (O ग्रुप नहीं)।", "Anti-A नीला और Anti-B पीला होता है।"),
            revEn = listOf("O negative = Universal RBC donor; AB positive = Universal RBC recipient & Universal Plasma donor.", "ABO antibodies are naturally occurring IgM (react best at room temp / 4 C)."),
            revHi = listOf("O- सर्वदाता (RBC) और AB+ सर्वग्राही (RBC) तथा सर्वदाता (प्लाज्मा) है।")
        ),
        quickChapter(
            id = "bb_rh_minor_groups",
            subjectId = "blood_banking",
            unitName = "Unit 1: Blood Group Systems",
            order = 2,
            titleEn = "Rh Blood Group System, Du (Weak D) Testing & Minor Blood Groups",
            titleHi = "Rh रक्त समूह प्रणाली, Weak D (Du) परीक्षण एवं अन्य रक्त समूह",
            summaryEn = "Rh antigens (D, C, c, E, e on Chromosome 1; D is most immunogenic), Fisher-Race vs Wiener nomenclature, IgG nature of Anti-D (37 C / AHG reactive), Weak D (Du) testing via IAT, Partial D, Rh null, and clinical significance of Kell, Duffy (Fy(a-b-) resists P. vivax), Kidd, MNS, and Lewis systems.",
            summaryHi = "Rh एंटीजन (D सबसे प्रबल, क्रोमोसोम 1), IgG Anti-D, Weak D (Du) परीक्षण, एवं केल, डफी (मलेरिया प्रतिरोध), किड तथा लुईस रक्त समूह।",
            principleEn = "D antigen is the most immunogenic protein antigen after ABO. Anti-D is an immune IgG antibody (crosses placenta, causes Rh HDN, reacts at 37 C and AHG phase).",
            principleHi = "D एंटीजन अत्यंत प्रतिरक्षाजनक है। Anti-D एक IgG एंटीबॉडी है जो 37 C व AHG चरण में क्रिया करता है और प्लेसेंटा पार करता है।",
            procedureEn = "For D-negative blood donors, ALWAYS perform Weak D (Du) test: incubate donor RBCs + IgG Anti-D at 37 C for 30 min, wash 3x in saline, add AHG (Coombs) reagent. Weak D+ donors are labeled Rh POSITIVE.",
            procedureHi = "Rh-निगेटिव रक्तदाता में Weak D (Du) टेस्ट (37 C + 3 बार वाश + AHG) करें; Weak D पॉजिटिव दाता को Rh पॉजिटिव मानें।",
            topicPairs = listOf(
                Triple("Rh System & Weak D (Du) Testing", "Rh प्रणाली एवं Weak D (Du) परीक्षण", listOf("D is most immunogenic; Anti-D is immune IgG (37 C / AHG)" to "D सबसे प्रबल एंटीजन; Anti-D IgG प्रकार का", "Weak D+ Donor -> Label Rh Positive; Weak D+ Recipient -> Give Rh Negative" to "Weak D दाता = Rh+; Weak D प्राप्तकर्ता को Rh- रक्त दें")),
                Triple("Minor Blood Group Systems", "अन्य प्रमुख रक्त समूह प्रणालियाँ", listOf("Kell (K): 2nd most immunogenic protein after D" to "केल (K): D के बाद दूसरा सर्वाधिक प्रतिरक्षाजनक", "Duffy Fy(a-b-): Confers resistance to Plasmodium vivax" to "डफी Fy(a-b-): P. वाइवैक्स मलेरिया से प्रतिरोध"))
            ),
            hyEn = listOf("Rh genes (RHD, RHCE) are located on Chromosome 1; ABO genes are on Chromosome 9.", "A Weak D (Du) positive BLOOD DONOR must be labeled Rh POSITIVE to avoid immunizing Rh-negative recipients.", "Duffy negative Fy(a-b-) RBCs are naturally resistant to Plasmodium vivax invasion."),
            hyHi = listOf("Rh जीन क्रोमोसोम 1 पर और ABO जीन क्रोमोसोम 9 पर होते हैं।", "डफी निगेटिव Fy(a-b-) व्यक्ति P. वाइवैक्स मलेरिया के प्रति प्रतिरोधी होते हैं।"),
            revEn = listOf("Kidd (Jka/Jkb) antibodies are notorious for Delayed Hemolytic Transfusion Reactions (DHTR).", "Rh-null syndrome causes Stomatocytosis & hemolytic anemia."),
            revHi = listOf("किड (Kidd) एंटीबॉडी विलंबित हीमोलिटिक ट्रांसफ्यूजन रिएक्शन (DHTR) कराती हैं।")
        ),
        quickChapter(
            id = "bb_donor_selection_collection",
            subjectId = "blood_banking",
            unitName = "Unit 2: Donor Screening & Blood Collection",
            order = 3,
            titleEn = "Blood Donor Selection, Deferral Criteria & Phlebotomy (NACO/NBTC)",
            titleHi = "रक्तदाता चयन, स्थगन (Deferral) मानदंड एवं रक्त संग्रहण",
            summaryEn = "Indian NBTC/CDSCO donor eligibility (Age 18-65 yrs, Weight >= 45 kg for 350 mL / >= 55 kg for 450 mL, Hb >= 12.5 g/dL by Copper Sulfate SG 1.053, BP, Temp, Pulse), Donation interval (3 mo male / 4 mo female), Temporary vs Permanent deferrals, 16-Gauge needle, and Venipuncture asepsis.",
            summaryHi = "NBTC रक्तदाता पात्रता (आयु 18-65 वर्ष, वजन >= 45/55 kg, Hb >= 12.5 g/dL — कॉपर सल्फेट SG 1.053), अंतराल (पुरुष 3 माह, महिला 4 माह), अस्थायी/स्थायी अयोग्यता।",
            principleEn = "Copper Sulfate specific gravity method (SG 1.053 corresponds to Hb 12.5 g/dL): a drop of whole blood with Hb >= 12.5 g/dL is denser than CuSO4 and SINKS within 15 seconds.",
            principleHi = "कॉपर सल्फेट (SG 1.053) विधि में यदि रक्त की बूंद 15 सेकंड में डूब जाए तो हीमोग्लोबिन >= 12.5 g/dL है।",
            procedureEn = "Clean antecubital fossa (2% Chlorhexidine / 70% Alcohol + Povidone Iodine) in concentric circles, apply BP cuff 40-60 mmHg, collect 350 mL (49 mL anticoagulant) or 450 mL (63 mL anticoagulant) within 8-10 min with gentle mixing.",
            procedureHi = "एंटीक्यूबिटल फोसा को संक्रमणमुक्त कर 16-गेज सुई से 8-10 मिनट में 350 mL या 450 mL रक्त लें और लगातार हिलाते रहें।",
            topicPairs = listOf(
                Triple("NBTC Donor Eligibility & Hb Screening", "NBTC दाता पात्रता एवं हीमोग्लोबिन जांच", listOf("Age 18-65 yr | Hb >= 12.5 g/dL (CuSO4 SG 1.053 sinks)" to "आयु 18-65 वर्ष | Hb >= 12.5 g/dL (CuSO4 में बूंद डूबे)", "Weight: >=45 kg (350 mL bag) | >=55 kg (450 mL bag)" to "वजन: >=45 kg (350 mL) | >=55 kg (450 mL)")),
                Triple("Deferral Periods & Collection Volume", "स्थगन (Deferral) अवधि एवं संग्रहण नियम", listOf("Interval: Males 3 months (90 d) | Females 4 months (120 d)" to "अंतराल: पुरुष 3 माह | महिला 4 माह", "Deferral: Tattoo/Piercing 6-12 mo; Malaria 3 mo; HIV/HBV/HCV Permanent" to "टैटू: 6-12 माह; मलेरिया: 3 माह; HIV/HBV/HCV: स्थायी"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Minimum Donor Hemoglobin", ">= 12.5 g/dL", "CuSO4 specific gravity = 1.053"),
                ReferenceRangeRow("Blood Bag Ratio", "14 mL anticoagulant / 100 mL blood", "49 mL for 350 mL bag; 63 mL for 450 mL bag"),
                ReferenceRangeRow("Collection Time Limit", "<= 10 minutes (< 8 min for Platelets)", "Prolonged bleed activates clotting")
            ),
            hyEn = listOf("Specific Gravity of Copper Sulfate solution for Hb >= 12.5 g/dL donor screening is 1.053 (drop SINKS if pass).", "Donation interval in India (NBTC): 3 months for males, 4 months for females.", "16-Gauge needle is used for blood collection to prevent shear hemolysis."),
            hyHi = listOf("12.5 g/dL हीमोग्लोबिन जांच हेतु कॉपर सल्फेट का विशिष्ट गुरुत्व 1.053 होता है।", "रक्तदान अंतराल पुरुषों के लिए 3 माह व महिलाओं के लिए 4 माह है।"),
            revEn = listOf("49 mL CPDA-1 for 350 mL blood; 63 mL CPDA-1 for 450 mL blood.", "Most common donor reaction = Vasovagal syncope (raise legs, loosen clothing)."),
            revHi = listOf("सबसे सामान्य दाता प्रतिक्रिया वैसोवेगल सिंकोप (चक्कर आना) है।")
        ),
        quickChapter(
            id = "bb_anticoagulants_storage",
            subjectId = "blood_banking",
            unitName = "Unit 2: Donor Screening & Blood Collection",
            order = 4,
            titleEn = "Blood Bank Anticoagulants, Preservatives & Storage Lesions",
            titleHi = "ब्लड बैंक एंटीकोगुलेंट, परिरक्षक एवं स्टोरेज लीजन",
            summaryEn = "Role of Citrate (chelates Ca2+), Phosphate (pH buffer), Dextrose (ATP nutrition), Adenine (ATP synthesis), and Additive Solutions (SAGM / Adsol — 42 days); Shelf lives of ACD (21 d), CPD (21 d), CPDA-1 (35 d), SAGM PRBC (42 d); and biochemical Storage Lesions (high K+, low pH, low 2,3-DPG, low ATP).",
            summaryHi = "सिट्रेट, फॉस्फेट, डेक्सट्रोज, एडेनिन व SAGM की भूमिका; शेल्फ लाइफ (CPD 21 दिन, CPDA-1 35 दिन, SAGM 42 दिन) तथा स्टोरेज लीजन (K+ बढ़ना, pH व 2,3-DPG घटना)।",
            principleEn = "Adenine replenishes RBC ATP levels extending shelf life from 21 days (CPD) to 35 days (CPDA-1). Additive SAGM (Saline, Adenine, Glucose, Mannitol) extends PRBC shelf life to 42 days at 2-6 C.",
            principleHi = "एडेनिन ATP बढ़ाकर शेल्फ लाइफ 21 दिन (CPD) से 35 दिन (CPDA-1) और SAGM इसे 42 दिन कर देता है।",
            procedureEn = "Store Whole Blood & PRBC strictly at +2 C to +6 C in monitored Blood Bank Refrigerators with continuous chart recorder and power backup; maintain >= 75% 24-hour post-transfusion RBC survival.",
            procedureHi = "संपूर्ण रक्त व PRBC को +2 से +6 C पर तापमान रिकॉर्डर युक्त ब्लड बैंक रेफ्रिजरेटर में संग्रहीत करें।",
            topicPairs = listOf(
                Triple("Preservative Constituents & Shelf Lives", "परिरक्षक घटक एवं संग्रहण अवधि (Shelf Life)", listOf("CPD / ACD = 21 days | CPDA-1 = 35 days | SAGM = 42 days" to "CPD: 21 दिन | CPDA-1: 35 दिन | SAGM: 42 दिन", "Mannitol in SAGM reduces RBC hemolysis during 42-day storage" to "SAGM में मैनिटोल हीमोलिसिस कम करता है")),
                Triple("Biochemical Storage Lesions", "रक्त संग्रहण के दौरान परिवर्तन (स्टोरेज लीजन)", listOf("INCREASES: Plasma Potassium (K+), Lactate, Ammonia, Free Hb" to "बढ़ता है: पोटैशियम (K+), लैक्टेट, अमोनिया, फ्री Hb", "DECREASES: pH, ATP, 2,3-DPG (Left shift of O2 curve), Glucose" to "घटता है: pH, ATP, 2,3-DPG, ग्लूकोज"))
            ),
            headers = listOf("Preservative", "Storage Temp", "Shelf Life"),
            rows = listOf(
                ComparisonTableRow("ACD / CPD", "2 - 6 C", "21 days"),
                ComparisonTableRow("CPDA-1", "2 - 6 C", "35 days"),
                ComparisonTableRow("CPD + SAGM (PRBC)", "2 - 6 C", "42 days"),
                ComparisonTableRow("Frozen RBC (40% Glycerol)", "-80 C", "10 years")
            ),
            hyEn = listOf("CPDA-1 shelf life = 35 days; CPD + SAGM PRBC shelf life = 42 days at 2-6 C.", "During storage, Plasma Potassium (K+) INCREASES while pH, ATP, and 2,3-DPG DECREASE.", "Fresh blood (< 5-7 days old) is preferred for neonatal exchange transfusion to avoid hyperkalemia."),
            hyHi = listOf("CPDA-1 में रक्त 35 दिन और SAGM में PRBC 42 दिन (+2 से +6 C) सुरक्षित रहता है।", "संग्रहण के दौरान पोटैशियम (K+) बढ़ता है और pH व 2,3-DPG घटते हैं।"),
            revEn = listOf("SAGM = Saline, Adenine, Glucose, Mannitol.", "Loss of 2,3-DPG shifts O2-Hb dissociation curve to the LEFT (higher O2 affinity)."),
            revHi = listOf("SAGM का अर्थ सलाइन, एडेनिन, ग्लूकोज और मैनिटोल है।")
        ),
        quickChapter(
            id = "bb_components_apheresis",
            subjectId = "blood_banking",
            unitName = "Unit 3: Blood Components & TTI Screening",
            order = 5,
            titleEn = "Blood Component Preparation, Storage Temperatures & Apheresis",
            titleHi = "रक्त घटक (कंपोनेंट) निर्माण, संग्रहण तापमान एवं एफेरिसिस",
            summaryEn = "Differential centrifugation in Refrigerated Centrifuge (Light spin vs Heavy spin) producing PRBC, Random Donor Platelets (RDP), Fresh Frozen Plasma (FFP), Cryoprecipitate (Factor VIII, Fibrinogen, vWF, FXIII), Leukodepleted RBC, Irradiated blood (prevents TA-GVHD), and Single Donor Platelets (SDP) by Apheresis.",
            summaryHi = "रेफ्रिजरेटेड सेंट्रीफ्यूज द्वारा PRBC, प्लेटलेट्स (RDP), FFP, क्रायोप्रेसिपिटेट (फैक्टर VIII, फाइब्रिनोजेन) निर्माण, संग्रहण तापमान तथा एफेरिसिस (SDP)।",
            principleEn = "Light spin (~2000g, 3 min) yields Platelet-Rich Plasma (PRP) + PRBC; Heavy spin (~5000g, 5 min) pellets Platelets from PRP leaving Plasma (frozen within 6-8 hours to make FFP).",
            principleHi = "हल्के स्पिन से PRP व PRBC और भारी स्पिन से प्लेटलेट्स व प्लाज्मा अलग होते हैं; 6-8 घंटे में जमाने पर FFP बनता है।",
            procedureEn = "Store PRBC at 2-6 C, Platelets at 20-24 C with continuous horizontal agitation (NEVER refrigerate platelets!), FFP & Cryoprecipitate at <= -30 C (1 year). Thaw FFP in 30-37 C water bath and infuse within 24 hr.",
            procedureHi = "PRBC को 2-6 C, प्लेटलेट्स को 20-24 C (लगातार हिलाते हुए — फ्रिज में नहीं!), तथा FFP/क्रायो को -30 C से नीचे रखें।",
            topicPairs = listOf(
                Triple("Component Temperatures & Shelf Lives", "रक्त घटकों का तापमान एवं अवधि", listOf("Platelets (RDP/SDP): 20-24 C on agitator for 5 days" to "प्लेटलेट्स: 20-24 C (एजिटेटर पर) 5 दिन", "FFP & Cryoprecipitate: <= -30 C for 1 year" to "FFP व क्रायोप्रेसिपिटेट: -30 C से नीचे 1 वर्ष")),
                Triple("Cryoprecipitate, Irradiation & Apheresis", "क्रायोप्रेसिपिटेट, इरेडिएशन एवं एफेरिसिस", listOf("Cryoprecipitate: Thaw FFP at 4 C -> rich in Factor VIII (>=80 IU) & Fibrinogen" to "क्रायोप्रेसिपिटेट: फैक्टर VIII व फाइब्रिनोजेन से समृद्ध", "Gamma Irradiation (25 Gy) prevents TA-GVHD; 1 SDP = 6-8 RDPs" to "गामा इरेडिएशन TA-GVHD रोकता है; 1 SDP = 6-8 RDP"))
            ),
            headers = listOf("Blood Component", "Storage Temperature", "Shelf Life & Key Content"),
            rows = listOf(
                ComparisonTableRow("PRBC (SAGM)", "2 - 6 C", "42 days (Hct 55-65%)"),
                ComparisonTableRow("Platelets (RDP / SDP)", "20 - 24 C (Agitation)", "5 days (pH >= 6.0; 1 unit raises Plt ~5-10k)"),
                ComparisonTableRow("FFP (Frozen < 6-8 hr)", "<= -30 C (or -18 C)", "1 year (All coagulation factors incl. V & VIII)"),
                ComparisonTableRow("Cryoprecipitate", "<= -30 C", "1 year (Factor VIII, vWF, Fibrinogen, FXIII)")
            ),
            hyEn = listOf("Platelets are stored at 20-24 C with continuous gentle agitation for 5 days (NEVER refrigerate).", "Cryoprecipitate is prepared by slow thawing of FFP at 4 C and is rich in Factor VIII, Fibrinogen, vWF & Factor XIII.", "Gamma irradiation (25 Gy) of cellular blood products prevents Transfusion-Associated GVHD."),
            hyHi = listOf("प्लेटलेट्स को 20-24 C पर लगातार हिलाते हुए 5 दिन रखा जाता है (कभी फ्रिज में न रखें)।", "क्रायोप्रेसिपिटेट में फैक्टर VIII, फाइब्रिनोजेन व vWF प्रचुर मात्रा में होते हैं।"),
            revEn = listOf("1 unit PRBC increases adult Hemoglobin by ~1 g/dL (Hct by ~3%).", "1 unit SDP (Apheresis) contains >= 3.0 x 10^11 platelets (~6-8 RDPs)."),
            revHi = listOf("1 यूनिट PRBC वयस्क में लगभग 1 g/dL हीमोग्लोबिन बढ़ाता है।")
        ),
        quickChapter(
            id = "bb_tti_screening",
            subjectId = "blood_banking",
            unitName = "Unit 3: Blood Components & TTI Screening",
            order = 6,
            titleEn = "Mandatory Transfusion-Transmitted Infections (TTI) Screening",
            titleHi = "अनिवार्य ट्रांसफ्यूजन-ट्रांसमिटेड संक्रमण (TTI) स्क्रीनिंग",
            summaryEn = "5 mandatory TTI screening tests in India (Drugs & Cosmetics Act / NBTC): HIV 1 & 2, Hepatitis B (HBsAg), Hepatitis C (Anti-HCV), Syphilis (VDRL/RPR/TPHA), and Malaria (Smear/Rapid Antigen), plus 4th Gen ELISA (Ag+Ab), CLIA, Nucleic Acid Testing (NAT — narrows window period), and reactive unit quarantine/discard.",
            summaryHi = "भारत में 5 अनिवार्य TTI जांचें: HIV 1&2, हेपेटाइटिस B (HBsAg), हेपेटाइटिस C (Anti-HCV), सिफलिस व मलेरिया; साथ ही 4th Gen ELISA व NAT परीक्षण।",
            principleEn = "4th-generation HIV ELISA detects both p24 Antigen and Anti-HIV 1/2 Antibodies, cutting the window period to ~14-21 days; Individual Donor NAT (ID-NAT) detects viral RNA/DNA in just 3-10 days.",
            principleHi = "4th जनरेशन ELISA (p24 + एंटीबॉडी) और NAT (न्यूक्लिक एसिड टेस्टिंग) विंडो पीरियड को अत्यधिक कम कर सुरक्षित रक्त सुनिश्चित करते हैं।",
            procedureEn = "Quarantine all newly collected units until all 5 TTI tests are reported NON-REACTIVE. Any initially reactive bag must be segregated, autoclaved, and discarded in Yellow BMW bag (NEVER re-entered into inventory).",
            procedureHi = "पांचों TTI जांचें नॉन-रिएक्टिव आने तक रक्त को क्वारंटाइन रखें। रिएक्टिव बैग को ऑटोक्लेव कर पीले BMW बैग में नष्ट करें।",
            topicPairs = listOf(
                Triple("5 Mandatory Indian TTI Tests", "भारत में 5 अनिवार्य TTI परीक्षण", listOf("HIV 1 & 2, HBsAg (HBV), Anti-HCV, Syphilis, Malaria" to "HIV 1&2, HBsAg, Anti-HCV, सिफलिस एवं मलेरिया", "Drugs & Cosmetics Rules mandate 100% unit testing before release" to "जारी करने से पहले 100% यूनिट की जांच अनिवार्य")),
                Triple("Window Period & NAT Testing", "विंडो पीरियड एवं NAT परीक्षण", listOf("NAT detects HIV RNA, HCV RNA & HBV DNA directly" to "NAT सीधे वायरल RNA/DNA की पहचान करता है", "Window period drops drastically: HCV ~60 d (ELISA) -> ~5-7 d (NAT)" to "NAT से HCV/HIV का विंडो पीरियड कुछ दिनों का रह जाता है"))
            ),
            hyEn = listOf("Five mandatory TTI tests for every donated blood unit in India: HIV 1&2, HBsAg, Anti-HCV, Syphilis, Malaria.", "NAT (Nucleic Acid Testing) dramatically reduces the serological Window Period for HIV, HBV, and HCV.", "TTI-reactive blood bags are autoclaved and disposed of in the Yellow biomedical waste bag."),
            hyHi = listOf("भारत में हर रक्त यूनिट के लिए 5 अनिवार्य TTI जांच: HIV, HBsAg, HCV, सिफलिस व मलेरिया।", "NAT टेस्टिंग से विंडो पीरियड काफी कम हो जाता है।"),
            revEn = listOf("Blood banks use high-sensitivity ELISA/CLIA assays (NACO Strategy I for blood safety).", "Never issue untested blood except under documented life-threatening emergency physician sign-off."),
            revHi = listOf("रक्त सुरक्षा के लिए उच्च संवेदनशीलता वाले ELISA/CLIA टेस्ट उपयोग होते हैं।")
        ),
        quickChapter(
            id = "bb_coombs_crossmatching",
            subjectId = "blood_banking",
            unitName = "Unit 4: Compatibility Testing & Hemolytic Disease",
            order = 7,
            titleEn = "Antiglobulin (Coombs) Test (DAT/IAT) & Compatibility Crossmatching",
            titleHi = "एंटीग्लोबुलिन (कूम्ब्स) परीक्षण (DAT/IAT) एवं क्रॉसमैचिंग",
            summaryEn = "Direct Antiglobulin Test (DAT — detects in vivo RBC sensitization in HDN, AIHA, HTR) vs Indirect Antiglobulin Test (IAT — detects free IgG antibodies in serum in Crossmatch, Antibody screen, Du test), Major vs Minor Crossmatch, 3-phase tube crossmatch (Saline RT -> Albumin/LISS 37 C -> AHG), and Column Agglutination Technology (Gel Card).",
            summaryHi = "डायरेक्ट कूम्ब्स (DAT — शरीर के अंदर कोटेड RBC) बनाम इनडायरेक्ट कूम्ब्स (IAT — सीरम में फ्री एंटीबॉडी), मेजर व माइनर क्रॉसमैच तथा जेल कार्ड तकनीक।",
            principleEn = "AHG (Anti-Human Globulin / Coombs serum) bridges incomplete IgG antibodies or C3d bound to RBCs, producing visible agglutination. Major Crossmatch tests Donor RBCs + Patient Serum (PS-DR).",
            principleHi = "AHG (कूम्ब्स सीरम) RBC पर जुड़े IgG एंटीबॉडी को आपस में जोड़कर एग्लूटिनेशन दिखाता है। मेजर क्रॉसमैच में दाता के RBC + रोगी का सीरम मिलाते हैं।",
            procedureEn = "Major Crossmatch: 2 drops Patient Serum + 1 drop 3-5% washed Donor RBCs -> Immediate Spin (IgM ABO) -> 37 C incubation in LISS/Albumin -> Wash 3x in saline -> Add AHG -> Spin & read (add Coombs Check Cells to all negative tubes!).",
            procedureHi = "मेजर क्रॉसमैच (रोगी सीरम + दाता RBC): इमीडिएट स्पिन -> 37 C इनक्यूबेशन -> 3 बार सलाइन वाश -> AHG डालकर पढ़ें (निगेटिव में चेक सेल डालें)।",
            topicPairs = listOf(
                Triple("DAT vs IAT (Coombs Test)", "डायरेक्ट (DAT) बनाम इनडायरेक्ट (IAT) कूम्ब्स", listOf("DAT = In VIVO sensitization (HDN, AIHA, Transfusion reaction)" to "DAT = शरीर के अंदर कोटेड RBC (HDN, AIHA, HTR)", "IAT = In VITRO serum IgG (Crossmatch, Ab Screening, Weak D)" to "IAT = सीरम में फ्री IgG (क्रॉसमैच, Weak D)")),
                Triple("Major/Minor Crossmatch & Gel Card", "मेजर/माइनर क्रॉसमैच एवं जेल कार्ड", listOf("Major Crossmatch = Donor RBC + Patient Serum (Most critical)" to "मेजर क्रॉसमैच = दाता RBC + रोगी सीरम", "Check Cells (IgG-coated RBCs) validate negative AHG tube tests" to "चेक सेल्स निगेटिव AHG टेस्ट की वैधता सुनिश्चित करते हैं"))
            ),
            flowchartSteps = listOf("Patient Serum + Donor RBCs", "Immediate Spin (Detects ABO IgM)", "37 C LISS/Albumin Incubation", "Wash RBCs 3x in Normal Saline", "Add Polyspecific AHG (Coombs)", "No Agglutination + Check Cell(+) = COMPATIBLE"),
            hyEn = listOf("Major Crossmatch = Donor RBCs + Recipient (Patient) Serum (remember 'PS-DR').", "DAT detects in-vivo bound IgG/C3d (HDN, AIHA, HTR); IAT detects free IgG in serum.", "Failure to wash RBCs 3x before adding AHG causes FALSE NEGATIVE Coombs test (residual plasma IgG neutralizes AHG)."),
            hyHi = listOf("मेजर क्रॉसमैच = रोगी का सीरम + दाता के RBC।", "AHG डालने से पहले 3 बार वाश न करने पर फॉल्स निगेटिव रिपोर्ट आती है।"),
            revEn = listOf("Column Agglutination (Gel Card) eliminates manual washing & improves standardization.", "LISS (Low Ionic Strength Solution) reduces 37 C incubation time to 10-15 min."),
            revHi = listOf("जेल कार्ड तकनीक में मैनुअल वाशिंग की आवश्यकता नहीं होती।")
        ),
        quickChapter(
            id = "bb_hdn_erythroblastosis",
            subjectId = "blood_banking",
            unitName = "Unit 4: Compatibility Testing & Hemolytic Disease",
            order = 8,
            titleEn = "Hemolytic Disease of Fetus & Newborn (HDFN) & RhIG Prophylaxis",
            titleHi = "नवजात का हीमोलिटिक रोग (HDFN) एवं RhIG (Anti-D) रोकथाम",
            summaryEn = "Pathophysiology of Rh HDFN (Rh- mother + Rh+ fetus, 2nd pregnancy severe) vs ABO HDFN (Group O mother + A/B fetus, 1st pregnancy possible, milder), Maternal IAT titer, Kleihauer-Betke acid elution test (fetal-maternal hemorrhage), Anti-D Immunoglobulin (RhIG 300 ug at 28 wks & within 72 hr of delivery), and Exchange Transfusion blood selection.",
            summaryHi = "Rh HDFN (Rh- माँ + Rh+ शिशु) बनाम ABO HDFN (O माँ + A/B शिशु), क्लेहाउर-बेटके टेस्ट, Anti-D (300 ug, 72 घंटे में) एवं एक्सचेंज ट्रांसफ्यूजन।",
            principleEn = "Maternal IgG Anti-D crosses placenta and coats fetal Rh+ RBCs -> positive cord blood DAT, hemolysis, hyperbilirubinemia (kernicterus risk). One 300 ug vial of RhIG neutralizes 30 mL fetal whole blood (15 mL packed RBCs).",
            principleHi = "माँ का IgG Anti-D प्लेसेंटा पार कर शिशु के RBC तोड़ता है। 300 ug RhIG (72 घंटे में) 30 mL भ्रूण रक्त को निष्क्रिय करता है।",
            procedureEn = "Test cord blood for ABO, Rh, DAT, Hb & Bilirubin. For Rh HDFN exchange transfusion, select fresh (<5-7 days), CMV-negative, irradiated, Group O Rh-negative (or baby's ABO Rh-negative) PRBC crossmatched with MOTHER'S serum.",
            procedureHi = "कॉर्ड ब्लड में ABO, Rh, DAT व बिलीरुबिन जांचें। Rh HDFN एक्सचेंज ट्रांसफ्यूजन में माँ के सीरम से क्रॉसमैच ताजा Rh-निगेटिव रक्त दें।",
            topicPairs = listOf(
                Triple("Rh HDFN vs ABO HDFN", "Rh HDFN बनाम ABO HDFN", listOf("Rh HDFN: Severe, 2nd+ pregnancy, Strong DAT+, Preventable by RhIG" to "Rh HDFN: गंभीर, दूसरी गर्भावस्था, मजबूत DAT+, RhIG से रोकथाम", "ABO HDFN: Milder, occurs in 1st pregnancy, Group O mother, Spherocytes+" to "ABO HDFN: हल्का, पहली गर्भावस्था में संभव, स्फेरोसाइट्स")),
                Triple("RhIG Prophylaxis & Kleihauer-Betke Test", "RhIG रोकथाम एवं क्लेहाउर-बेटके परीक्षण", listOf("RhIG 300 ug IM at 28 weeks & within 72 hours of Rh+ delivery" to "28 सप्ताह व प्रसव के 72 घंटे के भीतर 300 ug Anti-D", "Kleihauer-Betke test: Fetal HbF resists acid elution (stays pink)" to "क्लेहाउर-बेटके: भ्रूण के HbF सेल अम्ल में गुलाबी रहते हैं"))
            ),
            hyEn = listOf("RhIG (Anti-D 300 ug) must be given to unsensitized Rh-negative mothers within 72 hours of delivering an Rh-positive baby.", "Kleihauer-Betke acid elution test quantifies fetal RBCs (HbF pink) in maternal circulation to calculate extra RhIG dose.", "Blood for neonatal exchange transfusion MUST be crossmatched against MOTHER'S serum."),
            hyHi = listOf("Rh-निगेटिव माँ को प्रसव के 72 घंटे के भीतर 300 ug Anti-D (RhIG) दिया जाता है।", "क्लेहाउर-बेटके टेस्ट माँ के रक्त में भ्रूण के HbF RBC की मात्रा मापता है।"),
            revEn = listOf("1 vial (300 ug) RhIG covers 30 mL fetal whole blood (15 mL fetal RBCs).", "ABO HDFN occurs almost exclusively in Group O mothers with Group A or B infants."),
            revHi = listOf("300 ug RhIG का एक डोज 30 mL भ्रूण रक्त को निष्क्रिय करता है।")
        ),
        quickChapter(
            id = "bb_transfusion_reactions",
            subjectId = "blood_banking",
            unitName = "Unit 5: Transfusion Reactions & Quality",
            order = 9,
            titleEn = "Adverse Transfusion Reactions & Laboratory Investigation Workup",
            titleHi = "रक्त आधान प्रतिक्रियाएं (Transfusion Reactions) एवं प्रयोगशाला जांच",
            summaryEn = "Immediate Immune reactions (Acute Hemolytic — ABO clerical error, FNHTR, Allergic/Anaphylactic — IgA deficiency, TRALI — leading fatality), Immediate Non-immune (Bacterial contamination — Yersinia/Pseudomonas, TACO), Delayed reactions (DHTR, TA-GVHD, Iron overload), and Mandatory step-by-step Transfusion Reaction Workup.",
            summaryHi = "तीव्र हीमोलिटिक रिएक्शन (ABO त्रुटि), FNHTR, एलर्जिक, TRALI, TACO, बैक्टीरियल संदूषण तथा ट्रांसफ्यूजन रिएक्शन की अनिवार्य प्रयोगशाला जांच।",
            principleEn = "Most fatal Acute Hemolytic Transfusion Reactions (AHTR) result from CLERICAL/IDENTIFICATION errors causing ABO incompatibility -> IgM complement-mediated intravascular hemolysis (hemoglobinemia, hemoglobinuria, DIC, shock).",
            principleHi = "अधिकांश घातक तीव्र हीमोलिटिक रिएक्शन क्लैरिकल/पहचान त्रुटि (गलत ABO बैग) से होते हैं, जिससे इंट्रावैस्कुलर हीमोलिसिस व DIC होता है।",
            procedureEn = "STOP transfusion immediately -> Keep IV line open with Normal Saline -> Check clerical paperwork -> Send blood bag + post-transfusion EDTA/clot sample + urine to Blood Bank -> Visual hemolysis check, repeat ABO/Rh, Post-transfusion DAT, repeat crossmatch, and blood culture.",
            procedureHi = "तुरंत आधान रोकें -> नॉर्मल सलाइन चलाएं -> लेबल/कागजात जांचें -> बैग, पोस्ट-ट्रांसफ्यूजन सैंपल व मूत्र ब्लड बैंक भेजें -> हीमोलिसिस, ABO व DAT दोहराएं।",
            topicPairs = listOf(
                Triple("Major Transfusion Reactions", "प्रमुख रक्त आधान प्रतिक्रियाएं", listOf("AHTR (ABO clerical error): Intravascular hemolysis, Hemoglobinuria" to "AHTR (ABO त्रुटि): इंट्रावैस्कुलर हीमोलिसिस", "FNHTR (Cytokines/Leukocytes -> Prevent by Leukodepletion); TRALI (Anti-HLA)" to "FNHTR (ल्यूकोडिप्लीशन से रोकें); TRALI (फेफड़ों में एडीमा)")),
                Triple("Laboratory Reaction Workup Protocol", "प्रयोगशाला जांच प्रोटोकॉल", listOf("1. Clerical Check | 2. Visual Pink Plasma | 3. Post-transfusion DAT" to "1. क्लैरिकल जांच | 2. गुलाबी प्लाज्मा | 3. पोस्ट-DAT", "4. Repeat ABO/Rh & Crossmatch (Pre + Post) | 5. Bag Culture" to "4. ABO/क्रॉसमैच दोहराना | 5. बैग कल्चर"))
            ),
            hyEn = listOf("Most common cause of fatal Acute Hemolytic Transfusion Reaction is CLERICAL (patient/sample misidentification) error.", "First step in ANY suspected transfusion reaction: STOP the transfusion immediately and keep vein open with Normal Saline.", "Leukodepleted PRBC prevents FNHTR, CMV transmission, and HLA alloimmunization."),
            hyHi = listOf("घातक तीव्र हीमोलिटिक रिएक्शन का सबसे सामान्य कारण क्लैरिकल (पहचान) त्रुटि है।", "किसी भी रिएक्शन में पहला कदम तुरंत ट्रांसफ्यूजन रोकना है।"),
            revEn = listOf("IgA-deficient patients suffer severe anaphylaxis -> give Washed RBCs or IgA-deficient plasma.", "Yersinia enterocolitica grows at 4 C and causes cold-stored RBC septic reactions."),
            revHi = listOf("यर्सिनिया एंटरोकोलिटिका 4 C पर भी संग्रहीत रक्त में बढ़ सकता है।")
        ),
        quickChapter(
            id = "bb_qc_regulations_coldchain",
            subjectId = "blood_banking",
            unitName = "Unit 5: Transfusion Reactions & Quality",
            order = 10,
            titleEn = "Blood Bank Quality Control, Cold Chain, Records & NBTC Standards",
            titleHi = "ब्लड बैंक क्वालिटी कंट्रोल, कोल्ड चेन, रिकॉर्ड एवं NBTC मानक",
            summaryEn = "Daily QC of Blood Grouping Reagents (Avidity, Titer, Specificity, Potency), Component QC (1% or 4 units/month: PRBC Hct, Platelet count & pH >= 6.0, FFP Factor VIII >= 70%), Cold Chain monitoring (Blood bank fridge 2-6 C, Deep freezer -30/-80 C, Platelet incubator 20-24 C), Issue & Return 30-minute rule, and CDSCO/NBTC mandatory 5-year record retention.",
            summaryHi = "एंटीसीरा QC (एविडिटी, टाइटर), कंपोनेंट QC (1% या 4 यूनिट/माह), कोल्ड चेन निगरानी, 30-मिनट वापसी नियम एवं CDSCO/NBTC रिकॉर्ड संधारण।",
            principleEn = "Reagent QC ensures antisera react strongly (3+/4+) with positive controls and show ZERO reaction with negative controls. Blood returned unrefrigerated > 30 minutes (or core temp > 10 C) CANNOT be reissued.",
            principleHi = "एंटीसीरा QC में पॉजिटिव व निगेटिव कंट्रोल की दैनिक जांच होती है। 30 मिनट से अधिक फ्रिज से बाहर रहा रक्त पुनः जारी नहीं किया जा सकता।",
            procedureEn = "Log equipment temperatures every 4-8 hours (plus continuous digital/chart recorder), calibrate blood bank centrifuges for optimal platelet yield, and test >= 1% of monthly components for sterility and yield.",
            procedureHi = "हर 4-8 घंटे में तापमान दर्ज करें, सेंट्रीफ्यूज कैलिब्रेट करें तथा प्रति माह 1% घटकों का QC परीक्षण करें।",
            topicPairs = listOf(
                Triple("Reagent & Component QC Parameters", "अभिकर्मक एवं घटक QC मानदंड", listOf("Antisera QC: Daily Specificity, Avidity (<10-15 sec), Titer" to "एंटीसीरा QC: दैनिक विशिष्टता व एविडिटी जांच", "Component QC (1% or 4 units/mo): RDP >= 4.5x10^10, pH >= 6.0" to "घटक QC (1% या 4 यूनिट/माह): प्लेटलेट pH >= 6.0")),
                Triple("Cold Chain, 30-Min Rule & Records", "कोल्ड चेन, 30-मिनट नियम एवं रिकॉर्ड", listOf("30-Minute Rule: Do NOT reissue PRBC kept outside 2-6 C > 30 min" to "30-मिनट नियम: 30 मिनट से अधिक बाहर रहा रक्त पुनः उपयोग न करें", "CDSCO/NBTC: Retain blood bank registers & TTI records >= 5 years" to "CDSCO/NBTC के अनुसार कम से कम 5 वर्ष रिकॉर्ड सुरक्षित रखें"))
            ),
            hyEn = listOf("30-Minute Rule: Whole blood/PRBC kept out of 2-6 C storage for >30 minutes (temp >10 C) must NOT be reissued.", "Platelet QC requires pH >= 6.0 at expiry and sterility testing on 1% of units.", "Blood banks in India are licensed and regulated under Drugs & Cosmetics Act (CDSCO) & NBTC guidelines."),
            hyHi = listOf("30 मिनट से अधिक 2-6 C से बाहर रहा रक्त पुनः जारी नहीं किया जाता।", "भारत में ब्लड बैंक ड्रग्स एंड कॉस्मेटिक्स एक्ट (CDSCO) व NBTC के अंतर्गत विनियमित होते हैं।"),
            revEn = listOf("Whole blood/PRBC transport temperature = 2 C to 10 C (insulated box with gel packs).", "Start blood transfusion within 30 min of issue and complete within 4 hours."),
            revHi = listOf("रक्त जारी होने के 30 मिनट में चढ़ाना शुरू करें और 4 घंटे में पूर्ण करें।")
        )
    )
}
