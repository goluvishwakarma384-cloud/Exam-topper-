package com.example.data.curriculum

import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete Master Hematology Syllabus — Part 1 (Chapters 1 to 10):
 * Unit 1: Foundations & Hematopoiesis (Ch 1-4)
 * Unit 2: Erythrocytes, Hemoglobin & Anemias (Ch 5-10)
 */
object SyllabusHematologyPart1Data {

    val chapters: List<SyllabusChapter> = listOf(
        // CHAPTER 1
        masterChapter(
            id = "heme_01_intro",
            subjectId = "hematology",
            unitName = "Unit 1: Foundations & Hematopoiesis",
            orderIndex = 1,
            titleEn = "Introduction to Hematology",
            titleHi = "हीमेटोलॉजी का परिचय",
            summaryEn = "Hematology is the branch of laboratory medicine studying blood, blood-forming organs (bone marrow, spleen, lymph nodes, thymus), cellular elements, plasma proteins, hemostasis, and blood disorders. Covers scope of diagnostic hematology, anticoagulants (K2-EDTA, 3.2% & 3.8% Trisodium Citrate, Heparin, Double Oxalate), vacutainer color codes, CLSI Order of Draw, specimen rejection criteria, and biosafety.",
            summaryHi = "हीमेटोलॉजी चिकित्सा विज्ञान की वह शाखा है जो रक्त, रक्त बनाने वाले अंगों (अस्थि मज्जा, प्लीहा, लसीका ग्रंथि), रक्त कोशिकाओं, हेमोस्टैसिस तथा रक्त रोगों का अध्ययन करती है। इसमें एंटीकोआगुलेंट (EDTA, सिट्रेट, हेपरिन), वैक्यूटेनर कलर कोड, CLSI ऑर्डर ऑफ ड्रॉ और सैंपल अस्वीकृति मानदंड शामिल हैं।",
            principleEn = "Anticoagulants prevent ex-vivo clotting either by chelating Calcium (Factor IV) — EDTA, Citrate, Oxalate — or by potentiating Antithrombin III to inhibit Thrombin (IIa) and Factor Xa — Heparin.",
            principleHi = "एंटीकोआगुलेंट या तो कैल्शियम (Factor IV) को बांधकर (EDTA, सिट्रेट, ऑक्सालेट) या एंटीथ्रॉम्बिन-III को सक्रिय करके (हेपरिन) रक्त को जमने से रोकते हैं।",
            procedureEn = "Venipuncture & CLSI Order of Draw:\n1. Verify two patient identifiers & tourniquet application (<1 minute).\n2. Clean antecubital fossa with 70% isopropyl alcohol.\n3. Draw in CLSI order: Blood Culture (Yellow SPS) -> Light Blue (3.2% Citrate 1:9) -> Red/Gold SST -> Green (Heparin) -> Lavender (K2-EDTA) -> Grey (NaF-Oxalate).\n4. Gently invert EDTA/Citrate tubes 8-10 times (never shake vigorously).",
            procedureHi = "रक्त संग्रहण (CLSI क्रम): 1. रोगी पहचान की पुष्टि व 1 मिनट से कम टूर्निकेट। 2. 70% अल्कोहल से सफाई। 3. क्रम: कल्चर -> हल्का नीला (सिट्रेट) -> लाल/गोल्ड -> हरा (हेपरिन) -> बैंगनी (EDTA) -> ग्रे (NaF)। 4. ट्यूब को 8-10 बार धीरे पलटें।",
            topics = listOf(
                topicNode("heme_01_t1", "Scope & Divisions of Hematology Lab", "हीमेटोलॉजी लैब के विभाग एवं क्षेत्र", "Routine hematology, coagulation, special hematology, bone marrow cytology, and flow cytometry.", "रूटीन हीमेटोलॉजी, कोआगुलेशन, विशेष हीमेटोलॉजी और अस्थि मज्जा जांच।", listOf(
                    "Diagnostic role in anemias, leukemias, bleeding & thrombotic disorders" to "एनीमिया, ल्यूकेमिया और रक्तस्राव विकारों का निदान",
                    "Pre-analytical, Analytical & Post-analytical phases in hematology" to "प्री-एनालिटिकल, एनालिटिकल और पोस्ट-एनालिटिकल चरण"
                )),
                topicNode("heme_01_t2", "Hematology Anticoagulants & Mechanisms", "एंटीकोआगुलेंट्स एवं उनकी कार्यविधि", "K2-EDTA (ICSH choice for CBC, 1.5-2.2 mg/mL), 3.2% Citrate (1:9), 3.8% Citrate (1:4 ESR), Heparin (15 IU/mL), Double Oxalate.", "K2-EDTA (CBC हेतु सर्वोत्तम), 3.2% सिट्रेट (कोआगुलेशन), 3.8% सिट्रेट (ESR), हेपरिन।", listOf(
                    "Excess EDTA causes RBC shrinkage, falsely low PCV/ESR & high MCHC" to "अधिक EDTA से RBC सिकुड़ती हैं और PCV/ESR कम आता है",
                    "EDTA-induced pseudothrombocytopenia: retest in 3.2% Sodium Citrate tube" to "EDTA प्लेटलेट क्लंपिंग होने पर सिट्रेट ट्यूब में दोबारा जांच करें"
                )),
                topicNode("heme_01_t3", "Sample Collection, Vacutainers & Rejection Criteria", "रक्त संग्रहण, वैक्यूटेनर एवं अस्वीकृति मानदंड", "CLSI order of draw, capillary prick rules, clotted/hemolyzed/underfilled sample rejection.", "CLSI ऑर्डर ऑफ ड्रॉ, कैपिलरी प्रिक नियम और सैंपल अस्वीकृति।", listOf(
                    "Capillary sampling: wipe away first drop; never squeeze/milk finger" to "कैपिलरी रक्त की पहली बूंद पोंछ दें और उंगली न निचोड़ें",
                    "Reject clotted, grossly hemolyzed, unlabeled, or underfilled citrate tubes" to "थक्का जमे, हीमोलाइज्ड या कम भरे सिट्रेट सैंपल अस्वीकार करें"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("K2-EDTA Concentration", "1.5 - 2.2 mg/mL blood", "ICSH recommended spray-dried anticoagulant for CBC"),
                ReferenceRangeRow("Coagulation Citrate Ratio", "1 : 9 (3.2% Na Citrate : Blood)", "Underfilling falsely prolongs PT and APTT"),
                ReferenceRangeRow("Westergren ESR Citrate Ratio", "1 : 4 (3.8% Na Citrate : Blood)", "0.4 mL citrate + 1.6 mL venous blood"),
                ReferenceRangeRow("Tourniquet Duration", "< 60 seconds", "Prolonged stasis causes hemoconcentration")
            ),
            tableHeaders = listOf("Vacutainer Cap", "Anticoagulant & Mode", "Primary Hematology Use"),
            tableRows = listOf(
                ComparisonTableRow("Lavender / Purple", "K2-EDTA (Chelates Ca2+)", "CBC, Hb, PBS, Reticulocyte, HbA1c"),
                ComparisonTableRow("Light Blue", "3.2% Na Citrate 1:9 (Chelates Ca2+)", "PT, INR, APTT, TT, Fibrinogen, D-Dimer"),
                ComparisonTableRow("Black", "3.8% Na Citrate 1:4 (Chelates Ca2+)", "Westergren ESR"),
                ComparisonTableRow("Green", "Li/Na Heparin (Activates AT-III)", "Osmotic fragility, LE cell, Cytogenetics")
            ),
            flowchartSteps = listOf("Test Requisition & Patient ID", "Venipuncture (CLSI Order of Draw)", "Gentle Inversion (8-10x)", "Sample Integrity Check (No Clots)", "Analyzer / Smear Processing", "Result Verification & Critical Call"),
            peripheralSmearEn = "Storage artifacts on delayed EDTA smears (>4 h at room temp): echinocytes (crenated RBCs), vacuolated neutrophils with pyknotic nuclei, and platelet satellitism/clumping. Heparin causes a diffuse bluish background on Romanowsky stains.",
            peripheralSmearHi = "पुराने EDTA रक्त स्मीयर (>4 घंटे) में क्रेनेटेड RBC (एकिनोसाइट), न्यूट्रोफिल में वैक्यूल और प्लेटलेट क्लंपिंग दिखती है। हेपरिन से स्मीयर में नीली पृष्ठभूमि आती है।",
            highYieldPointsEn = listOf(
                "Spray-dried K2-EDTA is preferred by ICSH over liquid K3-EDTA because K3-EDTA causes ~1-2% dilution error.",
                "Heparin is unsuitable for Romanowsky blood smears because it produces a dark blue background and induces WBC/platelet clumping.",
                "Double Oxalate (Wintrobe's mixture) combines Ammonium Oxalate (swells RBCs) and Potassium Oxalate (shrinks RBCs) in a 3:2 ratio."
            ),
            highYieldPointsHi = listOf(
                "ICSH ने CBC के लिए K2-EDTA को सर्वोत्तम माना है क्योंकि यह सैंपल को पतला नहीं करता।",
                "हेपरिन ब्लड स्मीयर के लिए अनुपयुक्त है क्योंकि यह नीली पृष्ठभूमि बनाता है।",
                "डबल ऑक्सालेट (विंट्रोब) में अमोनियम ऑक्सालेट व पोटैशियम ऑक्सालेट का अनुपात 3:2 होता है।"
            ),
            revisionNotesEn = listOf(
                "Order of Draw mnemonic: Blood Culture -> Blue -> Red/Gold -> Green -> Lavender -> Grey.",
                "EDTA preserves cell morphology best for 2-4 hours at room temp (up to 24 h at 4°C).",
                "Citrate 3.2% (0.109 M) at 1:9 ratio is mandatory for all coagulation assays."
            ),
            revisionNotesHi = listOf(
                "वैक्यूटेनर क्रम: कल्चर -> नीला -> लाल/गोल्ड -> हरा -> बैंगनी -> ग्रे।",
                "कोआगुलेशन के लिए 3.2% सोडियम सिट्रेट 1:9 अनुपात अनिवार्य है।"
            )
        ),

        // CHAPTER 2
        masterChapter(
            id = "heme_02_blood_composition",
            subjectId = "hematology",
            unitName = "Unit 1: Foundations & Hematopoiesis",
            orderIndex = 2,
            titleEn = "Composition and Functions of Blood",
            titleHi = "रक्त की संरचना एवं कार्य",
            summaryEn = "Blood is a specialized fluid connective tissue comprising ~55% liquid Plasma (91-92% water, 7% plasma proteins — albumin, globulins, fibrinogen — plus electrolytes, nutrients, hormones) and ~45% Formed Elements (Erythrocytes/RBCs, Leukocytes/WBCs, and Thrombocytes/Platelets). Covers physical properties (pH 7.35-7.45, specific gravity 1.055-1.065, viscosity 3.5-5.5x water), plasma vs serum differences, buffy coat, and transport/immune/hemostatic/homeostatic functions.",
            summaryHi = "रक्त एक विशेष तरल संयोजी ऊतक है जिसमें ~55% प्लाज्मा (91-92% जल, 7% प्रोटीन — एल्ब्यूमिन, ग्लोब्युलिन, फाइब्रिनोजेन) और ~45% रक्त कोशिकाएं (RBC, WBC, प्लेटलेट्स) होती हैं। इसमें रक्त का pH (7.35-7.45), विशिष्ट गुरुत्व, प्लाज्मा बनाम सीरम अंतर, बफी कोट और रक्त के प्रमुख कार्य शामिल हैं।",
            principleEn = "Centrifugation of anticoagulated blood separates components by density: bottom red cell column (~45% PCV), middle thin whitish-grey Buffy Coat (~1% WBCs + Platelets), and top straw-colored Plasma (~55%). Clotted blood yields Serum = Plasma minus Fibrinogen and clotting factors (II, V, VIII).",
            principleHi = "एंटीकोआगुलेटेड रक्त को सेंट्रीफ्यूज करने पर घनत्व के अनुसार नीचे RBC (~45%), बीच में बफी कोट (~1% WBC + प्लेटलेट्स) और ऊपर प्लाज्मा (~55%) अलग होता है। सीरम = प्लाज्मा माइनस फाइब्रिनोजेन।",
            procedureEn = "Separating Plasma vs Serum:\n1. Plasma: Collect venous blood in EDTA/Citrate/Heparin tube, mix gently, centrifuge at 2000-3000 RPM for 10 min, harvest supernatant.\n2. Serum: Collect blood in plain Red/SST tube, allow complete clotting for 30 min at room temperature, centrifuge at 3000 RPM for 10 min, harvest serum.",
            procedureHi = "प्लाज्मा हेतु एंटीकोआगुलेंट ट्यूब को 2000-3000 RPM पर 10 मिनट घुमाएं। सीरम हेतु प्लेन ट्यूब को 30 मिनट जमने दें और फिर 3000 RPM पर 10 मिनट सेंट्रीफ्यूज करें।",
            topics = listOf(
                topicNode("heme_02_t1", "Physical Properties & Blood Volume", "रक्त के भौतिक गुण एवं आयतन", "Volume (70-80 mL/kg, ~5-6 L adult male, ~4.5-5 L female), arterial pH 7.40 vs venous 7.35, specific gravity, viscosity.", "रक्त आयतन (5-6 L), pH 7.35-7.45, विशिष्ट गुरुत्व और श्यानता।", listOf(
                    "Blood forms ~7-8% of total adult body weight" to "रक्त शरीर के कुल भार का लगभग 7-8% होता है",
                    "Specific gravity: Whole blood 1.055-1.065; Plasma 1.025-1.029" to "विशिष्ट गुरुत्व: संपूर्ण रक्त 1.055-1.065; प्लाज्मा 1.025-1.029"
                )),
                topicNode("heme_02_t2", "Plasma Components & Plasma vs Serum", "प्लाज्मा के घटक तथा प्लाज्मा बनाम सीरम", "Water (91-92%), Albumin (oncotic pressure), Globulins (immunity/transport), Fibrinogen (clotting), Electrolytes.", "एल्ब्यूमिन (ऑन्कोटिक दाब), ग्लोब्युलिन (प्रतिरक्षा), फाइब्रिनोजेन (थक्का)।", listOf(
                    "Serum lacks Fibrinogen (Factor I) and Factors II, V, VIII" to "सीरम में फाइब्रिनोजेन और क्लॉटिंग फैक्टर II, V, VIII नहीं होते",
                    "Albumin (3.5-5.0 g/dL) maintains 75-80% of plasma colloid oncotic pressure" to "एल्ब्यूमिन प्लाज्मा के 75-80% ऑन्कोटिक दाब को नियंत्रित करता है"
                )),
                topicNode("heme_02_t3", "Formed Elements & Physiological Functions", "रक्त कोशिकाएं एवं मुख्य कार्य", "RBCs (O2/CO2 transport), WBCs (innate/adaptive defense), Platelets (primary hemostasis), thermoregulation, acid-base buffering.", "RBC (ऑक्सीजन परिवहन), WBC (रोग प्रतिरोधक क्षमता), प्लेटलेट्स (रक्तस्राव रोकथाम)।", listOf(
                    "Buffy coat is ideal for LE cell preparation, malarial/microfilaria concentration" to "बफी कोट का उपयोग LE सेल व परजीवी सांद्रण में होता है",
                    "Hemoglobin & Bicarbonate systems buffer blood pH" to "हीमोग्लोबिन और बाइकार्बोनेट रक्त का pH स्थिर रखते हैं"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total Blood Volume", "Male: 5-6 L | Female: 4.5-5 L", "70-80 mL/kg body weight (~8% body weight)"),
                ReferenceRangeRow("Blood pH (Arterial)", "7.35 - 7.45 (Mean 7.40)", "Venous blood is slightly lower (~7.35) due to CO2"),
                ReferenceRangeRow("Plasma Volume Fraction", "55% of whole blood", "PCV/Hematocrit forms ~45% (Male 42-52%, Female 37-47%)"),
                ReferenceRangeRow("Total Plasma Proteins", "6.0 - 8.0 g/dL", "Albumin 3.5-5.0 g/dL; Fibrinogen 200-400 mg/dL")
            ),
            tableHeaders = listOf("Feature", "Plasma", "Serum"),
            tableRows = listOf(
                ComparisonTableRow("Anticoagulant Needed", "Yes (EDTA, Citrate, Heparin)", "No (Plain / SST clotted tube)"),
                ComparisonTableRow("Fibrinogen & Clotting Factors", "Present (I, II, V, VIII intact)", "Absent (consumed in fibrin clot)"),
                ComparisonTableRow("Yield & Appearance", "~55% volume, pale straw", "~40-45% volume, clear yellow"),
                ComparisonTableRow("Primary Lab Use", "Coagulation tests, Ammonia, Lactate", "Routine Biochemistry, Serology")
            ),
            flowchartSteps = listOf("Whole Blood (100%)", "Centrifugation (Anticoagulated)", "Top Layer: Plasma (~55%)", "Middle Layer: Buffy Coat (~1% WBC + Plt)", "Bottom Layer: Packed RBCs (~45%)"),
            peripheralSmearEn = "Buffy coat smears dramatically concentrate nucleated WBCs, atypical blasts, malarial schizonts, Leishmania amastigotes (LD bodies), and microfilariae compared to standard whole-blood smears.",
            peripheralSmearHi = "बफी कोट स्मीयर में WBC, ब्लास्ट कोशिकाएं, मलेरिया परजीवी, LD बॉडी और माइक्रोफाइलेरिया अधिक सांद्रता में आसानी से दिखाई देते हैं।",
            highYieldPointsEn = listOf(
                "Serum = Plasma minus Fibrinogen (and clotting factors II, V, VIII, XIII).",
                "Serum potassium is slightly higher (~0.2-0.4 mEq/L) than plasma potassium because platelets release K+ during clotting.",
                "Normal blood viscosity is 3.5 to 5.5 times greater than water and rises sharply in polycythemia."
            ),
            highYieldPointsHi = listOf(
                "सीरम = प्लाज्मा - फाइब्रिनोजेन।",
                "थक्का जमने के दौरान प्लेटलेट्स से K+ निकलने के कारण सीरम पोटैशियम प्लाज्मा से थोड़ा अधिक होता है।",
                "पॉलीसाइथेमिया में रक्त की श्यानता (viscosity) बहुत बढ़ जाती है।"
            ),
            revisionNotesEn = listOf(
                "Blood = 55% Plasma + 45% Formed Elements (RBC > Platelets > WBC by number).",
                "Specific gravity of whole blood (1.055-1.065) is measured by Copper Sulfate method in blood banks.",
                "Major plasma protein by concentration = Albumin (~55-60%); synthesized solely by liver."
            ),
            revisionNotesHi = listOf(
                "संख्या के क्रम में कोशिकाएं: RBC > प्लेटलेट्स > WBC।",
                "ब्लड बैंक में रक्त का विशिष्ट गुरुत्व कॉपर सल्फेट विधि से जांचा जाता है।"
            )
        ),

        // CHAPTER 3
        masterChapter(
            id = "heme_03_hematopoiesis",
            subjectId = "hematology",
            unitName = "Unit 1: Foundations & Hematopoiesis",
            orderIndex = 3,
            titleEn = "Hematopoiesis",
            titleHi = "हीमेटोपोएसिस (रक्त निर्माण प्रक्रिया)",
            summaryEn = "Hematopoiesis is the continuous, regulated process of proliferation, differentiation, and maturation of all blood cellular elements from Pluripotent Hematopoietic Stem Cells (PHSC, CD34+). Covers developmental phases (Mesoblastic/Yolk sac, Hepatic, Myeloid/Medullary), adult active red marrow sites, bone marrow microenvironment/stroma, myeloid vs lymphoid lineages, and hematopoietic growth factors (EPO, TPO, G-CSF, GM-CSF, IL-3).",
            summaryHi = "हीमेटोपोएसिस अस्थि मज्जा में स्थित CD34+ प्लूरीपोटेंट स्टेम कोशिकाओं से सभी रक्त कोशिकाओं के बनने, विभेदन और परिपक्व होने की सतत प्रक्रिया है। इसमें भ्रूणीय चरण (योक सैक, यकृत/प्लीहा, अस्थि मज्जा), वयस्क सक्रिय लाल अस्थि मज्जा स्थल, मायलॉइड व लिम्फॉइड वंश तथा EPO/TPO वृद्धि कारक शामिल हैं।",
            principleEn = "CD34+ stem cells undergo asymmetric division (self-renewal + differentiation) into Common Myeloid Progenitor (CFU-GEMM -> RBCs, Granulocytes, Monocytes, Megakaryocytes) and Common Lymphoid Progenitor (T, B, NK cells) governed by lineage-specific cytokines.",
            principleHi = "CD34+ स्टेम सेल दो प्रमुख वंश बनाती हैं: कॉमन मायलॉइड प्रोजेनिटर (RBC, ग्रैनुलोसाइट, मोनोसाइट, मेगाकैरियोसाइट) और कॉमन लिम्फॉइड प्रोजेनिटर (T, B, NK सेल)।",
            procedureEn = "Evaluating Hematopoietic Activity:\n1. Assess CBC + Reticulocyte Production Index (RPI) to measure effective erythropoiesis.\n2. Examine bone marrow cellularity = (100 - patient age)%.\n3. Calculate Myeloid:Erythroid (M:E) ratio by counting 500 nucleated marrow cells (Normal 2:1 to 4:1).",
            procedureHi = "हीमेटोपोएटिक गतिविधि मूल्यांकन: रेटिकुलोसाइट इंडेक्स (RPI), अस्थि मज्जा कोशिकीयता (100 - आयु)% और 500 कोशिकाओं पर M:E अनुपात (सामान्य 2:1 से 4:1) की गणना।",
            topics = listOf(
                topicNode("heme_03_t1", "Sites of Hematopoiesis Across Life", "जीवन के चरणों में हीमेटोपोएसिस स्थल", "Mesoblastic phase (Yolk sac, weeks 3-8), Hepatic phase (Liver & Spleen, 3rd-6th month), Myeloid phase (Bone marrow from 5th fetal month onward).", "योक सैक -> यकृत/प्लीहा -> अस्थि मज्जा।", listOf(
                    "Adult red marrow: Axial skeleton (Pelvis, Sternum, Vertebrae, Ribs, Skull)" to "वयस्क लाल मज्जा: पेल्विस, स्टर्नम, कशेरुका, पसलियां",
                    "Extramedullary hematopoiesis occurs in liver/spleen in thalassemia major & myelofibrosis" to "थैलेसीमिया मेजर व मायलोफाइब्रोसिस में लिवर/प्लीहा में रक्त निर्माण"
                )),
                topicNode("heme_03_t2", "Stem Cell Hierarchy & Lineages", "स्टेम सेल पदानुक्रम एवं वंश", "PHSC (CD34+, CD117+), CFU-GEMM, BFU-E/CFU-E, CFU-GM, CFU-Meg, Lymphoid progenitors.", "CD34+ स्टेम सेल, मायलॉइड (CFU-GEMM) तथा लिम्फॉइड वंश।", listOf(
                    "CFU-GEMM produces Granulocytes, Erythrocytes, Monocytes, Megakaryocytes" to "CFU-GEMM से ग्रैनुलोसाइट, RBC, मोनोसाइट और प्लेटलेट्स बनते हैं",
                    "Neumann's law: red marrow progressively converts to yellow fatty marrow in long bones" to "आयु के साथ लंबी हड्डियों में लाल मज्जा पीली वसायुक्त मज्जा बन जाती है"
                )),
                topicNode("heme_03_t3", "Hematopoietic Growth Factors & Microenvironment", "वृद्धि कारक एवं मज्जा सूक्ष्म वातावरण", "Erythropoietin (90% kidney peritubular cells), Thrombopoietin (liver), G-CSF, GM-CSF, IL-3, Stem Cell Factor (SCF).", "EPO (किडनी), TPO (लिवर), G-CSF, GM-CSF, IL-3।", listOf(
                    "Hypoxia stimulates HIF-1alpha -> renal EPO release -> erythroid proliferation" to "हाइपोक्सिया से किडनी EPO स्रावित कर RBC उत्पादन बढ़ाती है",
                    "Nurse macrophages form erythroblastic islands supplying iron to developing normoblasts" to "मैक्रोफेज एरिथ्रोब्लास्टिक द्वीप बनाकर विकासशील RBC को आयरन देते हैं"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Adult Marrow Cellularity", "(100 - Age)% ± 10%", "Newborn ~100%; 50 yr adult ~50%; 80 yr ~20-30%"),
                ReferenceRangeRow("Normal M:E Ratio", "2:1 to 4:1", "Decreased (<2:1) in hemolytic anemia; Increased (>5:1) in CML/infection"),
                ReferenceRangeRow("Serum Erythropoietin (EPO)", "4 - 24 mIU/mL", "Markedly elevated in IDA/hypoxia; low in Polycythemia Vera & CKD"),
                ReferenceRangeRow("Daily RBC Production", "~2 x 10^11 RBCs/day", "Compensates for 120-day erythrocyte lifespan")
            ),
            tableHeaders = listOf("Developmental Phase", "Timeline", "Primary Site & Predominant Hb"),
            tableRows = listOf(
                ComparisonTableRow("Mesoblastic (Yolk Sac)", "3rd week - 3rd month", "Yolk sac blood islands; Gower-1, Gower-2, Portland"),
                ComparisonTableRow("Hepatic Phase", "3rd - 6th fetal month", "Liver (chief) & Spleen; HbF (alpha2-gamma2)"),
                ComparisonTableRow("Myeloid / Medullary", "5th fetal month - Adult", "Bone marrow; HbF transitions to HbA (alpha2-beta2)")
            ),
            flowchartSteps = listOf("Pluripotent Stem Cell (CD34+)", "Common Myeloid (CFU-GEMM) | Common Lymphoid (CLP)", "Lineage Progenitors (BFU-E, CFU-GM, CFU-Meg)", "Morphologically Recognizable Blasts", "Maturation & Enucleation/Granulation", "Release into Sinusoids -> Peripheral Blood"),
            peripheralSmearEn = "Normally only mature cells enter peripheral blood. Presence of nucleated RBCs (normoblasts) plus immature granulocytes (myelocytes/metamyelocytes) is called a 'Leukoerythroblastic blood picture', signaling marrow infiltration (myelofibrosis, metastasis) or severe extramedullary hematopoiesis.",
            peripheralSmearHi = "पेरिफेरल स्मीयर में न्यूक्लिएटेड RBC और अपरिपक्व मायलॉइड कोशिकाओं की एक साथ उपस्थिति 'ल्यूकोएरिथ्रोब्लास्टिक पिक्चर' कहलाती है, जो अस्थि मज्जा घुसपैठ या मायलोफाइब्रोसिस का संकेत है।",
            highYieldPointsEn = listOf(
                "CD34 is the hallmark immunophenotypic marker of Hematopoietic Stem Cells (HSCs).",
                "Erythropoietin (EPO) is produced 90% by renal peritubular interstitial cells and 10% by the liver.",
                "Thrombopoietin (TPO), the chief regulator of megakaryopoiesis, is synthesized primarily in the Liver.",
                "First embryonic site of hematopoiesis is the Yolk Sac (mesoblastic phase at ~19 days gestation)."
            ),
            highYieldPointsHi = listOf(
                "CD34 हीमेटोपोएटिक स्टेम सेल का प्रमुख मार्कर है।",
                "90% एरिथ्रोपोएटिन किडनी से तथा थ्रॉम्बोपोएटिन मुख्यतः लिवर से बनता है।",
                "भ्रूण में रक्त निर्माण का प्रथम स्थल योक सैक (Yolk sac) है।"
            ),
            revisionNotesEn = listOf(
                "Sites order: Yolk Sac -> Liver & Spleen -> Red Bone Marrow.",
                "M:E Ratio normal = 2:1 to 4:1; Reversed (<1:1) in severe erythroid hyperplasia.",
                "Key cytokines: EPO (RBC), TPO (Platelet), G-CSF (Neutrophil), IL-5 (Eosinophil)."
            ),
            revisionNotesHi = listOf(
                "क्रम: योक सैक -> लिवर/प्लीहा -> अस्थि मज्जा।",
                "प्रमुख कारक: EPO (RBC), TPO (प्लेटलेट), G-CSF (न्यूट्रोफिल), IL-5 (इओसिनोफिल)।"
            )
        ),

        // CHAPTER 4
        masterChapter(
            id = "heme_04_bone_marrow",
            subjectId = "hematology",
            unitName = "Unit 1: Foundations & Hematopoiesis",
            orderIndex = 4,
            titleEn = "Bone Marrow Examination",
            titleHi = "अस्थि मज्जा परीक्षण (बोन मैरो एग्जामिनेशन)",
            summaryEn = "Bone marrow aspiration (cytomorphology, myelogram, special cytochemical stains) and trephine biopsy (architecture, cellularity, fibrosis, focal lesions) are gold-standard diagnostic tools for leukemias, myelodysplastic syndromes, aplastic anemia, multiple myeloma, unexplained pancytopenia, and marrow infections (kala-azar, TB).",
            summaryHi = "अस्थि मज्जा एस्पिरेशन (कोशिका आकृति व मायलोग्राम) और ट्रेफाइन बायोप्सी (ऊतक संरचना, कोशिकीयता व फाइब्रोसिस) ल्यूकेमिया, एप्लास्टिक एनीमिया, मल्टीपल मायलोमा और कालाजार निदान की प्रमुख विधियां हैं।",
            principleEn = "Aspiration obtains liquid marrow spicules using Salah or Klima needle for cellular detail; Trephine biopsy removes an intact core of trabecular bone and marrow using Jamshidi needle to assess true cellularity and reticulin fibrosis.",
            principleHi = "एस्पिरेशन (सलाह/क्लीमा सुई) से कोशिका विवरण व बायोप्सी (जमशीदी सुई) से मज्जा की वास्तविक कोशिकीयता और फाइब्रोसिस की जांच होती है।",
            procedureEn = "Bone Marrow Aspiration & Biopsy:\n1. Preferred site: Posterior Superior Iliac Spine (PSIS) in adults/children; medial tibia in infants <1 yr; sternum (manubrium/2nd ICS, aspiration only — never biopsy).\n2. Aseptic prep + 2% lignocaine local anesthesia down to periosteum.\n3. Insert Salah/Klima needle (aspirate <=0.5 mL to avoid hemodilution) & prepare crush/wedge smears.\n4. Insert Jamshidi needle for 1.5-2.0 cm biopsy core -> fix in 10% neutral buffered formalin -> decalcify -> H&E + Reticulin stain.",
            procedureHi = "सर्वोत्तम स्थल: पोस्टीरियर सुपीरियर इलियाक स्पाइन (PSIS); शिशुओं में टिबिया। स्टर्नम से केवल एस्पिरेशन करें (बायोप्सी नहीं)। <=0.5 mL मज्जा खींचकर स्मीयर बनाएं व जमशीदी सुई से बायोप्सी कोर 10% फॉर्मेलिन में फिक्स करें।",
            topics = listOf(
                topicNode("heme_04_t1", "Sites, Needles & Indications", "स्थल, सुइयां एवं संकेत", "PSIS (safest & best), ASIS, Sternum (aspiration only), Tibia (<1 yr); Salah, Klima, Jamshidi, Islam needles.", "PSIS सर्वोत्तम स्थल; सलाह/क्लीमा (एस्पिरेशन), जमशीदी (बायोप्सी)।", listOf(
                    "Contraindication: Severe uncorrected hemophilia/coagulopathy (NOT thrombocytopenia alone)" to "गंभीर हीमोफीलिया निषेध है; केवल कम प्लेटलेट्स निषेध नहीं",
                    "Dry Tap causes: Myelofibrosis, Hairy cell leukemia, Packed marrow, Aplastic anemia" to "ड्राई टैप: मायलोफाइब्रोसिस, हेयरी सेल ल्यूकेमिया, एप्लास्टिक एनीमिया"
                )),
                topicNode("heme_04_t2", "Aspiration vs Trephine Biopsy & Myelogram", "एस्पिरेशन बनाम बायोप्सी एवं मायलोग्राम", "500-cell differential (myelogram), M:E ratio, megakaryocyte assessment, blast count (<5% normal).", "500 कोशिकाओं का मायलोग्राम, सामान्य ब्लास्ट <5%।", listOf(
                    "Biopsy is mandatory in Dry Tap, Aplastic anemia, Lymphoma staging & Myelofibrosis" to "ड्राई टैप व एप्लास्टिक एनीमिया में बायोप्सी अनिवार्य है",
                    "Biopsy touch imprint provides rapid cytology when aspirate is dry" to "ड्राई टैप में बायोप्सी टच इम्प्रिंट से त्वरित साइटोलॉजी मिलती है"
                )),
                topicNode("heme_04_t3", "Special Stains on Bone Marrow", "अस्थि मज्जा के विशेष अभिरंजक", "Perls' Prussian Blue (iron stores — ring sideroblasts), MPO, Sudan Black B, PAS, Reticulin (silver), Congo Red.", "पर्ल्स प्रूशियन ब्लू (आयरन), MPO, सुडान ब्लैक B, PAS, रेटिकुलिन।", listOf(
                    "Perls' Prussian Blue uses Potassium Ferrocyanide + HCl to stain hemosiderin bright blue" to "पर्ल्स स्टेन से हीमोसिडेरिन नीला रंग दिखाता है",
                    "Reticulin stain grades bone marrow fibrosis (MF-0 to MF-3)" to "रेटिकुलिन स्टेन से मज्जा फाइब्रोसिस का ग्रेड तय होता है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Myeloblasts in Marrow", "< 5% (typically 1-2%)", ">=20% blasts defines Acute Leukemia (WHO)"),
                ReferenceRangeRow("Plasma Cells in Marrow", "< 5% (typically 1-3%)", ">=10% clonal plasma cells in Multiple Myeloma"),
                ReferenceRangeRow("Myeloid : Erythroid (M:E)", "2:1 to 4:1", "Erythroid precursors 15-25%; Myeloid 50-75%"),
                ReferenceRangeRow("Marrow Iron Grade (Perls')", "Grade 2+ to 3+ (Normal)", "Grade 0 in IDA; Ring sideroblasts >=15% in MDS-RS")
            ),
            tableHeaders = listOf("Parameter", "Bone Marrow Aspiration", "Trephine Biopsy"),
            tableRows = listOf(
                ComparisonTableRow("Needle Used", "Salah or Klima needle (with guard)", "Jamshidi or Islam needle"),
                ComparisonTableRow("Best For", "Cytomorphology, M:E ratio, Blasts, LD bodies", "Cellularity, Architecture, Fibrosis, Granulomas"),
                ComparisonTableRow("Sternum Site Allowed?", "Yes (2nd intercostal space only)", "NEVER (risk of mediastinal/cardiac injury)"),
                ComparisonTableRow("Routine Stain", "Romanowsky (Leishman/Giemsa/Wright) + Perls'", "H&E + Reticulin + IHC after decalcification")
            ),
            flowchartSteps = listOf("Clinical Indication & Consent", "Site Selection (PSIS Preferred)", "Local Anesthesia (2% Lignocaine)", "Aspiration (Salah/Klima) -> Wedge Smears", "Trephine Core (Jamshidi) -> 10% Formalin", "Myelogram, Perls' Iron & Reticulin Reporting"),
            peripheralSmearEn = "Always examine a concurrent Peripheral Blood Smear alongside every Bone Marrow specimen to compare circulating blasts, cytopenias, tear-drop cells (dacryocytes indicating marrow fibrosis), and dysplastic changes.",
            peripheralSmearHi = "प्रत्येक बोन मैरो जांच के साथ पेरिफेरल ब्लड स्मीयर देखना अनिवार्य है; अश्रु-आकार RBC (डैक्रियोसाइट) मायलोफाइब्रोसिस की ओर संकेत करते हैं।",
            highYieldPointsEn = listOf(
                "Posterior Superior Iliac Spine (PSIS) is the safest and most preferred site for both aspiration and biopsy.",
                "Salah needle (side screw guard) and Klima needle (spiral guard) are used for aspiration; Jamshidi needle is used for trephine biopsy.",
                "Dry tap is classic in Primary Myelofibrosis and Hairy Cell Leukemia.",
                "Perls' Prussian Blue stain is the gold standard for evaluating bone marrow iron stores and ring sideroblasts."
            ),
            highYieldPointsHi = listOf(
                "PSIS बोन मैरो एस्पिरेशन व बायोप्सी दोनों के लिए सबसे सुरक्षित स्थल है।",
                "सलाह व क्लीमा सुई एस्पिरेशन के लिए और जमशीदी सुई बायोप्सी के लिए होती है।",
                "मायलोफाइब्रोसिस व हेयरी सेल ल्यूकेमिया में 'ड्राई टैप' मिलता है।"
            ),
            revisionNotesEn = listOf(
                "Aspirate <=0.5 mL to prevent sinusoidal blood dilution.",
                "Normal marrow: <5% blasts, <5% plasma cells, M:E = 2:1 to 4:1.",
                "Infant <1 year site: Anteromedial surface of upper Tibia."
            ),
            revisionNotesHi = listOf(
                "सामान्य अस्थि मज्जा: ब्लास्ट <5%, प्लाज्मा सेल <5%, M:E 2:1-4:1।",
                "1 वर्ष से छोटे शिशुओं में टिबिया से मज्जा ली जाती है।"
            )
        ),

        // CHAPTER 5
        masterChapter(
            id = "heme_05_rbc_morphology",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes, Hemoglobin & Anemias",
            orderIndex = 5,
            titleEn = "RBC Morphology and Maturation",
            titleHi = "RBC की आकृति विज्ञान एवं परिपक्वता (एरिथ्रोपोएसिस)",
            summaryEn = "Mature human erythrocytes are biconcave, anucleate discs (7.2 um diameter, 2.0 um rim thickness, lifespan 120 days) optimized for deformability and gas exchange. Covers Erythropoiesis maturation stages (Pronormoblast -> Basophilic -> Polychromatic -> Orthochromatic normoblast -> Reticulocyte -> Mature RBC), membrane cytoskeleton (spectrin, ankyrin, band 3), RBC energy metabolism (EMP & HMP shunt), and morphological variations (anisocytosis, poikilocytosis, inclusions).",
            summaryHi = "परिपक्व मानव RBC उभयावतल (biconcave), केंद्रक-रहित डिस्क (व्यास 7.2 माइक्रोन, जीवनकाल 120 दिन) होती हैं। इसमें एरिथ्रोपोएसिस के चरण (प्रोनॉर्मोब्लास्ट से परिपक्व RBC तक), झिल्ली प्रोटीन (स्पेक्ट्रिन, एन्कायरिन), ऊर्जा मार्ग और आकृति विकृतियां (एनिसोसाइटोसिस, पोइकिलोसाइटोसिस, इन्क्लूजन) शामिल हैं।",
            principleEn = "During erythropoiesis (takes ~7 days; 1 pronormoblast yields 16 mature RBCs): cell size decreases, nuclear chromatin condenses and is extruded at the orthochromatic stage, and cytoplasm shifts from deep blue (RNA) to pink-orange (hemoglobin).",
            principleHi = "एरिथ्रोपोएसिस (~7 दिन) में कोशिका आकार घटता है, केंद्रक सघन होकर ऑर्थोक्रोमैटिक चरण में बाहर निकलता है तथा साइटोप्लाज्म नीले (RNA) से गुलाबी (हीमोग्लोबिन) हो जाता है।",
            procedureEn = "Evaluating RBC Morphology on Leishman/Wright Smear:\n1. Examine thin monolayer zone where RBCs barely touch without overlapping.\n2. Compare RBC size against the nucleus of a small mature lymphocyte (~7-8 um).\n3. Assess central pallor (normally 1/3 of RBC diameter), shape (poikilocytosis), polychromasia, and inclusions (Howell-Jolly, Basophilic stippling, Heinz bodies).",
            procedureHi = "लीशमैन स्मीयर के पतले क्षेत्र (मोनोलेयर) में छोटे लिम्फोसाइट केंद्रक (7-8 um) से तुलना कर RBC का आकार, केंद्रीय पीलापन (1/3), आकृति और इन्क्लूजन जांचें।",
            topics = listOf(
                topicNode("heme_05_t1", "Stages of Erythropoiesis", "एरिथ्रोपोएसिस के चरण", "Pronormoblast -> Basophilic -> Polychromatic (first Hb visible, last mitotic stage) -> Orthochromatic (pyknotic nucleus extruded) -> Reticulocyte -> Mature RBC.", "प्रोनॉर्मोब्लास्ट -> बेसोफिलिक -> पॉलीक्रोमैटिक -> ऑर्थोक्रोमैटिक -> रेटिकुलोसाइट -> परिपक्व RBC।", listOf(
                    "Polychromatic normoblast is the LAST stage capable of mitosis" to "पॉलीक्रोमैटिक नॉर्मोब्लास्ट विभाजन करने वाला अंतिम चरण है",
                    "Reticulocyte stays 1-2 days in marrow + 1 day in peripheral blood" to "रेटिकुलोसाइट 1 दिन रक्त में रहकर परिपक्व RBC बनता है"
                )),
                topicNode("heme_05_t2", "RBC Membrane & Metabolism", "RBC झिल्ली एवं चयापचय", "Spectrin, Ankyrin, Band 3, Protein 4.1; anaerobic glycolysis (90% ATP), HMP shunt (NADPH via G6PD), MetHb reductase, 2,3-BPG Rapoport-Luebering shunt.", "स्पेक्ट्रिन-एन्कायरिन झिल्ली, ग्लाइकोलाइसिस, HMP शंट (G6PD) और 2,3-BPG।", listOf(
                    "Mature RBC lacks mitochondria & nucleus -> relies on anaerobic glycolysis" to "परिपक्व RBC में माइटोकॉन्ड्रिया व केंद्रक नहीं होते",
                    "Spectrin/Ankyrin defects cause Hereditary Spherocytosis" to "स्पेक्ट्रिन/एन्कायरिन दोष से हेरेडिटरी स्फीरोसाइटोसिस होता है"
                )),
                topicNode("heme_05_t3", "Poikilocytosis & RBC Inclusions", "पोइकिलोसाइटोसिस एवं RBC इन्क्लूजन", "Target cells, Spherocytes, Schistocytes, Burr/Spur cells, Tear-drop cells, Sickle cells; Howell-Jolly bodies, Cabot rings, Basophilic stippling, Pappenheimer bodies, Heinz bodies.", "टारगेट सेल, स्फीरोसाइट, शिस्टोसाइट, हॉवेल-जॉली बॉडी, बेसोफिलिक स्टिपलिंग, हाइन्ज बॉडी।", listOf(
                    "Howell-Jolly bodies (nuclear DNA remnants): post-splenectomy & megaloblastic anemia" to "हॉवेल-जॉली बॉडी (DNA अवशेष): स्प्लीनेक्टॉमी के बाद",
                    "Basophilic stippling (RNA aggregates): Lead poisoning & Thalassemia" to "बेसोफिलिक स्टिपलिंग: सीसा विषाक्तता (लेड पॉइजनिंग) और थैलेसीमिया"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("RBC Diameter & Thickness", "7.2 um (6.7-7.7 um) | Rim ~2.0 um", "Matched to small lymphocyte nucleus on PBS"),
                ReferenceRangeRow("RBC Lifespan", "120 days (approx. 4 months)", "Senescent RBCs cleared by splenic macrophages"),
                ReferenceRangeRow("Central Pallor Zone", "~1/3 of RBC diameter", ">1/3 indicates hypochromia; absent in spherocytes"),
                ReferenceRangeRow("RBC Count (Adult)", "Male: 4.5-5.9 | Female: 4.0-5.2 x 10^12/L", "Newborn: 4.8-7.1 x 10^12/L")
            ),
            tableHeaders = listOf("RBC Shape / Inclusion", "Composition / Feature", "Classic Clinical Association"),
            tableRows = listOf(
                ComparisonTableRow("Target Cell (Codocyte)", "Excess membrane-to-volume (bull's eye)", "Thalassemia, Liver disease, HbC, Post-splenectomy"),
                ComparisonTableRow("Schistocyte (Helmet cell)", "Mechanically fragmented RBC", "DIC, TTP, HUS, Prosthetic heart valve"),
                ComparisonTableRow("Dacryocyte (Tear-drop)", "Stretched teardrop contour", "Myelofibrosis, Marrow infiltration"),
                ComparisonTableRow("Howell-Jolly Body", "Round purple DNA nuclear remnant", "Asplenia / Splenectomy, Megaloblastic anemia"),
                ComparisonTableRow("Heinz Body", "Denatured precipitated Hb (Supravital stain)", "G6PD deficiency (oxidative stress), Unstable Hb")
            ),
            flowchartSteps = listOf("BFU-E -> CFU-E (EPO Sensitive)", "Pronormoblast (14-20 um, Deep Blue)", "Basophilic Normoblast (Early Hb)", "Polychromatic Normoblast (Last Mitosis)", "Orthochromatic Normoblast (Nucleus Extruded)", "Reticulocyte (RNA Network) -> Mature Biconcave RBC"),
            peripheralSmearEn = "Normal PBS shows uniform normocytic normochromic biconcave RBCs with 1/3 central pallor. Note: Heinz bodies are NOT visible on routine Leishman/Wright stain — they require supravital staining (Crystal Violet / New Methylene Blue). Bite cells and blister cells on Leishman smear suggest Heinz body removal by the spleen.",
            peripheralSmearHi = "सामान्य स्मीयर में एक समान नॉर्मोसाइटिक नॉर्मोक्रोमिक RBC (1/3 केंद्रीय पीलापन) दिखती हैं। हाइन्ज बॉडी सामान्य लीशमैन स्टेन में नहीं दिखतीं, इनके लिए सुप्रावाइटल स्टेन (क्रिस्टल वायलेट) चाहिए।",
            highYieldPointsEn = listOf(
                "Normal mature RBC diameter is 7.2 um (same as small lymphocyte nucleus) with a lifespan of 120 days.",
                "Polychromatic (intermediate) normoblast is the last stage of erythropoiesis capable of mitotic division.",
                "Coarse Basophilic Stippling (precipitated ribosomal RNA) is a classic exam marker of Lead Poisoning.",
                "Heinz bodies (denatured Hb) require supravital stain and are associated with G6PD deficiency."
            ),
            highYieldPointsHi = listOf(
                "सामान्य RBC का व्यास 7.2 माइक्रोन और जीवनकाल 120 दिन होता है।",
                "बेसोफिलिक स्टिपलिंग सीसा विषाक्तता (Lead poisoning) का प्रमुख लक्षण है।",
                "हाइन्ज बॉडी G6PD की कमी में सुप्रावाइटल स्टेन द्वारा देखी जाती हैं।"
            ),
            revisionNotesEn = listOf(
                "Anisocytosis = variation in RBC SIZE (elevated RDW); Poikilocytosis = variation in RBC SHAPE.",
                "Target cells = HALT mnemonic (Hemoglobinopathies, Asplenia, Liver disease, Thalassemia).",
                "Pappenheimer bodies = iron granules (stain blue with Perls' Prussian blue)."
            ),
            revisionNotesHi = listOf(
                "एनिसोसाइटोसिस = आकार में अंतर; पोइकिलोसाइटोसिस = आकृति में अंतर।",
                "पैपेनहाइमर बॉडी आयरन कण होते हैं जो पर्ल्स स्टेन से नीले दिखते हैं।"
            )
        ),

        // CHAPTER 6
        masterChapter(
            id = "heme_06_hemoglobin",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes, Hemoglobin & Anemias",
            orderIndex = 6,
            titleEn = "Hemoglobin: Structure, Types and Functions",
            titleHi = "हीमोग्लोबिन: संरचना, प्रकार एवं कार्य",
            summaryEn = "Hemoglobin (MW ~64.5 kDa) is a conjugated metalloprotein tetramer composed of 4 Heme groups (Protoporphyrin IX + Ferrous iron Fe2+) bound to 4 Globin polypeptide chains. Covers normal adult and fetal hemoglobin types (HbA, HbA2, HbF), embryonic hemoglobins, O2-Hb dissociation curve (Bohr effect, 2,3-BPG), hemoglobin derivatives (OxyHb, DeoxyHb, MetHb, COHb, SulfHb), and laboratory estimation methods (Cyanmethemoglobin/Drabkin's, SLS-Hb, Sahli's, HemoCue).",
            summaryHi = "हीमोग्लोबिन (अणुभार ~64.5 kDa) 4 हीम समूह (प्रोटोपोर्फिरिन IX + Fe2+) और 4 ग्लोबिन श्रृंखलाओं से बना टेट्रामर प्रोटीन है। इसमें HbA, HbA2, HbF, ऑक्सीजन वियोजन वक्र (बोहर प्रभाव, 2,3-BPG), Hb व्युत्पन्न (MetHb, COHb, SulfHb) और मापन विधियां (ड्रेबकिन्स, SLS-Hb, साहली) शामिल हैं।",
            principleEn = "Each Hb tetramer binds 4 molecules of O2 reversibly (1 g Hb carries 1.34 mL O2) only when heme iron is in the Ferrous (Fe2+) state. In Drabkin's (ICSH reference) method, Potassium Ferricyanide oxidizes Fe2+ -> Fe3+ (MetHb) and Potassium Cyanide forms stable Cyanmethemoglobin measured at 540 nm.",
            principleHi = "प्रत्येक Hb अणु Fe2+ अवस्था में 4 ऑक्सीजन अणु बांधता है (1 g Hb = 1.34 mL O2)। ड्रेबकिन्स विधि (540 nm) में फेरीसाइनाइड व साइनाइड से स्थिर साइनमेटहीमोग्लोबिन बनता है।",
            procedureEn = "Cyanmethemoglobin (Drabkin's) Reference Method:\n1. Pipette 5.0 mL Drabkin's reagent (K3Fe(CN)6 + KCN + KH2PO4 + Non-ionic detergent) into test tube.\n2. Add 20 uL (0.02 mL) EDTA whole blood (1:251 dilution), rinse pipette, mix well.\n3. Incubate 5 minutes at room temperature.\n4. Measure absorbance at 540 nm against Drabkin's reagent blank and calculate Hb from standard curve.",
            procedureHi = "ड्रेबकिन्स विधि: 5.0 mL रिएजेंट में 20 uL EDTA रक्त (1:251) मिलाकर 5 मिनट रखें और 540 nm पर ब्लैंक के सापेक्ष अवशोषण मापें। साहली विधि में N/10 HCl से एसिड हेमैटिन बनता है।",
            topics = listOf(
                topicNode("heme_06_t1", "Molecular Structure & Heme Synthesis", "आणविक संरचना एवं हीम संश्लेषण", "4 Heme + 4 Globin chains; Heme synthesis starts & ends in Mitochondria (rate-limiting enzyme: ALA Synthase, cofactor Vitamin B6).", "4 हीम + 4 ग्लोबिन; हीम संश्लेषण का प्रमुख एंजाइम ALA सिंथेज (विटामिन B6)।", listOf(
                    "Iron MUST remain in Ferrous (Fe2+) state to bind oxygen reversibly" to "ऑक्सीजन बांधने हेतु आयरन का Fe2+ अवस्था में होना अनिवार्य है",
                    "1 gram of fully saturated Hb binds 1.34 mL of O2 (Hufner's factor)" to "1 ग्राम हीमोग्लोबिन 1.34 mL ऑक्सीजन का परिवहन करता है"
                )),
                topicNode("heme_06_t2", "Normal Hemoglobin Types & O2 Dissociation Curve", "सामान्य Hb प्रकार एवं ऑक्सीजन वियोजन वक्र", "Adult: HbA (alpha2-beta2, 96-98%), HbA2 (alpha2-delta2, 1.5-3.5%), HbF (alpha2-gamma2, <1%). Sigmoid curve (cooperativity), Right shift (CADET: CO2, Acid, 2,3-BPG, Exercise, Temp) vs Left shift (HbF, CO, Alkalosis).", "HbA, HbA2, HbF; दायां शिफ्ट (अधिक CO2/अम्ल/ताप/2,3-BPG) व बायां शिफ्ट (HbF, CO)।", listOf(
                    "HbF has higher O2 affinity than HbA because gamma chains bind 2,3-BPG poorly" to "HbF की ऑक्सीजन बंधुता HbA से अधिक होती है",
                    "HbA2 > 3.5% on HPLC/electrophoresis is diagnostic of Beta-Thalassemia Trait" to "HbA2 > 3.5% बीटा-थैलेसीमिया ट्रेट का प्रमुख सूचक है"
                )),
                topicNode("heme_06_t3", "Abnormal Derivatives & Hemoglobinometry Methods", "असामान्य व्युत्पन्न एवं Hb मापन विधियां", "MetHb (Fe3+, chocolate brown, treated with Methylene Blue), COHb (cherry red, 210x affinity), SulfHb (irreversible). Drabkin's vs SLS-Hb vs Sahli's.", "MetHb (चॉकलेट ब्राउन), COHb (चेरी रेड), SulfHb; ड्रेबकिन्स, SLS-Hb, साहली।", listOf(
                    "Drabkin's measures ALL Hb forms EXCEPT Sulfhemoglobin" to "ड्रेबकिन्स केवल सल्फहीमोग्लोबिन को नहीं मापता",
                    "SLS-Hb (Sodium Lauryl Sulfate) is cyanide-free and used in modern automated analyzers" to "आधुनिक ऑटो-एनालाइजर में साइनाइड-मुक्त SLS-Hb विधि प्रयुक्त होती है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Hemoglobin (Adult Male)", "13.5 - 17.5 g/dL", "WHO Anemia cutoff: < 13.0 g/dL"),
                ReferenceRangeRow("Hemoglobin (Adult Female)", "12.0 - 15.5 g/dL", "WHO Anemia cutoff: < 12.0 g/dL (<11.0 in pregnancy)"),
                ReferenceRangeRow("Hemoglobin (Newborn)", "14.0 - 20.0 g/dL", "70-80% HbF at birth; falls to <1% by 6-12 months"),
                ReferenceRangeRow("Adult Hb Fractions", "HbA 96-98% | HbA2 1.5-3.5% | HbF <1%", "HbA1c normal <5.7% (glycated HbA)")
            ),
            tableHeaders = listOf("Hb Method", "Reagent & Wavelength", "Key Exam Feature"),
            tableRows = listOf(
                ComparisonTableRow("Cyanmethemoglobin (Drabkin's)", "K3Fe(CN)6 + KCN | 540 nm", "ICSH Reference; misses ONLY SulfHb; 1:251 dilution"),
                ComparisonTableRow("SLS-Hemoglobin", "Sodium Lauryl Sulfate | 535 nm", "Cyanide-free eco-friendly method in analyzers"),
                ComparisonTableRow("Sahli's Acid Hematin", "N/10 (0.1 N) HCl | Visual match", "Subjective error; misses HbF, MetHb, COHb"),
                ComparisonTableRow("HemoCue (AzidemetHb)", "Sodium azide microcuvette | 570/880 nm", "Point-of-care / blood bank donor Hb screening")
            ),
            flowchartSteps = listOf("Hb (Fe2+) + Drabkin's K3Fe(CN)6", "Oxidation to Methemoglobin (Fe3+)", "Reaction with KCN", "Stable Cyanmethemoglobin (HiCN)", "Photometric Reading at 540 nm", "Calculate g/dL via Standard Curve"),
            peripheralSmearEn = "Hemoglobin content directly determines RBC staining intensity (chromasia): normal RBCs show 1/3 central pallor (normochromic); reduced Hb synthesis causes expanded central pallor >1/3 (hypochromia, e.g., IDA/Thalassemia). Lipemia, severe leukocytosis (>50,000/uL), and cold agglutinins cause falsely elevated automated Hb.",
            peripheralSmearHi = "हीमोग्लोबिन की मात्रा RBC के रंग को तय करती है: कमी से केंद्रीय पीलापन >1/3 (हाइपोक्रोमिया) दिखता है। अत्यधिक लाइपेमिया या >50,000 WBC से ऑटो-एनालाइजर में Hb गलत रूप से बढ़ा आ सकता है।",
            highYieldPointsEn = listOf(
                "Cyanmethemoglobin (Drabkin's) at 540 nm is the ICSH reference method; it measures all Hb derivatives EXCEPT Sulfhemoglobin.",
                "Methemoglobin contains oxidized Ferric iron (Fe3+), causes chocolate-brown blood, and is treated with Methylene Blue + Vitamin C.",
                "Carbon monoxide binds hemoglobin with ~210-240 times greater affinity than oxygen, shifting the O2 curve to the LEFT.",
                "Sahli's method uses N/10 HCl and underestimates HbF (alkali/acid resistant)."
            ),
            highYieldPointsHi = listOf(
                "ड्रेबकिन्स विधि (540 nm) ICSH की मानक विधि है जो सल्फHb को छोड़कर सभी रूप मापती है।",
                "मेटहीमोग्लोबिन में Fe3+ आयरन होता है जिससे रक्त चॉकलेट-भूरा दिखता है।",
                "कार्बन मोनोऑक्साइड (CO) की Hb से बंधुता ऑक्सीजन से ~210 गुना अधिक होती है।"
            ),
            revisionNotesEn = listOf(
                "HbA = alpha2-beta2; HbA2 = alpha2-delta2; HbF = alpha2-gamma2.",
                "Right shift of ODC (unloads O2 to tissues) = CADET face RIGHT (CO2, Acid, 2,3-BPG, Exercise, Temp).",
                "Drabkin's dilution = 20 uL blood in 5 mL reagent = 1:251."
            ),
            revisionNotesHi = listOf(
                "HbA (α2β2), HbA2 (α2δ2), HbF (α2γ2)।",
                "ड्रेबकिन्स तनुकरण = 20 uL रक्त + 5 mL रिएजेंट = 1:251।"
            )
        ),

        // CHAPTER 7 (Preserves legacy ID: heme_anemias_coagulation)
        masterChapter(
            id = "heme_anemias_coagulation",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes, Hemoglobin & Anemias",
            orderIndex = 7,
            titleEn = "Anemia: Classification and Laboratory Diagnosis",
            titleHi = "एनीमिया: वर्गीकरण एवं प्रयोगशाला निदान",
            summaryEn = "Anemia is defined by WHO as a reduction in hemoglobin concentration below reference cutoffs for age, sex, and pregnancy status, reducing blood oxygen-carrying capacity. Covers Morphological classification (Wintrobe based on MCV/MCHC: Microcytic Hypochromic, Normocytic Normochromic, Macrocytic), Kinetic/Etiological classification (blood loss, decreased production, increased destruction/hemolysis), Reticulocyte Production Index (RPI), and systematic laboratory diagnostic workup.",
            summaryHi = "WHO के अनुसार आयु, लिंग व गर्भावस्था के मानकों से कम हीमोग्लोबिन को एनीमिया कहते हैं। इसमें आकारिकी वर्गीकरण (माइक्रोसाइटिक हाइपोक्रोमिक, नॉर्मोसाइटिक, मैक्रोसाइटिक), कारण-आधारित वर्गीकरण (रक्तस्राव, कम निर्माण, हीमोलाइसिस), रेटिकुलोसाइट इंडेक्स (RPI) और प्रयोगशाला निदान एल्गोरिदम शामिल हैं।",
            principleEn = "Combining MCV + RDW + Reticulocyte Index narrows anemia etiology rapidly: Low MCV (<80 fL) -> defective Hb synthesis (IDA, Thalassemia, Anemia of Chronic Disease, Sideroblastic); Normal MCV (80-100 fL) -> acute blood loss, CKD, aplastic, hemolysis; High MCV (>100 fL) -> Megaloblastic (B12/Folate) vs Non-megaloblastic (Liver disease, Alcohol, Hypothyroidism).",
            principleHi = "MCV, RDW और रेटिकुलोसाइट काउंट के संयोजन से एनीमिया का सटीक कारण ज्ञात होता है: MCV <80 = माइक्रोसाइटिक; 80-100 = नॉर्मोसाइटिक; >100 = मैक्रोसाइटिक।",
            procedureEn = "Stepwise Laboratory Workup of Anemia:\n1. CBC with RBC indices (Hb, PCV, MCV, MCH, MCHC, RDW).\n2. Peripheral Blood Smear (Leishman/Wright) for RBC morphology, polychromasia, WBC/platelet changes.\n3. Reticulocyte Count & Corrected Reticulocyte Count / RPI (RPI >2 = adequate marrow response/hemolysis; <2 = hypoproliferative).\n4. Targeted confirmatory tests: Iron studies/Ferritin, Hb HPLC, B12/Folate, Direct Coombs (DAT), LDH/Haptoglobin, Bone marrow.",
            procedureHi = "एनीमिया जांच क्रम: 1. CBC व RBC इंडाइसेस -> 2. पेरिफेरल ब्लड स्मीयर -> 3. रेटिकुलोसाइट काउंट व RPI -> 4. पुष्टिकरण जांच (आयरन प्रोफाइल, B12/फोलेट, HPLC, DAT, बोन मैरो)।",
            topics = listOf(
                topicNode("heme_07_t1", "WHO Cutoffs & Severity Grading", "WHO मानक एवं गंभीरता ग्रेडिंग", "Male <13 g/dL, Non-pregnant Female <12 g/dL, Pregnant Female <11 g/dL, Children 6m-5yr <11 g/dL. Mild, Moderate, Severe (<8 g/dL).", "पुरुष <13, महिला <12, गर्भवती <11 g/dL; गंभीर एनीमिया <8 g/dL।", listOf(
                    "Physiological hemodilution in pregnancy lowers Hb cutoff to 11.0 g/dL" to "गर्भावस्था में प्लाज्मा बढ़ने से Hb मानक 11.0 g/dL होता है",
                    "Severe anemia (WHO) = Hb < 8.0 g/dL in adults (<7.0 g/dL in pregnancy/children)" to "वयस्कों में Hb < 8.0 g/dL गंभीर एनीमिया है"
                )),
                topicNode("heme_07_t2", "Morphological Classification (MCV & RDW)", "आकारिकी वर्गीकरण (MCV एवं RDW)", "Microcytic (TAILS: Thalassemia, ACD, IDA, Lead, Sideroblastic), Normocytic, Macrocytic (Megaloblastic vs Non-megaloblastic).", "माइक्रोसाइटिक (TAILS), नॉर्मोसाइटिक और मैक्रोसाइटिक एनीमिया।", listOf(
                    "High RDW + Low MCV = Iron Deficiency Anemia; Normal RDW + Low MCV = Thalassemia trait" to "अधिक RDW + कम MCV = IDA; सामान्य RDW + कम MCV = थैलेसीमिया ट्रेट",
                    "Dimorphic anemia shows two RBC populations (e.g., IDA + B12 deficiency or post-transfusion)" to "डाइमॉर्फिक एनीमिया में दो प्रकार की RBC आबादी दिखती है"
                )),
                topicNode("heme_07_t3", "Kinetic Classification & Reticulocyte Index", "काइनेटिक वर्गीकरण एवं रेटिकुलोसाइट इंडेक्स", "Decreased production (RPI <2) vs Increased destruction/blood loss (RPI >2-3); First-line vs Confirmatory lab panel.", "कम उत्पादन (RPI <2) बनाम अधिक विनाश/रक्तस्राव (RPI >2)।", listOf(
                    "RPI = Corrected Reticulocyte % / Maturation Time Factor" to "RPI = संशोधित रेटिकुलोसाइट % / परिपक्वता कारक",
                    "Pancytopenia requires urgent Bone Marrow examination (Aplastic anemia vs Leukemia vs Megaloblastic)" to "पैनसाइटोपीनिया में बोन मैरो परीक्षण आवश्यक है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("WHO Anemia Cutoff (Adult Male)", "< 13.0 g/dL", "Mild 11-12.9 | Mod 8-10.9 | Severe <8.0 g/dL"),
                ReferenceRangeRow("WHO Anemia Cutoff (Non-Preg Female)", "< 12.0 g/dL", "Pregnant women cutoff: < 11.0 g/dL"),
                ReferenceRangeRow("Normal MCV", "80 - 100 fL", "<80 Microcytic; >100 Macrocytic"),
                ReferenceRangeRow("Reticulocyte Production Index (RPI)", "> 2.0 (Adequate response)", "< 2.0 indicates hypoproliferative marrow failure")
            ),
            tableHeaders = listOf("Morphological Type", "MCV & MCHC", "Major Differential Diagnoses"),
            tableRows = listOf(
                ComparisonTableRow("Microcytic Hypochromic", "MCV <80 fL, MCHC <32 g/dL", "IDA, Thalassemia, Anemia of Chronic Disease, Sideroblastic, Lead"),
                ComparisonTableRow("Normocytic Normochromic", "MCV 80-100 fL, MCHC 32-36 g/dL", "Acute blood loss, Hemolytic anemia, CKD, Aplastic anemia, Early ACD"),
                ComparisonTableRow("Macrocytic (Megaloblastic)", "MCV >100 fL (often >110 fL)", "Vitamin B12 deficiency, Folate deficiency, Methotrexate"),
                ComparisonTableRow("Macrocytic (Non-Megaloblastic)", "MCV 100-110 fL", "Liver disease, Alcoholism, Hypothyroidism, Reticulocytosis")
            ),
            flowchartSteps = listOf("Low Hb (WHO Criteria)", "Check MCV & RDW", "Microcytic (<80): Ferritin, Iron/TIBC, HPLC", "Normocytic (80-100): Retic Count, DAT, LDH, Cr", "Macrocytic (>100): PBS (Hypersegmented Neutrophils), B12, Folate", "Confirm Etiology & Monitor Therapy Response"),
            peripheralSmearEn = "PBS is indispensable in anemia classification: Microcytic hypochromic pencil cells (IDA), Target cells & basophilic stippling (Thalassemia), Macro-ovalocytes & hypersegmented neutrophils (Megaloblastic), Polychromasia & spherocytes/schistocytes (Hemolysis), Rouleaux (Multiple Myeloma / ACD).",
            peripheralSmearHi = "एनीमिया निदान में स्मीयर प्रमुख है: पेंसिल सेल (IDA), टारगेट सेल (थैलेसीमिया), मैक्रो-ओवैलोसाइट व हाइपरसेगमेंटेड न्यूट्रोफिल (मेगालोब्लास्टिक), पॉलीक्रोमेसिया व शिस्टोसाइट (हीमोलाइसिस)।",
            highYieldPointsEn = listOf(
                "WHO anemia cutoffs: Adult Male <13 g/dL, Non-pregnant Female <12 g/dL, Pregnant Female & Children <5 yr <11 g/dL.",
                "Microcytic hypochromic anemia causes remember 'TAILS': Thalassemia, Anemia of chronic disease, Iron deficiency, Lead poisoning, Sideroblastic anemia.",
                "Reticulocyte Production Index (RPI) >2-3 indicates hyperproliferative marrow response (hemolysis or acute blood loss)."
            ),
            highYieldPointsHi = listOf(
                "WHO मानक: पुरुष <13, महिला <12, गर्भवती महिला <11 g/dL।",
                "माइक्रोसाइटिक एनीमिया के कारण (TAILS): थैलेसीमिया, क्रॉनिक डिजीज, आयरन की कमी, लेड पॉइजनिंग, सिडेरोब्लास्टिक।",
                "RPI >2 अस्थि मज्जा की सक्रिय प्रतिक्रिया (हीमोलाइसिस/रक्तस्राव) दर्शाता है।"
            ),
            revisionNotesEn = listOf(
                "Always combine MCV + RDW + Reticulocyte count + PBS before ordering expensive tests.",
                "Most common nutritional anemia worldwide & in India = Iron Deficiency Anemia.",
                "Reticulocytosis itself mildly raises MCV because reticulocytes are larger than mature RBCs."
            ),
            revisionNotesHi = listOf(
                "भारत व विश्व में सबसे सामान्य एनीमिया = आयरन की कमी (IDA)।",
                "अधिक रेटिकुलोसाइट होने पर भी MCV थोड़ा बढ़ सकता है।"
            )
        ),

        // CHAPTER 8
        masterChapter(
            id = "heme_08_iron_deficiency",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes, Hemoglobin & Anemias",
            orderIndex = 8,
            titleEn = "Iron Metabolism and Iron Deficiency Anemia",
            titleHi = "आयरन चयापचय एवं आयरन की कमी से होने वाला एनीमिया (IDA)",
            summaryEn = "Iron is essential for hemoglobin, myoglobin, and cytochromes. Dietary iron (Fe3+ reduced by Duodenal Cytochrome B to Fe2+, absorbed via DMT-1 in duodenum/upper jejunum, exported via Ferroportin regulated by Hepcidin) is transported by Transferrin and stored as Ferritin/Hemosiderin. Covers three progressive stages of Iron Deficiency Anemia (IDA), iron profile interpretation (Serum Iron, TIBC, Transferrin Saturation, Ferritin), Mentzer Index, and differentiation from Thalassemia trait & Anemia of Chronic Disease.",
            summaryHi = "आयरन हीमोग्लोबिन व मायोग्लोबिन के लिए आवश्यक है। यह मुख्यतः ड्यूओडेनम में Fe2+ रूप में अवशोषित होता है (विटामिन C बढ़ाता है; फाइटेट/चाय घटाते हैं), ट्रांसफेरिन द्वारा परिवहित और फेरिटिन के रूप में संग्रहित होता है। इसमें IDA के तीनों चरण, आयरन प्रोफाइल, मेंट्ज़र इंडेक्स और थैलेसीमिया से अंतर शामिल हैं।",
            principleEn = "Hepcidin (liver hormone) blocks Ferroportin to reduce iron absorption during inflammation or iron overload. In IDA, iron stores deplete first (Serum Ferritin falls) -> Serum Iron & Transferrin Saturation fall while TIBC rises -> Microcytic Hypochromic anemia with high RDW develops.",
            principleHi = "हेप्सिडिन (लिवर हार्मोन) फेरोपोर्टिन को रोककर आयरन अवशोषण नियंत्रित करता है। IDA में पहले सीरम फेरिटिन घटता है, फिर सीरम आयरन घटता व TIBC बढ़ता है, तथा अंत में माइक्रोसाइटिक हाइपोक्रोमिक एनीमिया होता है।",
            procedureEn = "Laboratory Diagnosis of IDA:\n1. CBC: Low Hb, Low MCV (<80 fL), Low MCH (<27 pg), Low MCHC (<32 g/dL), HIGH RDW (>14.5%), reactive thrombocytosis.\n2. Peripheral Smear: Microcytic hypochromic RBCs, anisopoikilocytosis, pencil/cigar cells.\n3. Iron Profile (fasting morning): Low Serum Iron, HIGH TIBC (>400 ug/dL), Low Transferrin Saturation (<16%), LOW Serum Ferritin (<15-30 ng/mL).\n4. Bone Marrow Perls' Stain (Gold standard): Absent stainable iron (Grade 0).",
            procedureHi = "IDA निदान: 1. CBC (कम Hb/MCV/MCH, बढ़ा RDW) -> 2. स्मीयर (माइक्रोसाइटिक हाइपोक्रोमिक व पेंसिल सेल) -> 3. आयरन प्रोफाइल (कम सीरम आयरन, कम फेरिटिन, बढ़ा TIBC) -> 4. बोन मैरो पर्ल्स स्टेन (आयरन अनुपस्थित)।",
            topics = listOf(
                topicNode("heme_08_t1", "Iron Absorption, Transport & Storage", "आयरन अवशोषण, परिवहन एवं संग्रहण", "Duodenum/upper jejunum site; DMT-1 importer, Ferroportin exporter, Hepcidin master regulator; Transferrin transport; Ferritin (soluble) & Hemosiderin (insoluble) storage.", "ड्यूओडेनम में अवशोषण, हेप्सिडिन नियंत्रण, ट्रांसफेरिन परिवहन और फेरिटिन संग्रहण।", listOf(
                    "Enhancers of iron absorption: Vitamin C (ascorbic acid), Gastric HCl, Heme iron" to "अवशोषण बढ़ाने वाले: विटामिन C, आमाशय HCl",
                    "Inhibitors: Tea/Coffee (tannins), Phytates, Calcium, Antacids/PPIs" to "अवशोषण घटाने वाले: चाय/कॉफी (टैनिन), फाइटेट, कैल्शियम"
                )),
                topicNode("heme_08_t2", "Three Stages of Iron Deficiency & Clinical Signs", "आयरन की कमी के तीन चरण एवं लक्षण", "Stage 1: Iron Depletion (Low Ferritin, normal Hb); Stage 2: Iron-Deficient Erythropoiesis (Low Fe, High TIBC, High FEP); Stage 3: Overt IDA (Low Hb, Microcytic Hypochromic). Koilonychia, Pica, Plummer-Vinson syndrome.", "चरण 1 (फेरिटिन कम), चरण 2 (आयरन कम/TIBC अधिक), चरण 3 (स्पष्ट IDA); कोइलोनिकिया, पाइका, प्लमर-विंसन।", listOf(
                    "Plummer-Vinson triad: IDA + Dysphagia (esophageal web) + Atrophic glossitis" to "प्लमर-विंसन त्रय: IDA + निगलने में कठिनाई + ग्लॉसाइटिस",
                    "Earliest response to oral iron therapy: Reticulocytosis peaking at Day 7-10" to "आयरन उपचार पर 7-10 दिन में रेटिकुलोसाइट्स बढ़ते हैं"
                )),
                topicNode("heme_08_t3", "Differentiating IDA vs Thalassemia Trait vs ACD", "IDA बनाम थैलेसीमिया ट्रेट बनाम क्रॉनिक डिजीज एनीमिया", "Mentzer Index (MCV/RBC count): >13 favors IDA, <13 favors Beta-Thalassemia Trait. TIBC is HIGH in IDA but LOW in ACD; Ferritin is LOW in IDA but NORMAL/HIGH in ACD.", "मेंट्ज़र इंडेक्स >13 = IDA, <13 = थैलेसीमिया; ACD में TIBC कम व फेरिटिन बढ़ा होता है।", listOf(
                    "Serum Ferritin is an acute-phase reactant — may appear falsely normal in infection/inflammation" to "संक्रमण/सूजन में सीरम फेरिटिन झूठा सामान्य/बढ़ा आ सकता है",
                    "Soluble Transferrin Receptor (sTfR) is elevated in IDA even when ACD coexists" to "sTfR सूजन में भी IDA की पुष्टि करता है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Ferritin", "Male: 30-400 | Female: 15-150 ng/mL", "<15 ng/mL diagnostic of depleted iron stores"),
                ReferenceRangeRow("Serum Iron", "Male: 65-175 | Female: 50-170 ug/dL", "Shows diurnal variation (highest in morning)"),
                ReferenceRangeRow("Total Iron Binding Capacity (TIBC)", "250 - 400 ug/dL", "HIGH (>400) in IDA; LOW in Anemia of Chronic Disease"),
                ReferenceRangeRow("Transferrin Saturation (%)", "20 - 50%", "(Serum Iron / TIBC) x 100; <16% in IDA")
            ),
            tableHeaders = listOf("Lab Parameter", "Iron Deficiency Anemia (IDA)", "Anemia of Chronic Disease (ACD)"),
            tableRows = listOf(
                ComparisonTableRow("Serum Ferritin", "Decreased (<15-30 ng/mL)", "Normal or Increased (acute phase)"),
                ComparisonTableRow("Serum Iron", "Decreased", "Decreased"),
                ComparisonTableRow("TIBC", "Increased (>400 ug/dL)", "Decreased (<250 ug/dL)"),
                ComparisonTableRow("Bone Marrow Iron (Perls')", "Absent (Grade 0)", "Increased in macrophages, absent in sideroblasts"),
                ComparisonTableRow("RDW & Mentzer Index", "RDW High (>15%); Mentzer >13", "RDW Normal/Mildly High")
            ),
            flowchartSteps = listOf("Negative Iron Balance (Diet / Hookworm / Menorrhagia)", "Stage 1: Low Ferritin & Absent Marrow Iron", "Stage 2: Low Serum Fe, High TIBC, Low TSAT (<16%)", "Stage 3: Low Hb, Low MCV, High RDW, Pencil Cells", "Oral Ferrous Sulfate Therapy -> Reticulocyte Peak Day 7-10"),
            peripheralSmearEn = "Classic IDA smear shows marked Microcytosis (RBCs smaller than small lymphocyte nucleus), Hypochromia (central pallor >1/3 to >1/2 diameter, 'ring/pessary cells'), Anisopoikilocytosis, elongated Pencil/Cigar cells (elliptocytes), occasional target cells, and mild reactive Thrombocytosis.",
            peripheralSmearHi = "IDA स्मीयर में छोटे व फीके RBC (केंद्रीय पीलापन >1/3 से 1/2), पेंसिल/सिगार कोशिकाएं, टारगेट सेल तथा बढ़ी हुई प्लेटलेट संख्या (रिएक्टिव थ्रॉम्बोसाइटोसिस) दिखती है।",
            highYieldPointsEn = listOf(
                "Serum Ferritin is the earliest and most sensitive non-invasive test for Iron Deficiency Anemia; Bone marrow Perls' Prussian Blue stain is the Gold Standard.",
                "Iron is absorbed primarily in the Duodenum in the Ferrous (Fe2+) form; Vitamin C enhances absorption.",
                "Mentzer Index = MCV (fL) / RBC count (million/uL): >13 favors IDA, <13 favors Beta-Thalassemia Trait.",
                "TIBC is INCREASED in IDA (and pregnancy) but DECREASED in Anemia of Chronic Disease."
            ),
            highYieldPointsHi = listOf(
                "सीरम फेरिटिन IDA का सबसे प्रारंभिक व संवेदनशील परीक्षण है; बोन मैरो पर्ल्स स्टेन गोल्ड स्टैंडर्ड है।",
                "आयरन मुख्यतः ड्यूओडेनम में Fe2+ रूप में अवशोषित होता है।",
                "मेंट्ज़र इंडेक्स >13 = IDA, जबकि <13 = थैलेसीमिया ट्रेट।"
            ),
            revisionNotesEn = listOf(
                "IDA Iron Profile: Ferritin DOWN, Serum Iron DOWN, TSAT DOWN, TIBC UP, RDW UP.",
                "Pencil cells (cigar cells) + High RDW + Reactive thrombocytosis = Classic IDA.",
                "Hookworm (Ancylostoma duodenale) is a major cause of IDA in rural India."
            ),
            revisionNotesHi = listOf(
                "IDA प्रोफाइल: फेरिटिन कम, आयरन कम, TSAT कम, TIBC अधिक, RDW अधिक।",
                "पेंसिल सेल और बढ़ा RDW आयरन की कमी के प्रमुख संकेत हैं।"
            )
        ),

        // CHAPTER 9
        masterChapter(
            id = "heme_09_megaloblastic",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes, Hemoglobin & Anemias",
            orderIndex = 9,
            titleEn = "Megaloblastic Anemia",
            titleHi = "मेगालोब्लास्टिक एनीमिया",
            summaryEn = "Megaloblastic anemia is a macrocytic anemia (MCV >100 fL, often >110 fL) caused by impaired DNA synthesis due to Vitamin B12 (Cobalamin) or Folic Acid (Vitamin B9) deficiency, causing Nuclear-Cytoplasmic Asynchrony (cytoplasm matures normally while nuclear maturation lags) and ineffective hematopoiesis across all three marrow lineages (pancytopenia).",
            summaryHi = "मेगालोब्लास्टिक एनीमिया विटामिन B12 (कोबालामिन) या फोलिक एसिड (विटामिन B9) की कमी से DNA संश्लेषण बाधित होने के कारण होने वाला मैक्रोसाइटिक एनीमिया (MCV >100 fL) है। इसमें न्यूक्लियर-साइटोप्लाज्मिक असिंक्रोनी, मैक्रो-ओवैलोसाइट्स और हाइपरसेगमेंटेड न्यूट्रोफिल मिलते हैं।",
            principleEn = "Vitamin B12 is a cofactor for Methionine Synthase (converts homocysteine -> methionine, regenerating active THF) and Methylmalonyl-CoA Mutase (converts methylmalonyl-CoA -> succinyl-CoA). Therefore: BOTH B12 & Folate deficiency elevate Homocysteine, while ONLY B12 deficiency elevates Methylmalonic Acid (MMA) and causes Subacute Combined Degeneration of spinal cord.",
            principleHi = "विटामिन B12 और फोलेट दोनों की कमी में होमोसिस्टीन बढ़ता है, लेकिन केवल B12 की कमी में मिथाइलमैलोनिक एसिड (MMA) बढ़ता है और न्यूरोलॉजिकल विकार (SACD) होता है।",
            procedureEn = "Laboratory Workup of Megaloblastic Anemia:\n1. CBC: Macrocytic anemia (MCV >100-130 fL), High RDW, Pancytopenia in severe cases, Low reticulocyte count.\n2. Peripheral Smear: Macro-ovalocytes + Hypersegmented Neutrophils (>=1 neutrophil with >=6 lobes OR >=5% with 5 lobes).\n3. Biochemistry: Markedly elevated LDH & Indirect Bilirubin (intramedullary hemolysis), Low Serum B12 (<200 pg/mL) or Serum/RBC Folate, Elevated Homocysteine & MMA.\n4. Pernicious Anemia: Anti-Intrinsic Factor (most specific) & Anti-Parietal Cell antibodies.",
            procedureHi = "निदान: 1. CBC (MCV >100, कम रेटिकुलोसाइट, पैनसाइटोपीनिया) -> 2. स्मीयर (मैक्रो-ओवैलोसाइट व हाइपरसेगमेंटेड न्यूट्रोफिल) -> 3. सीरम B12, फोलेट, MMA, होमोसिस्टीन, बढ़ा LDH -> 4. एंटी-इंट्रिंसिक फैक्टर एंटीबॉडी।",
            topics = listOf(
                topicNode("heme_09_t1", "Vitamin B12 & Folate Absorption", "विटामिन B12 एवं फोलेट अवशोषण", "B12 binds R-binder (saliva) -> Intrinsic Factor (gastric parietal cells) -> absorbed in Terminal Ileum; stored in liver (3-5 yrs). Folate absorbed in Jejunum (stores last 3-4 months).", "B12 इंट्रिंसिक फैक्टर के साथ टर्मिनल इलियम में अवशोषित होता है; फोलेट जेजुनम में।", listOf(
                    "Pernicious anemia: autoimmune destruction of gastric parietal cells & Intrinsic Factor" to "पर्निशियस एनीमिया: पैराइटल सेल व इंट्रिंसिक फैक्टर के विरुद्ध ऑटो-एंटीबॉडी",
                    "Diphyllobothrium latum (fish tapeworm) competes for B12 in intestine" to "फिश टेपवर्म (D. latum) आंत में B12 की कमी करता है"
                )),
                topicNode("heme_09_t2", "Pathogenesis & Bone Marrow Megaloblasts", "रोगजनन एवं अस्थि मज्जा मेगालोब्लास्ट्स", "Impaired thymidylate/DNA synthesis -> large oval megaloblasts with sieve-like open chromatin, giant metamyelocytes & giant band forms, intramedullary destruction (high LDH).", "DNA संश्लेषण बाधा -> विशाल मेगालोब्लास्ट, जाइंट मेटामायलोसाइट और बढ़ा हुआ LDH।", listOf(
                    "Nuclear-cytoplasmic asynchrony: large immature nucleus in hemoglobinized cytoplasm" to "न्यूक्लियर-साइटोप्लाज्मिक असिंक्रोनी मेगालोब्लास्टिक एनीमिया की पहचान है",
                    "Folate therapy alone can mask B12 anemia while worsening neurologic damage" to "केवल फोलेट देने से B12 के तंत्रिका नुकसान (SACD) बिगड़ सकते हैं"
                )),
                topicNode("heme_09_t3", "Differentiating B12 vs Folate Deficiency", "B12 बनाम फोलेट की कमी में अंतर", "Neurologic symptoms (dorsal column/lateral corticospinal degeneration), Methylmalonic acid (MMA), Homocysteine, RBC Folate, Schilling test (historical).", "न्यूरोलॉजिकल लक्षण व बढ़ा MMA केवल B12 की कमी में होते हैं।", listOf(
                    "RBC Folate reflects long-term folate status better than Serum Folate" to "RBC फोलेट दीर्घकालिक फोलेट स्तर का बेहतर सूचक है",
                    "Hypersegmented neutrophil is the EARLIEST peripheral smear sign of megaloblastic anemia" to "हाइपरसेगमेंटेड न्यूट्रोफिल सबसे प्रारंभिक स्मीयर संकेत है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Vitamin B12", "200 - 900 pg/mL", "<200 pg/mL confirms deficiency"),
                ReferenceRangeRow("Serum Folate", "3.0 - 17.0 ng/mL", "RBC Folate normal: 150 - 600 ng/mL"),
                ReferenceRangeRow("Serum Methylmalonic Acid (MMA)", "< 0.4 umol/L", "Elevated ONLY in Vitamin B12 deficiency"),
                ReferenceRangeRow("Plasma Homocysteine", "5 - 15 umol/L", "Elevated in BOTH B12 and Folate deficiency")
            ),
            tableHeaders = listOf("Feature", "Vitamin B12 Deficiency", "Folate (Vit B9) Deficiency"),
            tableRows = listOf(
                ComparisonTableRow("Site of Absorption", "Terminal Ileum (requires Intrinsic Factor)", "Duodenum & Upper Jejunum"),
                ComparisonTableRow("Body Stores Duration", "3 - 5 years (Liver)", "3 - 4 months (rapid depletion in pregnancy)"),
                ComparisonTableRow("Serum MMA Level", "INCREASED", "Normal"),
                ComparisonTableRow("Plasma Homocysteine", "INCREASED", "INCREASED"),
                ComparisonTableRow("Neurologic Damage (SACD)", "Present (ataxia, paresthesia, loss of vibration)", "Absent (Neural tube defects in fetus)")
            ),
            flowchartSteps = listOf("B12 / Folate Deficiency", "Impaired DNA Synthesis (Thymidylate Block)", "Nuclear-Cytoplasmic Asynchrony in Marrow", "Megaloblasts + Giant Metamyelocytes", "Ineffective Hematopoiesis (High LDH, Pancytopenia)", "PBS: Macro-ovalocytes + Hypersegmented Neutrophils"),
            peripheralSmearEn = "Hallmark triad on PBS: (1) Macro-ovalocytes (large egg-shaped RBCs, MCV often >110 fL), (2) Hypersegmented Neutrophils (>=5% with 5 lobes or ANY neutrophil with >=6 lobes — earliest morphological clue), and (3) Howell-Jolly bodies, Cabot rings, basophilic stippling, plus leukopenia/thrombocytopenia.",
            peripheralSmearHi = "पेरिफेरल स्मीयर के प्रमुख लक्षण: मैक्रो-ओवैलोसाइट (बड़ी अंडाकार RBC), हाइपरसेगमेंटेड न्यूट्रोफिल (>=6 लोब — सबसे प्रारंभिक संकेत), हॉवेल-जॉली बॉडी और कैबॉट रिंग।",
            highYieldPointsEn = listOf(
                "Hypersegmented neutrophils (>=6 lobes) + Macro-ovalocytes are pathognomonic on PBS for Megaloblastic Anemia.",
                "Vitamin B12 requires Intrinsic Factor (from gastric parietal cells) and is absorbed in the Terminal Ileum.",
                "Methylmalonic Acid (MMA) is elevated ONLY in B12 deficiency; Homocysteine is elevated in BOTH B12 and Folate deficiency.",
                "Giant metamyelocytes and giant band forms in bone marrow are diagnostic hallmarks of megaloblastic hematopoiesis."
            ),
            highYieldPointsHi = listOf(
                "हाइपरसेगमेंटेड न्यूट्रोफिल (>=6 लोब) व मैक्रो-ओवैलोसाइट मेगालोब्लास्टिक एनीमिया की पहचान हैं।",
                "विटामिन B12 का अवशोषण इंट्रिंसिक फैक्टर की मदद से टर्मिनल इलियम में होता है।",
                "MMA केवल विटामिन B12 की कमी में बढ़ता है।"
            ),
            revisionNotesEn = listOf(
                "B12 = Terminal Ileum, 3-5 yr store, High MMA, High Homocysteine, Neurologic SACD.",
                "Folate = Jejunum, 3-4 mo store, Normal MMA, High Homocysteine, No SACD.",
                "Markedly high LDH + Indirect bilirubin + Low retic = Ineffective erythropoiesis."
            ),
            revisionNotesHi = listOf(
                "B12: टर्मिनल इलियम, MMA बढ़ा, न्यूरोलॉजिकल लक्षण।",
                "फोलेट: जेजुनम, MMA सामान्य, गर्भावस्था में आवश्यक।"
            )
        ),

        // CHAPTER 10
        masterChapter(
            id = "heme_10_hemolytic",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes, Hemoglobin & Anemias",
            orderIndex = 10,
            titleEn = "Hemolytic Anemia",
            titleHi = "हीमोलिटिक एनीमिया (रक्त-विघटन एनीमिया)",
            summaryEn = "Hemolytic anemia results from premature destruction of erythrocytes (lifespan <120 days) exceeding bone marrow compensatory capacity. Covers Extravascular hemolysis (reticuloendothelial macrophages in spleen/liver) vs Intravascular hemolysis (inside blood vessels with hemoglobinemia, hemoglobinuria, hemosiderinuria), Intrinsic defects (Hereditary Spherocytosis, G6PD deficiency, Pyruvate Kinase deficiency, PNH) vs Extrinsic causes (AIHA, MAHA/DIC/TTP, Malaria), and laboratory hallmark markers.",
            summaryHi = "RBC का समय से पहले विनाश (<120 दिन) हीमोलिटिक एनीमिया कहलाता है। इसमें एक्स्ट्रावैस्कुलर (प्लीहा/लिवर) बनाम इंट्रावैस्कुलर हीमोलाइसिस (हीमोग्लोबिनुरिया, हीमोसिडेरिनुरिया), आंतरिक दोष (हेरेडिटरी स्फीरोसाइटोसिस, G6PD, PNH) बनाम बाहरी कारण (AIHA, MAHA, मलेरिया) और निदान जांचें शामिल हैं।",
            principleEn = "Premature RBC breakdown releases Hemoglobin -> unconjugated (indirect) bilirubin & LDH rise; free plasma Hb binds Haptoglobin (causing Haptoglobin to DROP sharply); marrow compensates with brisk Reticulocytosis (polychromasia). Direct Antiglobulin Test (DAT/Coombs) separates Immune (DAT+) from Non-Immune (DAT-) hemolysis.",
            principleHi = "RBC टूटने से अप्रत्यक्ष बिलीरुबिन, LDH और रेटिकुलोसाइट्स बढ़ते हैं तथा सीरम हैप्टोग्लोबिन तेजी से घटता है। डायरेक्ट कूम्ब्स टेस्ट (DAT) इम्यून व नॉन-इम्यून हीमोलाइसिस में अंतर करता है।",
            procedureEn = "Laboratory Panel for Hemolytic Anemia:\n1. General hemolysis markers: Elevated Reticulocyte count (RPI >2), Elevated Indirect Bilirubin, High LDH, Decreased/Absent Haptoglobin.\n2. Intravascular markers: Pink plasma (hemoglobinemia), positive urine blood dipstick with NO RBCs on microscopy (hemoglobinuria), Prussian Blue urine sediment (hemosiderinuria).\n3. Etiology-specific tests: DAT/Coombs (AIHA), Osmotic Fragility & EMA binding (HS), G6PD screening (MetHb reduction / Fluorescent spot test), FLAER flow cytometry (PNH).",
            procedureHi = "हीमोलिटिक पैनल: 1. बढ़ा रेटिकुलोसाइट, बढ़ा अप्रत्यक्ष बिलीरुबिन व LDH, कम हैप्टोग्लोबिन -> 2. इंट्रावैस्कुलर: हीमोग्लोबिनुरिया व हीमोसिडेरिनुरिया -> 3. विशेष जांच: DAT (AIHA), ऑस्मोटिक फ्रैजिलिटी (HS), G6PD टेस्ट, FLAER (PNH)।",
            topics = listOf(
                topicNode("heme_10_t1", "Intravascular vs Extravascular Hemolysis", "इंट्रावैस्कुलर बनाम एक्स्ट्रावैस्कुलर हीमोलाइसिस", "Extravascular: spleen/liver macrophages (splenomegaly, gallstones, spherocytes). Intravascular: vessel lumen (G6PD crisis, PNH, ABO mismatch, MAHA -> hemoglobinuria, hemosiderinuria).", "एक्स्ट्रावैस्कुलर (प्लीहा में) बनाम इंट्रावैस्कुलर (रक्त वाहिकाओं में हीमोग्लोबिनुरिया व हीमोसिडेरिनुरिया)।", listOf(
                    "Hemosiderinuria (urine Prussian blue) persists days after intravascular hemolysis" to "हीमोसिडेरिनुरिया इंट्रावैस्कुलर हीमोलाइसिस का विश्वसनीय प्रमाण है",
                    "Haptoglobin drops in hemolysis; severely depleted in intravascular lysis" to "हीमोलाइसिस में हैप्टोग्लोबिन तेजी से घटता है"
                )),
                topicNode("heme_10_t2", "Hereditary Spherocytosis, G6PD & PNH", "हेरेडिटरी स्फीरोसाइटोसिस, G6PD एवं PNH", "HS: Autosomal dominant Spectrin/Ankyrin defect -> High MCHC (>36 g/dL), Increased Osmotic Fragility, EMA binding. G6PD: X-linked recessive, oxidative crisis (primaquine, fava beans), Heinz bodies & Bite cells. PNH: Acquired PIGA mutation lacking CD55/CD59 -> complement lysis.", "HS (उच्च MCHC, ऑस्मोटिक फ्रैजिलिटी), G6PD (X-लिंक्ड, हाइन्ज बॉडी व बाइट सेल), PNH (CD55/CD59 की कमी)।", listOf(
                    "HS is the classic cause of MCHC > 36 g/dL; DAT is NEGATIVE" to "हेरेडिटरी स्फीरोसाइटोसिस में MCHC > 36 g/dL और DAT नेगेटिव होता है",
                    "PNH gold standard diagnosis: Flow cytometry for CD55, CD59 & FLAER" to "PNH की गोल्ड स्टैंडर्ड जांच: CD55/CD59 और FLAER फ्लो साइटोमेट्री"
                )),
                topicNode("heme_10_t3", "Autoimmune (AIHA) & Microangiopathic (MAHA)", "ऑटोइम्यून (AIHA) एवं माइक्रोएंजियोपैथिक (MAHA)", "Warm AIHA (IgG active at 37°C, DAT+ for IgG, spherocytes) vs Cold Agglutinin Disease (IgM active at 4°C, DAT+ for C3d, RBC agglutination). MAHA (DIC, TTP, HUS): Schistocytes + thrombocytopenia.", "वार्म AIHA (IgG, 37°C) बनाम कोल्ड AIHA (IgM, 4°C); MAHA में शिस्टोसाइट्स।", listOf(
                    "Warm AIHA = IgG (37°C) -> extravascular splenic lysis" to "वार्म AIHA में IgG 37°C पर सक्रिय होता है",
                    "Cold AIHA = IgM (4°C) -> RBC clumping causing falsely high MCV/MCHC; warm sample to 37°C" to "कोल्ड AIHA में सैंपल को 37°C पर गर्म करके CBC दोहराएं"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Serum Haptoglobin", "30 - 200 mg/dL", "Decreased/undetectable in hemolysis"),
                ReferenceRangeRow("Serum LDH", "140 - 280 U/L", "Markedly elevated in intravascular hemolysis & TTP"),
                ReferenceRangeRow("Osmotic Fragility (NaCl)", "Begins 0.45% | Complete 0.30%", "Increased (shifts right, lyses >0.50%) in Hereditary Spherocytosis"),
                ReferenceRangeRow("Indirect Bilirubin", "0.2 - 0.8 mg/dL", "Elevated (typically <5 mg/dL in uncomplicated hemolysis)")
            ),
            tableHeaders = listOf("Feature", "Extravascular Hemolysis", "Intravascular Hemolysis"),
            tableRows = listOf(
                ComparisonTableRow("Site of Destruction", "Spleen & Liver macrophages", "Inside blood vessels"),
                ComparisonTableRow("Hemoglobinemia / Hemoglobinuria", "Absent", "Present (Cola/Red urine)"),
                ComparisonTableRow("Hemosiderinuria", "Absent", "Present (Perls' stain of urine sediment)"),
                ComparisonTableRow("Haptoglobin", "Moderately decreased", "Markedly decreased / Absent"),
                ComparisonTableRow("Classic Examples", "HS, Warm AIHA, Thalassemia", "G6PD crisis, PNH, ABO mismatch, MAHA")
            ),
            flowchartSteps = listOf("Anemia + High Reticulocyte Count (Polychromasia)", "Confirm Hemolysis: High Indirect Bilirubin, High LDH, Low Haptoglobin", "Direct Coombs Test (DAT)", "DAT Positive -> Warm AIHA (IgG) or Cold AIHA (IgM/C3d)", "DAT Negative -> Examine PBS (Spherocytes/Bite Cells/Schistocytes)", "Confirmatory Test (EMA/OF, G6PD, FLAER, HPLC)"),
            peripheralSmearEn = "PBS provides immediate etiological clues: Polychromasia (bluish-grey reticulocytes) + nucleated RBCs in all active hemolysis; Spherocytes (HS, Warm AIHA); Bite cells & Blister cells (G6PD crisis); Schistocytes/helmet cells (MAHA/DIC/TTP); RBC agglutination (Cold AIHA).",
            peripheralSmearHi = "सभी हीमोलिटिक एनीमिया में पॉलीक्रोमेसिया दिखती है; स्फीरोसाइट (HS, वार्म AIHA), बाइट व ब्लिस्टर सेल (G6PD), शिस्टोसाइट (DIC/TTP/MAHA), RBC क्लंपिंग (कोल्ड AIHA)।",
            highYieldPointsEn = listOf(
                "Hemolysis laboratory tetrad: High Reticulocyte count, High Indirect Bilirubin, High LDH, Low Haptoglobin.",
                "G6PD deficiency is X-linked recessive; produces Heinz bodies (supravital stain) and Bite/Blister cells on PBS.",
                "Hereditary Spherocytosis shows Increased Osmotic Fragility, elevated MCHC (>36 g/dL), and negative DAT.",
                "PNH is caused by acquired PIGA mutation causing loss of GPI-anchored CD55 (DAF) and CD59 (MIRL)."
            ),
            highYieldPointsHi = listOf(
                "हीमोलाइसिस के 4 स्तंभ: बढ़ा रेटिकुलोसाइट, बढ़ा अप्रत्यक्ष बिलीरुबिन, बढ़ा LDH, घटा हैप्टोग्लोबिन।",
                "G6PD की कमी X-लिंक्ड रिसेसिव है जिसमें हाइन्ज बॉडी और बाइट सेल मिलती हैं।",
                "PNH में CD55 व CD59 की कमी होती है (जांच: FLAER फ्लो साइटोमेट्री)।"
            ),
            revisionNotesEn = listOf(
                "DAT+ = Immune hemolysis (AIHA, HDN, HTR); DAT- = Non-immune (HS, G6PD, PNH, MAHA).",
                "Osmotic Fragility: INCREASED in HS; DECREASED in Thalassemia & IDA (target cells resist lysis).",
                "Wait 2-3 months after acute G6PD crisis to retest G6PD enzyme (reticulocytes have falsely normal enzyme)."
            ),
            revisionNotesHi = listOf(
                "ऑस्मोटिक फ्रैजिलिटी: स्फीरोसाइटोसिस में अधिक; थैलेसीमिया व IDA में कम।",
                "तीव्र G6PD संकट के तुरंत बाद टेस्ट झूठा सामान्य आ सकता है (रेटिकुलोसाइट के कारण)।"
            )
        )
    )
}
