package com.example.data.curriculum

import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope

/**
 * Complete expanded syllabus for:
 * 1. Clinical Biochemistry (ALL 28 chapters explicitly required)
 * 2. Hematology (16 comprehensive chapters)
 */
object SyllabusBiochemAndHemeData {

    val clinicalBiochemistryChapters: List<SyllabusChapter> = listOf(
        masterChapter(
            id = "biochem_intro",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 1: Fundamentals",
            orderIndex = 1,
            titleEn = "Introduction to Clinical Biochemistry",
            titleHi = "क्लिनिकल बायोकेमिस्ट्री का परिचय",
            summaryEn = "Scope of clinical biochemistry in diagnosis, prognosis, screening, and therapy monitoring; SI units, metric conversions, molarity, normality, percentage solutions, and pH/buffers.",
            summaryHi = "रोग निदान, पूर्वानुमान, स्क्रीनिंग और उपचार निगरानी में क्लिनिकल बायोकेमिस्ट्री की भूमिका; SI मात्रक, मोलैरिटी, नॉर्मैलिटी, प्रतिशत विलयन और pH/बफर।",
            principleEn = "Henderson-Hasselbalch Equation: pH = pKa + log([A-]/[HA]). Molarity (M) = moles of solute per liter of solution; Normality (N) = gram equivalents per liter.",
            principleHi = "हेंडरसन-हैसलबैच समीकरण: pH = pKa + log([A-]/[HA])। मोलैरिटी = प्रति लीटर विलयन में विलेय के मोल।",
            procedureEn = "1. Calculate required solute mass using Molecular Weight / Equivalent Weight.\n2. Dissolve in distilled water in a volumetric flask and make up to the mark.\n3. Verify solution pH using calibrated pH meter.",
            procedureHi = "1. अणुभार या तुल्यांकी भार से विलेय की मात्रा निकालें।\n2. वॉल्यूमेट्रिक फ्लास्क में आसुत जल के साथ घोलें।\n3. कैलिब्रेटेड pH मीटर से pH जांचें।",
            topics = listOf(
                topicNode("biochem_intro_t1", "Role & Scope in Clinical Diagnosis", "क्लिनिकल निदान में भूमिका", "Routine, STAT, and specialized biochemical panels.", "रूटीन, STAT और विशेष बायोकेमिकल पैनल।", listOf("Screening vs Confirmatory Assays" to "स्क्रीनिंग बनाम पुष्टिकरण जांच", "SI Units & Conversion Factors" to "SI मात्रक और रूपांतरण")),
                topicNode("biochem_intro_t2", "Solutions, Buffers & pH", "विलयन, बफर एवं pH", "Molar, normal, molal, w/v, v/v solutions and physiological buffers.", "मोलर, नॉर्मल, w/v विलयन और फिजियोलॉजिकल बफर।", listOf("Bicarbonate, Phosphate & Protein Buffers" to "बाइकार्बोनेट, फॉस्फेट एवं प्रोटीन बफर", "Dilution Formula C1V1 = C2V2" to "तनुकरण सूत्र C1V1 = C2V2"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Physiological Blood pH", "7.35 - 7.45 (Adults)", "Maintained primarily by HCO3-/H2CO3 buffer (20:1 ratio)"),
                ReferenceRangeRow("Serum Osmolality", "275 - 295 mOsm/kg", "2xNa + Glucose/18 + BUN/2.8")
            ),
            tableHeaders = listOf("Concentration Term", "Formula", "Lab Example"),
            tableRows = listOf(
                ComparisonTableRow("Molarity (M)", "Weight(g) / (MW x Vol in L)", "1M NaCl = 58.5 g/L"),
                ComparisonTableRow("Normality (N)", "Weight(g) / (Eq Wt x Vol in L)", "1N H2SO4 = 49 g/L (0.5M)"),
                ComparisonTableRow("Percentage (w/v)", "g of solute per 100 mL", "0.9% NaCl = Normal Saline")
            ),
            flowchartSteps = listOf("Clinical Request", "Reagent & Buffer Preparation", "Calibration", "Analytical Measurement", "Clinical Interpretation"),
            highYieldPointsEn = listOf(
                "0.9% w/v NaCl (Normal Saline) is isotonic with human plasma (0.154 M).",
                "For H2SO4 (dibasic acid), Normality = 2 x Molarity.",
                "Normal ratio of Bicarbonate (HCO3-) to Carbonic acid (H2CO3) at pH 7.4 is 20:1."
            ),
            highYieldPointsHi = listOf(
                "0.9% w/v NaCl (नॉर्मल सेलाइन) मानव प्लाज्मा के समपरासरी (Isotonic) होता है।",
                "pH 7.4 पर बाइकार्बोनेट और कार्बोनिक एसिड का सामान्य अनुपात 20:1 होता है।"
            ),
            revisionNotesEn = listOf("SI unit of substance amount: Mole; Volume: Liter.", "pH = -log[H+]; lower pH means higher acidity."),
            revisionNotesHi = listOf("पदार्थ की मात्रा का SI मात्रक मोल है।", "कम pH अधिक अम्लता को दर्शाता है।"),
            chapterMcqs = listOf(
                chapterMcq("mcq_biochem_intro_1", "clinical_biochemistry", "biochem_intro", "What is the physiological ratio of HCO3- to H2CO3 in blood at pH 7.4?", "pH 7.4 पर रक्त में HCO3- और H2CO3 का सामान्य अनुपात क्या है?", listOf("10:1", "20:1", "1:20", "40:1"), correctIndex = 1, expEn = "Blood pH 7.4 is maintained by a 20:1 ratio of bicarbonate to dissolved CO2/carbonic acid (pKa 6.1 + log 20 = 7.4).")
            )
        ),
        masterChapter(
            id = "biochem_lab_org",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 1: Fundamentals",
            orderIndex = 2,
            titleEn = "Laboratory Organization",
            titleHi = "प्रयोगशाला संगठन एवं प्रबंधन",
            summaryEn = "Layout and sections of a clinical biochemistry lab (reception, phlebotomy, analytical, STAT, washing, reagent store), workflow management, LIS integration, turnaround time (TAT), and staff roles.",
            summaryHi = "क्लिनिकल बायोकेमिस्ट्री लैब के अनुभाग (रिसेप्शन, फ्लेबोटोमी, एनालिटिकल, STAT, स्टोर), कार्यप्रवाह, LIS, टर्नअराउंड टाइम (TAT) और स्टाफ की भूमिका।",
            principleEn = "Unidirectional specimen workflow prevents cross-contamination, sample mix-ups, and transcription errors while ensuring fast TAT for STAT/ICU requests.",
            principleHi = "एकदिशात्मक सैंपल वर्कफ्लो क्रॉस-कंटैमिनेशन, सैंपल मिक्स-अप और रिपोर्ट त्रुटियों को रोकता है।",
            procedureEn = "1. Register patient with 2 unique identifiers & barcode.\n2. Segregate STAT vs Routine samples.\n3. Route through accessioning -> centrifugation -> analyzer -> validation -> LIS release.",
            procedureHi = "1. दो यूनिक पहचान और बारकोड के साथ पंजीकरण करें।\n2. STAT और रूटीन सैंपल अलग करें।\n3. सेंट्रीफ्यूज -> एनालाइजर -> सत्यापन -> रिपोर्ट जारी करें।",
            topics = listOf(
                topicNode("biochem_lab_org_t1", "Laboratory Sections & Infrastructure", "प्रयोगशाला अनुभाग व संरचना", "Pre-analytical reception, analytical core, cold storage, and biomedical waste zones.", "प्री-एनालिटिकल रिसेप्शन, एनालिटिकल कोर और कोल्ड स्टोरेज।", listOf("STAT vs Routine Workbench" to "STAT बनाम रूटीन कार्यक्षेत्र", "Reagent Inventory (FIFO/FEFO)" to "रिएजेंट स्टॉक प्रबंधन (FEFO)")),
                topicNode("biochem_lab_org_t2", "Documentation, SOP & LIS", "दस्तावेजीकरण, SOP एवं LIS", "Standard Operating Procedures, maintenance logs, and critical value reporting.", "SOP, उपकरण लॉगबुक और क्रिटिकल वैल्यू रिपोर्टिंग।", listOf("Turnaround Time (TAT) Monitoring" to "टर्नअराउंड टाइम (TAT) निगरानी", "Chain of Custody & Record Retention" to "रिकॉर्ड रखरखाव नियम"))
            ),
            tableHeaders = listOf("Lab Zone", "Primary Activity", "Key Compliance"),
            tableRows = listOf(
                ComparisonTableRow("Phlebotomy", "Patient ID & blood draw", "2 patient identifiers + Order of Draw"),
                ComparisonTableRow("Core Analytical", "Auto-analyzer testing", "Daily IQC + Temperature logs"),
                ComparisonTableRow("Reagent Store", "Kit & chemical storage", "FEFO (First Expiry First Out), 2-8 C fridge")
            ),
            flowchartSteps = listOf("Test Requisition", "Barcode Accessioning", "Analytical Run", "Delta Check & Authorization", "LIS Report Dispatch"),
            highYieldPointsEn = listOf(
                "FEFO (First Expiry First Out) is the gold-standard inventory rule for biochemistry reagent kits.",
                "Always verify at least TWO unique patient identifiers (Full Name + UHID/DOB) before collection.",
                "STAT samples (ICU/Emergency) receive highest priority with target TAT typically <= 30-60 minutes."
            ),
            highYieldPointsHi = listOf(
                "बायोकेमिस्ट्री किट्स के लिए FEFO (पहले एक्सपायर होने वाला पहले उपयोग) नियम लागू होता है।",
                "सैंपल लेने से पहले कम से कम दो पहचान (नाम + UHID/जन्मतिथि) की पुष्टि अनिवार्य है।"
            ),
            revisionNotesEn = listOf("Lab phases: Pre-analytical, Analytical, Post-analytical.", "Critical values must be communicated immediately to clinician with read-back."),
            revisionNotesHi = listOf("लैब चरण: प्री-एनालिटिकल, एनालिटिकल, पोस्ट-एनालिटिकल।", "क्रिटिकल वैल्यू तुरंत डॉक्टर को सूचित करें।")
        ),
        masterChapter(
            id = "biochem_specimen_collection",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 1: Fundamentals",
            orderIndex = 3,
            titleEn = "Specimen Collection and Processing",
            titleHi = "सैंपल संग्रहण एवं प्रसंस्करण",
            summaryEn = "Venipuncture technique, CLSI Order of Draw, vacutainer additives (SST, Plain, Heparin, NaF-Oxalate, EDTA), serum vs plasma differences, hemolysis/lipemia/icterus interference, and sample rejection criteria.",
            summaryHi = "वेनिपंक्चर तकनीक, CLSI ऑर्डर ऑफ ड्रॉ, वैक्यूटेनर एडिटिव्स, सीरम बनाम प्लाज्मा, हीमोलाइसिस/लाइपेमिया/इक्टेरस हस्तक्षेप और सैंपल अस्वीकृति मानदंड।",
            principleEn = "Serum = Plasma minus Fibrinogen and clotting factors (obtained after clotting 20-30 min). Plasma requires an anticoagulant and retains fibrinogen.",
            principleHi = "सीरम = फाइब्रिनोजेन और क्लॉटिंग फैक्टर्स रहित प्लाज्मा। प्लाज्मा एंटीकोआगुलेंट ट्यूब से प्राप्त होता है।",
            procedureEn = "1. Apply tourniquet <= 1 minute (prolonged stasis causes hemoconcentration & false high K+/Ca2+/proteins).\n2. Clean median cubital vein with 70% isopropyl alcohol.\n3. Draw tubes in CLSI order and invert gently 5-8 times (never shake).\n4. Centrifuge at 3000 rpm (1500g) for 10 min.",
            procedureHi = "1. टूर्निकेट 1 मिनट से कम समय तक बांधें।\n2. 70% आइसोप्रोपाइल अल्कोहल से साफ करें।\n3. CLSI क्रम में रक्त लें और ट्यूब को धीरे से 5-8 बार उलटें-पलटें।\n4. 3000 rpm पर 10 मिनट सेंट्रीफ्यूज करें।",
            topics = listOf(
                topicNode("biochem_spec_t1", "Vacutainers & Order of Draw", "वैक्यूटेनर एवं ऑर्डर ऑफ ड्रॉ", "Color-coded tubes, additives, and inversion counts.", "रंग-कोडित ट्यूब्स और एडिटिव्स।", listOf("Grey Top (NaF + K-Oxalate)" to "ग्रे टॉप (ग्लूकोज/लैक्टेट)", "Red/Gold SST (Serum)" to "रेड/गोल्ड SST (LFT/KFT/Lipid)")),
                topicNode("biochem_spec_t2", "Pre-Analytical Interferences & Rejection", "प्री-एनालिटिकल हस्तक्षेप एवं अस्वीकृति", "Hemolysis, lipemia, icterus, glycolysis, and light sensitivity.", "हीमोलाइसिस, लाइपेमिया, इक्टेरस और प्रकाश संवेदनशीलता।", listOf("Hemolysis elevates K+, LDH, AST, ACP" to "हीमोलाइसिस से K+, LDH, AST बढ़ते हैं", "Light-sensitive: Bilirubin & Folate" to "प्रकाश संवेदनशील: बिलिरुबिन एवं फोलेट"))
            ),
            tableHeaders = listOf("Interference", "Visual Appearance", "Falsely Elevated / Affected"),
            tableRows = listOf(
                ComparisonTableRow("Hemolysis", "Pink / Red serum", "K+, LDH, AST, Iron, Mg2+, ACP"),
                ComparisonTableRow("Lipemia", "Milky / Turbid", "Pseudohyponatremia, Triglycerides, optical errors"),
                ComparisonTableRow("Icterus", "Dark Yellow / Green", "Interferes with Jaffe creatinine & spectrophotometry")
            ),
            flowchartSteps = listOf("Patient Preparation (Fasting)", "Venipuncture (Median Cubital Vein)", "Gentle Mixing / Clotting", "Centrifugation (3000 rpm)", "Serum/Plasma Separation & HIL Check"),
            highYieldPointsEn = listOf(
                "Tourniquet must NOT be left on for > 1 minute to prevent venous stasis and false hyperkalemia.",
                "EDTA contamination in a biochemistry tube causes markedly low Calcium and ALP with very high Potassium.",
                "Serum bilirubin decreases rapidly on sunlight exposure (wrap sample in foil/dark)."
            ),
            highYieldPointsHi = listOf(
                "1 मिनट से अधिक टूर्निकेट बांधने से पोटैशियम और कैल्शियम का मान गलत बढ़ जाता है।",
                "EDTA के दूषित होने पर कैल्शियम और ALP बहुत कम तथा K+ बहुत अधिक आता है।"
            ),
            revisionNotesEn = listOf("Median cubital vein is preferred for venipuncture.", "Serum lacks fibrinogen; Plasma contains fibrinogen."),
            revisionNotesHi = listOf("वेनिपंक्चर हेतु मीडियन क्यूबिटल वेन सर्वोत्तम है।", "सीरम में फाइब्रिनोजेन नहीं होता।")
        ),
        masterChapter(
            id = "biochem_carb_metabolism",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 2: Carbohydrate Metabolism",
            orderIndex = 4,
            titleEn = "Carbohydrate Metabolism",
            titleHi = "कार्बोहाइड्रेट चयापचय (Metabolism)",
            summaryEn = "Classification of carbohydrates (monosaccharides, disaccharides, polysaccharides), digestion/absorption, GLUT transporters, HMP shunt, fructose/galactose pathways, and hormonal glucose homeostasis.",
            summaryHi = "कार्बोहाइड्रेट का वर्गीकरण (मोनो, डाई, पॉलीसैकेराइड), पाचन, GLUT ट्रांसपोर्टर, HMP शंट और इंसुलिन/ग्लूकागन द्वारा रक्त शर्करा नियमन।",
            principleEn = "Insulin (pancreatic beta cells) is the ONLY hypoglycemic hormone; Glucagon, Epinephrine, Cortisol, and Growth Hormone are counter-regulatory hyperglycemic hormones.",
            principleHi = "इंसुलिन एकमात्र हाइपोग्लाइसेमिक हार्मोन है जबकि ग्लूकागन, एड्रेनालिन, कॉर्टिसोल और GH रक्त शर्करा बढ़ाते हैं।",
            procedureEn = "Qualitative detection of carbohydrates: Molisch test (general), Benedict's test (reducing sugars), Barfoed's test (monosaccharides vs disaccharides), Seliwanoff's test (ketoses like fructose), Osazone test.",
            procedureHi = "कार्बोहाइड्रेट परीक्षण: मोलिश (सामान्य), बेनेडिक्ट (रिड्यूसिंग शुगर), बारफोएड (मोनो बनाम डाई), सेलीवानॉफ (फ्रक्टोज)।",
            topics = listOf(
                topicNode("biochem_carb_t1", "Classification & Qualitative Tests", "वर्गीकरण एवं गुणात्मक परीक्षण", "Aldoses vs Ketoses, Reducing vs Non-reducing sugars (Sucrose is non-reducing).", "एल्डोज बनाम कीटोज, सुक्रोज नॉन-रिड्यूसिंग शुगर है।", listOf("Molisch, Benedict, Barfoed & Seliwanoff" to "मोलिश, बेनेडिक्ट, बारफोएड, सेलीवानॉफ", "Mucopolysaccharides (GAGs)" to "म्यूकोपॉलीसैकेराइड्स")),
                topicNode("biochem_carb_t2", "HMP Shunt & GLUT Transporters", "HMP शंट एवं GLUT ट्रांसपोर्टर", "Pentose phosphate pathway generates NADPH & Ribose-5-P (G6PD rate-limiting).", "HMP शंट NADPH और राइबोज-5-P बनाता है (G6PD मुख्य एंजाइम)।", listOf("GLUT-4 (Insulin-dependent: Muscle/Adipose)" to "GLUT-4 (इंसुलिन निर्भर)", "G6PD Deficiency -> Heinz Bodies" to "G6PD कमी -> हींज बॉडीज"))
            ),
            tableHeaders = listOf("Qualitative Test", "Detects", "Positive Result"),
            tableRows = listOf(
                ComparisonTableRow("Molisch Test", "All Carbohydrates", "Violet ring at junction"),
                ComparisonTableRow("Benedict's Test", "Reducing Sugars", "Green/Yellow/Orange/Brick-red ppt"),
                ComparisonTableRow("Seliwanoff's Test", "Ketoses (Fructose)", "Cherry red color within 1 min")
            ),
            flowchartSteps = listOf("Dietary Starch -> Amylase", "Intestinal Absorption (SGLT-1 / GLUT-5)", "Portal Vein -> Liver", "Glycolysis / Glycogenesis / HMP Shunt", "Hormonal Glucose Homeostasis"),
            highYieldPointsEn = listOf(
                "Sucrose (Glucose + Fructose) is a NON-REDUCING disaccharide (Benedict's test negative).",
                "G6PD is the rate-limiting enzyme of the HMP shunt; its deficiency causes hemolytic anemia after antimalarials/fava beans.",
                "GLUT-4 is the insulin-sensitive glucose transporter present in skeletal muscle and adipose tissue."
            ),
            highYieldPointsHi = listOf(
                "सुक्रोज एक नॉन-रिड्यूसिंग शुगर है (बेनेडिक्ट टेस्ट नेगेटिव)।",
                "G6PD, HMP शंट का प्रमुख नियामक एंजाइम है।"
            ),
            revisionNotesEn = listOf("HMP shunt produces NO ATP; yields NADPH + Ribose-5-P.", "Renal threshold for glucose is ~180 mg/dL."),
            revisionNotesHi = listOf("HMP शंट में ATP नहीं बनता; NADPH और राइबोज बनता है।", "ग्लूकोज का रीनल थ्रेशोल्ड 180 mg/dL है।")
        ),
        masterChapter(
            id = "biochem_glycolysis",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 2: Carbohydrate Metabolism",
            orderIndex = 5,
            titleEn = "Glycolysis",
            titleHi = "ग्लाइकोलाइसिस (Embden-Meyerhof पथ)",
            summaryEn = "Complete 10-step cytosolic oxidation of glucose to pyruvate (aerobic) or lactate (anaerobic), 3 irreversible regulatory enzymes, ATP energetics, Rapoport-Luebering shunt in RBCs, and clinical inhibitors.",
            summaryHi = "कोशिका द्रव्य में ग्लूकोज का पायरुवेट (एरोबिक) या लैक्टेट (एनएरोबिक) में 10-चरणीय विखंडन, 3 अपरिवर्तनीय एंजाइम, ATP ऊर्जा और इनहिबिटर्स।",
            principleEn = "Occurs in the CYTOPLASM of ALL cells (only energy pathway in mature RBCs since they lack mitochondria). Rate-limiting enzyme: Phosphofructokinase-1 (PFK-1).",
            principleHi = "सभी कोशिकाओं के साइटोप्लाज्म में होता है (परिपक्व RBC में माइटोकॉन्ड्रिया न होने से यही एकमात्र ऊर्जा स्रोत है)। मुख्य एंजाइम: PFK-1।",
            procedureEn = "In blood collection tubes, RBCs continue glycolysis consuming 5-7% glucose per hour. Adding Sodium Fluoride (Grey top) inhibits Enolase enzyme to halt glycolysis.",
            procedureHi = "सैंपल ट्यूब में RBC प्रति घंटे 5-7% ग्लूकोज नष्ट करते हैं। ग्रे-टॉप ट्यूब का सोडियम फ्लोराइड एनोलेज एंजाइम को रोककर ग्लूकोज सुरक्षित रखता है।",
            topics = listOf(
                topicNode("biochem_glyc_t1", "3 Irreversible Steps & Energetics", "3 अपरिवर्तनीय चरण एवं ऊर्जा गणना", "Hexokinase/Glucokinase, PFK-1, Pyruvate Kinase; Net 2 ATP (anaerobic) vs 7 ATP (aerobic).", "हेक्सोकाइनेज, PFK-1 और पायरुवेट काइनेज; शुद्ध 2 ATP (एनएरोबिक) बनाम 7 ATP (एरोबिक)।", listOf("Substrate-Level Phosphorylation Steps" to "सब्सट्रेट-लेवल फॉस्फोरिलेशन चरण", "Rapoport-Luebering Shunt (2,3-BPG)" to "रैपोपोर्ट-ल्यूबरिंग शंट (RBC में 2,3-BPG)")),
                topicNode("biochem_glyc_t2", "Inhibitors & Clinical Significance", "अवरोधक (Inhibitors) एवं नैदानिक महत्व", "Fluoride -> Enolase; Iodoacetate -> GAPDH; Arsenate -> ATP uncoupling.", "फ्लोराइड -> एनोलेज; आयोडोएसिटेट -> GAPDH।", listOf("NaF in Grey-Top Tube" to "ग्रे-टॉप ट्यूब में सोडियम फ्लोराइड", "Pyruvate Kinase Deficiency -> Hemolysis" to "पायरुवेट काइनेज कमी -> हीमोलाइसिस"))
            ),
            tableHeaders = listOf("Inhibitor", "Blocked Enzyme", "Lab / Clinical Relevance"),
            tableRows = listOf(
                ComparisonTableRow("Sodium Fluoride (NaF)", "Enolase", "Preserves blood glucose in Grey-top tube"),
                ComparisonTableRow("Iodoacetate", "GAPDH", "Blocks NADH generation"),
                ComparisonTableRow("Arsenate", "1,3-BPG formation", "Allows glycolysis with zero net ATP")
            ),
            flowchartSteps = listOf("Glucose -> Glucose-6-P (Hexokinase)", "Fructose-6-P -> Fructose-1,6-BP (PFK-1)", "Cleavage to G3P + DHAP", "2-PG -> PEP (Enolase - blocked by NaF)", "PEP -> Pyruvate (Pyruvate Kinase) -> Lactate (LDH)"),
            highYieldPointsEn = listOf(
                "Sodium Fluoride (NaF) inhibits ENOLASE in glycolysis.",
                "PFK-1 (Phosphofructokinase-1) is the committed and rate-limiting enzyme of glycolysis.",
                "Anaerobic glycolysis yields net 2 ATP per glucose; Aerobic glycolysis yields 7 ATP (modern P/O ratio) or 8 ATP (classic)."
            ),
            highYieldPointsHi = listOf(
                "सोडियम फ्लोराइड ग्लाइकोलाइसिस के एनोलेज एंजाइम को रोकता है।",
                "PFK-1 ग्लाइकोलाइसिस का सबसे प्रमुख नियामक एंजाइम है।"
            ),
            revisionNotesEn = listOf("Site: Cytosol.", "3 irreversible enzymes: Hexokinase, PFK-1, Pyruvate Kinase."),
            revisionNotesHi = listOf("स्थान: कोशिका द्रव्य (Cytosol)।", "एनएरोबिक अंतिम उत्पाद: लैक्टेट (2 ATP)।"),
            chapterMcqs = listOf(
                chapterMcq("mcq_biochem_glyc_1", "clinical_biochemistry", "biochem_glycolysis", "Which enzyme of glycolysis is inhibited by Sodium Fluoride in grey-top blood tubes?", "ग्रे-टॉप ब्लड ट्यूब में सोडियम फ्लोराइड ग्लाइकोलाइसिस के किस एंजाइम को रोकता है?", listOf("Hexokinase", "PFK-1", "Enolase", "Pyruvate Kinase"), correctIndex = 2, expEn = "Fluoride forms a magnesium-fluorophosphate complex that inhibits Enolase, preventing glucose consumption by RBCs.")
            )
        ),
        masterChapter(
            id = "biochem_glycogen",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 2: Carbohydrate Metabolism",
            orderIndex = 6,
            titleEn = "Glycogenesis and Glycogenolysis",
            titleHi = "ग्लाइकोजेनेसिस एवं ग्लाइकोजेनोलिसिस",
            summaryEn = "Storage of glucose as branched glycogen in liver and skeletal muscle, enzymatic synthesis (Glycogen Synthase, branching enzyme) vs breakdown (Glycogen Phosphorylase), hormonal control, and Glycogen Storage Diseases.",
            summaryHi = "यकृत और मांसपेशियों में ग्लाइकोजन का संश्लेषण (ग्लाइकोजन सिंथेज) तथा विखंडन (ग्लाइकोजन फॉस्फोरिलेज), हार्मोनल नियंत्रण और ग्लाइकोजन स्टोरेज रोग।",
            principleEn = "Liver glycogen maintains blood glucose during fasting (has Glucose-6-Phosphatase). Muscle glycogen serves ONLY muscle contraction because muscle LACKS Glucose-6-Phosphatase.",
            principleHi = "लिवर ग्लाइकोजन रक्त शर्करा बनाए रखता है; मांसपेशियों में ग्लूकोज-6-फॉस्फेटेज नहीं होता इसलिए वे रक्त में ग्लूकोज नहीं छोड़ सकतीं।",
            procedureEn = "Clinical evaluation of Glycogen Storage Diseases (GSD): fasting glucose, serum lactate, uric acid, lipid profile, and enzymatic/genetic assay.",
            procedureHi = "GSD निदान हेतु फास्टिंग ग्लूकोज, लैक्टेट, यूरिक एसिड और एंजाइम परीक्षण किया जाता है।",
            topics = listOf(
                topicNode("biochem_glycogen_t1", "Glycogenesis & Glycogenolysis Enzymes", "संश्लेषण व विखंडन एंजाइम", "Alpha-1,4 linear bonds and alpha-1,6 branch points.", "अल्फा-1,4 और अल्फा-1,6 बंध।", listOf("Glycogen Synthase (Insulin activates)" to "ग्लाइकोजन सिंथेज (इंसुलिन सक्रिय)", "Glycogen Phosphorylase (Glucagon/Epinephrine)" to "ग्लाइकोजन फॉस्फोरिलेज (ग्लूकागन सक्रिय)")),
                topicNode("biochem_glycogen_t2", "Glycogen Storage Diseases (GSD)", "ग्लाइकोजन स्टोरेज रोग (GSD)", "Von Gierke (Type I), Pompe (Type II), Cori (Type III), McArdle (Type V).", "वॉन गिर्के, पॉम्पे, कोरी और मैकआर्डल रोग।", listOf("Von Gierke: G6Pase deficiency" to "वॉन गिर्के: G6Pase की कमी", "McArdle: Muscle phosphorylase" to "मैकआर्डल: मसल फॉस्फोरिलेज की कमी"))
            ),
            tableHeaders = listOf("GSD Type", "Deficient Enzyme", "Key Lab Finding"),
            tableRows = listOf(
                ComparisonTableRow("Type I (Von Gierke)", "Glucose-6-Phosphatase", "Severe fasting hypoglycemia, lactic acidosis, hyperuricemia"),
                ComparisonTableRow("Type II (Pompe)", "Lysosomal alpha-1,4-glucosidase", "Cardiomegaly, normal blood glucose"),
                ComparisonTableRow("Type V (McArdle)", "Muscle Glycogen Phosphorylase", "Exercise cramps, myoglobinuria, no lactate rise")
            ),
            flowchartSteps = listOf("Glucose -> G6P -> G1P", "UDP-Glucose Formation", "Glycogen Synthase (alpha-1,4)", "Branching Enzyme (alpha-1,6)", "Glycogen Phosphorylase Breakdown"),
            highYieldPointsEn = listOf(
                "Muscle CANNOT release free glucose into blood because it lacks Glucose-6-Phosphatase.",
                "Von Gierke disease (Type I GSD) is caused by Glucose-6-Phosphatase deficiency.",
                "Glycogenin acts as the protein primer for initiating new glycogen synthesis."
            ),
            highYieldPointsHi = listOf(
                "मांसपेशियों में ग्लूकोज-6-फॉस्फेटेज अनुपस्थित होता है।",
                "वॉन गिर्के रोग ग्लूकोज-6-फॉस्फेटेज की कमी से होता है।"
            ),
            revisionNotesEn = listOf("Insulin activates Glycogen Synthase (dephosphorylated).", "Glucagon activates Glycogen Phosphorylase via cAMP."),
            revisionNotesHi = listOf("इंसुलिन ग्लाइकोजेनेसिस बढ़ाता है; ग्लूकागन ग्लाइकोजेनोलिसिस बढ़ाता है।")
        ),
        masterChapter(
            id = "biochem_gluconeogenesis",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 2: Carbohydrate Metabolism",
            orderIndex = 7,
            titleEn = "Gluconeogenesis",
            titleHi = "ग्लूकोनियोजेनेसिस",
            summaryEn = "Synthesis of glucose from non-carbohydrate precursors (lactate, glycerol, glucogenic amino acids like alanine) in liver (90%) and kidney cortex (10%), 4 bypass enzymes, and Cori cycle.",
            summaryHi = "गैर-कार्बोहाइड्रेट स्रोतों (लैक्टेट, ग्लिसरॉल, एलानिन) से लिवर (90%) व किडनी (10%) में ग्लूकोज निर्माण, 4 बायपास एंजाइम और कोरी साइकिल।",
            principleEn = "Bypasses the 3 irreversible steps of glycolysis using 4 key enzymes: Pyruvate Carboxylase, PEPCK, Fructose-1,6-bisphosphatase, and Glucose-6-phosphatase.",
            principleHi = "ग्लाइकोलाइसिस के 3 अपरिवर्तनीय चरणों को 4 विशेष एंजाइमों द्वारा बायपास किया जाता है।",
            procedureEn = "Occurs in both Mitochondria and Cytosol; stimulated during fasting (>12 hrs) by Glucagon and Cortisol; inhibited by Insulin and Ethanol (excess NADH).",
            procedureHi = "माइटोकॉन्ड्रिया और साइटोप्लाज्म दोनों में होता है; उपवास में ग्लूकागन व कॉर्टिसोल इसे सक्रिय करते हैं।",
            topics = listOf(
                topicNode("biochem_gng_t1", "Substrates & 4 Bypass Enzymes", "सब्सट्रेट एवं 4 बायपास एंजाइम", "Lactate, Alanine, Glycerol, Propionyl-CoA (odd-chain FA).", "लैक्टेट, एलानिन और ग्लिसरॉल।", listOf("Pyruvate Carboxylase (Requires Biotin)" to "पायरुवेट कार्बोक्सिलेज (बायोटिन आवश्यक)", "Fructose-1,6-BPase (Rate-limiting)" to "फ्रक्टोज-1,6-बिसफॉस्फेटेज")),
                topicNode("biochem_gng_t2", "Cori Cycle & Glucose-Alanine Cycle", "कोरी साइकिल एवं ग्लूकोज-एलानिन चक्र", "Recycling muscle lactate to glucose in liver.", "मांसपेशी के लैक्टेट का लिवर में ग्लूकोज में पुनर्चक्रण।", listOf("Even-chain fatty acids CANNOT form glucose" to "सम-श्रृंखला फैटी एसिड से ग्लूकोज नहीं बनता", "Alcohol-induced hypoglycemia" to "अल्कोहल जनित हाइपोग्लाइसीमिया"))
            ),
            flowchartSteps = listOf("Pyruvate -> Oxaloacetate (Pyruvate Carboxylase, Biotin)", "OAA -> PEP (PEPCK)", "Fructose-1,6-BP -> Fructose-6-P (F-1,6-BPase)", "Glucose-6-P -> Free Glucose (G6Pase)"),
            highYieldPointsEn = listOf(
                "Even-chain fatty acids (Acetyl-CoA) CANNOT be converted to net glucose in humans.",
                "Pyruvate Carboxylase requires Biotin (Vitamin B7) as cofactor.",
                "Cori Cycle links anaerobic glycolysis in muscle/RBCs to gluconeogenesis in liver."
            ),
            highYieldPointsHi = listOf(
                "पायरुवेट कार्बोक्सिलेज के लिए बायोटिन (विटामिन B7) आवश्यक है।",
                "कोरी चक्र मांसपेशी के लैक्टेट को लिवर में पुनः ग्लूकोज में बदलता है।"
            ),
            revisionNotesEn = listOf("Primary site: Liver (90%), Renal cortex (10%).", "Alanine is the major glucogenic amino acid."),
            revisionNotesHi = listOf("मुख्य स्थान: लिवर (90%) और किडनी (10%)।", "एलानिन प्रमुख ग्लूकोजेनिक अमीनो एसिड है।")
        ),
        masterChapter(
            id = "biochem_tca_cycle",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 2: Carbohydrate Metabolism",
            orderIndex = 8,
            titleEn = "TCA Cycle",
            titleHi = "TCA चक्र (क्रेब्स / साइट्रिक एसिड चक्र)",
            summaryEn = "Final common oxidative pathway of carbohydrates, lipids, and proteins in the mitochondrial matrix; 8 enzymatic steps, ATP yield (10 ATP per Acetyl-CoA), amphibolic nature, and inhibitors.",
            summaryHi = "माइटोकॉन्ड्रियल मैट्रिक्स में कार्बोहाइड्रेट, लिपिड और प्रोटीन का अंतिम सामान्य ऑक्सीकरण पथ; 8 चरण, प्रति एसिटाइल-CoA 10 ATP और अवरोधक।",
            principleEn = "Each turn of the TCA cycle oxidizes 1 Acetyl-CoA to 2 CO2, producing 3 NADH, 1 FADH2, and 1 GTP = 10 ATP (modern P/O: 2.5/NADH, 1.5/FADH2) or 12 ATP (classic).",
            principleHi = "TCA चक्र के एक चक्कर में 1 एसिटाइल-CoA से 3 NADH, 1 FADH2 और 1 GTP (कुल 10 ATP) प्राप्त होते हैं।",
            procedureEn = "All TCA enzymes are in the mitochondrial matrix EXCEPT Succinate Dehydrogenase, which is embedded in the inner mitochondrial membrane (Complex II of ETC).",
            procedureHi = "सक्सिनेट डिहाइड्रोजनेज को छोड़कर सभी TCA एंजाइम माइटोकॉन्ड्रियल मैट्रिक्स में होते हैं।",
            topics = listOf(
                topicNode("biochem_tca_t1", "Steps, Rate-Limiting Enzyme & Energetics", "चरण, मुख्य एंजाइम एवं ऊर्जा", "Isocitrate dehydrogenase is rate-limiting; Succinate thiokinase makes GTP.", "आइसोसाइट्रेट डिहाइड्रोजनेज मुख्य नियामक एंजाइम है।", listOf("PDH Complex (5 Cofactors: B1,B2,B3,B5,Lipoic)" to "PDH कॉम्प्लेक्स (5 कोफैक्टर)", "Amphibolic & Anaplerotic Reactions" to "एम्फीबोलिक प्रकृति")),
                topicNode("biochem_tca_t2", "Inhibitors of TCA Cycle", "TCA चक्र के अवरोधक", "Fluoroacetate -> Aconitase; Arsenite -> alpha-KG DH; Malonate -> Succinate DH.", "फ्लोरोएसिटेट, आर्सेनाइट और मैलोनेट अवरोधक।", listOf("Malonate = Competitive Inhibitor of SDH" to "मैलोनेट: सक्सिनेट DH का प्रतिस्पर्धी अवरोधक", "Thiamine (B1) Deficiency impairs PDH/a-KGDH" to "थायमिन (B1) की कमी का प्रभाव"))
            ),
            tableHeaders = listOf("Inhibitor", "Enzyme Inhibited", "Type"),
            tableRows = listOf(
                ComparisonTableRow("Fluoroacetate", "Aconitase", "Suicide inhibition (fluorocitrate)"),
                ComparisonTableRow("Arsenite", "alpha-Ketoglutarate DH", "Non-competitive (binds lipoic acid)"),
                ComparisonTableRow("Malonate", "Succinate Dehydrogenase", "Classic competitive inhibition")
            ),
            flowchartSteps = listOf("Acetyl-CoA + OAA -> Citrate (Citrate Synthase)", "Citrate -> Isocitrate (Aconitase)", "Isocitrate -> alpha-KG (NADH, CO2)", "alpha-KG -> Succinyl-CoA (NADH, CO2)", "Succinyl-CoA -> Succinate (GTP) -> Fumarate (FADH2) -> Malate -> OAA (NADH)"),
            highYieldPointsEn = listOf(
                "Succinate Dehydrogenase is the ONLY TCA enzyme located in the inner mitochondrial membrane.",
                "1 Acetyl-CoA yields 10 ATP (modern) / 12 ATP (classic); 1 Glucose complete oxidation yields 32 ATP (modern) / 38 ATP (classic).",
                "Malonate is a classic competitive inhibitor of Succinate Dehydrogenase."
            ),
            highYieldPointsHi = listOf(
                "सक्सिनेट डिहाइड्रोजनेज एकमात्र एंजाइम है जो आंतरिक माइटोकॉन्ड्रियल झिल्ली में स्थित है।",
                "मैलोनेट सक्सिनेट डिहाइड्रोजनेज का प्रतिस्पर्धी अवरोधक है।"
            ),
            revisionNotesEn = listOf("Site: Mitochondrial matrix (absent in mature RBCs).", "Rate-limiting enzyme: Isocitrate Dehydrogenase."),
            revisionNotesHi = listOf("स्थान: माइटोकॉन्ड्रियल मैट्रिक्स।", "परिपक्व RBC में TCA चक्र नहीं होता।")
        ),
        masterChapter(
            id = "biochem_lipid_metabolism",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 3: Lipid & Protein Metabolism",
            orderIndex = 9,
            titleEn = "Lipid Metabolism",
            titleHi = "लिपिड चयापचय एवं लिपिड प्रोफाइल",
            summaryEn = "Fatty acid beta-oxidation (carnitine shuttle), de novo fatty acid synthesis, ketogenesis & diabetic ketoacidosis, cholesterol synthesis (HMG-CoA reductase), lipoproteins (Chylomicrons, VLDL, LDL, HDL), and Lipid Profile assays.",
            summaryHi = "फैटी एसिड बीटा-ऑक्सीकरण (कार्निटाइन शटल), कीटोजेनेसिस, कोलेस्ट्रॉल संश्लेषण (HMG-CoA रिडक्टेज), लिपोप्रोटीन और लिपिड प्रोफाइल जांच।",
            principleEn = "CHOD-PAP measures Total Cholesterol (505 nm); GPO-PAP measures Triglycerides; Friedewald Equation: LDL-C = TC - HDL-C - (TG / 5) valid when TG < 400 mg/dL.",
            principleHi = "CHOD-PAP द्वारा कुल कोलेस्ट्रॉल तथा GPO-PAP द्वारा ट्राइग्लिसराइड्स मापा जाता है। फ्राइडवाल्ड सूत्र: LDL = TC - HDL - (TG/5) जब TG < 400 mg/dL हो।",
            procedureEn = "1. Collect 10-12 hr overnight fasting serum sample (no alcohol 24 hrs).\n2. Perform enzymatic CHOD-PAP, GPO-PAP, and direct HDL assays.\n3. Calculate LDL via Friedewald formula or measure Direct LDL if TG >= 400 mg/dL.",
            procedureHi = "1. 10-12 घंटे का फास्टिंग सीरम सैंपल लें।\n2. CHOD-PAP और GPO-PAP से जांच करें।\n3. TG >= 400 होने पर डायरेक्ट LDL विधि अपनाएं।",
            topics = listOf(
                topicNode("biochem_lipid_t1", "Beta-Oxidation & Ketone Bodies", "बीटा-ऑक्सीकरण एवं कीटोन बॉडीज", "Acetoacetate, Beta-hydroxybutyrate, Acetone; liver synthesizes ketones but CANNOT utilize them.", "लिवर कीटोन बॉडी बनाता है पर स्वयं उपयोग नहीं कर सकता।", listOf("Carnitine Shuttle (CPT-I Rate-Limiting)" to "कार्निटाइन शटल (CPT-I)", "Rothera's Test detects Acetone & Acetoacetate" to "रोथेरा टेस्ट (एसीटोन व एसीटोएसिटेट)")),
                topicNode("biochem_lipid_t2", "Lipoproteins & Lipid Profile", "लिपोप्रोटीन एवं लिपिड प्रोफाइल", "Chylomicrons (dietary TG), VLDL (endogenous TG), LDL (atherogenic), HDL (reverse transport).", "काइलोमाइक्रोन, VLDL, LDL और HDL की संरचना व कार्य।", listOf("HMG-CoA Reductase (Blocked by Statins)" to "HMG-CoA रिडक्टेज (स्टैटिन लक्ष्य)", "Friedewald Formula & Direct LDL" to "फ्राइडवाल्ड सूत्र"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total Cholesterol", "< 200 mg/dL (Desirable)", "Borderline: 200-239; High: >= 240 mg/dL"),
                ReferenceRangeRow("Triglycerides (Fasting)", "< 150 mg/dL", "High risk of pancreatitis if > 500 mg/dL"),
                ReferenceRangeRow("LDL Cholesterol", "< 100 mg/dL (Optimal)", "Major atherogenic lipoprotein ('Bad')"),
                ReferenceRangeRow("HDL Cholesterol", "M: > 40 | F: > 50 mg/dL", "Reverse cholesterol transport ('Good')")
            ),
            tableHeaders = listOf("Lipoprotein", "Major Lipid", "Key Apoprotein"),
            tableRows = listOf(
                ComparisonTableRow("Chylomicron", "Dietary Triglycerides (~85%)", "Apo B-48, Apo C-II"),
                ComparisonTableRow("VLDL", "Endogenous Triglycerides", "Apo B-100, Apo C-II"),
                ComparisonTableRow("LDL", "Cholesterol Esters", "Apo B-100"),
                ComparisonTableRow("HDL", "Phospholipids & Protein", "Apo A-I (Activates LCAT)")
            ),
            flowchartSteps = listOf("12-Hr Fasting Serum", "TC (CHOD-PAP) + TG (GPO-PAP)", "Direct HDL-C Assay", "Check TG < 400 mg/dL?", "Calculate LDL-C (Friedewald) or Direct LDL"),
            highYieldPointsEn = listOf(
                "HMG-CoA Reductase is the rate-limiting enzyme of cholesterol synthesis (inhibited by Statins).",
                "Liver synthesizes ketone bodies but CANNOT utilize them because it lacks Thiophorase (Succinyl-CoA:acetoacetate CoA transferase).",
                "Rothera's test does NOT detect Beta-hydroxybutyrate."
            ),
            highYieldPointsHi = listOf(
                "HMG-CoA रिडक्टेज कोलेस्ट्रॉल संश्लेषण का मुख्य एंजाइम है।",
                "लिवर में थायोफोरेज की अनुपस्थिति के कारण लिवर कीटोन बॉडी का उपयोग नहीं कर सकता।"
            ),
            revisionNotesEn = listOf("HDL has highest protein % & density; Chylomicrons have lowest density.", "Palmitic acid (16C) beta-oxidation yields 106 ATP."),
            revisionNotesHi = listOf("HDL का घनत्व सर्वाधिक होता है।", "फ्राइडवाल्ड सूत्र केवल TG < 400 mg/dL पर मान्य है।")
        ),
        masterChapter(
            id = "biochem_protein_metabolism",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 3: Lipid & Protein Metabolism",
            orderIndex = 10,
            titleEn = "Protein Metabolism",
            titleHi = "प्रोटीन चयापचय एवं प्लाज्मा प्रोटीन",
            summaryEn = "Protein structure (primary to quaternary), plasma proteins (Albumin, Globulins, Fibrinogen), A:G ratio, acute phase reactants (CRP, ferritin), Biuret & BCG methods, and Multiple Myeloma M-band.",
            summaryHi = "प्रोटीन संरचना, प्लाज्मा प्रोटीन (एल्ब्यूमिन, ग्लोब्युलिन, फाइब्रिनोजेन), A:G अनुपात, ब्यूरेट व BCG विधि और मल्टीपल मायलोमा M-बैंड।",
            principleEn = "Biuret Method (Total Protein): Cupric ions (Cu2+) in alkaline medium react with >= 2 peptide bonds forming a violet complex read at 540 nm.\nBCG Method (Albumin): Bromocresol Green binds albumin at pH 4.2 forming a green complex read at 630 nm.",
            principleHi = "ब्यूरेट विधि: क्षारीय माध्यम में Cu2+ दो या अधिक पेप्टाइड बंधों से बैंगनी रंग बनाता है (540 nm)। BCG विधि: एल्ब्यूमिन 630 nm पर हरा रंग बनाता है।",
            procedureEn = "1. Collect non-hemolyzed serum (plain/SST tube).\n2. Estimate Total Protein by Biuret (540 nm) and Albumin by BCG (630 nm).\n3. Calculate Globulin = Total Protein - Albumin and A:G Ratio = Albumin / Globulin.",
            procedureHi = "1. बिना हीमोलाइसिस वाला सीरम लें।\n2. ब्यूरेट से कुल प्रोटीन और BCG से एल्ब्यूमिन मापें।\n3. ग्लोब्युलिन = कुल प्रोटीन - एल्ब्यूमिन की गणना करें।",
            topics = listOf(
                topicNode("biochem_prot_t1", "Plasma Proteins & A:G Ratio", "प्लाज्मा प्रोटीन एवं A:G अनुपात", "Albumin maintains 80% plasma oncotic pressure; synthesized exclusively in liver.", "एल्ब्यूमिन 80% ऑन्कोटिक दबाव बनाए रखता है।", listOf("Positive Acute Phase: CRP, Ferritin, Fibrinogen" to "पॉजिटिव एक्यूट फेज प्रोटीन", "Negative Acute Phase: Albumin, Transferrin" to "नेगेटिव एक्यूट फेज: एल्ब्यूमिन")),
                topicNode("biochem_prot_t2", "Protein Estimation & Clinical Disorders", "प्रोटीन मापन एवं विकार", "Biuret, Lowry, Bradford, Kjeldahl (reference), and Serum Protein Electrophoresis.", "ब्यूरेट, लोरी, केल्डाल और इलेक्ट्रोफोरेसिस।", listOf("Nephrotic Syndrome: Low Albumin, High alpha-2" to "नेफ्रोटिक सिंड्रोम पैटर्न", "Multiple Myeloma: Sharp M-spike in gamma" to "मल्टीपल मायलोमा: M-बैंड"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Total Protein", "6.0 - 8.3 g/dL (Adults)", "Biuret method (540 nm)"),
                ReferenceRangeRow("Serum Albumin", "3.5 - 5.0 g/dL", "BCG method (630 nm); t1/2 ~20 days"),
                ReferenceRangeRow("Serum Globulin", "2.0 - 3.5 g/dL", "Calculated (TP - Albumin)"),
                ReferenceRangeRow("A:G Ratio", "1.2:1 to 2.2:1", "Reversed (<1) in cirrhosis, myeloma, chronic infection")
            ),
            highYieldPointsEn = listOf(
                "Biuret test requires at least TWO peptide bonds (tripeptide or larger); free amino acids and dipeptides are NEGATIVE.",
                "Kjeldahl nitrogen estimation is the reference method for total protein (Protein = Nitrogen x 6.25).",
                "Albumin is a NEGATIVE acute phase reactant and is synthesized exclusively by the liver."
            ),
            highYieldPointsHi = listOf(
                "ब्यूरेट परीक्षण के लिए कम से कम 2 पेप्टाइड बंध आवश्यक हैं।",
                "एल्ब्यूमिन केवल लिवर द्वारा निर्मित होता है और नेगेटिव एक्यूट फेज रिएक्टेंट है।"
            ),
            revisionNotesEn = listOf("Biuret: 540 nm; BCG Albumin: 630 nm.", "A:G reversal occurs in cirrhosis and multiple myeloma."),
            revisionNotesHi = listOf("ब्यूरेट: 540 nm; BCG एल्ब्यूमिन: 630 nm।", "सिरोसिस व मायलोमा में A:G अनुपात उलट जाता है।")
        ),
        masterChapter(
            id = "biochem_amino_acids",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 3: Lipid & Protein Metabolism",
            orderIndex = 11,
            titleEn = "Amino Acid Metabolism",
            titleHi = "अमीनो एसिड चयापचय",
            summaryEn = "Essential vs non-essential amino acids, transamination (AST/ALT requiring PLP), oxidative deamination, specialized products (Serotonin, Melanin, Catecholamines, Creatine), and Inborn Errors (PKU, Alkaptonuria, MSUD, Homocystinuria).",
            summaryHi = "आवश्यक व अनावश्यक अमीनो एसिड, ट्रांसएमिनेशन (PLP आवश्यक), डिएमिनेशन, तथा जन्मजात विकार (PKU, अल्केप्टोन्यूरिया, MSUD)।",
            principleEn = "Transamination transfers an amino group from an amino acid to alpha-ketoglutarate via AST/ALT using Pyridoxal Phosphate (Vitamin B6) as mandatory coenzyme.",
            principleHi = "ट्रांसएमिनेशन में AST/ALT एंजाइम विटामिन B6 (PLP) की उपस्थिति में अमीनो समूह स्थानांतरित करते हैं।",
            procedureEn = "Urine screening for Inborn Errors: Ferric Chloride (FeCl3) test gives olive-green in PKU; urine turns black on standing in Alkaptonuria; burnt-sugar odor in MSUD.",
            procedureHi = "PKU में FeCl3 टेस्ट हरा रंग देता है; अल्केप्टोन्यूरिया में मूत्र हवा में काला पड़ जाता है; MSUD में जली चीनी जैसी गंध आती है।",
            topics = listOf(
                topicNode("biochem_aa_t1", "Classification & Color Reactions", "वर्गीकरण एवं रंग परीक्षण", "Essential (PVT TIM HALL), Aromatic (Phe, Tyr, Trp), Sulfur-containing (Cys, Met).", "आवश्यक, एरोमैटिक और सल्फर युक्त अमीनो एसिड।", listOf("Ninhydrin (Alpha-AA purple, Proline yellow)" to "निनहाइड्रिन टेस्ट", "Xanthoproteic & Millon's Tests" to "जैंथोप्रोटिक एवं मिलन टेस्ट")),
                topicNode("biochem_aa_t2", "Inborn Errors of Amino Acid Metabolism", "अमीनो एसिड के जन्मजात विकार", "PKU, Alkaptonuria, Albinism, Maple Syrup Urine Disease, Homocystinuria.", "PKU, अल्केप्टोन्यूरिया, एल्बिनिज्म और MSUD।", listOf("PKU: Phenylalanine Hydroxylase (Mousy odor)" to "PKU: माउसी गंध", "Alkaptonuria: Homogentisate Oxidase (Black urine)" to "अल्केप्टोन्यूरिया: काला मूत्र"))
            ),
            tableHeaders = listOf("Disorder", "Deficient Enzyme", "Classic Lab / Clinical Sign"),
            tableRows = listOf(
                ComparisonTableRow("Phenylketonuria (PKU)", "Phenylalanine Hydroxylase", "Mousy odor urine, +FeCl3 (green), Guthrie test"),
                ComparisonTableRow("Alkaptonuria", "Homogentisate Oxidase", "Urine turns black on standing, Ochronosis"),
                ComparisonTableRow("MSUD", "Branched-chain alpha-ketoacid DH", "Burnt-sugar / Maple syrup urine odor (Leu, Ile, Val)")
            ),
            highYieldPointsEn = listOf(
                "Leucine and Lysine are purely KETOGENIC amino acids.",
                "Vitamin B6 (PLP) is the mandatory coenzyme for all transaminases (AST, ALT).",
                "Tryptophan synthesizes Niacin (Vit B3), Serotonin, and Melatonin."
            ),
            highYieldPointsHi = listOf(
                "ल्यूसीन और लाइसिन पूर्णतः कीटोजेनिक अमीनो एसिड हैं।",
                "अल्केप्टोन्यूरिया में होमोजेन्टिसेट ऑक्सीडेज की कमी से मूत्र काला पड़ जाता है।"
            ),
            revisionNotesEn = listOf("Glycine is the simplest, optically inactive amino acid.", "Tyrosine produces Melanin, Thyroxine, Dopamine, Epinephrine."),
            revisionNotesHi = listOf("ग्लाइसिन सबसे सरल एवं ऑप्टिकली निष्क्रिय अमीनो एसिड है।")
        ),
        masterChapter(
            id = "biochem_urea_cycle",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 3: Lipid & Protein Metabolism",
            orderIndex = 12,
            titleEn = "Urea Cycle",
            titleHi = "यूरिया चक्र (क्रेब्स-हेंसलीट चक्र)",
            summaryEn = "Detoxification of toxic ammonia (NH3) into water-soluble urea exclusively in liver (2 mitochondrial + 3 cytosolic steps), ATP cost, CPS-I regulation, hyperammonemia disorders, and blood urea estimation.",
            summaryHi = "यकृत में विषैले अमोनिया को यूरिया में बदलने के 5 चरण (2 माइटोकॉन्ड्रिया + 3 साइटोप्लाज्म), CPS-I नियमन, हाइपरअमोनीमिया और ब्लड यूरिया जांच।",
            principleEn = "NH3 + CO2 + Aspartate + 3 ATP -> Urea + Fumarate + 2 ADP + AMP + 2 Pi + PPi (effectively 4 high-energy bonds). Rate-limiting enzyme: CPS-I (activated by N-acetylglutamate).",
            principleHi = "यूरिया चक्र के 5 चरणों में 3 ATP (4 उच्च-ऊर्जा बंध) खर्च होते हैं। मुख्य नियामक एंजाइम CPS-I है जिसे N-एसिटाइलग्लूटामेट सक्रिय करता है।",
            procedureEn = "Blood Urea estimation: Urease-GLDH kinetic method (340 nm) or Urease-Berthelot method (578 nm) or Diacetyl Monoxime (DAM) chemical method (520 nm). Conversion: Urea = BUN x 2.14.",
            procedureHi = "ब्लड यूरिया मापन: यूरिएज-GLDH (340 nm), बर्थेलॉट या DAM विधि। यूरिया = BUN x 2.14।",
            topics = listOf(
                topicNode("biochem_urea_t1", "5 Enzymatic Steps & Compartmentalization", "5 चरण एवं स्थान", "CPS-I and OTC in Mitochondria; ASS, ASL, Arginase in Cytosol.", "CPS-I और OTC माइटोकॉन्ड्रिया में; शेष 3 साइटोप्लाज्म में।", listOf("Two N atoms of Urea: 1 NH3 + 1 Aspartate" to "यूरिया के 2 नाइट्रोजन स्रोत", "Urea Bicycle links to TCA via Fumarate" to "फ्यूमरेट द्वारा TCA से जुड़ाव")),
                topicNode("biochem_urea_t2", "Urea Cycle Defects & Hyperammonemia", "यूरिया चक्र विकार एवं अमोनिया विषाक्तता", "OTC deficiency (most common, X-linked, high urine orotic acid).", "OTC कमी (सबसे सामान्य, X-लिंक्ड)।", listOf("Ammonia depletes alpha-KG in brain" to "मस्तिष्क में अमोनिया विषाक्तता", "BUN to Urea Conversion (x 2.14)" to "BUN से यूरिया रूपांतरण"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Blood Urea", "15 - 40 mg/dL (Adults)", "Increased in renal failure, dehydration, GI bleed"),
                ReferenceRangeRow("Blood Urea Nitrogen (BUN)", "7 - 20 mg/dL", "Urea = BUN x 2.14"),
                ReferenceRangeRow("Plasma Ammonia", "15 - 45 ug/dL", "Collect on ice in EDTA/Heparin; process immediately")
            ),
            flowchartSteps = listOf("CO2 + NH3 -> Carbamoyl Phosphate (CPS-I, Mito)", "+ Ornithine -> Citrulline (OTC, Mito)", "Citrulline + Aspartate -> Argininosuccinate (Cytosol)", "Cleaved to Arginine + Fumarate", "Arginine -> Urea + Ornithine (Arginase)"),
            highYieldPointsEn = listOf(
                "CPS-I (Carbamoyl Phosphate Synthetase I) is the rate-limiting enzyme of the Urea Cycle; activated by N-acetylglutamate (NAG).",
                "OTC (Ornithine Transcarbamoylase) deficiency is the MOST COMMON urea cycle defect and is X-linked recessive.",
                "Blood Urea = BUN x 2.14 (since MW of Urea = 60 and 2 Nitrogens = 28; 60/28 = 2.14)."
            ),
            highYieldPointsHi = listOf(
                "CPS-I यूरिया चक्र का मुख्य नियामक एंजाइम है।",
                "ब्लड यूरिया = BUN x 2.14।"
            ),
            revisionNotesEn = listOf("Site: Liver ONLY (2 steps Mito, 3 steps Cytosol).", "Arginase cleaves Arginine into Urea + Ornithine."),
            revisionNotesHi = listOf("स्थान: केवल लिवर (2 माइटोकॉन्ड्रिया, 3 साइटोप्लाज्म)।")
        ),
        masterChapter(
            id = "biochem_enzymes_lipids_electrolytes",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 4: Enzymology & Nutrition",
            orderIndex = 13,
            titleEn = "Enzymes and Isoenzymes",
            titleHi = "एंजाइम एवं आइसोएंजाइम (Clinical Enzymology)",
            summaryEn = "IUBMB 6 enzyme classes, Michaelis-Menten kinetics (Km & Vmax), competitive vs non-competitive inhibition, diagnostic isoenzymes (CK-MM/MB/BB, LDH 1-5, ALP bone/liver/placental, ACP), and kinetic assays.",
            summaryHi = "एंजाइम के 6 वर्ग, Km एवं Vmax, प्रतिस्पर्धी बनाम अप्रतिस्पर्धी अवरोधन, और नैदानिक आइसोएंजाइम (CK, LDH, ALP, ACP, AST/ALT)।",
            principleEn = "Km (Michaelis constant) = substrate concentration at 1/2 Vmax (lower Km = higher affinity). Isoenzymes catalyze the same reaction but differ in structure, electrophoresis mobility, and tissue origin.",
            principleHi = "Km वह सब्सट्रेट सांद्रता है जहां अभिक्रिया वेग आधा (1/2 Vmax) हो। आइसोएंजाइम समान अभिक्रिया करते हैं पर भिन्न ऊतकों से आते हैं।",
            procedureEn = "Enzymes are measured by kinetic spectrophotometry (340 nm for NADH/NAD+ coupled reactions at 37 C) reported in International Units per Liter (U/L).",
            procedureHi = "एंजाइम गतिविधि का मापन 37 C पर काइनेटिक स्पेक्ट्रोफोटोमेट्री (340 nm) द्वारा U/L में किया जाता है।",
            topics = listOf(
                topicNode("biochem_enz_t1", "Enzyme Kinetics & Inhibition", "एंजाइम गतिकी एवं अवरोधन", "Zero-order vs first-order kinetics, Lineweaver-Burk plot, competitive/non-competitive/uncompetitive inhibition.", "प्रतिस्पर्धी अवरोधन में Km बढ़ता है, Vmax समान रहता है।", listOf("Competitive: Km increases, Vmax unchanged" to "प्रतिस्पर्धी: Km बढ़ता, Vmax स्थिर", "Non-competitive: Km unchanged, Vmax decreases" to "अप्रतिस्पर्धी: Vmax घटता है")),
                topicNode("biochem_enz_t2", "Clinically Important Isoenzymes", "नैदानिक आइसोएंजाइम", "CK (MM skeletal, MB cardiac, BB brain), LDH-1 > LDH-2 flipped ratio in MI, ALP isoenzymes.", "CK-MB, LDH-1/LDH-2 फ्लिप्ड अनुपात और ALP आइसोएंजाइम।", listOf("LDH-1 (HHHH) = Heart/RBC; LDH-5 (MMMM) = Liver/Muscle" to "LDH-1 हृदय व LDH-5 लिवर", "Heat-stable ALP = Placental (Regan)" to "ऊष्मा-स्थिर ALP: प्लेसेंटल"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total CK (CPK)", "M: 38-174 | F: 26-140 U/L", "CK-MB < 25 U/L (< 6% of total CK)"),
                ReferenceRangeRow("Serum LDH", "140 - 280 U/L", "Flipped LDH1 > LDH2 seen in MI & hemolysis"),
                ReferenceRangeRow("Serum ALP", "44 - 147 U/L (Adults)", "Higher in growing children & pregnancy (placental)")
            ),
            tableHeaders = listOf("Isoenzyme", "Primary Tissue", "Clinical Marker For"),
            tableRows = listOf(
                ComparisonTableRow("CK-MB", "Myocardium (Heart)", "Acute Myocardial Infarction & Re-infarction"),
                ComparisonTableRow("LDH-1 (H4)", "Heart & RBCs", "AMI (LDH1 > LDH2 flip) & Megaloblastic anemia"),
                ComparisonTableRow("Prostatic ACP", "Prostate (Tartrate-labile)", "Metastatic prostatic carcinoma (replaced by PSA)")
            ),
            highYieldPointsEn = listOf(
                "Competitive inhibitor INCREASES Km without changing Vmax; Non-competitive inhibitor DECREASES Vmax without changing Km.",
                "Normal serum LDH2 > LDH1; in Acute Myocardial Infarction (MI), LDH1 > LDH2 ('Flipped Ratio').",
                "Placental ALP (Regan isoenzyme) is heat-stable at 65 C; Bone ALP is heat-labile."
            ),
            highYieldPointsHi = listOf(
                "प्रतिस्पर्धी अवरोधक Km बढ़ाता है पर Vmax नहीं बदलता।",
                "हार्ट अटैक (MI) में LDH-1 का मान LDH-2 से अधिक हो जाता है (Flipped Ratio)।"
            ),
            revisionNotesEn = listOf("6 IUBMB classes: OTHLIL (Oxidoreductase, Transferase, Hydrolase, Lyase, Isomerase, Ligase).", "Hemolysis falsely elevates LDH, AST, ACP."),
            revisionNotesHi = listOf("एंजाइम के 6 वर्ग: OTHLIL।", "हीमोलाइसिस से LDH और AST बढ़ जाते हैं।")
        ),
        masterChapter(
            id = "biochem_vitamins_minerals",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 4: Enzymology & Nutrition",
            orderIndex = 14,
            titleEn = "Vitamins and Minerals",
            titleHi = "विटामिन एवं खनिज (Vitamins & Minerals)",
            summaryEn = "Fat-soluble (A, D, E, K) and water-soluble (B-complex, C) vitamins with coenzyme forms and deficiency syndromes, plus essential macro/trace minerals (Ca, P, Fe, Zn, Cu, I, Se).",
            summaryHi = "वसा-घुलनशील (A, D, E, K) व जल-घुलनशील (B-कॉम्प्लेक्स, C) विटामिन, कोएंजाइम रूप, कमी के रोग तथा प्रमुख खनिज (कैल्शियम, आयरन, जिंक, कॉपर, आयोडीन)।",
            principleEn = "Vitamins act primarily as coenzymes (B-complex), antioxidants (C, E), visual pigments (A), calcium regulators (D), or clotting factor gamma-carboxylation cofactors (K).",
            principleHi = "विटामिन मुख्यतः कोएंजाइम, एंटीऑक्सीडेंट, दृष्टि वर्णक और क्लॉटिंग कोफैक्टर के रूप में कार्य करते हैं।",
            procedureEn = "Lab evaluation: Serum 25-(OH) Vitamin D (CLIA), Vitamin B12 & Folate (CLIA), Serum Iron/TIBC/Ferritin (Colorimetric/CLIA), Ceruloplasmin for Copper (Wilson's disease).",
            procedureHi = "लैब जांच: सीरम 25-OH विटामिन D, B12, फोलेट (CLIA), आयरन/TIBC/फेरिटिन तथा विल्सन रोग में सेरुलोप्लाज्मिन।",
            topics = listOf(
                topicNode("biochem_vit_t1", "Fat-Soluble & Water-Soluble Vitamins", "वसा एवं जल घुलनशील विटामिन", "Coenzyme forms (TPP, FAD, NAD, CoA, PLP, Biotin, THF) and classic deficiencies.", "प्रमुख कोएंजाइम रूप एवं कमी से होने वाले रोग।", listOf("Vit K: Factors II, VII, IX, X" to "विटामिन K: क्लॉटिंग फैक्टर 2, 7, 9, 10", "B3 (Niacin): Pellagra 3Ds" to "नियासिन कमी: पेलाग्रा")),
                topicNode("biochem_vit_t2", "Minerals & Iron Profile", "खनिज एवं आयरन प्रोफाइल", "Calcium/Phosphate homeostasis (PTH, Calcitriol), Iron (Ferritin/Transferrin), Copper (Wilson's), Zinc.", "कैल्शियम, आयरन (फेरिटिन), कॉपर व जिंक।", listOf("Ferritin = Best iron store marker" to "फेरिटिन: सर्वोत्तम आयरन भंडार संकेतक", "Wilson Disease: Low Ceruloplasmin" to "विल्सन रोग: कम सेरुलोप्लाज्मिन"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Calcium (Total)", "8.5 - 10.5 mg/dL", "Ionized Ca2+: 4.5 - 5.3 mg/dL (Active form)"),
                ReferenceRangeRow("Serum Phosphorus", "2.5 - 4.5 mg/dL (Adults)", "Higher in children (4.0 - 7.0 mg/dL)"),
                ReferenceRangeRow("25-(OH) Vitamin D", "30 - 100 ng/mL (Sufficient)", "Deficiency < 20 ng/mL -> Rickets/Osteomalacia"),
                ReferenceRangeRow("Vitamin B12", "200 - 900 pg/mL", "Deficiency -> Megaloblastic anemia + neuropathy"),
                ReferenceRangeRow("Serum Ferritin", "M: 30-400 | F: 15-150 ng/mL", "Earliest indicator of iron deficiency")
            ),
            tableHeaders = listOf("Vitamin", "Coenzyme / Active Form", "Deficiency Disease"),
            tableRows = listOf(
                ComparisonTableRow("Vit B1 (Thiamine)", "TPP", "Beriberi & Wernicke-Korsakoff"),
                ComparisonTableRow("Vit B3 (Niacin)", "NAD+ / NADP+", "Pellagra (Dermatitis, Diarrhea, Dementia)"),
                ComparisonTableRow("Vit C (Ascorbic Acid)", "Collagen hydroxylation", "Scurvy (bleeding gums, poor wound healing)"),
                ComparisonTableRow("Vit K", "Gamma-carboxylase cofactor", "Hemorrhagic disease (Prolonged PT)")
            ),
            highYieldPointsEn = listOf(
                "Vitamin K is required for gamma-carboxylation of clotting factors II, VII, IX, X, Protein C, and Protein S.",
                "Vitamin C enhances non-heme iron absorption by reducing Fe3+ to Fe2+.",
                "Vitamin B12 requires Intrinsic Factor (secreted by gastric parietal cells) for absorption in the terminal ileum."
            ),
            highYieldPointsHi = listOf(
                "विटामिन K क्लॉटिंग फैक्टर II, VII, IX, X के संश्लेषण हेतु आवश्यक है।",
                "विटामिन C आयरन के अवशोषण को बढ़ाता है।"
            ),
            revisionNotesEn = listOf("Vit A: Night blindness & Bitot spots; Vit D: Rickets/Osteomalacia.", "Zinc deficiency causes Acrodermatitis enteropathica."),
            revisionNotesHi = listOf("विटामिन A: रतौंधी; विटामिन D: रिकेट्स; विटामिन C: स्कर्वी।")
        ),
        masterChapter(
            id = "biochem_lft",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 5: Organ Function Tests",
            orderIndex = 15,
            titleEn = "Liver Function Tests",
            titleHi = "लिवर फंक्शन टेस्ट (LFT)",
            summaryEn = "Complete hepatic panel: Total/Direct/Indirect Bilirubin, AST (SGOT), ALT (SGPT), ALP, GGT, Total Protein, Albumin, A:G ratio, Prothrombin Time (PT/INR), and differentiation of Pre-hepatic, Hepatic, and Post-hepatic jaundice.",
            summaryHi = "पूर्ण LFT पैनल: बिलिरुबिन (कुल/डायरेक्ट/इनडायरेक्ट), AST, ALT, ALP, GGT, एल्ब्यूमिन, A:G अनुपात, PT/INR और तीन प्रकार के पीलिया में अंतर।",
            principleEn = "ALT/AST assess hepatocellular injury (ALT more liver-specific); ALP + GGT assess cholestasis/biliary obstruction; Albumin & PT assess hepatic synthetic capacity.",
            principleHi = "ALT/AST यकृत कोशिका क्षति, ALP+GGT पित्त अवरोध और एल्ब्यूमिन+PT यकृत की संश्लेषण क्षमता दर्शाते हैं।",
            procedureEn = "1. Collect fasting non-hemolyzed serum protected from light.\n2. Run Jendrassik-Grof Bilirubin, IFCC kinetic AST/ALT (340 nm), pNPP ALP (405 nm), Biuret TP, and BCG Albumin.\n3. Interpret enzyme ratios (De Ritis AST/ALT, ALP/GGT).",
            procedureHi = "1. प्रकाश से सुरक्षित बिना हीमोलाइसिस वाला सीरम लें।\n2. बिलिरुबिन, AST, ALT, ALP, GGT और एल्ब्यूमिन मापें।",
            topics = listOf(
                topicNode("biochem_lft_t1", "Markers of Injury, Cholestasis & Synthesis", "क्षति, कोलेस्टेसिस व संश्लेषण मार्कर", "Transaminases, ALP/GGT/5'-NT, Albumin & PT.", "ट्रांसएमिनेज, ALP/GGT और एल्ब्यूमिन।", listOf("De Ritis Ratio (AST:ALT > 2 = Alcoholic)" to "डी रिटिस अनुपात (अल्कोहलिक लिवर)", "GGT differentiates hepatic vs bone ALP" to "GGT: लिवर बनाम बोन ALP अंतर")),
                topicNode("biochem_lft_t2", "Differential Diagnosis of Jaundice", "पीलिया (Jaundice) का विभेदक निदान", "Pre-hepatic (hemolytic), Hepatic (hepatitis), Post-hepatic (obstructive).", "प्री-हिपैटिक, हिपैटिक व पोस्ट-हिपैटिक पीलिया।", listOf("Van den Bergh Reaction Patterns" to "वैन डेन बर्ग परीक्षण", "Urine Bilirubin & Urobilinogen Findings" to "मूत्र बिलिरुबिन व यूरोबिलिनोजेन"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total Bilirubin", "0.2 - 1.2 mg/dL", "Direct: 0.0 - 0.3 mg/dL; Indirect: 0.2 - 0.9 mg/dL"),
                ReferenceRangeRow("ALT (SGPT)", "7 - 56 U/L (M slightly > F)", "Cytosolic; more specific for liver"),
                ReferenceRangeRow("AST (SGOT)", "10 - 40 U/L", "Mitochondrial + Cytosolic (Liver, Heart, Muscle)"),
                ReferenceRangeRow("Serum ALP", "44 - 147 U/L (Adults)", "Markedly elevated (>3x) in obstructive jaundice"),
                ReferenceRangeRow("Serum GGT", "M: 8-61 | F: 5-36 U/L", "Sensitive marker of alcoholism & biliary obstruction")
            ),
            tableHeaders = listOf("Parameter", "Hemolytic Jaundice", "Obstructive Jaundice"),
            tableRows = listOf(
                ComparisonTableRow("Dominant Bilirubin", "Indirect (Unconjugated)", "Direct (Conjugated)"),
                ComparisonTableRow("Urine Bilirubin", "Absent (Acholuric)", "Strongly Positive (Dark tea urine)"),
                ComparisonTableRow("Urine Urobilinogen", "Markedly Increased", "Absent / Decreased (Clay-colored stool)"),
                ComparisonTableRow("Serum ALP & GGT", "Normal", "Markedly Elevated")
            ),
            highYieldPointsEn = listOf(
                "ALT (SGPT) is more specific for liver parenchymal damage than AST (SGOT).",
                "De Ritis ratio (AST/ALT) > 2 is classic for Alcoholic Liver Disease.",
                "Elevated ALP + Elevated GGT confirms hepatobiliary origin; Elevated ALP + Normal GGT suggests bone disease."
            ),
            highYieldPointsHi = listOf(
                "ALT (SGPT) यकृत क्षति के लिए AST से अधिक विशिष्ट है।",
                "ऑब्सट्रक्टिव पीलिया में डायरेक्ट बिलिरुबिन, ALP और GGT बहुत बढ़ जाते हैं तथा मल मिट्टी के रंग का होता है।"
            ),
            revisionNotesEn = listOf("Clinical jaundice appears when Total Bilirubin > 2.0 - 2.5 mg/dL.", "PT is the earliest synthetic marker to rise in acute liver failure."),
            revisionNotesHi = listOf("बिलिरुबिन > 2.5 mg/dL होने पर क्लिनिकल पीलिया दिखता है।")
        ),
        masterChapter(
            id = "biochem_kft",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 5: Organ Function Tests",
            orderIndex = 16,
            titleEn = "Kidney Function Tests",
            titleHi = "किडनी फंक्शन टेस्ट (KFT / RFT)",
            summaryEn = "Glomerular and tubular function assessment: Serum Creatinine, Blood Urea/BUN, Uric Acid, Creatinine Clearance & eGFR (Cockcroft-Gault / CKD-EPI), Cystatin C, Microalbuminuria, and Pre-renal vs Renal azotemia.",
            summaryHi = "सीरम क्रिएटिनिन, ब्लड यूरिया/BUN, यूरिक एसिड, क्रिएटिनिन क्लीयरेंस, eGFR, सिस्टैटिन-C, माइक्रोएल्ब्यूमिन्यूरिया और प्री-रीनल बनाम रीनल एजोटेमिया।",
            principleEn = "Creatinine Clearance = (U x V) / P (mL/min), where U = urine creatinine, V = urine flow (mL/min), P = plasma creatinine. Inulin clearance is the gold-standard GFR measure.",
            principleHi = "क्रिएटिनिन क्लीयरेंस = (U x V) / P। इनुलिन क्लीयरेंस GFR मापन का गोल्ड स्टैंडर्ड है।",
            procedureEn = "1. Modified Jaffe Kinetic method (520 nm) or Enzymatic Creatinine assay.\n2. Urease-GLDH for Urea; Uricase-POD for Uric Acid.\n3. Collect 24-hr timed urine + mid-collection serum for Creatinine Clearance.",
            procedureHi = "1. क्रिएटिनिन हेतु मॉडिफाइड जाफे काइनेटिक (520 nm) या एंजाइमैटिक विधि।\n2. यूरिक एसिड हेतु यूरिकेज-POD विधि।\n3. क्लीयरेंस हेतु 24 घंटे का मूत्र + सीरम लें।",
            topics = listOf(
                topicNode("biochem_kft_t1", "Glomerular Filtration Markers", "ग्लोमेरुलर निस्यंदन मार्कर", "Inulin (gold standard), Creatinine (routine), Cystatin C (muscle-independent).", "इनुलिन, क्रिएटिनिन और सिस्टैटिन-C।", listOf("Jaffe Interferences: Ketones, Bilirubin, Cephalosporins" to "जाफे विधि के हस्तक्षेप", "Microalbuminuria (30-300 mg/day) in Diabetes" to "डायबिटिक नेफ्रोपैथी में माइक्रोएल्ब्यूमिन्यूरिया")),
                topicNode("biochem_kft_t2", "Tubular Tests & Uric Acid", "ट्यूबलर टेस्ट एवं यूरिक एसिड", "Specific gravity, osmolality, PAH clearance (RPF), and Gout (hyperuricemia).", "स्पेसिफिक ग्रेविटी, PAH क्लीयरेंस और गाउट।", listOf("BUN:Creatinine Ratio > 20:1 = Pre-renal" to "BUN:क्रिएटिनिन > 20:1 = प्री-रीनल", "Uric Acid = End product of Purine catabolism" to "यूरिक एसिड: प्यूरीन का अंतिम उत्पाद"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Creatinine", "M: 0.7-1.3 | F: 0.6-1.1 mg/dL", "Depends on muscle mass; rises late (~50% GFR loss)"),
                ReferenceRangeRow("Creatinine Clearance", "M: 95-140 | F: 85-125 mL/min", "Normal GFR ~125 mL/min/1.73m2"),
                ReferenceRangeRow("Serum Uric Acid", "M: 3.5-7.2 | F: 2.6-6.0 mg/dL", "Elevated in Gout (MSU needle crystals)"),
                ReferenceRangeRow("Microalbuminuria", "30 - 300 mg/24 hr (ACR 30-300 mg/g)", "Earliest marker of diabetic nephropathy")
            ),
            highYieldPointsEn = listOf(
                "Inulin clearance is the GOLD STANDARD for GFR; Para-aminohippurate (PAH) measures Renal Plasma Flow (RPF).",
                "Microalbuminuria (30-300 mg/day) is the earliest detectable sign of diabetic nephropathy.",
                "BUN:Creatinine ratio > 20:1 indicates Pre-renal azotemia (dehydration, GI hemorrhage)."
            ),
            highYieldPointsHi = listOf(
                "इनुलिन क्लीयरेंस GFR का गोल्ड स्टैंडर्ड है; PAH रीनल प्लाज्मा फ्लो मापता है।",
                "माइक्रोएल्ब्यूमिन्यूरिया (30-300 mg/दिन) डायबिटिक नेफ्रोपैथी का सबसे पहला संकेत है।"
            ),
            revisionNotesEn = listOf("Creatinine is superior to Urea because it is unaffected by diet.", "Cystatin C is independent of muscle mass."),
            revisionNotesHi = listOf("क्रिएटिनिन आहार से प्रभावित नहीं होता इसलिए यूरिया से बेहतर मार्कर है।")
        ),
        masterChapter(
            id = "biochem_tft",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 5: Organ Function Tests",
            orderIndex = 17,
            titleEn = "Thyroid Function Tests",
            titleHi = "थायरॉइड फंक्शन टेस्ट (TFT)",
            summaryEn = "Hypothalamic-Pituitary-Thyroid (HPT) axis, synthesis of T3 and T4 (iodine organification), Free vs Total T3/T4, ultrasensitive TSH as first-line screen, Anti-TPO/TRAb antibodies, and Hypo vs Hyperthyroidism patterns.",
            summaryHi = "HPT अक्ष, T3 व T4 संश्लेषण, फ्री बनाम टोटल T3/T4, प्रथम-पंक्ति जांच के रूप में TSH, एंटी-TPO एंटीबॉडी तथा हाइपो बनाम हाइपरथायरॉइडिज्म पैटर्न।",
            principleEn = "Negative feedback loop: Low Free T4 stimulates anterior pituitary to secrete high TSH (Primary Hypothyroidism); High Free T4 suppresses TSH (Primary Hyperthyroidism). Measured by CLIA/ECLIA.",
            principleHi = "नेगेटिव फीडबैक: प्राथमिक हाइपोथायरॉइडिज्म में TSH बढ़ता और T3/T4 घटते हैं; हाइपरथायरॉइडिज्म में TSH बहुत कम और T3/T4 बढ़े होते हैं।",
            procedureEn = "Collect serum in plain/SST tube (avoid biotin supplements 48 hrs prior as high biotin interferes with streptavidin-biotin CLIA assays). Run 3rd-generation TSH + FT4/FT3.",
            procedureHi = "प्लेन/SST ट्यूब में सीरम लें (जांच से 48 घंटे पहले बायोटिन सप्लीमेंट से बचें) और CLIA द्वारा TSH, FT4, FT3 मापें।",
            topics = listOf(
                topicNode("biochem_tft_t1", "Thyroid Hormones & Binding Proteins", "थायरॉइड हार्मोन एवं बाइंडिंग प्रोटीन", "T4 is predominant circulating form; T3 is 3-4x more biologically active; TBG carries 70%.", "T3 जैविक रूप से अधिक सक्रिय है; 70% हार्मोन TBG से बंधे होते हैं।", listOf("Free T4 unaffected by pregnancy TBG rise" to "गर्भावस्था में FT4 अधिक विश्वसनीय", "Reverse T3 (rT3) inactive" to "रिवर्स T3 निष्क्रिय")),
                topicNode("biochem_tft_t2", "Clinical TFT Interpretation & Antibodies", "TFT व्याख्या एवं ऑटोएंटीबॉडी", "Primary vs Secondary disorders, Subclinical disease, Hashimoto's (Anti-TPO), Graves' (TRAb).", "प्राथमिक/द्वितीयक विकार, हाशिमोटो व ग्रेव्स रोग।", listOf("Hashimoto Thyroiditis: High Anti-TPO" to "हाशिमोटो: एंटी-TPO पॉजिटिव", "Graves Disease: TSH-Receptor Ab (TRAb)" to "ग्रेव्स रोग: TRAb पॉजिटिव"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum TSH (Adult)", "0.4 - 4.5 uIU/mL (mIU/L)", "Best single screening test for thyroid status"),
                ReferenceRangeRow("Free T4 (FT4)", "0.8 - 1.8 ng/dL", "Biologically active thyroxine"),
                ReferenceRangeRow("Free T3 (FT3)", "2.3 - 4.2 pg/mL", "Elevated early in T3-toxicosis")
            ),
            tableHeaders = listOf("Condition", "Serum TSH", "Free T4 / T3"),
            tableRows = listOf(
                ComparisonTableRow("Primary Hypothyroidism", "HIGH (> 4.5)", "LOW"),
                ComparisonTableRow("Primary Hyperthyroidism", "SUPPRESSED (< 0.1)", "HIGH"),
                ComparisonTableRow("Subclinical Hypothyroidism", "HIGH", "Normal"),
                ComparisonTableRow("Secondary Hypothyroidism (Pituitary)", "LOW / Normal", "LOW")
            ),
            highYieldPointsEn = listOf(
                "Serum TSH is the MOST SENSITIVE single first-line screening test for primary thyroid disorders.",
                "Free T4 is preferred over Total T4 in pregnancy because elevated Estrogen increases TBG.",
                "T3 is the most biologically active thyroid hormone; peripheral conversion of T4 -> T3 is done by 5'-Deiodinase."
            ),
            highYieldPointsHi = listOf(
                "प्राथमिक थायरॉइड रोग के लिए TSH सबसे संवेदनशील स्क्रीनिंग जांच है।",
                "T3 सबसे अधिक जैविक रूप से सक्रिय थायरॉइड हार्मोन है।"
            ),
            revisionNotesEn = listOf("Anti-TPO = Hashimoto's; TRAb = Graves' disease.", "High Biotin interferes with streptavidin-based CLIA TFT kits."),
            revisionNotesHi = listOf("एंटी-TPO: हाशिमोटो रोग; TRAb: ग्रेव्स रोग।")
        ),
        masterChapter(
            id = "biochem_cardiac_markers",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 5: Organ Function Tests",
            orderIndex = 18,
            titleEn = "Cardiac Markers",
            titleHi = "कार्डियक बायोमार्कर (Cardiac Markers)",
            summaryEn = "Biomarkers of Acute Myocardial Infarction (Myoglobin, Cardiac Troponin I & T, CK-MB, AST, LDH), Heart Failure (BNP & NT-proBNP), and Cardiovascular risk (hs-CRP, Homocysteine, Lp(a)) with rise/peak/return kinetics.",
            summaryHi = "हार्ट अटैक (AMI) के बायोमार्कर (मायोग्लोबिन, ट्रोपोनिन I व T, CK-MB, LDH), हार्ट फेल्योर (BNP/NT-proBNP) और जोखिम मार्कर (hs-CRP) की समय-सीमा।",
            principleEn = "Myocardial necrosis releases intracellular structural proteins (Troponins) and enzymes (CK-MB) into circulation at predictable timelines. High-sensitivity Troponin (hs-cTnI/T) detects injury within 1-3 hours.",
            principleHi = "मायोकार्डियल नेक्रोसिस से ट्रोपोनिन और CK-MB रक्त में मुक्त होते हैं। hs-ट्रोपोनिन 1-3 घंटे में क्षति पकड़ लेता है।",
            procedureEn = "Draw serial STAT samples at 0 hr (admission), 3 hr, and 6 hr in heparin/serum tube. Measure hs-cTnI/T by rapid CLIA/POCT; check delta rise/fall > 20%.",
            procedureHi = "भर्ती समय (0 घंटा), 3 घंटे व 6 घंटे पर सीरियल सैंपल लेकर hs-ट्रोपोनिन की जांच करें।",
            topics = listOf(
                topicNode("biochem_card_t1", "AMI Biomarker Kinetics", "AMI मार्कर की समय-सीमा", "Earliest (Myoglobin), Gold Standard (Troponin I/T), Re-infarction (CK-MB).", "सबसे पहला मायोग्लोबिन, गोल्ड स्टैंडर्ड ट्रोपोनिन, पुनः अटैक में CK-MB।", listOf("hs-cTnI: Rise 1-3h, Peak 12-24h, Persist 7-10d" to "ट्रोपोनिन-I: 7-10 दिन तक बढ़ा रहता है", "CK-MB normalizes in 48-72 hrs (Re-MI)" to "CK-MB: 48-72 घंटे में सामान्य")),
                topicNode("biochem_card_t2", "Heart Failure & Risk Markers", "हार्ट फेल्योर व जोखिम मार्कर", "BNP & NT-proBNP (ventricular stretch), hs-CRP (<1 low, >3 mg/L high risk).", "BNP/NT-proBNP और hs-CRP।", listOf("BNP < 100 pg/mL rules out acute HF" to "BNP < 100: हार्ट फेल्योर की संभावना कम", "Homocysteine & Lipoprotein(a)" to "होमोसिस्टीन एवं Lp(a)"))
            ),
            tableHeaders = listOf("Cardiac Marker", "First Rise / Peak", "Returns to Normal & Key Role"),
            tableRows = listOf(
                ComparisonTableRow("Myoglobin", "1 - 2 hr / 6 - 9 hr", "24 hr • Earliest marker (low specificity)"),
                ComparisonTableRow("Troponin I / T", "2 - 4 hr (hs: 1-3h) / 12-24 hr", "7 - 14 days • Gold standard (100% cardiac specific)"),
                ComparisonTableRow("CK-MB", "3 - 6 hr / 12 - 24 hr", "48 - 72 hr • Best marker for RE-INFARCTION"),
                ComparisonTableRow("LDH (LDH1>LDH2)", "12 - 24 hr / 48 - 72 hr", "7 - 10 days • Late presentation MI")
            ),
            highYieldPointsEn = listOf(
                "Cardiac Troponin I (cTnI) is the GOLD-STANDARD biomarker for Acute Myocardial Infarction (AMI).",
                "Myoglobin is the EARLIEST marker to rise after MI (1-2 hours), but is non-specific (also in skeletal muscle).",
                "CK-MB is the best marker to detect RE-INFARCTION (second heart attack within 3-7 days) because it returns to normal within 48-72 hours."
            ),
            highYieldPointsHi = listOf(
                "कार्डियक ट्रोपोनिन-I हार्ट अटैक का गोल्ड स्टैंडर्ड मार्कर है।",
                "मायोग्लोबिन सबसे पहले बढ़ता है; CK-MB री-इन्फार्क्शन (दुबारा अटैक) की सर्वोत्तम जांच है।"
            ),
            revisionNotesEn = listOf("BNP / NT-proBNP = Ventricular Heart Failure marker.", "hs-CRP > 3.0 mg/L indicates high cardiovascular risk."),
            revisionNotesHi = listOf("BNP/NT-proBNP हार्ट फेल्योर का मुख्य मार्कर है।")
        ),
        masterChapter(
            id = "biochem_pancreatic",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 5: Organ Function Tests",
            orderIndex = 19,
            titleEn = "Pancreatic Function Tests",
            titleHi = "अग्नाशय फंक्शन टेस्ट (Pancreatic Function Tests)",
            summaryEn = "Exocrine pancreatic enzymes (Serum Amylase, Serum Lipase, Fecal Elastase-1, Secretin-CCK stimulation test), Acute vs Chronic Pancreatitis lab findings, Macroamylasemia, and Endocrine islet tests (Insulin, C-Peptide).",
            summaryHi = "अग्नाशय के एक्सोक्राइन एंजाइम (एमाइलेज, लाइपेज, फेकल इलास्टेज), तीव्र बनाम जीर्ण अग्नाशयशोथ और एंडोक्राइन जांच (इंसुलिन, C-पेप्टाइड)।",
            principleEn = "In Acute Pancreatitis, Amylase rises in 2-12 hrs and normalizes in 3-5 days, while Lipase rises in 4-8 hrs, stays elevated 8-14 days, and is far more specific because Amylase also comes from salivary glands.",
            principleHi = "तीव्र अग्नाशयशोथ में लाइपेज एमाइलेज से अधिक विशिष्ट है और 8-14 दिन तक बढ़ा रहता है।",
            procedureEn = "Avoid citrate/oxalate/EDTA tubes for Amylase (they chelate Ca2+ required by Amylase!). Use plain serum or lithium heparin plasma. Diagnostic threshold: Lipase or Amylase >= 3x Upper Limit of Normal.",
            procedureHi = "एमाइलेज जांच में EDTA/सिट्रेट से बचें (कैल्शियम आवश्यक है); प्लेन सीरम या हेपरिन प्लाज्मा लें।",
            topics = listOf(
                topicNode("biochem_panc_t1", "Acute Pancreatitis: Lipase vs Amylase", "लाइपेज बनाम एमाइलेज", "Lipase specificity > Amylase; Amylase-to-Creatinine clearance ratio (ACCR).", "लाइपेज अधिक विशिष्ट; मैक्रोएमाइलेसीमिया।", listOf("Salivary Mumps raises Amylase, NOT Lipase" to "मम्प्स में एमाइलेज बढ़ता है, लाइपेज नहीं", "Hypocalcemia = Poor prognosis (Ranson)" to "कम कैल्शियम: गंभीर संकेत")),
                topicNode("biochem_panc_t2", "Chronic Pancreatitis & Endocrine Tests", "जीर्ण अग्नाशयशोथ एवं C-पेप्टाइड", "Fecal Elastase-1 (most practical non-invasive test), Steatorrhea (Sudan III), C-Peptide.", "फेकल इलास्टेज-1, स्टियटोरिया व C-पेप्टाइड।", listOf("C-Peptide distinguishes endogenous vs exogenous insulin" to "C-पेप्टाइड: आंतरिक इंसुलिन जांच", "Sweat Chloride > 60 mmol/L = Cystic Fibrosis" to "स्वेट क्लोराइड: सिस्टिक फाइब्रोसिस"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Amylase", "28 - 100 U/L", "Requires Ca2+ and Cl- as activators"),
                ReferenceRangeRow("Serum Lipase", "13 - 60 U/L", "Most sensitive & specific for acute pancreatitis"),
                ReferenceRangeRow("Fasting C-Peptide", "0.8 - 3.1 ng/mL", "Low in Type 1 DM & factitious insulin injection")
            ),
            highYieldPointsEn = listOf(
                "Serum Lipase is MORE SPECIFIC and remains elevated longer than Serum Amylase in Acute Pancreatitis.",
                "Amylase requires Calcium (Ca2+) for activity; therefore EDTA, Citrate, and Oxalate falsely LOWER amylase.",
                "Fecal Elastase-1 is the best non-invasive screening test for chronic exocrine pancreatic insufficiency."
            ),
            highYieldPointsHi = listOf(
                "तीव्र अग्नाशयशोथ में सीरम लाइपेज एमाइलेज से अधिक विशिष्ट है।",
                "EDTA या सिट्रेट ट्यूब में एमाइलेज का मान गलत कम आता है।"
            ),
            revisionNotesEn = listOf("Diagnostic pancreatitis cutoff: >= 3x ULN Lipase/Amylase.", "C-peptide is absent in pharmaceutical insulin vials."),
            revisionNotesHi = listOf("सामान्य से 3 गुना अधिक लाइपेज/एमाइलेज अग्नाशयशोथ का संकेत है।")
        ),
        masterChapter(
            id = "biochem_electrolytes_abg",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 6: Electrolytes & ABG",
            orderIndex = 20,
            titleEn = "Electrolytes and Acid-Base Balance",
            titleHi = "इलेक्ट्रोलाइट्स एवं अम्ल-क्षार संतुलन (ABG)",
            summaryEn = "Serum Na+, K+, Cl-, HCO3-, Anion Gap calculation, Direct vs Indirect ISE, Arterial Blood Gas (ABG) sampling in pre-heparinized syringe, and systematic interpretation of Metabolic/Respiratory Acidosis & Alkalosis.",
            summaryHi = "सोडियम, पोटैशियम, क्लोराइड, बाइकार्बोनेट, एनायन गैप, ISE सिद्धांत, ABG सैंपलिंग तथा मेटाबोलिक/श्वसन एसिडोसिस व अल्कलॉसिस की व्याख्या।",
            principleEn = "Ion-Selective Electrode (ISE) follows Nernst Equation (potential proportional to log ion activity). Anion Gap = Na+ - (Cl- + HCO3-) = 8 - 12 mEq/L. Blood buffers: HCO3-/H2CO3 (extracellular), Hb & Phosphate (intracellular).",
            principleHi = "ISE नर्न्स्ट समीकरण पर कार्य करता है। एनायन गैप = Na+ - (Cl- + HCO3-) = 8-12 mEq/L।",
            procedureEn = "1. For ABG, draw arterial blood (radial artery after Allen's test) anaerobically in pre-heparinized syringe, expel air bubbles, cap, transport on ice, analyze within 15 min.\n2. For serum electrolytes, avoid hemolysis and prolonged stasis.",
            procedureHi = "1. ABG हेतु एलन टेस्ट के बाद प्री-हेपरिनाइज्ड सिरिंज में धमनी रक्त लें, हवा के बुलबुले निकालें व 15 मिनट में जांचें।\n2. इलेक्ट्रोलाइट्स हेतु हीमोलाइसिस से बचें।",
            topics = listOf(
                topicNode("biochem_elec_t1", "Serum Electrolytes & ISE", "सीरम इलेक्ट्रोलाइट्स एवं ISE", "Na+ (major ECF cation), K+ (major ICF cation), Cl- (major ECF anion), Direct vs Indirect ISE.", "Na+, K+, Cl- तथा डायरेक्ट बनाम इनडायरेक्ट ISE।", listOf("Valinomycin membrane for K+ ISE" to "K+ ISE में वैलिनोमाइसिन झिल्ली", "Pseudohyponatremia in Indirect ISE (Lipemia)" to "लाइपेमिया में झूठा हाइपोनेट्रेमिया")),
                topicNode("biochem_elec_t2", "ABG Interpretation & Anion Gap", "ABG व्याख्या एवं एनायन गैप", "pH, pCO2, HCO3-, High Anion Gap Metabolic Acidosis (MUDPILES).", "pH, pCO2, HCO3- तथा हाई एनायन गैप एसिडोसिस।", listOf("Respiratory = pCO2 moves OPPOSITE to pH" to "श्वसन विकार: pCO2 और pH विपरीत दिशा में", "Metabolic = HCO3- moves SAME direction as pH" to "मेटाबोलिक: HCO3- और pH समान दिशा में"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Sodium (Na+)", "135 - 145 mEq/L (mmol/L)", "Major extracellular cation; regulates osmolality"),
                ReferenceRangeRow("Serum Potassium (K+)", "3.5 - 5.0 mEq/L", "Critical < 2.5 or > 6.5 (cardiac arrhythmia risk)"),
                ReferenceRangeRow("Serum Chloride (Cl-)", "98 - 106 mEq/L", "Major extracellular anion"),
                ReferenceRangeRow("Arterial pH / pCO2 / HCO3-", "pH 7.35-7.45 | pCO2 35-45 mmHg | HCO3- 22-26 mEq/L", "Anion Gap: 8 - 12 mEq/L")
            ),
            tableHeaders = listOf("Acid-Base Disorder", "Primary Change", "Compensatory Response"),
            tableRows = listOf(
                ComparisonTableRow("Metabolic Acidosis", "pH LOW, HCO3- LOW", "Hyperventilation -> pCO2 LOW"),
                ComparisonTableRow("Metabolic Alkalosis", "pH HIGH, HCO3- HIGH", "Hypoventilation -> pCO2 HIGH"),
                ComparisonTableRow("Respiratory Acidosis", "pH LOW, pCO2 HIGH", "Renal retention -> HCO3- HIGH"),
                ComparisonTableRow("Respiratory Alkalosis", "pH HIGH, pCO2 LOW", "Renal excretion -> HCO3- LOW")
            ),
            highYieldPointsEn = listOf(
                "Potassium (K+) ISE electrode uses a VALINOMYCIN liquid ion-exchange membrane.",
                "Air bubbles in an ABG syringe falsely DECREASE pCO2 and INCREASE pO2 and pH.",
                "Excess liquid heparin in an ABG syringe dilutes HCO3- and lowers pCO2; always use balanced dry lithium heparin."
            ),
            highYieldPointsHi = listOf(
                "पोटैशियम (K+) ISE में वैलिनोमाइसिन झिल्ली उपयोग होती है।",
                "ABG सिरिंज में हवा के बुलबुले pCO2 घटाते और pO2 व pH बढ़ाते हैं।"
            ),
            revisionNotesEn = listOf("Anion Gap = Na - (Cl + HCO3) = 8-12 mEq/L.", "High AG Acidosis: DKA, Lactic acidosis, Renal failure, Salicylates."),
            revisionNotesHi = listOf("एनायन गैप = Na - (Cl + HCO3) = 8-12 mEq/L।")
        ),
        masterChapter(
            id = "biochem_glucose_lft_kft",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 7: Diabetes & Diagnostic Assays",
            orderIndex = 21,
            titleEn = "Blood Glucose Estimation",
            titleHi = "रक्त ग्लूकोज मापन (Blood Glucose Estimation)",
            summaryEn = "Complete methods for blood glucose measurement: Hexokinase (Reference method), GOD-POD (routine enzymatic), Glucose Dehydrogenase (POCT glucometers), Folin-Wu & O-Toluidine (historical), HbA1c (HPLC/boronate), and ADA diagnostic criteria.",
            summaryHi = "रक्त ग्लूकोज मापन की सभी विधियां: हेक्सोकाइनेज (मानक विधि), GOD-POD (रूटीन), ग्लूकोज डिहाइड्रोजनेज, O-टॉल्यूडीन, HbA1c तथा ADA मधुमेह मानदंड।",
            principleEn = "GOD-POD: Glucose + O2 -> Gluconic acid + H2O2 (Glucose Oxidase); H2O2 + 4-AAP + Phenol -> Pink Quinoneimine dye (Peroxidase, 505 nm).\nHexokinase (Reference): Glucose + ATP -> G6P -> 6-Phosphogluconate + NADPH (measured at 340 nm).",
            principleHi = "GOD-POD सिद्धांत: ग्लूकोज ऑक्सीडेज व पेरोक्सीडेज गुलाबी क्विनोनइमाइन डाई बनाते हैं (505 nm)।\nहेक्सोकाइनेज (मानक विधि): NADPH का मापन 340 nm पर होता है।",
            procedureEn = "1. Collect blood in Grey-top tube (NaF + Potassium Oxalate) to inhibit enolase.\n2. Centrifuge at 3000 rpm for 10 min within 30 min.\n3. Mix 1000 uL GOD-POD reagent + 10 uL plasma/standard.\n4. Incubate 10 min at 37 C; read absorbance at 505 nm against reagent blank.",
            procedureHi = "1. ग्रे-टॉप ट्यूब (NaF + K-ऑक्सालेट) में रक्त लें।\n2. 3000 rpm पर 10 मिनट सेंट्रीफ्यूज करें।\n3. 1000 uL GOD-POD रिएजेंट + 10 uL प्लाज्मा मिलाकर 37 C पर 10 मिनट रखें।\n4. 505 nm पर रीडिंग लें।",
            topics = listOf(
                topicNode("biochem_glu_t1", "Enzymatic vs Chemical Glucose Methods", "एंजाइमैटिक बनाम रासायनिक विधियां", "Hexokinase (340 nm, Reference), GOD-POD (505 nm), O-Toluidine (630 nm, green), Folin-Wu.", "हेक्सोकाइनेज, GOD-POD, O-टॉल्यूडीन और फोलिन-वू।", listOf("Hexokinase = Most specific reference method" to "हेक्सोकाइनेज: सर्वोत्तम मानक विधि", "Whole blood glucose is 10-15% lower than plasma" to "होल ब्लड ग्लूकोज प्लाज्मा से 10-15% कम")),
                topicNode("biochem_glu_t2", "HbA1c & ADA Diabetes Criteria", "HbA1c एवं ADA मधुमेह मानदंड", "Glycated hemoglobin reflects 2-3 months glycemic control (RBC lifespan 120 days).", "HbA1c पिछले 2-3 माह की औसत शर्करा दर्शाता है।", listOf("HPLC = Gold standard for HbA1c" to "HbA1c हेतु HPLC गोल्ड स्टैंडर्ड", "Fasting >= 126 mg/dL or HbA1c >= 6.5% = DM" to "मधुमेह मानदंड: FBS >= 126 या HbA1c >= 6.5%"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Fasting Plasma Glucose (FPG)", "70 - 99 mg/dL (Normal)", "Prediabetes: 100-125; Diabetes: >= 126 mg/dL"),
                ReferenceRangeRow("2-Hr Postprandial (PPBS)", "< 140 mg/dL", "Diabetes: >= 200 mg/dL"),
                ReferenceRangeRow("HbA1c (NGSP)", "< 5.7% (Normal)", "Prediabetes: 5.7-6.4%; Diabetes: >= 6.5%"),
                ReferenceRangeRow("Critical Hypoglycemia", "< 50 mg/dL (< 40 in neonates)", "Immediate alert to clinician")
            ),
            tableHeaders = listOf("Method", "Wavelength", "Key Feature / Limitation"),
            tableRows = listOf(
                ComparisonTableRow("Hexokinase / G6PD", "340 nm (UV)", "Reference method; unaffected by ascorbic/uric acid"),
                ComparisonTableRow("GOD-POD (Trinder)", "505 nm (Pink)", "Most common routine lab method; Vit C lowers falsely"),
                ComparisonTableRow("O-Toluidine", "630 nm (Green)", "Corrosive/carcinogenic reagent; obsolete"),
                ComparisonTableRow("Folin-Wu", "420/680 nm", "Non-specific (measures non-glucose reducing substances)")
            ),
            flowchartSteps = listOf("Grey-Top Collection (NaF + K-Oxalate)", "Separate Plasma < 30 min", "GOD-POD / Hexokinase Assay", "Calculate (Abs Test / Abs Std) x 100", "Verify Critical Values (<50 or >450 mg/dL)"),
            highYieldPointsEn = listOf(
                "Hexokinase method is the international REFERENCE method for blood glucose estimation.",
                "Sodium Fluoride inhibits Enolase; without NaF, blood glucose falls by 5-7% (7-10 mg/dL) per hour at room temperature.",
                "Ion-exchange HPLC is the gold-standard method for HbA1c estimation; falsely low in hemolytic anemia."
            ),
            highYieldPointsHi = listOf(
                "हेक्सोकाइनेज विधि रक्त ग्लूकोज की मानक (Reference) विधि है।",
                "सोडियम फ्लोराइड के बिना कमरे के तापमान पर ग्लूकोज 5-7% प्रति घंटे घट जाता है।"
            ),
            revisionNotesEn = listOf("ADA DM criteria: FPG >= 126, 2-hr OGTT >= 200, Random >= 200 + symptoms, HbA1c >= 6.5%.", "Fructosamine reflects 2-3 weeks glucose control."),
            revisionNotesHi = listOf("मधुमेह मानदंड: FBS >= 126, PPBS >= 200, HbA1c >= 6.5%।")
        ),
        masterChapter(
            id = "biochem_ogtt",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 7: Diabetes & Diagnostic Assays",
            orderIndex = 22,
            titleEn = "OGTT (Oral Glucose Tolerance Test)",
            titleHi = "ओरल ग्लूकोज टॉलरेंस टेस्ट (OGTT)",
            summaryEn = "Indications, patient preparation (3-day normal carbohydrate diet >= 150 g/day, 8-12 hr overnight fast), standard adult 75 g glucose load (1.75 g/kg in children), Gestational Diabetes (GDM / DIPSI / IADPSG) criteria, and OGTT curve types.",
            summaryHi = "OGTT के संकेत, रोगी की तैयारी, 75 ग्राम ग्लूकोज लोड, गर्भावस्था मधुमेह (GDM/IADPSG/DIPSI) मानदंड तथा विभिन्न OGTT वक्र (Curves)।",
            principleEn = "Evaluates the body's ability to clear a standardized oral glucose load (75 g anhydrous glucose in 250-300 mL water consumed within 5 minutes) via plasma glucose measurements at 0, 1, and 2 hours.",
            principleHi = "250-300 mL पानी में 75 ग्राम ग्लूकोज पिलाकर 0, 1 व 2 घंटे पर रक्त शर्करा द्वारा शरीर की ग्लूकोज सहनशीलता जांची जाती है।",
            procedureEn = "1. Patient eats >= 150 g carbs/day for 3 days prior, fasts 8-12 hrs.\n2. Draw Fasting (0 hr) venous blood + urine.\n3. Give 75 g anhydrous glucose (or 82.5 g monohydrate) in 250-300 mL water over 5 min.\n4. Draw venous plasma at 1 hr and 2 hr (patient rests, no smoking/eating).",
            procedureHi = "1. 3 दिन सामान्य कार्बोहाइड्रेट आहार व 8-12 घंटे का उपवास।\n2. फास्टिंग (0 घंटा) रक्त लें।\n3. 75 ग्राम एनहाइड्रस ग्लूकोज 300 mL पानी में 5 मिनट में पिलाएं।\n4. 1 घंटे व 2 घंटे पर रक्त जांचें।",
            topics = listOf(
                topicNode("biochem_ogtt_t1", "Standard Adult & Pediatric OGTT Protocol", "मानक वयस्क व बाल OGTT प्रोटोकॉल", "75 g adult load; 1.75 g/kg (max 75 g) in children; contraindicated if FPG already >= 126 mg/dL.", "वयस्क में 75 ग्राम व बच्चों में 1.75 g/kg लोड।", listOf("Normal vs Impaired Glucose Tolerance (IGT)" to "सामान्य बनाम IGT (140-199 mg/dL)", "Renal Glycosuria (Normal blood, +Urine sugar)" to "रीनल ग्लाइकोसूरिया")),
                topicNode("biochem_ogtt_t2", "Gestational Diabetes Mellitus (GDM)", "गर्भावस्था मधुमेह (GDM) मानदंड", "IADPSG 75 g 1-step (24-28 weeks): Fasting >= 92, 1-hr >= 180, 2-hr >= 153 mg/dL; DIPSI (2-hr >= 140 mg/dL).", "IADPSG (92 / 180 / 153) और DIPSI (2 घंटे >= 140 mg/dL)।", listOf("Lag-Storage (Alimentary) Curve" to "लैग-स्टोरेज कर्व", "Flat Curve in Malabsorption/Hypothyroidism" to "फ्लैट कर्व (कुअवशोषण)"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Standard OGTT Fasting", "< 100 mg/dL", "IFG: 100-125; DM: >= 126 mg/dL"),
                ReferenceRangeRow("Standard OGTT 2-Hour", "< 140 mg/dL", "IGT: 140-199; DM: >= 200 mg/dL"),
                ReferenceRangeRow("GDM (IADPSG 75g)", "F: >= 92 | 1h: >= 180 | 2h: >= 153 mg/dL", "Any ONE abnormal value diagnoses GDM (24-28 wks)")
            ),
            highYieldPointsEn = listOf(
                "Standard adult OGTT dose is 75 g ANHYDROUS glucose (equivalent to 82.5 g glucose monohydrate).",
                "IADPSG GDM cutoffs (75 g at 24-28 weeks): Fasting >= 92, 1-hr >= 180, 2-hr >= 153 mg/dL.",
                "OGTT is NOT needed if fasting glucose is already >= 126 mg/dL on two occasions."
            ),
            highYieldPointsHi = listOf(
                "मानक वयस्क OGTT खुराक 75 ग्राम एनहाइड्रस ग्लूकोज (82.5 ग्राम मोनोहाइड्रेट) है।",
                "गर्भावस्था GDM (IADPSG) मानदंड: फास्टिंग >= 92, 1 घंटा >= 180, 2 घंटे >= 153 mg/dL।"
            ),
            revisionNotesEn = listOf("Children OGTT dose: 1.75 g/kg up to max 75 g.", "DIPSI (India) GDM cutoff: 2-hr >= 140 mg/dL irrespective of fasting."),
            revisionNotesHi = listOf("भारत में DIPSI GDM मानदंड: 2 घंटे >= 140 mg/dL।")
        ),
        masterChapter(
            id = "biochem_bilirubin",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 7: Diabetes & Diagnostic Assays",
            orderIndex = 23,
            titleEn = "Bilirubin Metabolism",
            titleHi = "बिलिरुबिन चयापचय (Bilirubin Metabolism)",
            summaryEn = "Heme breakdown in RES macrophages (Heme oxygenase -> Biliverdin -> Bilirubin), albumin transport, hepatic conjugation by UDP-Glucuronyl Transferase (UGT1A1), enterohepatic circulation, congenital hyperbilirubinemias, and Malloy-Evelyn / Jendrassik-Grof assays.",
            summaryHi = "हीम का बिलिवर्डिन व बिलिरुबिन में विखंडन, यकृत में UGT1A1 द्वारा कंजुगेशन, जन्मजात हाइपरबिलिरुबिनेमिया (गिल्बर्ट, क्रिगलर-नज्जर, डबिन-जॉनसन) तथा मैलॉय-एवलिन/जेंड्रासिक-ग्रोफ विधियां।",
            principleEn = "Diazo (Van den Bergh) Reaction: Conjugated (water-soluble) bilirubin reacts directly with diazotized sulfanilic acid forming azobilirubin (Direct); Unconjugated requires accelerator (Methanol in Malloy-Evelyn; Caffeine-benzoate in Jendrassik-Grof) for Total Bilirubin.",
            principleHi = "वैन डेन बर्ग अभिक्रिया: कंजुगेटेड बिलिरुबिन सीधे डायजो रिएजेंट से अभिक्रिया करता है; अनकंजुगेटेड के लिए मेथनॉल या कैफीन-बेंजोएट आवश्यक है।",
            procedureEn = "1. Protect specimen from light immediately (photodegradation converts bilirubin to lumirubin).\n2. Measure Direct Bilirubin without accelerator and Total Bilirubin with Caffeine-Benzoate (Jendrassik-Grof, 540-600 nm).\n3. Indirect Bilirubin = Total - Direct.",
            procedureHi = "1. सैंपल को धूप/तेज रोशनी से तुरंत बचाएं।\n2. जेंड्रासिक-ग्रोफ विधि से टोटल और डायरेक्ट बिलिरुबिन मापें।\n3. इनडायरेक्ट = टोटल - डायरेक्ट।",
            topics = listOf(
                topicNode("biochem_bili_t1", "Heme Catabolism & Conjugation", "हीम विखंडन एवं कंजुगेशन", "1 g Hb yields ~35 mg bilirubin; UGT1A1 forms bilirubin diglucuronide.", "1 ग्राम Hb से लगभग 35 mg बिलिरुबिन बनता है।", listOf("Unconjugated = Lipid-soluble (Kernicterus risk)" to "अनकंजुगेटेड: वसा-घुलनशील (कर्निक्टेरस जोखिम)", "Stercobilin (brown stool) & Urobilin (yellow urine)" to "स्टर्कोबिलिन व यूरोबिलिन")),
                topicNode("biochem_bili_t2", "Congenital Hyperbilirubinemias & Assays", "जन्मजात पीलिया विकार एवं जांच विधियां", "Gilbert & Crigler-Najjar (Unconjugated) vs Dubin-Johnson & Rotor (Conjugated).", "गिल्बर्ट व क्रिगलर-नज्जर बनाम डबिन-जॉनसन व रोटर।", listOf("Crigler-Najjar Type I: Complete UGT1A1 absence" to "क्रिगलर-नज्जर टाइप I: UGT1A1 पूर्ण अनुपस्थित", "Dubin-Johnson: Black liver (MRP2 defect)" to "डबिन-जॉनसन: काला लिवर"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total Bilirubin (Adult)", "0.2 - 1.2 mg/dL", "Direct: 0.0 - 0.3 mg/dL; Indirect: 0.2 - 0.9 mg/dL"),
                ReferenceRangeRow("Neonatal Physiological Jaundice", "Peaks < 12 mg/dL (Day 3-5)", "Phototherapy (450 nm blue light) converts to lumirubin")
            ),
            flowchartSteps = listOf("Senescent RBC -> Heme (RES Macrophage)", "Heme -> Biliverdin -> Unconjugated Bilirubin", "Albumin Transport -> Liver Hepatocyte", "Conjugation via UGT1A1 (Bilirubin Diglucuronide)", "Bile -> Gut Bacteria -> Urobilinogen -> Stercobilin / Urine Urobilin"),
            highYieldPointsEn = listOf(
                "Jendrassik-Grof method (uses Caffeine-Sodium Benzoate accelerator) is the preferred reference method over Malloy-Evelyn (Methanol).",
                "Phototherapy in neonatal jaundice uses blue light (~450 nm) to convert unconjugated bilirubin into water-soluble Lumirubin.",
                "Delta-bilirubin is conjugated bilirubin covalently bound to albumin (long half-life ~14-21 days)."
            ),
            highYieldPointsHi = listOf(
                "जेंड्रासिक-ग्रोफ विधि में कैफीन-सोडियम बेंजोएट त्वरक का उपयोग होता है।",
                "नवजात पीलिया में फोटोथेरेपी (450 nm नीला प्रकाश) बिलिरुबिन को जल-घुलनशील ल्यूमिरुबिन में बदलता है।"
            ),
            revisionNotesEn = listOf("Indirect = Total - Direct.", "Unconjugated bilirubin NEVER appears in urine (bound to albumin)."),
            revisionNotesHi = listOf("अनकंजुगेटेड बिलिरुबिन मूत्र में कभी नहीं आता।")
        ),
        masterChapter(
            id = "biochem_colorimetry",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 8: Analytical Techniques & QC",
            orderIndex = 24,
            titleEn = "Colorimetry",
            titleHi = "कलरीमेट्री (Colorimetry)",
            summaryEn = "Beer-Lambert's Law (A = e*c*l), Absorbance vs Transmittance (A = 2 - log10 %T), components of photoelectric colorimeter (Tungsten lamp, colored glass filter, cuvette, photocell), complementary colors, and blanking.",
            summaryHi = "बीयर-लैम्बर्ट नियम, अवशोषण बनाम पारगम्यता (A = 2 - log %T), कलरीमीटर के भाग (टंगस्टन लैंप, फिल्टर, क्यूवेट, फोटोसेल), पूरक रंग और ब्लैंक।",
            principleEn = "Beer's Law: Absorbance is proportional to solute concentration (c). Lambert's Law: Absorbance is proportional to path length (l = 1 cm). Combined: A = e * c * l. Unknown Conc = (Abs Test / Abs Std) x Conc Std.",
            principleHi = "बीयर-लैम्बर्ट नियम: अवशोषण सांद्रता और पथ लंबाई के समानुपाती होता है। अज्ञात सांद्रता = (टेस्ट OD / स्टैंडर्ड OD) x स्टैंडर्ड सांद्रता।",
            procedureEn = "1. Select complementary filter color (e.g., Green filter ~540 nm for Pink/Red solution).\n2. Zero instrument using Reagent Blank (sets 100% T = 0.000 A).\n3. Read Standard and Test in matched 1 cm optical cuvettes.",
            procedureHi = "1. विलयन के रंग का पूरक फिल्टर चुनें (लाल/गुलाबी के लिए हरा 540 nm)।\n2. रिएजेंट ब्लैंक से शून्य (0.000 OD) सेट करें।\n3. स्टैंडर्ड व टेस्ट की रीडिंग लें।",
            topics = listOf(
                topicNode("biochem_col_t1", "Beer-Lambert Law & Calculations", "बीयर-लैम्बर्ट नियम एवं गणना", "Linear relationship between Absorbance and Concentration; A = -log(T) = 2 - log(%T).", "A = 2 - log(%T) और सांद्रता गणना।", listOf("At 100% T -> A = 0; At 10% T -> A = 1" to "100% T पर A = 0; 10% T पर A = 1", "Deviations from Beer's Law (high conc/turbidity)" to "बीयर नियम के विचलन")),
                topicNode("biochem_col_t2", "Colorimeter Parts & Complementary Filters", "कलरीमीटर के भाग एवं पूरक फिल्टर", "Tungsten visible light (380-760 nm), broad bandpass glass filters, phototube.", "टंगस्टन लैंप, ग्लास फिल्टर और फोटोसेल।", listOf("Green Filter (520-540 nm) -> Red/Pink Solution" to "हरा फिल्टर -> लाल/गुलाबी घोल", "Red Filter (630 nm) -> Blue/Green Solution" to "लाल फिल्टर -> नीला/हरा घोल"))
            ),
            tableHeaders = listOf("Solution Color", "Complementary Filter", "Wavelength (nm)"),
            tableRows = listOf(
                ComparisonTableRow("Yellow", "Violet / Blue", "400 - 450 nm"),
                ComparisonTableRow("Pink / Red (GOD-POD, Biuret, Hb)", "Green", "505 - 540 nm"),
                ComparisonTableRow("Blue / Green (BCG Albumin)", "Red / Orange", "620 - 660 nm")
            ),
            flowchartSteps = listOf("Tungsten Lamp (Visible Light)", "Condensing Lens & Slit", "Colored Glass Filter", "1 cm Glass Cuvette", "Photocell / Photodiode -> Digital Readout"),
            highYieldPointsEn = listOf(
                "A = 2 - log10(%T). When %Transmittance = 10%, Absorbance = 1.0.",
                "Colorimeter uses colored glass filters (broad bandwidth 30-50 nm) and works ONLY in the visible range (400-700 nm).",
                "Reagent blank corrects for absorbance contributed by the reagent itself."
            ),
            highYieldPointsHi = listOf(
                "A = 2 - log10(%T); 10% T पर अवशोषण 1.0 होता है।",
                "कलरीमीटर केवल दृश्य प्रकाश (400-700 nm) और ग्लास फिल्टर का उपयोग करता है।"
            ),
            revisionNotesEn = listOf("Conc = (OD Test / OD Std) x Conc Std.", "Always wipe cuvette exterior and hold by frosted sides."),
            revisionNotesHi = listOf("क्यूवेट को हमेशा फ्रॉस्टेड किनारे से पकड़ें।")
        ),
        masterChapter(
            id = "biochem_spectrophotometry",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 8: Analytical Techniques & QC",
            orderIndex = 25,
            titleEn = "Spectrophotometry",
            titleHi = "स्पेक्ट्रोफोटोमेट्री (Spectrophotometry)",
            summaryEn = "UV-Visible spectrophotometer optics (Deuterium/Hydrogen UV lamp <340 nm, Tungsten visible lamp), Monochromators (Prism & Diffraction Grating), Quartz vs Glass cuvettes, Photomultiplier Tube (PMT), Atomic Absorption (AAS), and Fluorometry.",
            summaryHi = "UV-विजिबल स्पेक्ट्रोफोटोमीटर (ड्यूटेरियम व टंगस्टन लैंप), प्रिज्म व डिफ्रैक्शन ग्रेटिंग मोनोक्रोमेटर, क्वार्ट्ज बनाम ग्लास क्यूवेट, PMT और AAS।",
            principleEn = "Isolates monochromatic light of narrow spectral bandwidth (<2-5 nm) across both UV (200-380 nm) and Visible (380-760 nm) spectra using a diffraction grating or prism, enabling NADH kinetic enzyme assays at 340 nm.",
            principleHi = "प्रिज्म या डिफ्रैक्शन ग्रेटिंग द्वारा बहुत संकीर्ण तरंगदैर्ध्य (UV और विजिबल दोनों) प्राप्त होती है जिससे 340 nm पर NADH एंजाइम जांच संभव होती है।",
            procedureEn = "1. Select Deuterium lamp + Quartz cuvette for UV (<340 nm) or Tungsten lamp + Glass/Plastic cuvette for Visible.\n2. Verify wavelength calibration using Didymium or Holmium oxide glass filter.\n3. Check stray light and photometric linearity periodically.",
            procedureHi = "1. UV (<340 nm) के लिए ड्यूटेरियम लैंप व क्वार्ट्ज क्यूवेट चुनें।\n2. होल्मियम ऑक्साइड या डिडिमियम फिल्टर से तरंगदैर्ध्य कैलिब्रेट करें।",
            topics = listOf(
                topicNode("biochem_specph_t1", "Components & Monochromators", "घटक एवं मोनोक्रोमेटर", "UV lamp (Deuterium/Xenon), Diffraction Grating (linear dispersion), Quartz cuvettes, PMT detector.", "ड्यूटेरियम लैंप, डिफ्रैक्शन ग्रेटिंग, क्वार्ट्ज क्यूवेट और PMT।", listOf("Quartz Cuvette mandatory for UV (<340 nm)" to "UV में क्वार्ट्ज क्यूवेट अनिवार्य", "PMT amplifies weak light signals" to "PMT अत्यंत संवेदनशील डिटेक्टर")),
                topicNode("biochem_specph_t2", "Quality Verification & Advanced Photometry", "कैलिब्रेशन एवं उन्नत फोटोमेट्री", "Holmium oxide / Didymium filter calibration, AAS (trace metals), Nephelometry & Turbidimetry.", "होल्मियम ऑक्साइड कैलिब्रेशन, AAS व नेफेलोमेट्री।", listOf("Nephelometry = Scattered light at angle" to "नेफेलोमेट्री: प्रकीर्णित प्रकाश", "AAS uses Hollow Cathode Lamp" to "AAS में होलो कैथोड लैंप"))
            ),
            tableHeaders = listOf("Feature", "Colorimeter", "Spectrophotometer"),
            tableRows = listOf(
                ComparisonTableRow("Wavelength Selector", "Colored Glass Filter", "Prism or Diffraction Grating"),
                ComparisonTableRow("Spectrum", "Visible only (400-700 nm)", "UV + Visible (200-800 nm)"),
                ComparisonTableRow("UV Cuvette", "Not applicable (Glass)", "Quartz / Fused Silica required"),
                ComparisonTableRow("Detector", "Photocell / Photodiode", "Photomultiplier Tube (PMT)")
            ),
            highYieldPointsEn = listOf(
                "Quartz cuvettes MUST be used for UV measurements (< 340 nm) because ordinary glass absorbs UV light.",
                "Deuterium or Hydrogen discharge lamp provides UV light; Tungsten lamp provides Visible light.",
                "Didymium or Holmium oxide filters are used to verify spectrophotometer wavelength accuracy."
            ),
            highYieldPointsHi = listOf(
                "UV रेंज (<340 nm) में क्वार्ट्ज क्यूवेट और ड्यूटेरियम लैंप आवश्यक होते हैं।",
                "तरंगदैर्ध्य सत्यापन के लिए होल्मियम ऑक्साइड या डिडिमियम फिल्टर प्रयुक्त होता है।"
            ),
            revisionNotesEn = listOf("NADH absorbs strongly at 340 nm; NAD+ does not.", "Diffraction grating gives uniform linear dispersion."),
            revisionNotesHi = listOf("NADH 340 nm पर अवशोषण करता है।")
        ),
        masterChapter(
            id = "biochem_electrophoresis",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 8: Analytical Techniques & QC",
            orderIndex = 26,
            titleEn = "Electrophoresis",
            titleHi = "इलेक्ट्रोफोरेसिस (Electrophoresis)",
            summaryEn = "Migration of charged molecules in an electric field, Serum Protein Electrophoresis (SPE) at pH 8.6 (5 bands: Albumin, alpha-1, alpha-2, beta, gamma), Hemoglobin electrophoresis (HbA, HbF, HbS, HbA2), Agarose vs PAGE vs SDS-PAGE, and Isoelectric Focusing.",
            summaryHi = "विद्युत क्षेत्र में आवेशित अणुओं का पृथक्करण, pH 8.6 पर सीरम प्रोटीन इलेक्ट्रोफोरेसिस (5 बैंड), हीमोग्लोबिन इलेक्ट्रोफोरेसिस, एगारोज बनाम SDS-PAGE।",
            principleEn = "At alkaline buffer pH 8.6 (Barbital/Tris-barbital), plasma proteins carry net negative charge (above their pI) and migrate from Cathode (-) toward Anode (+). Mobility depends on charge-to-mass ratio.",
            principleHi = "pH 8.6 बफर में प्लाज्मा प्रोटीन ऋणावेशित होकर कैथोड (-) से एनोड (+) की ओर चलते हैं। एल्ब्यूमिन सबसे तेज चलता है।",
            procedureEn = "1. Apply 2-5 uL serum near cathode end of agarose gel or cellulose acetate strip.\n2. Run in pH 8.6 buffer at constant voltage (100-150 V) for 20-35 min.\n3. Fix, stain with Ponceau S / Amido Black / Coomassie Blue, destain, and quantify via Densitometer.",
            procedureHi = "1. एगारोज जेल के कैथोड सिरे पर सीरम लगाएं।\n2. pH 8.6 बफर में 100-150 V पर चलाएं।\n3. पोंस्यू S या अमीडो ब्लैक से स्टेन कर डेंसिटोमीटर से मापें।",
            topics = listOf(
                topicNode("biochem_elecph_t1", "Serum Protein Electrophoresis (SPE)", "सीरम प्रोटीन इलेक्ट्रोफोरेसिस", "5 bands from Anode to Cathode: Albumin (fastest), alpha-1, alpha-2, beta, gamma (slowest).", "एनोड से कैथोड तक 5 बैंड: एल्ब्यूमिन, अल्फा-1, अल्फा-2, बीटा, गामा।", listOf("Multiple Myeloma: Sharp M-spike in Gamma" to "मल्टीपल मायलोमा: तीक्ष्ण M-स्पाइक", "Cirrhosis: Beta-Gamma Bridging" to "सिरोसिस: बीटा-गामा ब्रिजिंग")),
                topicNode("biochem_elecph_t2", "Hb Electrophoresis & SDS-PAGE", "Hb इलेक्ट्रोफोरेसिस एवं SDS-PAGE", "Alkaline (pH 8.6) vs Acid (pH 6.2) Hb electrophoresis; SDS-PAGE separates strictly by molecular weight.", "क्षारीय व अम्लीय Hb इलेक्ट्रोफोरेसिस तथा SDS-PAGE।", listOf("Alkaline Hb Order (Anode->Cathode): A > F > S > C/A2" to "Hb क्रम: A > F > S > C", "SDS-PAGE separates purely by Molecular Weight" to "SDS-PAGE केवल अणुभार से अलग करता है"))
            ),
            tableHeaders = listOf("Clinical Condition", "SPE Electrophoresis Pattern", "Key Band Change"),
            tableRows = listOf(
                ComparisonTableRow("Multiple Myeloma", "Monoclonal M-spike", "Tall sharp peak in Gamma region"),
                ComparisonTableRow("Nephrotic Syndrome", "Low Albumin, Tall alpha-2", "Alpha-2 macroglobulin retained"),
                ComparisonTableRow("Liver Cirrhosis", "Beta-Gamma Bridging", "Polyclonal IgA fuses beta & gamma"),
                ComparisonTableRow("Alpha-1 Antitrypsin Def.", "Flat / Absent alpha-1", "Missing alpha-1 band")
            ),
            highYieldPointsEn = listOf(
                "In SPE at pH 8.6, ALBUMIN migrates fastest toward the Anode (+); Gamma globulins stay closest to Cathode (-).",
                "SDS-PAGE coats proteins with uniform negative charge so separation depends SOLELY on Molecular Weight.",
                "In alkaline Hb electrophoresis (pH 8.6), migration order toward Anode is HbA > HbF > HbS > HbA2/HbC."
            ),
            highYieldPointsHi = listOf(
                "pH 8.6 पर एल्ब्यूमिन एनोड (+) की ओर सबसे तेज चलता है।",
                "SDS-PAGE प्रोटीन को केवल उनके अणुभार (Molecular Weight) के आधार पर अलग करता है।"
            ),
            revisionNotesEn = listOf("SPE Stains: Ponceau S, Amido Black, Coomassie Blue.", "Densitometer scans stained bands into percentage peaks."),
            revisionNotesHi = listOf("SPE स्टेन: पोंस्यू S, अमीडो ब्लैक, कूमासी ब्लू।")
        ),
        masterChapter(
            id = "biochem_chromatography",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 8: Analytical Techniques & QC",
            orderIndex = 27,
            titleEn = "Chromatography",
            titleHi = "क्रोमैटोग्राफी (Chromatography)",
            summaryEn = "Separation of mixtures between Stationary Phase and Mobile Phase: Paper & Thin-Layer Chromatography (TLC, Rf value), Column, Ion-Exchange, Gel Filtration (Size-Exclusion), Affinity, Gas Chromatography (GC), and HPLC.",
            summaryHi = "स्टेशनरी और मोबाइल फेज के बीच पृथक्करण: पेपर व TLC (Rf मान), आयन-एक्सचेंज, जेल फिल्ट्रेशन, एफिनिटी, गैस क्रोमैटोग्राफी और HPLC।",
            principleEn = "Partition, adsorption, ion-exchange, size exclusion, or bio-affinity separates analytes. Retention Factor (Rf) = Distance traveled by solute / Distance traveled by solvent front (always <= 1.0).",
            principleHi = "Rf मान = विलेय द्वारा तय दूरी / विलायक (सॉल्वेंट फ्रंट) द्वारा तय दूरी (हमेशा 1 से कम)।",
            procedureEn = "In HPLC, mobile phase is pumped at high pressure through a packed column (e.g., C18 reverse-phase or cation-exchange for HbA1c/Hb variants) and peaks are detected by UV/fluorescence/MS detector.",
            procedureHi = "HPLC में उच्च दाब पर मोबाइल फेज को कॉलम से गुजारकर HbA1c, थैलेसीमिया वैरिएंट और दवाओं की सटीक जांच की जाती है।",
            topics = listOf(
                topicNode("biochem_chrom_t1", "Planar Chromatography (Paper & TLC)", "पेपर एवं थिन-लेयर क्रोमैटोग्राफी", "Rf value calculation, amino acid & sugar screening, silica gel G plates.", "Rf मान गणना व अमीनो एसिड/शुगर स्क्रीनिंग।", listOf("Rf = Solute Distance / Solvent Distance" to "Rf मान सदैव <= 1", "Ninhydrin spray visualizes amino acids on TLC" to "TLC पर निनहाइड्रिन स्प्रे")),
                topicNode("biochem_chrom_t2", "HPLC, GC-MS & Specialized Columns", "HPLC, GC-MS एवं कॉलम तकनीक", "HPLC (HbA1c, catecholamines, TDM), GC-MS (toxicology gold standard), Gel filtration (largest elutes first!).", "HPLC (HbA1c/थैलेसीमिया), GC-MS (टॉक्सिकोलॉजी) और साइज-एक्सक्लूजन।", listOf("Size-Exclusion: LARGEST molecules elute FIRST" to "जेल फिल्ट्रेशन: बड़े अणु पहले बाहर निकलते हैं", "Affinity Chromatography: Highest specificity" to "एफिनिटी: सर्वाधिक विशिष्टता"))
            ),
            tableHeaders = listOf("Chromatography Type", "Separation Basis", "Major Clinical Lab Use"),
            tableRows = listOf(
                ComparisonTableRow("HPLC (Cation-Exchange)", "Charge / Partition under pressure", "HbA1c, Hemoglobinopathies (HbA2, HbF, HbS)"),
                ComparisonTableRow("GC-MS", "Volatility + Mass-to-Charge", "Drug of abuse & Toxicology confirmation"),
                ComparisonTableRow("Size-Exclusion (Gel)", "Molecular Size", "Protein purification (Largest elutes FIRST)"),
                ComparisonTableRow("Affinity", "Ligand / Antibody binding", "Purifying specific enzymes, antibodies, HbA1c")
            ),
            highYieldPointsEn = listOf(
                "In Gel Filtration (Size-Exclusion) chromatography, the LARGEST molecules elute FIRST because they do not enter bead pores.",
                "Rf value is always dimensionless and <= 1.0.",
                "HPLC is the gold standard for HbA1c and Beta-Thalassemia trait (HbA2 quantification); GC-MS is gold standard for volatile drug toxicology."
            ),
            highYieldPointsHi = listOf(
                "जेल फिल्ट्रेशन (साइज-एक्सक्लूजन) में सबसे बड़े अणु सबसे पहले बाहर निकलते हैं।",
                "HbA1c व थैलेसीमिया (HbA2) जांच हेतु HPLC गोल्ड स्टैंडर्ड है।"
            ),
            revisionNotesEn = listOf("TLC stationary phase: Silica gel / Alumina.", "Reverse-phase HPLC uses non-polar stationary phase (C18) & polar mobile phase."),
            revisionNotesHi = listOf("Rf = विलेय दूरी / विलायक दूरी।")
        ),
        masterChapter(
            id = "biochem_qc",
            subjectId = "clinical_biochemistry",
            unitName = "Unit 8: Analytical Techniques & QC",
            orderIndex = 28,
            titleEn = "Quality Control in Biochemistry",
            titleHi = "बायोकेमिस्ट्री में गुणवत्ता नियंत्रण (Quality Control)",
            summaryEn = "Biochemistry-specific IQC (2 levels: Normal & Pathological controls), Calibration vs Control, Mean/SD/CV%, Levey-Jennings chart plotting, Westgard rules (1-2s, 1-3s, 2-2s, R-4s, 4-1s, 10x), EQAS (CMC Vellore / AIIMS / RIQAS), Shift vs Trend, and Delta Check.",
            summaryHi = "बायोकेमिस्ट्री में 2-लेवल IQC, कैलिब्रेशन बनाम कंट्रोल, Mean/SD/CV%, लेवे-जेनिंग्स चार्ट, वेस्टगार्ड नियम, EQAS, शिफ्ट बनाम ट्रेंड तथा डेल्टा चेक।",
            principleEn = "Calibrator sets the analyzer's response curve (traceable standard); Control serum mimics patient matrix to monitor daily Precision (IQC) and Accuracy (EQAS). CV% = (SD / Mean) x 100.",
            principleHi = "कैलिब्रेटर मशीन का मानक वक्र सेट करता है जबकि कंट्रोल सीरम दैनिक प्रिसीजन (IQC) और सटीकता (EQAS) की निगरानी करता है।",
            procedureEn = "1. Reconstitute lyophilized QC material accurately with calibrated pipette.\n2. Run Level 1 (Normal) & Level 2 (Abnormal) controls before patient samples every day/shift.\n3. Plot values on L-J chart -> apply Westgard rules -> accept run or perform root-cause corrective action.",
            procedureHi = "1. कैलिब्रेटेड पिपेट से QC कंट्रोल तैयार करें।\n2. प्रतिदिन रोगी सैंपल से पहले नॉर्मल व एबनॉर्मल कंट्रोल चलाएं।\n3. L-J चार्ट पर प्लॉट कर वेस्टगार्ड नियम जांचें।",
            topics = listOf(
                topicNode("biochem_qc_t1", "Statistics, Shift & Trend on L-J Chart", "सांख्यिकी, शिफ्ट एवं ट्रेंड", "Mean, SD, CV%, Random Error (1-3s, R-4s) vs Systematic Error (2-2s, 4-1s, 10x).", "रैंडम त्रुटि (बुलबुले/पिपेटिंग) बनाम सिस्टेमैटिक त्रुटि (रिएजेंट खराबी/कैलिब्रेशन)।", listOf("Shift = Sudden abrupt change (new reagent lot)" to "शिफ्ट: अचानक परिवर्तन", "Trend = Gradual drift (deteriorating reagent/lamp)" to "ट्रेंड: क्रमिक गिरावट")),
                topicNode("biochem_qc_t2", "EQAS, SDI & Delta Checks", "EQAS, SDI एवं डेल्टा चेक", "Standard Deviation Index (SDI < 2 acceptable), Delta Check catches sample misidentification.", "EQAS बाहरी एक्यूरेसी जांचता है; डेल्टा चेक सैंपल मिक्स-अप पकड़ता है।", listOf("SDI = (Lab Value - Peer Mean) / Peer SD" to "SDI सूत्र (<= 2 स्वीकार्य)", "Delta Check compares current vs prior patient result" to "डेल्टा चेक: पिछली रिपोर्ट से तुलना"))
            ),
            tableHeaders = listOf("L-J Pattern", "Error Type", "Common Biochemistry Cause"),
            tableRows = listOf(
                ComparisonTableRow("1_3s / R_4s", "Random Error", "Air bubble in probe, power fluctuation, pipetting error"),
                ComparisonTableRow("Shift (6+ pts)", "Systematic Error", "New reagent/calibrator lot, wrong reconstitution"),
                ComparisonTableRow("Trend (6+ pts)", "Systematic Error", "Reagent evaporation/expiry, aging photometer lamp")
            ),
            highYieldPointsEn = listOf(
                "NEVER use a Calibrator as a Quality Control (Control and Calibrator must be independent).",
                "Trend on an L-J chart indicates gradual reagent deterioration or lamp aging; Shift indicates sudden change (new calibration/lot).",
                "Delta check compares a patient's current result with their recent previous result to detect sample swaps."
            ),
            highYieldPointsHi = listOf(
                "कैलिब्रेटर का उपयोग कभी भी कंट्रोल के रूप में न करें।",
                "L-J चार्ट में ट्रेंड रिएजेंट खराब होने और शिफ्ट अचानक कैलिब्रेशन बदलाव को दर्शाता है।"
            ),
            revisionNotesEn = listOf("IQC = Precision; EQAS = Accuracy.", "1_2s = Warning; 1_3s, 2_2s, R_4s, 4_1s, 10x = Rejection rules."),
            revisionNotesHi = listOf("IQC प्रिसीजन व EQAS एक्यूरेसी जांचता है।")
        )
    )

    val hematologyChapters: List<SyllabusChapter> = listOf(
        masterChapter(
            id = "heme_hematopoiesis",
            subjectId = "hematology",
            unitName = "Unit 1: Blood Formation",
            orderIndex = 1,
            titleEn = "Introduction to Hematology & Hematopoiesis",
            titleHi = "हीमेटोलॉजी परिचय एवं हीमेटोपोएसिस (रक्त निर्माण)",
            summaryEn = "Composition of blood (55% plasma, 45% cellular elements), sites of hematopoiesis (yolk sac -> liver/spleen -> red bone marrow), pluripotent hematopoietic stem cells (CD34+), myeloid vs lymphoid lineages, and growth factors (EPO, G-CSF, TPO).",
            summaryHi = "रक्त की संरचना (55% प्लाज्मा, 45% कोशिकाएं), भ्रूण से वयस्क तक हीमेटोपोएसिस स्थल, CD34+ स्टेम सेल तथा EPO/TPO वृद्धि कारक।",
            principleEn = "All blood cells derive from CD34+ Pluripotent Hematopoietic Stem Cells (PHSC) in red bone marrow under cytokines: Erythropoietin (kidney) for RBCs, Thrombopoietin (liver) for platelets, G-CSF for neutrophils.",
            principleHi = "सभी रक्त कोशिकाएं अस्थि मज्जा की CD34+ स्टेम कोशिकाओं से बनती हैं; किडनी का एरिथ्रोपोएटिन RBC निर्माण को उत्तेजित करता है।",
            procedureEn = "Evaluate active marrow cellularity: normal adult cellularity = (100 - age)%; normal M:E (Myeloid to Erythroid) ratio = 2:1 to 4:1.",
            procedureHi = "वयस्क अस्थि मज्जा में सामान्य M:E (मायलॉइड:एरिथ्रॉइड) अनुपात 2:1 से 4:1 होता है।",
            topics = listOf(
                topicNode("heme_hp_t1", "Sites of Hematopoiesis Across Life", "जीवन के विभिन्न चरणों में रक्त निर्माण", "Mesoblastic (Yolk sac 3 wks) -> Hepatic (Liver/Spleen 3rd mo) -> Myeloid (Bone marrow 5th mo onwards).", "योक सैक -> लिवर/प्लीहा -> अस्थि मज्जा।", listOf("Adults: Axial skeleton (Sternum, Pelvis, Vertebrae)" to "वयस्क: स्टर्नम, पेल्विस, कशेरुका", "Extramedullary hematopoiesis in severe anemia" to "एक्स्ट्रा-मेडुलरी हीमेटोपोएसिस")),
                topicNode("heme_hp_t2", "Stem Cells & Growth Factors", "स्टेम सेल एवं वृद्धि कारक", "CD34+ marker, Myeloid (CFU-GEMM) vs Lymphoid stem cells, EPO, TPO.", "CD34+ मार्कर, EPO (किडनी) और TPO (लिवर)।", listOf("EPO secreted by renal peritubular cells" to "EPO किडनी द्वारा स्रावित", "Normal M:E Ratio = 2:1 to 4:1" to "सामान्य M:E अनुपात 2:1 - 4:1"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total Blood Volume", "70 - 80 mL/kg (~5-6 L adult)", "55% Plasma + 45% Formed Elements"),
                ReferenceRangeRow("Bone Marrow M:E Ratio", "2:1 to 4:1", "Decreased in erythroid hyperplasia; increased in myeloid leukemia")
            ),
            highYieldPointsEn = listOf(
                "CD34 is the classic surface marker for Hematopoietic Stem Cells.",
                "Erythropoietin (EPO) is secreted primarily (90%) by renal peritubular interstitial cells in response to hypoxia.",
                "Normal bone marrow Myeloid:Erythroid (M:E) ratio is 2:1 to 4:1."
            ),
            highYieldPointsHi = listOf(
                "CD34 हीमेटोपोएटिक स्टेम सेल का प्रमुख मार्कर है।",
                "90% एरिथ्रोपोएटिन किडनी से स्रावित होता है।"
            ),
            revisionNotesEn = listOf("Fetal sequence: Yolk sac -> Liver/Spleen -> Bone Marrow.", "Adult active red marrow: Pelvis, Sternum, Ribs, Vertebrae."),
            revisionNotesHi = listOf("क्रम: योक सैक -> लिवर -> अस्थि मज्जा।")
        ),
        masterChapter(
            id = "heme_cbc_anticoagulants",
            subjectId = "hematology",
            unitName = "Unit 1: Blood Formation",
            orderIndex = 2,
            titleEn = "Anticoagulants, Vacutainers & Blood Collection",
            titleHi = "एंटीकोआगुलेंट्स, वैक्यूटेनर एवं रक्त संग्रहण",
            summaryEn = "Mechanisms and ratios of K2/K3 EDTA, 3.2% & 3.8% Trisodium Citrate, Heparin, Double Oxalate (Wintrobe), NaF-Oxalate, ACD/CPD, vacutainer cap colors, CLSI Order of Draw, and capillary heel/finger prick.",
            summaryHi = "EDTA, सोडियम सिट्रेट (3.2% व 3.8%), हेपरिन, डबल ऑक्सालेट, वैक्यूटेनर रंग कोड, CLSI ऑर्डर ऑफ ड्रॉ और कैपिलरी रक्त संग्रहण।",
            principleEn = "EDTA, Citrate, and Oxalate prevent clotting by chelating/precipitating Calcium (Factor IV). Heparin activates Antithrombin III to inhibit Thrombin (IIa) and Factor Xa.",
            principleHi = "EDTA, सिट्रेट व ऑक्सालेट कैल्शियम (Ca2+) को बांधकर थक्का रोकते हैं; हेपरिन एंटीथ्रॉम्बिन-III को सक्रिय करता है।",
            procedureEn = "CLSI Order of Draw:\n1. Blood Culture (Yellow SPS)\n2. Light Blue (3.2% Citrate, 1:9)\n3. Red / Gold SST\n4. Green (Heparin)\n5. Lavender (K2 EDTA, 1.5 mg/mL)\n6. Grey (NaF + K-Oxalate).",
            procedureHi = "CLSI ऑर्डर ऑफ ड्रॉ: कल्चर -> हल्का नीला (सिट्रेट) -> लाल/गोल्ड -> हरा (हेपरिन) -> बैंगनी (EDTA) -> ग्रे (NaF)।",
            topics = listOf(
                topicNode("heme_ac_t1", "Anticoagulant Mechanisms & Concentrations", "एंटीकोआगुलेंट कार्यविधि एवं सांद्रता", "K2 EDTA (ICSH recommended for CBC, 1.5-2.2 mg/mL), 3.2% Citrate (1:9 for PT/aPTT), 3.8% Citrate (1:4 for ESR).", "K2 EDTA (CBC), 3.2% सिट्रेट (PT/aPTT), 3.8% सिट्रेट (ESR)।", listOf("Excess EDTA shrinks RBCs -> Low PCV/ESR" to "अधिक EDTA से RBC सिकुड़ती हैं", "Heparin causes blue background on Leishman smear" to "हेपरिन स्मीयर में नीली पृष्ठभूमि देता है")),
                topicNode("heme_ac_t2", "Capillary vs Venous Sampling", "कैपिलरी बनाम वेनस सैंपलिंग", "Finger prick (ring/middle finger, depth <2.0 mm); Heel prick in infants (medial/lateral plantar surface).", "उंगली व शिशु एड़ी से रक्त संग्रहण।", listOf("Wipe away FIRST drop of capillary blood" to "पहली बूंद हमेशा पोंछ दें", "Avoid milking finger (tissue fluid dilution)" to "उंगली न निचोड़ें"))
            ),
            tableHeaders = listOf("Tube Cap", "Anticoagulant & Ratio", "Primary Hematology Use"),
            tableRows = listOf(
                ComparisonTableRow("Lavender / Purple", "K2 EDTA (1.5-2.2 mg/mL)", "CBC, Hb, Smear, Reticulocyte, HbA1c"),
                ComparisonTableRow("Light Blue", "3.2% Na Citrate (1:9)", "PT, INR, aPTT, Fibrinogen, D-Dimer"),
                ComparisonTableRow("Black", "3.8% Na Citrate (1:4)", "Westergren ESR"),
                ComparisonTableRow("Green", "Li / Na Heparin (15 IU/mL)", "Osmotic fragility, LE cell, Karyotyping")
            ),
            highYieldPointsEn = listOf(
                "K2 EDTA (spray-dried) is recommended by ICSH over K3 EDTA (liquid) because it avoids sample dilution.",
                "Light blue coagulation tubes MUST be filled to the exact 9:1 blood-to-citrate mark; underfilling falsely prolongs PT/aPTT.",
                "Double Oxalate (Wintrobe) uses Ammonium Oxalate (swells RBCs) + Potassium Oxalate (shrinks RBCs) in a 3:2 ratio."
            ),
            highYieldPointsHi = listOf(
                "ICSH द्वारा CBC के लिए K2 EDTA सर्वोत्तम माना गया है।",
                "कोआगुलेशन ट्यूब में 9:1 (रक्त:सिट्रेट) अनुपात सटीक होना अनिवार्य है।"
            ),
            revisionNotesEn = listOf("Heparin = Natural anticoagulant (inhibits thrombin via AT-III).", "EDTA-induced pseudothrombocytopenia: recheck in Citrate tube."),
            revisionNotesHi = listOf("EDTA से प्लेटलेट क्लंपिंग होने पर सिट्रेट ट्यूब में पुनः जांच करें।")
        ),
        masterChapter(
            id = "heme_hemoglobin",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes & Indices",
            orderIndex = 3,
            titleEn = "Hemoglobin & Hemoglobinometry",
            titleHi = "हीमोग्लोबिन एवं हीमोग्लोबिनोमेट्री",
            summaryEn = "Structure of HbA (alpha2-beta2), HbA2, HbF, oxygen-hemoglobin dissociation curve (Bohr effect, 2,3-BPG), Hb derivatives (MetHb, COHb, SulfHb), Cyanmethemoglobin (Drabkin's), Sahli's acid hematin, and SLS-Hb automated method.",
            summaryHi = "HbA, HbA2, HbF संरचना, ऑक्सीजन वियोजन वक्र, साइनमेटहीमोग्लोबिन (ड्रेबकिन्स), साहली एसिड हेमैटिन और स्वचालित SLS-Hb विधि।",
            principleEn = "Drabkin's (Cyanmethemoglobin) ICSH Reference: Potassium Ferricyanide oxidizes Hb(Fe2+) -> MetHb(Fe3+); Potassium Cyanide converts MetHb -> Cyanmethemoglobin measured at 540 nm. Measures ALL Hb forms EXCEPT Sulfhemoglobin.",
            principleHi = "ड्रेबकिन्स विधि (540 nm): पोटैशियम फेरीसाइनाइड व पोटैशियम साइनाइड सभी Hb रूपों (सल्फहीमोग्लोबिन छोड़कर) को स्थिर साइनमेटहीमोग्लोबिन में बदलते हैं।",
            procedureEn = "Drabkin's Method: Add 20 uL (0.02 mL) EDTA blood to 5 mL Drabkin's reagent (1:251 dilution), mix, wait 5 min, read absorbance at 540 nm against Drabkin's blank.\nSahli's Method: N/10 HCl converts Hb to brown acid hematin; match visually.",
            procedureHi = "ड्रेबकिन्स: 5 mL रिएजेंट में 20 uL रक्त (1:251) मिलाकर 5 मिनट बाद 540 nm पर रीडिंग लें। साहली में N/10 HCl उपयोग होता है।",
            topics = listOf(
                topicNode("heme_hb_t1", "Normal Hemoglobin Variants & Derivatives", "सामान्य Hb प्रकार एवं व्युत्पन्न", "Adult: HbA (96-98%), HbA2 (1.5-3.5%), HbF (<1%); MetHb (Fe3+ chocolate brown).", "HbA, HbA2, HbF तथा मेटहीमोग्लोबिन।", listOf("HbF (alpha2-gamma2) resists alkali denaturation" to "HbF क्षार प्रतिरोधी (अल्कलिन डेनेचुरेशन)", "Right shift of ODC: Acidosis, High CO2, Temp, 2,3-BPG" to "ODC दाईं ओर खिसकना (CADET)")),
                topicNode("heme_hb_t2", "Hemoglobin Estimation Methods", "हीमोग्लोबिन मापन की विधियां", "Cyanmethemoglobin (ICSH reference), SLS-Hb (cyanide-free), Sahli's (cannot measure MetHb/COHb/SulfHb), HemoCue.", "ड्रेबकिन्स, SLS-Hb, साहली और हीमोक्यू।", listOf("Drabkin's misses ONLY Sulfhemoglobin" to "ड्रेबकिन्स केवल सल्फHb नहीं मापता", "Sahli uses N/10 HCl (0.1 N HCl)" to "साहली विधि में N/10 HCl"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Adult Male Hb", "13.5 - 17.5 g/dL", "WHO anemia cutoff < 13.0 g/dL"),
                ReferenceRangeRow("Adult Female Hb", "12.0 - 15.5 g/dL", "WHO anemia cutoff < 12.0 g/dL (< 11.0 in pregnancy)"),
                ReferenceRangeRow("Newborn Hb", "14.0 - 22.0 g/dL", "Predominantly HbF (~70-80%)")
            ),
            highYieldPointsEn = listOf(
                "Cyanmethemoglobin (Drabkin's) at 540 nm is the ICSH reference method (dilution 1:251); it does NOT measure Sulfhemoglobin.",
                "Sahli's method uses 0.1 N (N/10) HCl and measures only oxyhemoglobin and deoxyhemoglobin (not COHb/MetHb).",
                "HbF (alpha2-gamma2) has higher oxygen affinity than HbA because it binds 2,3-BPG poorly."
            ),
            highYieldPointsHi = listOf(
                "साइनमेटहीमोग्लोबिन (540 nm) ICSH की मानक विधि है; यह सल्फहीमोग्लोबिन नहीं मापती।",
                "साहली विधि में N/10 HCl प्रयुक्त होता है।"
            ),
            revisionNotesEn = listOf("1 g Hb binds 1.34 mL O2 and contains 3.34 mg Iron.", "SLS-Hb is the modern non-toxic cyanide-free analyzer method."),
            revisionNotesHi = listOf("1 ग्राम Hb में 3.34 mg आयरन होता है।")
        ),
        masterChapter(
            id = "heme_erythropoiesis_rbc",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes & Indices",
            orderIndex = 4,
            titleEn = "Erythropoiesis & RBC Indices",
            titleHi = "एरिथ्रोपोएसिस, RBC गणना एवं रेड सेल इंडाइसेस",
            summaryEn = "Stages of erythropoiesis (Pronormoblast -> Basophilic -> Polychromatic -> Orthochromatic -> Reticulocyte -> Mature RBC), manual RBC count (Hayem's/Dacie's fluid, Neubauer chamber), MCV, MCH, MCHC, RDW, and RBC morphological abnormalities.",
            summaryHi = "एरिथ्रोपोएसिस के चरण, न्यूबॉयर चैंबर से RBC गणना (हेम्स फ्लूइड), MCV, MCH, MCHC, RDW तथा RBC आकृति विकृतियां।",
            principleEn = "RBC indices formulas:\nMCV (fL) = (PCV% x 10) / RBC(millions)\nMCH (pg) = (Hb g/dL x 10) / RBC(millions)\nMCHC (g/dL or %) = (Hb / PCV) x 100.",
            principleHi = "MCV = (PCV x 10)/RBC; MCH = (Hb x 10)/RBC; MCHC = (Hb/PCV) x 100।",
            procedureEn = "Manual RBC Count: Draw blood to 0.5 mark in RBC pipette, dilute to 101 mark with Hayem's/Formol-citrate fluid (1:200 dilution). Count 5 small squares (4 corners + center) of central large square of Improved Neubauer chamber. RBC/uL = N x 10,000.",
            procedureHi = "RBC पिपेट में 0.5 तक रक्त व 101 तक हेम्स फ्लूइड (1:200) भरें। न्यूबॉयर चैंबर के मध्य वर्ग के 5 छोटे वर्गों में गिनें; संख्या x 10,000 = RBC/uL।",
            topics = listOf(
                topicNode("heme_rbc_t1", "Erythropoiesis Maturation & Neubauer Count", "एरिथ्रोपोएसिस एवं न्यूबॉयर गणना", "Hemoglobin first appears at Polychromatic Normoblast; nucleus extruded after Orthochromatic stage.", "पॉलीक्रोमैटिक अवस्था में Hb दिखता है; RBC जीवनकाल 120 दिन।", listOf("Improved Neubauer Depth = 0.1 mm" to "न्यूबॉयर चैंबर गहराई: 0.1 mm", "RBC Dilution = 1:200 (Factor = 10,000)" to "RBC तनुकरण 1:200 (गुणक 10,000)")),
                topicNode("heme_rbc_t2", "RBC Indices & Poikilocytosis", "रेड सेल इंडाइसेस एवं आकृति विकार", "Anisocytosis (RDW), Target cells (Thalassemia/Liver), Spherocytes (HS -> high MCHC), Schistocytes (MAHA).", "टारगेट सेल, स्फेरोसाइट, शिस्टोसाइट और हवेल-जॉली बॉडीज।", listOf("Howell-Jolly Bodies = Nuclear DNA remnants (Asplenia)" to "हवेल-जॉली बॉडी: प्लीहा रहित रोगी", "Basophilic Stippling = Lead poisoning" to "बेसोफिलिक स्टिपलिंग: सीसा विषाक्तता"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("RBC Count", "M: 4.5-5.9 | F: 4.0-5.2 million/uL", "Lifespan: 120 days; Diameter: 7.2 um"),
                ReferenceRangeRow("MCV", "80 - 100 fL", "<80 Microcytic; >100 Macrocytic"),
                ReferenceRangeRow("MCH", "27 - 32 pg", "Average Hb weight per RBC"),
                ReferenceRangeRow("MCHC", "32 - 36 g/dL (%)", ">36 ONLY in Hereditary Spherocytosis / Cold agglutinins"),
                ReferenceRangeRow("RDW-CV", "11.5 - 14.5%", "Elevated in Iron Deficiency; Normal in Thalassemia trait")
            ),
            highYieldPointsEn = listOf(
                "MCHC > 36 g/dL is classic for Hereditary Spherocytosis (cannot physiologically exceed ~38 g/dL).",
                "RDW is HIGH in Iron Deficiency Anemia and NORMAL in Beta-Thalassemia Trait (Mentzer Index = MCV/RBC < 13 favors Thalassemia).",
                "Hemoglobin synthesis first becomes visible at the Polychromatic (Intermediate) Normoblast stage."
            ),
            highYieldPointsHi = listOf(
                "हेरेडिटरी स्फेरोसाइटोसिस में MCHC 36 g/dL से अधिक होता है।",
                "आयरन की कमी में RDW बढ़ा होता है जबकि थैलेसीमिया ट्रेट में सामान्य।"
            ),
            revisionNotesEn = listOf("RBC Pipette has RED bead; WBC Pipette has WHITE bead.", "Rule of 3 check: Hb x 3 ≈ PCV; RBC x 3 ≈ Hb (in normocytic normochromic blood)."),
            revisionNotesHi = listOf("नियम 3: Hb x 3 ≈ PCV (सामान्य RBC में)।")
        ),
        masterChapter(
            id = "heme_leukopoiesis_wbc",
            subjectId = "hematology",
            unitName = "Unit 3: Leukocytes & Platelets",
            orderIndex = 5,
            titleEn = "Leukopoiesis & Differential Leukocyte Count (DLC)",
            titleHi = "ल्यूकोपोएसिस, TLC एवं डिफरेंशियल काउंट (DLC)",
            summaryEn = "Granulopoiesis stages (Myeloblast -> Promyelocyte -> Myelocyte -> Metamyelocyte -> Band -> Segmented), Manual TLC (Turk's fluid, 1:20, 4 corner squares), DLC percentages, Absolute counts, Left Shift, and Leukemoid reaction vs CML.",
            summaryHi = "ग्रैनुलोपोएसिस चरण, टर्क फ्लूइड से TLC (1:20), DLC सामान्य मान, लेफ्ट शिफ्ट, टॉक्सिक ग्रैन्यूल्स तथा ल्यूकेमॉइड रिएक्शन बनाम CML।",
            principleEn = "Turk's fluid contains 2% Glacial Acetic Acid (lyses RBCs) and Gentian Violet (stains WBC nuclei violet). Count 4 large corner squares of Improved Neubauer chamber: TLC (/uL) = N x 50.",
            principleHi = "टर्क फ्लूइड में ग्लेशियल एसिटिक एसिड RBC को नष्ट करता है व जेंशियन वायलेट WBC केंद्रक को रंगता है। TLC = N x 50।",
            procedureEn = "For DLC, examine monolayer zone of well-stained Romanowsky peripheral smear under 100x oil immersion using battlement track method, counting 100 consecutive WBCs.",
            procedureHi = "DLC के लिए रोमानोव्स्की स्टेन स्मीयर की मोनोलेयर में 100x ऑयल इमर्शन पर बैटलमेंट विधि से 100 WBC गिनें।",
            topics = listOf(
                topicNode("heme_wbc_t1", "Manual TLC & Nucleated RBC Correction", "मैनुअल TLC एवं NRBC सुधार", "Corrected WBC = (Uncorrected WBC x 100) / (100 + NRBCs per 100 WBC).", "अधिक NRBC होने पर Corrected WBC सूत्र लागू होता है।", listOf("WBC Dilution = 1:20 (Factor = 50)" to "WBC तनुकरण 1:20 (गुणक 50)", "Absolute Eosinophil Count (Dungar's fluid)" to "एब्सोल्यूट इओसिनोफिल काउंट")),
                topicNode("heme_wbc_t2", "DLC Variations & Reactive Changes", "DLC परिवर्तन एवं नैदानिक संकेत", "Neutrophilia (bacterial), Lymphocytosis (viral/TB), Eosinophilia (allergy/parasites), Monocytosis (TB/malaria).", "बैक्टीरियल में न्यूट्रोफिल, वायरल में लिम्फोसाइट, एलर्जी/कृमि में इओसिनोफिल बढ़ते हैं।", listOf("Shift to Left = Increased Bands/Metamyelocytes" to "शिफ्ट टू लेफ्ट (संक्रमण)", "LAP Score: HIGH in Leukemoid, LOW in CML" to "LAP स्कोर: CML में कम"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total WBC (TLC)", "4,000 - 11,000 /uL (Adults)", "Newborn: 9,000 - 30,000 /uL"),
                ReferenceRangeRow("Neutrophils", "40 - 70%", "Most abundant adult WBC; 3-5 nuclear lobes"),
                ReferenceRangeRow("Lymphocytes", "20 - 40%", "Predominant WBC in children < 4 years"),
                ReferenceRangeRow("Monocytes / Eosinophils / Basophils", "Mono 2-8% | Eos 1-6% | Baso 0-1%", "Basophils = Least abundant; release Histamine/Heparin")
            ),
            highYieldPointsEn = listOf(
                "Corrected WBC formula: (Uncorrected WBC x 100) / (100 + NRBCs per 100 WBCs) — applied whenever NRBCs > 5/100 WBCs.",
                "Neutrophil Alkaline Phosphatase (LAP/NAP) score is HIGH in Leukemoid reaction and LOW in Chronic Myeloid Leukemia (CML).",
                "Children under 4 years normally have physiological Lymphocytosis (Lymphocytes > Neutrophils)."
            ),
            highYieldPointsHi = listOf(
                "LAP स्कोर ल्यूकेमॉइड रिएक्शन में उच्च तथा CML में निम्न होता है।",
                "टर्क फ्लूइड में ग्लेशियल एसिटिक एसिड RBC का लाइसिस करता है।"
            ),
            revisionNotesEn = listOf("TLC formula (1:20, 4 squares): N x 50.", "Döhle bodies & toxic granules indicate severe bacterial sepsis."),
            revisionNotesHi = listOf("WBC काउंट = 4 कोनों के वर्गों की संख्या x 50।")
        ),
        masterChapter(
            id = "heme_platelets",
            subjectId = "hematology",
            unitName = "Unit 3: Leukocytes & Platelets",
            orderIndex = 6,
            titleEn = "Thrombopoiesis & Platelets",
            titleHi = "थ्रॉम्बोपोएसिस एवं प्लेटलेट्स",
            summaryEn = "Megakaryopoiesis (Megakaryoblast -> Promegakaryocyte -> Megakaryocyte -> Platelets), platelet ultrastructure (alpha & dense granules), manual count (1% Ammonium Oxalate / Rees-Ecker), smear estimation, MPV, and Thrombocytopenia / Thrombocytosis causes.",
            summaryHi = "मेगाकैरियोपोएसिस, प्लेटलेट संरचना (अल्फा व डेंस ग्रैन्यूल्स), मैनुअल प्लेटलेट गणना (1% अमोनियम ऑक्सालेट / रीस-एकर), स्मीयर अनुमान और थ्रॉम्बोसाइटोपेनिया।",
            principleEn = "1% Ammonium Oxalate (Brecher-Cronkite) lyses RBCs leaving refractile platelets intact for phase-contrast/light Neubauer counting. Smear rule: Average platelets per 100x oil field x 15,000-20,000 = approx Platelet count/uL.",
            principleHi = "1% अमोनियम ऑक्सालेट RBC का लाइसिस कर प्लेटलेट्स सुरक्षित रखता है। स्मीयर अनुमान: प्रति 100x फील्ड औसत प्लेटलेट x 15,000।",
            procedureEn = "Keep charged Neubauer chamber in a moist petri dish for 15-20 minutes so platelets settle cleanly before counting central RBC grid under 40x.",
            procedureHi = "चार्ज किए गए न्यूबॉयर चैंबर को 15-20 मिनट नम पेट्री डिश में रखकर प्लेटलेट्स को सेटल होने दें।",
            topics = listOf(
                topicNode("heme_plt_t1", "Platelet Structure & Functions", "प्लेटलेट संरचना एवं कार्य", "Lifespan 7-10 days; adhesion (GpIb-vWF), activation, aggregation (GpIIb/IIIa-Fibrinogen).", "जीवनकाल 7-10 दिन; आसंजन (GpIb) व समुच्चयन (GpIIb/IIIa)।", listOf("Bernard-Soulier: GpIb defect (Giant platelets)" to "बर्नार्ड-सोलियर: GpIb दोष", "Glanzmann Thrombasthenia: GpIIb/IIIa defect" to "ग्लैंजमैन: GpIIb/IIIa दोष")),
                topicNode("heme_plt_t2", "Manual Count & Pseudothrombocytopenia", "प्लेटलेट गणना एवं झूठा कम काउंट", "Rees-Ecker (Brilliant cresyl blue), 1% Ammonium oxalate, EDTA platelet satellitism/clumping.", "रीस-एकर, अमोनियम ऑक्सालेट व EDTA क्लंपिंग।", listOf("EDTA Clumping -> Repeat in 3.2% Citrate (x1.1)" to "EDTA क्लंपिंग -> सिट्रेट ट्यूब में दोहराएं", "Dengue & ITP cause severe thrombocytopenia" to "डेंगू एवं ITP में प्लेटलेट गिरावट"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Platelet Count", "1,50,000 - 4,50,000 /uL", "Spontaneous bleeding risk < 20,000 /uL"),
                ReferenceRangeRow("Mean Platelet Volume (MPV)", "7.5 - 11.5 fL", "High in peripheral destruction (ITP); low in Wiskott-Aldrich")
            ),
            highYieldPointsEn = listOf(
                "1% Ammonium Oxalate (Brecher-Cronkite) is the ICSH reference diluent for manual platelet counting.",
                "Always inspect the feathered edge of a peripheral smear to rule out EDTA-induced platelet clumping before reporting low platelets.",
                "Platelet lifespan in circulation is 7 - 10 days (destroyed in spleen)."
            ),
            highYieldPointsHi = listOf(
                "मैनुअल प्लेटलेट काउंट के लिए 1% अमोनियम ऑक्सालेट मानक डाइल्यूएंट है।",
                "प्लेटलेट्स का जीवनकाल 7-10 दिन होता है।"
            ),
            revisionNotesEn = listOf("GpIb = Adhesion (vWF); GpIIb/IIIa = Aggregation (Fibrinogen).", "One Megakaryocyte produces ~1,000-3,000 platelets."),
            revisionNotesHi = listOf("एक मेगाकैरियोसाइट से 1,000-3,000 प्लेटलेट बनते हैं।")
        ),
        masterChapter(
            id = "heme_esr_pcv",
            subjectId = "hematology",
            unitName = "Unit 4: Routine Hematology Tests",
            orderIndex = 7,
            titleEn = "ESR & PCV (Hematocrit)",
            titleHi = "ESR एवं PCV (हीमैटोक्रेट)",
            summaryEn = "3 stages of ESR (Rouleaux formation, rapid settling, packing), Westergren vs Wintrobe tubes & anticoagulants, factors increasing/decreasing ESR, Macro-Wintrobe vs Microhematocrit PCV, and Buffy coat layers.",
            summaryHi = "ESR के 3 चरण (रूलॉक्स निर्माण, तीव्र अवसादन, पैकिंग), वेस्टरग्रेन बनाम विंट्रोब ट्यूब, ESR प्रभावित करने वाले कारक, तथा PCV व बफी कोट।",
            principleEn = "ESR measures the rate of fall of RBCs in anticoagulated blood in 1 hour (driven primarily by Fibrinogen & Globulins overcoming negative zeta potential). PCV measures packed RBC volume % after centrifugation.",
            principleHi = "ESR 1 घंटे में RBC के नीचे बैठने की दर है (फाइब्रिनोजेन व ग्लोब्युलिन से बढ़ती है)। PCV सेंट्रीफ्यूगेशन के बाद RBC का आयतन प्रतिशत है।",
            procedureEn = "Westergren ESR: Mix 1.6 mL blood + 0.4 mL 3.8% Trisodium Citrate (4:1). Fill 300 mm pipette to 0 mark; stand strictly vertical for 60 min; read plasma column in mm.\nMicro-PCV: Fill capillary tube 2/3, seal with clay, spin 12,000 rpm x 5 min.",
            procedureHi = "वेस्टरग्रेन ESR: 4:1 में रक्त व 3.8% सिट्रेट मिलाएं, 0 निशान तक भरें और बिल्कुल सीधा 1 घंटे रखें। माइक्रो-PCV: 12,000 rpm पर 5 मिनट।",
            topics = listOf(
                topicNode("heme_esr_t1", "Westergren vs Wintrobe ESR", "वेस्टरग्रेन बनाम विंट्रोब ESR", "Westergren (ICSH reference): 300 mm length, 2.5 mm bore, open both ends; Wintrobe: 110 mm, 2.5 mm bore, closed bottom.", "वेस्टरग्रेन 300 mm (ICSH मानक) बनाम विंट्रोब 110 mm।", listOf("3 Stages: Rouleaux (10m), Settling (40m), Packing (10m)" to "3 चरण: रूलॉक्स, सेटलिंग, पैकिंग", "Tilted tube by 3 degrees increases ESR by 30%" to "ट्यूब झुकने से ESR गलत बढ़ जाता है")),
                topicNode("heme_esr_t2", "PCV / Hematocrit & Buffy Coat", "PCV एवं बफी कोट परतें", "3 layers after spin: Top Plasma -> Middle Buffy Coat (WBC + Platelets, ~1%) -> Bottom Packed RBCs.", "तीन परतें: प्लाज्मा, बफी कोट (WBC+प्लेटलेट) और RBC।", listOf("1 mm Buffy coat ≈ 10,000 WBCs/uL" to "1 mm बफी कोट ≈ 10,000 WBC", "Low ESR: Polycythemia, Sickle cell, Spherocytosis" to "कम ESR: पॉलीसाइथेमिया व सिकल सेल"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Westergren ESR", "M: 0-15 | F: 0-20 mm/1st hr", "Increases physiologically with age & pregnancy"),
                ReferenceRangeRow("PCV (Hematocrit)", "M: 40-52% | F: 36-46%", "Newborn: 45-65%")
            ),
            tableHeaders = listOf("Feature", "Westergren (ICSH Ref)", "Wintrobe"),
            tableRows = listOf(
                ComparisonTableRow("Length / Graduation", "300 mm (0-200 mm)", "110 mm (0-100 mm dual scale)"),
                ComparisonTableRow("Internal Bore", "2.5 mm (open both ends)", "2.5 mm (closed at bottom)"),
                ComparisonTableRow("Anticoagulant", "3.8% Na Citrate (1:4)", "EDTA or Double Oxalate (undiluted)")
            ),
            highYieldPointsEn = listOf(
                "Westergren method (300 mm tube, 3.8% Sodium Citrate 1:4) is the ICSH reference method for ESR.",
                "Fibrinogen is the plasma protein with the greatest effect on increasing ESR; Albumin retards ESR.",
                "Sickle cell anemia, Hereditary Spherocytosis, and Polycythemia cause VERY LOW ESR (impaired rouleaux)."
            ),
            highYieldPointsHi = listOf(
                "वेस्टरग्रेन विधि (300 mm ट्यूब, 3.8% सिट्रेट 1:4) ESR की मानक विधि है।",
                "सिकल सेल एनीमिया और पॉलीसाइथेमिया में ESR बहुत कम होता है।"
            ),
            revisionNotesEn = listOf("ESR must be set up within 2 hours of collection.", "Trapped plasma causes macro-PCV to be slightly higher than automated Hct."),
            revisionNotesHi = listOf("संग्रहण के 2 घंटे के भीतर ESR लगाना चाहिए।")
        ),
        masterChapter(
            id = "heme_pbs_stains",
            subjectId = "hematology",
            unitName = "Unit 4: Routine Hematology Tests",
            orderIndex = 8,
            titleEn = "Peripheral Blood Smear & Romanowsky Stains",
            titleHi = "पेरिफेरल ब्लड स्मीयर एवं रोमानोव्स्की स्टेन",
            summaryEn = "Wedge smear preparation (30-45 degree angle, tongue shape: head, body, feathered tail), thick vs thin smears for malaria, Romanowsky principle (Methylene blue/Azure B + Eosin Y), Leishman, Giemsa, Wright, Field stains, and buffer pH 6.8 troubleshooting.",
            summaryHi = "वेज स्मीयर निर्माण (30-45 डिग्री कोण), मलेरिया हेतु थिक व थिन स्मीयर, रोमानोव्स्की सिद्धांत, लीशमैन, गिम्सा, राइट स्टेन व बफर pH 6.8 त्रुटि सुधार।",
            principleEn = "Romanowsky effect: Basic dye (Azure B / oxidized Methylene Blue) stains acidic DNA/RNA blue-purple; Acidic dye (Eosin Y) stains basic Hemoglobin & eosinophil granules pink-orange. Requires buffered water at pH 6.8 (7.2 for malaria).",
            principleHi = "रोमानोव्स्की सिद्धांत: क्षारीय डाई (एज्योर B) केंद्रक को नीला-बैंगनी और अम्लीय डाई (इओसिन) हीमोग्लोबिन को गुलाबी रंगती है (pH 6.8 बफर)।",
            procedureEn = "Leishman Stain: 1. Pour undiluted Leishman stain (methanol fixes smear) for 2 min.\n2. Dilute with double volume of pH 6.8 buffered water -> metallic scum forms -> wait 8-10 min.\n3. Wash gently with buffered water, air dry, examine monolayer under 100x oil.",
            procedureHi = "लीशमैन स्टेन: 1. 2 मिनट तक सांद्र स्टेन डालें (फिक्सेशन)। 2. दोगुना pH 6.8 बफर जल मिलाएं (8-10 मिनट)। 3. धोकर सुखाएं।",
            topics = listOf(
                topicNode("heme_pbs_t1", "Smear Quality & Zones", "स्मीयर गुणवत्ता एवं क्षेत्र", "Head (too thick), Body/Monolayer (IDEAL zone where RBCs barely touch), Tail (feathered edge for platelets/microfilaria).", "आदर्श जांच क्षेत्र: बॉडी/मोनोलेयर जहां RBC एक-दूसरे को हल्का छूती हैं।", listOf("Spreader Angle 30-45 degrees" to "स्प्रेडर कोण 30-45 डिग्री", "Anemia -> steeper angle; Polycythemia -> flatter" to "एनीमिया में अधिक कोण")),
                topicNode("heme_pbs_t2", "Leishman, Giemsa & pH Troubleshooting", "लीशमैन, गिम्सा व pH त्रुटि सुधार", "Acidic pH (<6.4) -> too PINK/RED; Alkaline pH (>7.2) -> too BLUE/GREY.", "अम्लीय pH पर अत्यधिक गुलाबी व क्षारीय pH पर अत्यधिक नीला।", listOf("Giemsa uses pH 7.2 for Malaria Schüffner dots" to "मलेरिया में गिम्सा pH 7.2", "Methanol in Leishman is water-free (acetone-free)" to "एसीटोन-मुक्त मेथनॉल"))
            ),
            tableHeaders = listOf("Stain Artifact", "Cause", "Correction"),
            tableRows = listOf(
                ComparisonTableRow("Too Pink / Pale Nuclei", "Buffer too ACIDIC (< 6.4) or understaining", "Adjust buffer to pH 6.8"),
                ComparisonTableRow("Too Blue / Dark RBCs", "Buffer too ALKALINE (> 7.2) or overstaining", "Adjust buffer to pH 6.8; check heparin"),
                ComparisonTableRow("Stain Precipitate", "Drying during staining / unfiltered stain", "Filter stain; do not let slide dry")
            ),
            highYieldPointsEn = listOf(
                "Ideal buffer pH for routine Romanowsky blood smear staining is pH 6.8 (and pH 7.2 for Malarial parasites).",
                "Leishman stain contains acetone-free methanol which fixes the smear automatically; Giemsa requires separate methanol fixation for thin smears.",
                "Too acidic buffer makes the smear excessively PINK; too alkaline buffer makes RBCs excessively BLUE/GREY."
            ),
            highYieldPointsHi = listOf(
                "रूटीन ब्लड स्मीयर हेतु बफर का आदर्श pH 6.8 तथा मलेरिया हेतु 7.2 होता है।",
                "अम्लीय बफर से स्मीयर अत्यधिक गुलाबी तथा क्षारीय बफर से अत्यधिक नीला दिखता है।"
            ),
            revisionNotesEn = listOf("Examine DLC in the monolayer zone; check platelet clumps at feathered tail.", "Field's stain is a rapid aqueous stain for thick malaria smears."),
            revisionNotesHi = listOf("DLC हमेशा मोनोलेयर क्षेत्र में गिनें।")
        ),
        masterChapter(
            id = "heme_iron_def_anemia",
            subjectId = "hematology",
            unitName = "Unit 5: Anemias & Marrow",
            orderIndex = 9,
            titleEn = "Iron Deficiency & Microcytic Anemias",
            titleHi = "आयरन की कमी एवं माइक्रोसाइटिक एनीमिया",
            summaryEn = "Differential diagnosis of Microcytic Hypochromic Anemias (MCV < 80 fL): Iron Deficiency Anemia (IDA), Beta-Thalassemia Trait, Anemia of Chronic Disease (ACD), and Sideroblastic Anemia (Ringed Sideroblasts via Prussian Blue).",
            summaryHi = "माइक्रोसाइटिक हाइपोक्रोमिक एनीमिया (MCV < 80 fL) का विभेदक निदान: आयरन की कमी (IDA), थैलेसीमिया ट्रेट, क्रॉनिक रोग एनीमिया व सिडेरोब्लास्टिक एनीमिया।",
            principleEn = "In IDA, iron stores deplete first (LOW Serum Ferritin), followed by Low Serum Iron, HIGH TIBC, Low Transferrin Saturation (<15%), and microcytic hypochromic RBCs with Pencil cells and High RDW.",
            principleHi = "IDA में सबसे पहले सीरम फेरिटिन घटता है, सीरम आयरन कम व TIBC अधिक होता है, तथा स्मीयर में पेंसिल सेल व बढ़ा हुआ RDW दिखता है।",
            procedureEn = "Perform CBC (MCV, RDW), Peripheral Smear, Iron Studies (Serum Iron, TIBC, Ferritin), HbA2 by HPLC (to rule out Thalassemia), and Perl's Prussian Blue stain on marrow for Ringed Sideroblasts.",
            procedureHi = "CBC, स्मीयर, आयरन प्रोफाइल (आयरन, TIBC, फेरिटिन) और थैलेसीमिया हेतु HPLC से HbA2 जांच करें।",
            topics = listOf(
                topicNode("heme_ida_t1", "Iron Profile & Stages of IDA", "आयरन प्रोफाइल एवं IDA के चरण", "Stage 1: Depleted stores (Low Ferritin) -> Stage 2: Iron-deficient erythropoiesis -> Stage 3: Microcytic anemia.", "चरण 1 में फेरिटिन गिरता है; पेंसिल/सिगार सेल व कोइलॉनिकिया।", listOf("Ferritin = Most sensitive & specific test for IDA" to "फेरिटिन: सबसे संवेदनशील जांच", "TIBC is HIGH ONLY in IDA" to "केवल IDA में TIBC बढ़ता है")),
                topicNode("heme_ida_t2", "Microcytic Differential (TICS)", "माइक्रोसाइटिक अंतर (IDA vs ACD vs Thal)", "IDA vs ACD (High Ferritin, Low TIBC) vs Thalassemia (Normal RDW, High HbA2) vs Sideroblastic (Ringed sideroblasts).", "IDA, क्रॉनिक रोग, थैलेसीमिया व सिडेरोब्लास्टिक में तुलना।", listOf("Mentzer Index = MCV / RBC (<13 Thal, >13 IDA)" to "मेंट्जर इंडेक्स (<13 थैलेसीमिया)", "Perl's Prussian Blue stains iron stores blue" to "पर्ल्स प्रूशियन ब्लू स्टेन"))
            ),
            tableHeaders = listOf("Parameter", "Iron Deficiency (IDA)", "Anemia of Chronic Disease (ACD)"),
            tableRows = listOf(
                ComparisonTableRow("Serum Ferritin", "LOW (< 15 ng/mL)", "NORMAL / HIGH"),
                ComparisonTableRow("Serum Iron", "LOW", "LOW"),
                ComparisonTableRow("TIBC", "HIGH (> 400 ug/dL)", "LOW (< 250 ug/dL)"),
                ComparisonTableRow("RDW", "HIGH (> 15%)", "Normal / Mildly High")
            ),
            highYieldPointsEn = listOf(
                "Serum Ferritin is the EARLIEST and most reliable indicator of Iron Deficiency Anemia.",
                "TIBC is INCREASED in IDA and DECREASED in Anemia of Chronic Disease (ACD).",
                "Perl's Prussian Blue (Potassium Ferrocyanide + HCl) demonstrates Ringed Sideroblasts in Sideroblastic Anemia."
            ),
            highYieldPointsHi = listOf(
                "सीरम फेरिटिन आयरन की कमी का सबसे पहला व सटीक संकेत है।",
                "IDA में TIBC बढ़ता है जबकि क्रॉनिक रोग एनीमिया में TIBC घटता है।"
            ),
            revisionNotesEn = listOf("Microcytic causes mnemonic: TICS (Thalassemia, IDA, Chronic disease, Sideroblastic).", "Pencil cells + Target cells + High RDW = IDA."),
            revisionNotesHi = listOf("माइक्रोसाइटिक कारण: थैलेसीमिया, IDA, क्रॉनिक रोग, सिडेरोब्लास्टिक।")
        ),
        masterChapter(
            id = "heme_megaloblastic_anemia",
            subjectId = "hematology",
            unitName = "Unit 5: Anemias & Marrow",
            orderIndex = 10,
            titleEn = "Megaloblastic & Macrocytic Anemias",
            titleHi = "मेगालोब्लास्टिक एवं मैक्रोसाइटिक एनीमिया",
            summaryEn = "Impaired DNA synthesis due to Vitamin B12 (Cobalamin) or Folate (B9) deficiency (MCV > 100 fL), Hypersegmented neutrophils (>5 lobes), Macro-ovalocytes, Pancytopenia, Pernicious anemia (Anti-IF antibody), MMA vs Homocysteine, and Non-megaloblastic macrocytosis.",
            summaryHi = "विटामिन B12 या फोलेट कमी से DNA संश्लेषण में बाधा (MCV > 100 fL), हाइपरसेगमेंटेड न्यूट्रोफिल (>5 लोब), मैक्रो-ओवैलोसाइट्स, पर्निशियस एनीमिया तथा MMA बनाम होमोसिस्टीन।",
            principleEn = "B12 & Folate are required for thymidylate/DNA synthesis -> nuclear-cytoplasmic asynchrony (large megaloblasts, ineffective erythropoiesis -> high LDH & indirect bilirubin). ONLY B12 deficiency causes neurological damage (Subacute Combined Degeneration) and elevated Methylmalonic Acid (MMA).",
            principleHi = "B12 और फोलेट की कमी से DNA निर्माण रुकता है। केवल B12 की कमी में मिथाइलमैलोनिक एसिड (MMA) बढ़ता है और तंत्रिका क्षति होती है।",
            procedureEn = "Evaluate CBC (MCV > 100 fL, pancytopenia), Peripheral Smear (Hypersegmented neutrophils + Macro-ovalocytes + Cabot rings), Serum B12, Serum/RBC Folate, Homocysteine, and MMA.",
            procedureHi = "CBC (MCV > 100), स्मीयर (हाइपरसेगमेंटेड न्यूट्रोफिल), सीरम B12, फोलेट, होमोसिस्टीन व MMA जांचें।",
            topics = listOf(
                topicNode("heme_mega_t1", "Smear & Marrow Hallmarks", "स्मीयर एवं अस्थि मज्जा पहचान", "Hypersegmented neutrophil (single >= 6 lobes or >5% with 5 lobes), Macro-ovalocytes, Giant metamyelocytes in marrow.", "हाइपरसेगमेंटेड न्यूट्रोफिल व मैक्रो-ओवैलोसाइट्स।", listOf("Ineffective Erythropoiesis -> High LDH & Bilirubin" to "उच्च LDH व इनडायरेक्ट बिलिरुबिन", "Schilling Test (Historical B12 absorption)" to "शिलिंग टेस्ट")),
                topicNode("heme_mega_t2", "B12 vs Folate Differentiation", "विटामिन B12 बनाम फोलेट अंतर", "Both raise Homocysteine; ONLY B12 raises MMA and causes peripheral neuropathy.", "दोनों में होमोसिस्टीन बढ़ता है; केवल B12 में MMA बढ़ता है।", listOf("Pernicious Anemia: Anti-Intrinsic Factor Ab" to "पर्निशियस एनीमिया: एंटी-IF एंटीबॉडी", "Non-megaloblastic Macrocytosis: Alcohol, Liver, Hypothyroid" to "नॉन-मेगालोब्लास्टिक: अल्कोहल/लिवर"))
            ),
            tableHeaders = listOf("Lab Parameter", "Vitamin B12 Deficiency", "Folate (B9) Deficiency"),
            tableRows = listOf(
                ComparisonTableRow("Homocysteine", "ELEVATED", "ELEVATED"),
                ComparisonTableRow("Methylmalonic Acid (MMA)", "ELEVATED", "NORMAL"),
                ComparisonTableRow("Neurological Symptoms", "PRESENT (SACD)", "ABSENT")
            ),
            highYieldPointsEn = listOf(
                "Hypersegmented neutrophils (>= 6 lobes) and Macro-ovalocytes are diagnostic hallmarks of Megaloblastic Anemia.",
                "Methylmalonic Acid (MMA) is elevated ONLY in Vitamin B12 deficiency (Normal in Folate deficiency).",
                "Fish tapeworm (Diphyllobothrium latum) competes for Vitamin B12 in the gut causing megaloblastic anemia."
            ),
            highYieldPointsHi = listOf(
                "हाइपरसेगमेंटेड न्यूट्रोफिल (>5 लोब्स) मेगालोब्लास्टिक एनीमिया की प्रमुख पहचान है।",
                "मिथाइलमैलोनिक एसिड (MMA) केवल विटामिन B12 की कमी में बढ़ता है।"
            ),
            revisionNotesEn = listOf("B12 stored in liver for 3-5 years; Folate stores last only 3-4 months.", "Never treat B12 deficiency with Folate alone (worsens neuropathy)."),
            revisionNotesHi = listOf("B12 का भंडार 3-5 वर्ष और फोलेट का केवल 3-4 माह चलता है।")
        ),
        masterChapter(
            id = "heme_hemolytic_anemia",
            subjectId = "hematology",
            unitName = "Unit 5: Anemias & Marrow",
            orderIndex = 11,
            titleEn = "Hemolytic Anemias & Hemoglobinopathies",
            titleHi = "हीमोलाइटिक एनीमिया, सिकल सेल एवं थैलेसीमिया",
            summaryEn = "Intravascular vs extravascular hemolysis markers (Reticulocytosis, low Haptoglobin, high LDH/Indirect bilirubin), Hereditary Spherocytosis (Osmotic Fragility), G6PD (Heinz bodies, Bite cells), Sickle Cell Anemia (HbS, Sickling test), and Thalassemias (HbA2/HbF).",
            summaryHi = "इंट्रावस्कुलर बनाम एक्स्ट्रावस्कुलर हीमोलाइसिस, स्फेरोसाइटोसिस (ऑस्मोटिक फ्रैजिलिटी), G6PD (हींज बॉडीज), सिकल सेल (HbS) व थैलेसीमिया।",
            principleEn = "Sickle Cell Disease (HbS): Point mutation replacing Glutamic acid with Valine at position 6 of the Beta-globin chain (HbS polymerizes when deoxygenated -> Sodium metabisulfite sickling test +).",
            principleHi = "सिकल सेल में बीटा-ग्लोबिन की 6वीं स्थिति पर ग्लूटामिक एसिड के स्थान पर वैलीन आ जाता है। सोडियम मेटाबाइसल्फाइट सिकलिंग टेस्ट पॉजिटिव देता है।",
            procedureEn = "1. Osmotic Fragility Test (OFT): RBCs incubated in graded NaCl (0.85% down to 0.1%); INCREASED fragility in Hereditary Spherocytosis, DECREASED in Thalassemia/Target cells.\n2. Sickling Test: 2% Sodium Metabisulfite induces sickling.\n3. Confirm via HPLC / Hb Electrophoresis.",
            procedureHi = "1. ऑस्मोटिक फ्रैजिलिटी: स्फेरोसाइटोसिस में बढ़ी व थैलेसीमिया में घटी होती है।\n2. सिकलिंग टेस्ट: 2% सोडियम मेटाबाइसल्फाइट।\n3. पुष्टि: HPLC/इलेक्ट्रोफोरेसिस।",
            topics = listOf(
                topicNode("heme_hemo_t1", "Membrane & Enzyme Defects", "झिल्ली एवं एंजाइम विकार", "Hereditary Spherocytosis (Spectrin/Ankyrin, High MCHC, High OFT), G6PD deficiency (Bite cells, Heinz bodies on crystal violet).", "स्फेरोसाइटोसिस व G6PD की कमी।", listOf("PNH: CD55/CD59 deficiency (Flow Cytometry)" to "PNH: CD55/CD59 की कमी", "AIHA: Direct Coombs Test (DAT) POSITIVE" to "AIHA: डायरेक्ट कूम्ब्स पॉजिटिव")),
                topicNode("heme_hemo_t2", "Sickle Cell & Thalassemias", "सिकल सेल एवं थैलेसीमिया", "HbS solubility/metabisulfite test; Beta-Thalassemia Trait (HbA2 > 3.5%, NESTROFT +); Beta-Thalassemia Major (High HbF, Crew-cut skull).", "सिकल सेल व बीटा-थैलेसीमिया।", listOf("NESTROFT = Screening for Beta-Thalassemia trait" to "NESTROFT: थैलेसीमिया स्क्रीनिंग", "HbA2 > 3.5% on HPLC = Beta-Thal Trait" to "HbA2 > 3.5% = बीटा-थैलेसीमिया ट्रेट"))
            ),
            tableHeaders = listOf("Disorder", "Diagnostic Test", "Classic Smear / Lab Finding"),
            tableRows = listOf(
                ComparisonTableRow("Hereditary Spherocytosis", "Osmotic Fragility / EMA Binding", "Spherocytes, MCHC > 36, Increased OFT"),
                ComparisonTableRow("G6PD Deficiency", "G6PD Fluorescent Spot / Assay", "Bite cells, Blister cells, Heinz bodies"),
                ComparisonTableRow("Sickle Cell Anemia", "2% Na Metabisulfite / HPLC", "Sickle cells (Drepanocytes), HbS > 80%"),
                ComparisonTableRow("Beta-Thalassemia Trait", "HPLC (HbA2 > 3.5%), NESTROFT", "Microcytosis, Target cells, Normal RDW")
            ),
            highYieldPointsEn = listOf(
                "Sickle Cell mutation: Glutamic acid -> Valine at 6th position of Beta-globin chain (Glu6Val).",
                "Osmotic Fragility is INCREASED in Hereditary Spherocytosis and DECREASED in Thalassemia and Iron Deficiency.",
                "Serum Haptoglobin is markedly DECREASED in Intravascular Hemolysis (binds free Hb)."
            ),
            highYieldPointsHi = listOf(
                "सिकल सेल में बीटा चेन के 6वें स्थान पर ग्लूटामिक एसिड की जगह वैलीन होता है।",
                "ऑस्मोटिक फ्रैजिलिटी स्फेरोसाइटोसिस में बढ़ती है और थैलेसीमिया में घटती है।"
            ),
            revisionNotesEn = listOf("Reticulocyte count is HIGH in hemolytic anemias (marrow compensation).", "DAT (+) = Immune hemolysis; DAT (-) = Non-immune."),
            revisionNotesHi = listOf("हीमोलाइटिक एनीमिया में रेटिकुलोसाइट काउंट बढ़ा होता है।")
        ),
        masterChapter(
            id = "heme_bonemarrow_retic",
            subjectId = "hematology",
            unitName = "Unit 5: Anemias & Marrow",
            orderIndex = 12,
            titleEn = "Bone Marrow Examination & Reticulocyte Count",
            titleHi = "अस्थि मज्जा परीक्षण एवं रेटिकुलोसाइट गणना",
            summaryEn = "Bone marrow aspiration (Salah/Klima needle) vs trephine biopsy (Jamshidi needle), preferred sites (Posterior Superior Iliac Spine), Dry Tap causes, cytochemical stains (MPO, Sudan Black B, PAS), and Supravital Reticulocyte Count & RPI.",
            summaryHi = "अस्थि मज्जा एस्पिरेशन (सालाह/क्लिमा सुई) बनाम बायोप्सी (जमशीदी सुई), मुख्य स्थल (PSIS), ड्राई टैप के कारण तथा सुप्रावाइटल रेटिकुलोसाइट गणना।",
            principleEn = "Reticulocytes are young non-nucleated RBCs containing remnant ribosomal RNA precipitated as blue reticulum by supravital dyes (New Methylene Blue / Brilliant Cresyl Blue) while cells are living.",
            principleHi = "रेटिकुलोसाइट्स में शेष RNA को सुप्रावाइटल स्टेन (न्यू मेथिलीन ब्लू/ब्रिलियंट क्रेसिल ब्लू) द्वारा नीले जाल के रूप में देखा जाता है।",
            procedureEn = "Reticulocyte Count: Mix equal volumes (2 drops each) of EDTA blood + 1% New Methylene Blue, incubate 15-20 min at 37 C, make thin smear, count reticulocytes among 1000 RBCs under 100x oil. Retic % = (Retics / 1000) x 100.",
            procedureHi = "समान मात्रा में EDTA रक्त और 1% न्यू मेथिलीन ब्लू मिलाकर 37 C पर 15-20 मिनट रखें, स्मीयर बनाकर 1000 RBC में रेटिकुलोसाइट्स गिनें।",
            topics = listOf(
                topicNode("heme_bm_t1", "Bone Marrow Needles & Sites", "अस्थि मज्जा सुइयां एवं स्थल", "PSIS (safest adult site), Sternum (aspiration only, never biopsy), Tibia (infants < 2 yrs).", "वयस्क में PSIS सर्वोत्तम; बच्चों में टिबिया।", listOf("Salah / Klima Needle = Marrow Aspiration" to "सालाह/क्लिमा सुई: एस्पिरेशन", "Jamshidi Needle = Trephine Biopsy" to "जमशीदी सुई: बायोप्सी")),
                topicNode("heme_bm_t2", "Reticulocyte Count & RPI", "रेटिकुलोसाइट गणना एवं RPI", "Corrected Retic % = Retic % x (Patient Hct / 45); RPI > 2 indicates adequate marrow response.", "RPI > 2 अस्थि मज्जा की अच्छी प्रतिक्रिया दर्शाता है।", listOf("High Retic: Hemolysis, Acute Blood Loss" to "उच्च रेटिक: हीमोलाइसिस/रक्तस्राव", "Low Retic: Aplastic Anemia, IDA, B12 Def." to "कम रेटिक: एप्लास्टिक एनीमिया"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Adult Reticulocyte Count", "0.5 - 2.0% (25,000 - 75,000 /uL)", "Newborns: 2.0 - 6.0%"),
                ReferenceRangeRow("Reticulocyte Production Index (RPI)", "> 2.0 (Adequate response)", "< 2.0 indicates hypoproliferative marrow")
            ),
            highYieldPointsEn = listOf(
                "New Methylene Blue (ICSH preferred) and Brilliant Cresyl Blue are SUPRAVITAL stains for Reticulocytes.",
                "Posterior Superior Iliac Spine (PSIS) is the preferred site for both marrow aspiration and biopsy; Jamshidi needle is used for biopsy.",
                "Dry tap on bone marrow aspiration classically occurs in Myelofibrosis, Hairy Cell Leukemia, and packed marrow."
            ),
            highYieldPointsHi = listOf(
                "रेटिकुलोसाइट हेतु न्यू मेथिलीन ब्लू सुप्रावाइटल स्टेन उपयोग होता है।",
                "अस्थि मज्जा बायोप्सी के लिए जमशीदी सुई और PSIS स्थल सर्वोत्तम है।"
            ),
            revisionNotesEn = listOf("Dry tap requires Trephine Biopsy for diagnosis.", "Corrected Retic = Retic% x (Patient PCV / 45)."),
            revisionNotesHi = listOf("ड्राई टैप होने पर ट्रेफिन बायोप्सी की जाती है।")
        ),
        masterChapter(
            id = "heme_leukemia_lymphoma",
            subjectId = "hematology",
            unitName = "Unit 6: Hematologic Malignancies",
            orderIndex = 13,
            titleEn = "Leukemias & Lymphomas",
            titleHi = "ल्यूकेमिया, लिम्फोमा एवं मल्टीपल मायलोमा",
            summaryEn = "Acute vs Chronic Leukemias (WHO blast cutoff >= 20%), AML (Auer rods, MPO+, t(15;17) APML), ALL (PAS block+, TdT+, children), CML (Philadelphia t(9;22) BCR-ABL, low LAP), CLL (Smudge/Basket cells), Hodgkin Lymphoma (Reed-Sternberg owl-eye cells), and Multiple Myeloma (Rouleaux, Plasma cells).",
            summaryHi = "एक्यूट बनाम क्रॉनिक ल्यूकेमिया (>=20% ब्लास्ट), AML (ऑएर रॉड्स, MPO+), ALL (बच्चों में), CML (फिलाडेल्फिया क्रोमोसोम), CLL (स्मज सेल), हॉजकिन (रीड-स्टर्नबर्ग सेल) व मल्टीपल मायलोमा।",
            principleEn = "Cytochemistry & Flow Cytometry differentiate acute leukemias: Myeloperoxidase (MPO) & Sudan Black B are POSITIVE in AML; PAS block-positive & TdT+ in ALL.",
            principleHi = "AML में MPO और सुडान ब्लैक B पॉजिटिव तथा ऑएर रॉड्स होते हैं; ALL में PAS ब्लॉक पॉजिटिव होता है।",
            procedureEn = "Evaluate peripheral smear for blast percentage and morphology, bone marrow aspirate (>=20% blasts defines acute leukemia), cytochemical stains (MPO/SBB/PAS/NSE), immunophenotyping (CD markers), and cytogenetics.",
            procedureHi = "स्मीयर व अस्थि मज्जा में >= 20% ब्लास्ट एक्यूट ल्यूकेमिया दर्शाते हैं; MPO/PAS स्टेन व फ्लो साइटोमेट्री से पुष्टि करें।",
            topics = listOf(
                topicNode("heme_leuk_t1", "Acute Leukemias (AML vs ALL)", "एक्यूट ल्यूकेमिया (AML बनाम ALL)", "AML (Adults, Auer rods, MPO+, CD13/33) vs ALL (Children, L1/L2/L3, TdT+, CD10/19).", "AML में ऑएर रॉड्स व MPO+; ALL बच्चों में सर्वाधिक सामान्य।", listOf("APML (AML-M3): t(15;17), Faggot cells, DIC" to "AML-M3: t(15;17) एवं DIC", "Burkitt / ALL-L3: Starry sky, t(8;14)" to "बर्किट: स्टारी स्काई पैटर्न")),
                topicNode("heme_leuk_t2", "Chronic Leukemias, Lymphoma & Myeloma", "क्रॉनिक ल्यूकेमिया, लिम्फोमा व मायलोमा", "CML (Basophilia, t(9;22), Low LAP), CLL (Smudge cells, Elderly), Hodgkin (Reed-Sternberg CD15+/CD30+), Myeloma (CRAB, Bence-Jones).", "CML, CLL, हॉजकिन लिम्फोमा और मायलोमा।", listOf("Smudge / Basket cells = CLL hallmark" to "स्मज सेल: CLL की पहचान", "Reed-Sternberg Owl-Eye cell = Hodgkin" to "रीड-स्टर्नबर्ग सेल: हॉजकिन लिम्फोमा"))
            ),
            tableHeaders = listOf("Malignancy", "Key Cytogenetic / Marker", "Smear / Cytochemistry Hallmark"),
            tableRows = listOf(
                ComparisonTableRow("AML", "t(15;17) in M3; CD13/33", "Auer rods, MPO (+), Sudan Black B (+)"),
                ComparisonTableRow("ALL", "TdT (+), CD10/CD19", "Block PAS (+), MPO (-), most common in children"),
                ComparisonTableRow("CML", "Philadelphia t(9;22) BCR-ABL", "All myeloid stages, Basophilia, LOW LAP score"),
                ComparisonTableRow("CLL", "CD5+, CD19+, CD23+", "Mature lymphocytosis + Smudge (Basket) cells")
            ),
            highYieldPointsEn = listOf(
                "WHO diagnostic criterion for Acute Leukemia is >= 20% Blasts in bone marrow or peripheral blood.",
                "Auer rods (fused azurophilic granules) are pathognomonic of Acute Myeloid Leukemia (AML).",
                "Philadelphia chromosome t(9;22) resulting in BCR-ABL fusion is characteristic of CML.",
                "Smudge (Basket) cells are classic on peripheral smear of Chronic Lymphocytic Leukemia (CLL)."
            ),
            highYieldPointsHi = listOf(
                "एक्यूट ल्यूकेमिया हेतु अस्थि मज्जा में >= 20% ब्लास्ट अनिवार्य हैं।",
                "ऑएर रॉड्स AML में, फिलाडेल्फिया क्रोमोसोम CML में तथा स्मज सेल्स CLL में मिलती हैं।"
            ),
            revisionNotesEn = listOf("Reed-Sternberg cells (CD15+, CD30+) = Hodgkin Lymphoma.", "Multiple Myeloma = Plasma cells, Rouleaux, M-spike, Bence-Jones protein."),
            revisionNotesHi = listOf("रीड-स्टर्नबर्ग सेल हॉजकिन लिम्फोमा की पहचान है।")
        ),
        masterChapter(
            id = "heme_anemias_coagulation",
            subjectId = "hematology",
            unitName = "Unit 7: Hemostasis & Coagulation",
            orderIndex = 14,
            titleEn = "Hemostasis & Coagulation Cascade",
            titleHi = "हीमोस्टेसिस एवं कोआगुलेशन कैस्केड",
            summaryEn = "Primary hemostasis (vasoconstriction & platelet plug) vs Secondary hemostasis (fibrin clot), all 13 clotting factors (Roman numerals I to XIII), Intrinsic, Extrinsic, and Common pathways, Vitamin K-dependent factors, and Fibrinolysis (Plasmin, D-Dimer).",
            summaryHi = "प्राथमिक व द्वितीयक हीमोस्टेसिस, सभी 13 क्लॉटिंग फैक्टर (I से XIII), इंट्रिंसिक, एक्सट्रिंसिक व कॉमन मार्ग, विटामिन K निर्भर फैक्टर और फाइब्रिनोलिसिस।",
            principleEn = "Extrinsic Pathway: Tissue Factor (III) + Factor VII -> activates X. Intrinsic Pathway: XII -> XI -> IX (+ VIII) -> activates X. Common Pathway: Xa (+ V, Ca2+, PF3) converts Prothrombin (II) -> Thrombin (IIa) -> converts Fibrinogen (I) -> Fibrin stabilized by Factor XIII.",
            principleHi = "एक्सट्रिंसिक मार्ग (Factor VII) और इंट्रिंसिक मार्ग (XII, XI, IX, VIII) मिलकर कॉमन मार्ग (X, V, II, I) द्वारा फाइब्रिन थक्का बनाते हैं।",
            procedureEn = "All coagulation factors are synthesized in the liver EXCEPT vWF (endothelium/megakaryocytes) and most of Factor VIII (hepatic sinusoidal endothelium). Factor IV is Calcium (Ca2+); Factor VI does not exist.",
            procedureHi = "लगभग सभी क्लॉटिंग फैक्टर लिवर में बनते हैं; फैक्टर IV कैल्शियम आयन (Ca2+) है।",
            topics = listOf(
                topicNode("heme_coag_t1", "13 Clotting Factors & Pathways", "13 क्लॉटिंग फैक्टर एवं मार्ग", "I Fibrinogen, II Prothrombin, III Tissue Factor, IV Ca2+, V Labile, VII Stable, VIII Anti-hemophilic A, IX Christmas, X Stuart-Prower, XI PTA, XII Hageman, XIII Fibrin-stabilizing.", "सभी 13 फैक्टर्स के नाम एवं कार्य।", listOf("Vitamin K-Dependent: II, VII, IX, X, Prot C & S" to "विटामिन K निर्भर: 2, 7, 9, 10", "Labile Factors (lost in stored blood): V & VIII" to "लैबाइल फैक्टर: V एवं VIII")),
                topicNode("heme_coag_t2", "Natural Anticoagulants & Fibrinolysis", "प्राकृतिक एंटीकोआगुलेंट व फाइब्रिनोलिसिस", "Antithrombin III, Protein C & S, tPA -> Plasmin degrades cross-linked fibrin producing D-Dimer.", "एंटीथ्रॉम्बिन-III, प्रोटीन C/S और D-डाइमर।", listOf("D-Dimer = Specific marker of cross-linked fibrin lysis" to "D-डाइमर: DIC व DVT/PE का मार्कर", "Factor XIII stabilizes clot (5M Urea solubility test)" to "फैक्टर XIII: यूरिया घुलनशीलता परीक्षण"))
            ),
            flowchartSteps = listOf("Vascular Injury -> Vasoconstriction + Platelet Plug (vWF, GpIb)", "Extrinsic (TF + VIIa) & Intrinsic (XII -> XI -> IXa + VIIIa)", "Common Pathway: Xa + Va + Ca2+ -> Prothrombin (II) to Thrombin (IIa)", "Fibrinogen (I) -> Soluble Fibrin Monomer -> Cross-linked Fibrin (XIIIa)", "Fibrinolysis: Plasminogen -> Plasmin -> FDPs & D-Dimer"),
            highYieldPointsEn = listOf(
                "Vitamin K-dependent clotting factors: II, VII, IX, X (plus anticoagulant Proteins C and S).",
                "Factor IV is Calcium (Ca2+); Factor VII has the shortest half-life (~4-6 hrs); Factor XIII is Fibrin Stabilizing Factor.",
                "Hemophilia A = Factor VIII deficiency (X-linked recessive); Hemophilia B = Factor IX; Hemophilia C = Factor XI (Autosomal)."
            ),
            highYieldPointsHi = listOf(
                "विटामिन K निर्भर फैक्टर: II, VII, IX, X।",
                "फैक्टर IV कैल्शियम (Ca2+) है; फैक्टर XIII फाइब्रिन को स्थिर करता है।"
            ),
            revisionNotesEn = listOf("Factor XII deficiency prolongs aPTT severely WITHOUT causing clinical bleeding!", "Labile factors lost in bank blood: V and VIII."),
            revisionNotesHi = listOf("फैक्टर XII की कमी में aPTT बढ़ता है पर रक्तस्राव नहीं होता।")
        ),
        masterChapter(
            id = "heme_coag_tests",
            subjectId = "hematology",
            unitName = "Unit 7: Hemostasis & Coagulation",
            orderIndex = 15,
            titleEn = "Coagulation Screening Tests & Bleeding Disorders",
            titleHi = "कोआगुलेशन टेस्ट (BT, CT, PT, INR, aPTT) एवं रक्तस्राव विकार",
            summaryEn = "Procedures, reagents, normal ranges, and clinical interpretation of Bleeding Time (Duke/Ivy), Clotting Time (Lee-White), Prothrombin Time (PT & INR), aPTT, Thrombin Time (TT), Mixing Studies, DIC panel, and Hemophilia vs vWD.",
            summaryHi = "BT (ड्यूक/आइवी), CT (ली-व्हाइट), PT एवं INR, aPTT, थ्रॉम्बिन टाइम, मिक्सिंग स्टडी, DIC तथा हीमोफीलिया बनाम vWD की व्याख्या।",
            principleEn = "PT Reagent: Tissue Thromboplastin + CaCl2 (tests Extrinsic VII & Common X,V,II,I; monitors Warfarin via INR = (PT patient / MNPT)^ISI). aPTT Reagent: Kaolin/Silica + Phospholipid + CaCl2 (tests Intrinsic XII,XI,IX,VIII & Common; monitors Unfractionated Heparin).",
            principleHi = "PT (थ्रॉम्बोप्लास्टिन + CaCl2) वारफेरिन की निगरानी करता है; aPTT (केओलिन + फॉस्फोलिपिड + CaCl2) हेपरिन की निगरानी करता है।",
            procedureEn = "Collect venous blood in Light Blue 3.2% Sodium Citrate tube (exact 9:1 ratio). Centrifuge at 3000-4000 rpm for 15 min to obtain Platelet-Poor Plasma (PPP). Perform PT/aPTT at 37 C within 4 hours.",
            procedureHi = "हल्की नीली (3.2% सोडियम सिट्रेट 9:1) ट्यूब से 15 मिनट सेंट्रीफ्यूज कर PPP प्राप्त करें और 37 C पर 4 घंटे के भीतर PT/aPTT करें।",
            topics = listOf(
                topicNode("heme_coagt_t1", "BT, CT, PT/INR, aPTT & Mixing Studies", "BT, CT, PT/INR, aPTT एवं मिक्सिंग स्टडी", "50:50 Mixing study corrects factor deficiency but fails to correct inhibitors (Lupus anticoagulant/F-VIII Ab).", "मिक्सिंग स्टडी फैक्टर कमी और इनहिबिटर में अंतर करती है।", listOf("INR = (Patient PT / Mean Normal PT)^ISI" to "INR सूत्र (वारफेरिन लक्ष्य 2.0-3.0)", "Platelet-Poor Plasma (PPP) < 10,000 plt/uL" to "PPP हेतु 15 मिनट सेंट्रीफ्यूगेशन")),
                topicNode("heme_coagt_t2", "Hemophilia, vWD & DIC Profiles", "हीमोफीलिया, vWD एवं DIC प्रोफाइल", "Hemophilia: Normal BT/PT, Prolonged aPTT; vWD: Prolonged BT & aPTT; DIC: Prolonged PT/aPTT, Low Platelets/Fibrinogen, High D-Dimer.", "हीमोफीलिया, vWD व DIC के टेस्ट पैटर्न।", listOf("DIC: High D-Dimer + Schistocytes + Low Fibrinogen" to "DIC: उच्च D-डाइमर व कम फाइब्रिनोजेन", "vWD: Abnormal Ristocetin aggregation" to "vWD: रिस्टोसेटिन टेस्ट असामान्य"))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Bleeding Time (Ivy / Duke)", "Ivy: 2-7 min | Duke: 1-3 min", "Tests platelet count/function & vessel wall"),
                ReferenceRangeRow("Clotting Time (Lee-White)", "5 - 11 minutes (at 37 C)", "Insensitive intrinsic pathway test"),
                ReferenceRangeRow("Prothrombin Time (PT) & INR", "11 - 14 sec | INR 0.8 - 1.2", "Therapeutic Warfarin INR: 2.0 - 3.0"),
                ReferenceRangeRow("aPTT", "25 - 35 seconds", "Monitors Unfractionated Heparin; prolonged in Hemophilia"),
                ReferenceRangeRow("Plasma Fibrinogen", "200 - 400 mg/dL", "Decreased in DIC & severe liver disease")
            ),
            highYieldPointsEn = listOf(
                "PT / INR monitors Oral Anticoagulants (Warfarin); aPTT monitors Unfractionated Heparin.",
                "In Hemophilia A & B: Bleeding Time = NORMAL, PT = NORMAL, aPTT = PROLONGED.",
                "In DIC: PT prolonged, aPTT prolonged, Platelets LOW, Fibrinogen LOW, and D-Dimer/FDP markedly HIGH."
            ),
            highYieldPointsHi = listOf(
                "PT/INR वारफेरिन की और aPTT हेपरिन की निगरानी करता है।",
                "हीमोफीलिया में BT और PT सामान्य रहते हैं जबकि aPTT बढ़ जाता है।"
            ),
            revisionNotesEn = listOf("3.2% Sodium Citrate = 0.109 M (9 parts blood : 1 part citrate).", "Adjust citrate volume if patient Hct > 55%."),
            revisionNotesHi = listOf("यदि Hct > 55% हो तो सिट्रेट की मात्रा समायोजित करनी चाहिए।")
        ),
        masterChapter(
            id = "heme_analyzers_qc",
            subjectId = "hematology",
            unitName = "Unit 8: Automation & Quality Control",
            orderIndex = 16,
            titleEn = "Automated Hematology Analyzers & QC",
            titleHi = "ऑटोमेटेड हीमेटोलॉजी एनालाइजर एवं QC",
            summaryEn = "Coulter Electrical Impedance principle, Optical Light Scatter & Flow Cytometry (5-part vs 3-part differential), RBC/WBC/Platelet histograms & scattergrams, flagging alerts, spurious CBC errors (cold agglutinins, lipemia), and Bull's moving average (XB) QC.",
            summaryHi = "कूल्टर इलेक्ट्रिकल इम्पीडेंस सिद्धांत, ऑप्टिकल स्कैटर (3-पार्ट बनाम 5-पार्ट एनालाइजर), हिस्टोग्राम, फ्लैगिंग, कोल्ड एग्लूटिनिन त्रुटियां और बुल मूविंग एवरेज (XB) QC।",
            principleEn = "Coulter Impedance: Cells passing through a microscopic aperture displace conductive isotonic diluent -> voltage pulses. Number of pulses = Cell Count; Pulse Height/Amplitude = Cell Volume (MCV/MPV). Optical laser scatter: Forward scatter = Cell Size; Side scatter = Granularity/Complexity.",
            principleHi = "कूल्टर सिद्धांत: पल्स की संख्या = कोशिका संख्या, और पल्स की ऊंचाई = कोशिका का आकार (MCV)। लेजर फॉरवर्ड स्कैटर आकार और साइड स्कैटर ग्रैन्युलैरिटी मापता है।",
            procedureEn = "1. Run daily background count (blank) + 3-level commercial stabilized whole blood controls (Low, Normal, High).\n2. Review histograms and instrument flags (Blasts, NRBC, Platelet Clumps) -> verify with peripheral smear.\n3. For Cold Agglutinins (high MCHC > 38, low RBC), warm EDTA tube at 37 C for 15-30 min and rerun.",
            procedureHi = "1. प्रतिदिन ब्लैंक व 3-लेवल होल ब्लड QC (लो, नॉर्मल, हाई) चलाएं।\n2. कोल्ड एग्लूटिनिन (MCHC > 38) होने पर सैंपल को 37 C पर 15-30 मिनट गर्म कर पुनः चलाएं।",
            topics = listOf(
                topicNode("heme_auto_t1", "3-Part vs 5-Part Analyzers & Histograms", "3-पार्ट बनाम 5-पार्ट एवं हिस्टोग्राम", "3-part gives Lymph/Mid/Gran via impedance; 5-part adds optical/cytochemical scatter for Neut/Lymph/Mono/Eos/Baso.", "3-पार्ट बनाम 5-पार्ट WBC विभेदन व हिस्टोग्राम।", listOf("Forward Scatter = Size; Side Scatter = Granularity" to "फॉरवर्ड = आकार; साइड = ग्रैन्युलैरिटी", "Left-shifted RBC histogram = Microcytosis" to "बाईं ओर खिसका हिस्टोग्राम = माइक्रोसाइटोसिस")),
                topicNode("heme_auto_t2", "Spurious CBC Errors & Hematology QC", "झूठी CBC त्रुटियां एवं QC", "Cold agglutinins, severe lipemia (false high Hb/MCHC), giant platelets, Bull's XB (MCV, MCH, MCHC of 20 patient batches).", "कोल्ड एग्लूटिनिन, लाइपेमिया और बुल का XB मूविंग एवरेज।", listOf("Cold Agglutinins -> Warm tube at 37 C" to "कोल्ड एग्लूटिनिन -> 37 C पर गर्म करें", "Bull's XB monitors patient MCV, MCH, MCHC" to "बुल का XB: 20 रोगियों के औसत इंडाइसेस"))
            ),
            tableHeaders = listOf("Spurious Cause", "Affected CBC Parameters", "Corrective Lab Action"),
            tableRows = listOf(
                ComparisonTableRow("Cold Agglutinins", "False LOW RBC, False HIGH MCV & MCHC (>38)", "Warm EDTA sample at 37 C for 20 min & rerun"),
                ComparisonTableRow("Severe Lipemia / High WBC", "False HIGH Hb, MCH, MCHC", "Plasma replacement with saline"),
                ComparisonTableRow("Nucleated RBCs (NRBC)", "False HIGH WBC count", "Apply Corrected WBC formula or 5-part NRBC channel")
            ),
            highYieldPointsEn = listOf(
                "In Coulter Electrical Impedance, pulse COUNT = cell number and pulse AMPLITUDE (height) = cell volume.",
                "Warming an EDTA tube at 37 C for 15-30 minutes resolves Cold Agglutinin interference (falsely high MCHC & MCV).",
                "Bull's Moving Average (XB) uses batches of 20 patient samples' MCV, MCH, and MCHC for continuous hematology QC."
            ),
            highYieldPointsHi = listOf(
                "कूल्टर सिद्धांत में पल्स की ऊंचाई कोशिका का आयतन (Volume) दर्शाती है।",
                "कोल्ड एग्लूटिनिन में सैंपल को 37 C पर गर्म करके दोबारा चलाया जाता है।"
            ),
            revisionNotesEn = listOf("3-part WBC regions: Lymphocytes (35-90 fL), Mid (90-160 fL), Granulocytes (160-450 fL).", "Always confirm abnormal flags on manual smear."),
            revisionNotesHi = listOf("असामान्य फ्लैग दिखने पर मैनुअल स्मीयर से पुष्टि अनिवार्य है।")
        )
    )
}
