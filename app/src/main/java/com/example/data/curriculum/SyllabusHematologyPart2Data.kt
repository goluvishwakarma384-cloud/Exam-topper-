package com.example.data.curriculum

import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete Master Hematology Syllabus — Part 2 (Chapters 11 to 20):
 * Unit 2 (cont): Hemoglobinopathies (Ch 11)
 * Unit 3: Leukocytes & Hematologic Malignancies (Ch 12-15)
 * Unit 4: Platelets, Hemostasis & Coagulation (Ch 16-20)
 */
object SyllabusHematologyPart2Data {

    val chapters: List<SyllabusChapter> = listOf(
        // CHAPTER 11
        masterChapter(
            id = "heme_11_thalassemia_sickle",
            subjectId = "hematology",
            unitName = "Unit 2: Erythrocytes, Hemoglobin & Anemias",
            orderIndex = 11,
            titleEn = "Thalassemia and Sickle Cell Disease",
            titleHi = "थैलेसीमिया एवं सिकल सेल रोग (हीमोग्लोबिनोपैथी)",
            summaryEn = "Hereditary hemoglobinopathies include quantitative globin synthesis defects (Alpha- and Beta-Thalassemia) and qualitative structural globin mutations (Sickle Cell Disease — HbS, HbC, HbE). Covers beta-thalassemia major (Cooley's anemia), beta-thalassemia minor/trait, alpha-thalassemia (1-4 gene deletions, HbH, Hb Bart's hydrops fetalis), HbS point mutation (beta-6 Glu->Val), screening tests (NESTROFT, Sickling test with 2% Sodium Metabisulfite, Solubility test), and confirmatory Hb Electrophoresis & Cation-Exchange HPLC.",
            summaryHi = "थैलेसीमिया ग्लोबिन श्रृंखला निर्माण की मात्रात्मक कमी है (अल्फा व बीटा थैलेसीमिया), जबकि सिकल सेल रोग (HbS) बीटा-ग्लोबिन के 6वें स्थान पर ग्लूटामिक एसिड के स्थान पर वैलीन आने से होने वाला गुणात्मक दोष है। इसमें NESTROFT, सिकलिंग टेस्ट, सॉल्युबिलिटी टेस्ट, इलेक्ट्रोफोरेसिस और HPLC शामिल हैं।",
            principleEn = "In Sickle Cell Disease, deoxygenated HbS polymerizes into rigid fibers distorting RBCs into crescents (sickle cells), causing vaso-occlusion and chronic hemolysis. In Beta-Thalassemia, reduced beta-chain synthesis leaves excess unmatched alpha chains causing ineffective erythropoiesis, high HbF (major), or elevated HbA2 >3.5% (trait).",
            principleHi = "कम ऑक्सीजन पर HbS पॉलीमराइज होकर RBC को हंसियाकार (सिकल) बना देता है। बीटा-थैलेसीमिया में बीटा श्रृंखला की कमी से HbA2 (>3.5%) या HbF बढ़ जाता है।",
            procedureEn = "1. Sickling Slide Test: Mix 1 drop blood + 1 drop fresh 2% Sodium Metabisulfite on slide, seal coverslip, examine at 40x after 30-60 min for sickle RBCs.\n2. Solubility Test (Sodium Dithionite): HbS is insoluble in phosphate buffer -> turbid (cannot separate AS from SS).\n3. NESTROFT: 0.36% buffered saline for beta-thalassemia trait screening.\n4. Confirmatory: Alkaline (pH 8.6) & Acid (pH 6.2) Hb Electrophoresis or Automated HPLC.",
            procedureHi = "1. सिकलिंग टेस्ट: 1 बूंद रक्त + 1 बूंद ताजा 2% सोडियम मेटाबाइसल्फाइट (30-60 मिनट)। 2. सॉल्युबिलिटी टेस्ट (सोडियम डाइथियोनाइट)। 3. NESTROFT (0.36% सलाइन)। 4. पुष्टिकरण: Hb इलेक्ट्रोफोरेसिस व HPLC।",
            topics = listOf(
                topicNode("heme_11_t1", "Beta-Thalassemia (Minor, Intermedia & Major)", "बीटा-थैलेसीमिया (माइनर एवं मेजर)", "Chr 11 beta-globin gene; Trait (HbA2 >3.5%, Mentzer <13, normal RDW); Major/Cooley's (HbF 70-90%, crew-cut skull, transfusion iron overload).", "क्रोमोसोम 11; ट्रेट में HbA2 >3.5% व मेंट्ज़र <13; मेजर में HbF 70-90%।", listOf(
                    "Mentzer Index (MCV/RBC) < 13 favors Beta-Thalassemia Trait" to "मेंट्ज़र इंडेक्स < 13 बीटा-थैलेसीमिया ट्रेट दर्शाता है",
                    "NESTROFT (0.36% buffered saline) screens beta-thalassemia trait" to "NESTROFT (0.36% सलाइन) थैलेसीमिया ट्रेट की स्क्रीनिंग जांच है"
                )),
                topicNode("heme_11_t2", "Alpha-Thalassemia Syndromes", "अल्फा-थैलेसीमिया सिंड्रोम", "Chr 16 (4 alpha genes): 1 del Silent; 2 del Trait; 3 del HbH (beta-4, golf-ball inclusions); 4 del Hb Bart's (gamma-4, Hydrops fetalis).", "क्रोमोसोम 16 (4 जीन): 3 जीन = HbH (β4), 4 जीन = Hb बार्ट्स (γ4, हाइड्रोप्स फीटैलिस)।", listOf(
                    "HbH (beta-4) forms golf-ball inclusions on Brilliant Cresyl Blue stain" to "HbH रोग में सुप्रावाइटल स्टेन पर 'गोल्फ-बॉल' इन्क्लूजन दिखते हैं",
                    "Hb Bart's (gamma-4) causes fatal hydrops fetalis" to "Hb बार्ट्स से भ्रूण में हाइड्रोप्स फीटैलिस होता है"
                )),
                topicNode("heme_11_t3", "Sickle Cell Disease (HbS) & Electrophoresis", "सिकल सेल रोग एवं Hb इलेक्ट्रोफोरेसिस", "Beta-6 Glu->Val; HbSS (HbS 80-95%, no HbA) vs HbAS (HbA 55-60%, HbS 35-40%). Alkaline migration (Cathode->Anode): C/A2/E -> S/D/G -> F -> A.", "बीटा-6 ग्लूटामिक एसिड -> वैलीन; एल्केलाइन क्रम: C/A2/E -> S/D -> F -> A।", listOf(
                    "Acid citrate agar (pH 6.2) separates HbS from HbD/G and HbC from HbE/A2" to "एसिड अगर (pH 6.2) HbS को HbD से अलग करता है",
                    "Cation-exchange HPLC is gold standard for quantifying HbA2, HbF, HbS" to "HPLC स्वचालित गोल्ड स्टैंडर्ड पुष्टिकरण विधि है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Normal HbA2 (HPLC)", "1.5 - 3.5%", ">3.5% diagnostic of Beta-Thalassemia Trait"),
                ReferenceRangeRow("Beta-Thalassemia Major HbF", "70 - 95%", "HbA absent or markedly reduced"),
                ReferenceRangeRow("Sickle Cell Trait (HbAS)", "HbA 55-60% | HbS 35-40%", "HbA > HbS; usually asymptomatic"),
                ReferenceRangeRow("Sickle Cell Disease (HbSS)", "HbS 80-95% | HbF 5-20% | HbA 0%", "Vaso-occlusive crises & autosplenectomy")
            ),
            tableHeaders = listOf("Condition", "Genetic Defect", "Diagnostic Key on HPLC / PBS"),
            tableRows = listOf(
                ComparisonTableRow("Beta-Thalassemia Trait", "1 mutated beta gene (Chr 11)", "HbA2 >3.5%, Mentzer <13, Normal RDW"),
                ComparisonTableRow("Beta-Thalassemia Major", "2 mutated beta genes (Chr 11)", "HbF >70%, Target cells, NRBCs"),
                ComparisonTableRow("HbH Disease", "3 alpha deletions (Chr 16)", "Beta-4 tetramers, Golf-ball inclusions"),
                ComparisonTableRow("Sickle Cell Disease (HbSS)", "Homozygous beta-6 Glu->Val", "HbS 80-95%, HbA 0%, Sickle cells")
            ),
            flowchartSteps = listOf("Microcytic Anemia or Hemolysis", "Screening: NESTROFT / 2% Na-Metabisulfite Sickling", "PBS: Target Cells, NRBCs, or Sickle Cells", "Confirmatory HPLC / Alkaline & Acid Electrophoresis", "Genetic Counseling & Prenatal Testing"),
            peripheralSmearEn = "Beta-Thalassemia Major: severe microcytic hypochromic RBCs, abundant Target cells, Basophilic stippling, and numerous Nucleated RBCs. Sickle Cell Disease (HbSS): crescentic Sickle cells (drepanocytes), target cells, polychromasia, and Howell-Jolly bodies (autosplenectomy).",
            peripheralSmearHi = "थैलेसीमिया मेजर: टारगेट सेल, बेसोफिलिक स्टिपलिंग व न्यूक्लिएटेड RBC। सिकल सेल रोग: हंसियाकार RBC (ड्रेपैनोसाइट), टारगेट सेल और हॉवेल-जॉली बॉडी।",
            highYieldPointsEn = listOf(
                "HbS results from substitution of Valine for Glutamic acid at position 6 of the Beta-globin chain.",
                "2% Sodium Metabisulfite is used in Sickling test; Sodium Dithionite is used in Solubility test.",
                "Alkaline Electrophoresis (pH 8.6) order from Cathode (-) to Anode (+): C/A2/E -> S/D/G -> F -> A.",
                "HbA2 > 3.5% on HPLC is diagnostic of Beta-Thalassemia Trait."
            ),
            highYieldPointsHi = listOf(
                "HbS में बीटा श्रृंखला के 6वें स्थान पर ग्लूटामिक एसिड के बदले वैलीन होता है।",
                "सिकलिंग टेस्ट में 2% सोडियम मेटाबाइसल्फाइट उपयोग होता है।",
                "बीटा-थैलेसीमिया ट्रेट में HbA2 > 3.5% होता है।"
            ),
            revisionNotesEn = listOf(
                "Alpha genes = Chr 16 (4 genes); Beta genes = Chr 11 (2 genes).",
                "Sickling/Solubility tests cannot differentiate AS trait from SS disease -> always confirm via HPLC."
            ),
            revisionNotesHi = listOf(
                "अल्फा = क्रोमोसोम 16; बीटा = क्रोमोसोम 11।",
                "AS व SS में अंतर HPLC से किया जाता है।"
            )
        ),

        // CHAPTER 12
        masterChapter(
            id = "heme_12_wbc_morphology",
            subjectId = "hematology",
            unitName = "Unit 3: Leukocytes & Hematologic Malignancies",
            orderIndex = 12,
            titleEn = "WBC Morphology and Maturation",
            titleHi = "WBC की आकृति विज्ञान एवं परिपक्वता (ल्यूकोपोएसिस)",
            summaryEn = "Leukocytes mediate innate and adaptive immunity and comprise Granulocytes (Neutrophils, Eosinophils, Basophils) and Agranulocytes (Lymphocytes, Monocytes). Covers Granulopoiesis (Myeloblast -> Promyelocyte -> Myelocyte -> Metamyelocyte -> Band -> Segmented), primary vs secondary granules, Monopoiesis, Lymphopoiesis, and normal differential morphology.",
            summaryHi = "श्वेत रक्त कोशिकाएं (WBC) ग्रैनुलोसाइट (न्यूट्रोफिल, इओसिनोफिल, बेसोफिल) व एग्रैनुलोसाइट (लिम्फोसाइट, मोनोसाइट) में विभाजित होती हैं। इसमें ग्रैनुलोपोएसिस के चरण, प्राथमिक/द्वितीयक कणिकाएं और सामान्य आकृति विज्ञान शामिल हैं।",
            principleEn = "During granulopoiesis (~10-14 days): cell size shrinks, nucleoli disappear, chromatin condenses and segments (2-5 lobes), primary (MPO+) granules appear at Promyelocyte stage, and specific secondary granules appear at Myelocyte stage (last mitotic stage).",
            principleHi = "ग्रैनुलोपोएसिस में प्रोमायलोसाइट स्तर पर प्राथमिक (MPO+) कण और मायलोसाइट (अंतिम विभाजन चरण) पर विशिष्ट द्वितीयक कण बनते हैं।",
            procedureEn = "Differential Leukocyte Count (DLC):\n1. Examine monolayer zone under 100x oil immersion on Leishman/Wright smear.\n2. Track in battlement pattern so larger monocytes/neutrophils at edges are represented.\n3. Classify 100 consecutive WBCs into Neutrophils, Lymphocytes, Monocytes, Eosinophils, Basophils, noting bands/blasts/toxic changes.",
            procedureHi = "लीशमैन स्मीयर पर 100x ऑयल इमर्शन में बैटलमेंट पैटर्न से 100 WBC गिनकर प्रतिशत (DLC) निकालें।",
            topics = listOf(
                topicNode("heme_12_t1", "Granulopoiesis Stages & Granules", "ग्रैनुलोपोएसिस के चरण एवं कणिकाएं", "Myeloblast -> Promyelocyte (primary MPO+ granules) -> Myelocyte (specific granules, last mitosis) -> Metamyelocyte -> Band -> Segmented.", "मायलोब्लास्ट -> प्रोमायलोसाइट -> मायलोसाइट (अंतिम विभाजन) -> मेटामायलोसाइट -> बैंड -> सेगमेंटेड।", listOf(
                    "Myelocyte is the LAST granulocytic stage capable of mitosis" to "मायलोसाइट विभाजन करने वाला अंतिम चरण है",
                    "Primary granules contain Myeloperoxidase (MPO) & Lysozyme" to "प्राथमिक कणिकाओं में MPO व लाइसोजाइम होता है"
                )),
                topicNode("heme_12_t2", "Mature Granulocytes", "परिपक्व ग्रैनुलोसाइट्स", "Neutrophils (40-75%, 2-5 lobes, Barr body drumstick in females), Eosinophils (1-6%, bilobed, orange-red granules), Basophils (0-1%, dark purple granules with histamine/heparin).", "न्यूट्रोफिल (फागोसाइटोसिस), इओसिनोफिल (एलर्जी/परजीवी), बेसोफिल (हिस्टामिन/हेपरिन)।", listOf(
                    "Barr body (drumstick) on neutrophil nucleus indicates female (XX)" to "महिलाओं में न्यूट्रोफिल पर बार बॉडी (ड्रमस्टिक) दिखती है",
                    "Basophil granules contain Histamine & Heparin" to "बेसोफिल कणिकाओं में हिस्टामिन व हेपरिन होता है"
                )),
                topicNode("heme_12_t3", "Monocytes & Lymphocytes", "मोनोसाइट्स एवं लिम्फोसाइट्स", "Monocytes: LARGEST normal WBC in peripheral blood (14-20 um), kidney nucleus, ground-glass cytoplasm with vacuoles. Lymphocytes: small (7-10 um), T (70-80%), B (10-15%), NK (5-10%).", "मोनोसाइट रक्त की सबसे बड़ी सामान्य WBC (14-20 um) है; लिम्फोसाइट (T, B, NK)।", listOf(
                    "Monocyte is the largest mature leukocyte in normal peripheral blood" to "मोनोसाइट सामान्य रक्त की सबसे बड़ी परिपक्व WBC है",
                    "Children <4 yrs normally show physiological Lymphocytosis" to "4 वर्ष से छोटे बच्चों में लिम्फोसाइट्स की संख्या अधिक होती है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Total WBC Count (Adult)", "4,000 - 11,000 /uL", "Newborn: 9,000 - 30,000 /uL"),
                ReferenceRangeRow("Neutrophils (DLC)", "40 - 75% (ANC 2,000-7,500 /uL)", "Bacterial defense & phagocytosis"),
                ReferenceRangeRow("Lymphocytes (DLC)", "20 - 45% (1,000-4,000 /uL)", "Up to 60% in children <4 years"),
                ReferenceRangeRow("Mono / Eos / Baso (DLC)", "Mono 2-8% | Eos 1-6% | Baso 0-1%", "Mnemonic: Never Let Monkeys Eat Bananas")
            ),
            tableHeaders = listOf("WBC Type", "Size & Nucleus", "Cytoplasm & Role"),
            tableRows = listOf(
                ComparisonTableRow("Neutrophil", "12-14 um | 2-5 lobes", "Fine pink-lilac granules | Phagocytosis"),
                ComparisonTableRow("Eosinophil", "12-15 um | Bilobed", "Coarse orange-red granules | Helminths/Allergy"),
                ComparisonTableRow("Basophil", "10-14 um | Obscured", "Coarse blue-black granules | Histamine/Heparin"),
                ComparisonTableRow("Lymphocyte", "7-10 um | Round dense", "Scant sky-blue rim | T/B/NK immunity"),
                ComparisonTableRow("Monocyte", "14-20 um | Kidney-shaped", "Grey-blue ground glass + vacuoles | Macrophage")
            ),
            flowchartSteps = listOf("CFU-GM", "Myeloblast", "Promyelocyte (MPO+ Primary Granules)", "Myelocyte (Specific Granules, Last Mitosis)", "Metamyelocyte -> Band Form", "Mature Segmented Granulocyte"),
            peripheralSmearEn = "Severe bacterial sepsis causes reactive neutrophil changes on PBS: Toxic granulation (coarse dark granules), Dohle bodies (pale blue oval RNA patches), cytoplasmic vacuoles, and Left Shift (increased band/metamyelocytes). Pelger-Huet anomaly shows bilobed 'pince-nez' neutrophils.",
            peripheralSmearHi = "गंभीर जीवाणु संक्रमण में न्यूट्रोफिल में टॉक्सिक ग्रैनुलेशन, डोले बॉडी, वैक्यूल और लेफ्ट शिफ्ट दिखती है।",
            highYieldPointsEn = listOf(
                "Normal DLC frequency mnemonic: 'Never Let Monkeys Eat Bananas' (N > L > M > E > B).",
                "Monocyte (14-20 um) is the LARGEST normal cell in peripheral blood.",
                "Myelocyte is the last mitotic stage and first stage with specific secondary granules.",
                "Toxic granulation + Dohle bodies + vacuolation indicate severe bacterial sepsis."
            ),
            highYieldPointsHi = listOf(
                "सामान्य WBC क्रम: न्यूट्रोफिल > लिम्फोसाइट > मोनोसाइट > इओसिनोफिल > बेसोफिल।",
                "मोनोसाइट सामान्य रक्त की सबसे बड़ी कोशिका है।",
                "टॉक्सिक ग्रैनुलेशन व डोले बॉडी गंभीर जीवाणु संक्रमण दर्शाते हैं।"
            ),
            revisionNotesEn = listOf(
                "Primary granules = Promyelocyte; Secondary specific granules = Myelocyte.",
                "Left Shift = immature bands (infection); Right Shift = hypersegmented neutrophils (B12/Folate)."
            ),
            revisionNotesHi = listOf(
                "लेफ्ट शिफ्ट = बैंड वृद्धि (संक्रमण); राइट शिफ्ट = हाइपरसेगमेंटेड न्यूट्रोफिल (B12/फोलेट)।"
            )
        ),

        // CHAPTER 13
        masterChapter(
            id = "heme_13_leukocytosis_leukopenia",
            subjectId = "hematology",
            unitName = "Unit 3: Leukocytes & Hematologic Malignancies",
            orderIndex = 13,
            titleEn = "Leukocytosis and Leukopenia",
            titleHi = "ल्यूकोसाइटोसिस एवं ल्यूकोपीनिया (WBC संख्या विकार)",
            summaryEn = "Leukocytosis (WBC >11,000/uL) and Leukopenia (WBC <4,000/uL) reflect reactive responses or marrow pathology. Covers Neutrophilia, Neutropenia/Agranulocytosis (ANC <500/uL), Lymphocytosis (Infectious mononucleosis Downey cells), Monocytosis, Eosinophilia, Basophilia, NRBC WBC correction formula, and differentiating Leukemoid Reaction from CML via LAP/NAP score.",
            summaryHi = "WBC >11,000/uL को ल्यूकोसाइटोसिस और <4,000/uL को ल्यूकोपीनिया कहते हैं। इसमें न्यूट्रोफीलिया, एग्रैनुलोसाइटोसिस (ANC <500/uL), डाउनी सेल, NRBC संशोधित WBC सूत्र और ल्यूकेमॉइड रिएक्शन बनाम CML (LAP स्कोर) शामिल हैं।",
            principleEn = "Always evaluate ABSOLUTE counts (Total WBC x % / 100). Leukocyte Alkaline Phosphatase (LAP/NAP) score distinguishes Leukemoid Reaction (HIGH >100) from CML (VERY LOW <20).",
            principleHi = "हमेशा एब्सोल्यूट काउंट (कुल WBC x % / 100) देखें। ल्यूकेमॉइड रिएक्शन में LAP स्कोर उच्च (>100) व CML में बहुत कम (<20) होता है।",
            procedureEn = "1. If >5 NRBCs/100 WBCs on PBS, correct WBC: Corrected WBC = Uncorrected WBC x 100 / (100 + NRBCs per 100 WBCs).\n2. Compute ANC = Total WBC x (% Segs + % Bands) / 100.\n3. Score 100 neutrophils (0-4 each, max 400) for LAP/NAP cytochemistry.",
            procedureHi = "1. >5 NRBC/100 WBC पर संशोधित WBC = (WBC x 100)/(100 + NRBC)। 2. ANC की गणना। 3. 100 न्यूट्रोफिल पर LAP स्कोर (0-400)।",
            topics = listOf(
                topicNode("heme_13_t1", "Lineage-Specific Leukocytosis", "विशिष्ट WBC वृद्धि के कारण", "Neutrophilia (pyogenic bacteria, steroids, stress), Lymphocytosis (viruses, EBV, pertussis, TB, CLL), Monocytosis (TB, malaria, SBE), Eosinophilia (helminths, asthma), Basophilia (CML, PV).", "न्यूट्रोफीलिया (जीवाणु/स्टेरॉयड), लिम्फोसाइटोसिस (वायरस/EBV/TB/CLL), मोनोसाइटोसिस (TB/मलेरिया), बेसोफीलिया (CML)।", listOf(
                    "EBV Infectious Mononucleosis: Downey reactive T-lymphocytes + Paul-Bunnell positive" to "EBV संक्रमण में डाउनी सेल (एटिपिकल लिम्फोसाइट) दिखते हैं",
                    "Corticosteroids cause neutrophilia via demargination" to "स्टेरॉयड डीमार्जिनेशन से न्यूट्रोफीलिया करते हैं"
                )),
                topicNode("heme_13_t2", "Leukemoid Reaction vs CML", "ल्यूकेमॉइड रिएक्शन बनाम CML", "Leukemoid reaction: reactive WBC >50,000/uL with toxic granulation, HIGH LAP (>100), no basophilia, BCR-ABL negative.", "ल्यूकेमॉइड रिएक्शन (WBC >50,000): उच्च LAP स्कोर, टॉक्सिक ग्रैनुलेशन, BCR-ABL नेगेटिव।", listOf(
                    "Normal LAP score: 40-100; Leukemoid >100; CML <20" to "सामान्य LAP 40-100; ल्यूकेमॉइड >100; CML <20",
                    "NRBCs falsely raise automated WBC -> apply Corrected WBC formula" to "NRBC के कारण WBC गलत बढ़ा आता है"
                )),
                topicNode("heme_13_t3", "Leukopenia, Neutropenia & Agranulocytosis", "ल्यूकोपीनिया एवं एग्रैनुलोसाइटोसिस", "Mild neutropenia (ANC 1000-1500), Moderate (500-1000), Severe / Agranulocytosis (<500/uL). Causes: Typhoid, Dengue, Viral infections, Chemotherapy, Drugs (clozapine, carbimazole), Aplastic anemia.", "गंभीर न्यूट्रोपीनिया (ANC <500/uL); कारण: टाइफाइड, डेंगू, कीमोथेरेपी, एप्लास्टिक एनीमिया।", listOf(
                    "Typhoid fever & Dengue classically show Leukopenia" to "टाइफाइड व डेंगू में क्लासिक रूप से ल्यूकोपीनिया होता है",
                    "ANC < 500/uL carries critical sepsis risk" to "ANC < 500/uL में गंभीर संक्रमण का खतरा होता है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Absolute Neutrophil Count (ANC)", "2,000 - 7,500 /uL", "<1,500 Neutropenia; <500 Agranulocytosis"),
                ReferenceRangeRow("LAP / NAP Score", "40 - 100 (scale 0-400)", ">100 Leukemoid / PV; <20 CML & PNH"),
                ReferenceRangeRow("Leukocytosis / Leukopenia", "> 11,000 /uL | < 4,000 /uL", "Leukemoid reaction typically >50,000 /uL")
            ),
            tableHeaders = listOf("Feature", "Leukemoid Reaction", "CML"),
            tableRows = listOf(
                ComparisonTableRow("LAP / NAP Score", "HIGH (>100)", "VERY LOW (<20)"),
                ComparisonTableRow("Toxic Granulation / Dohle", "Present", "Absent"),
                ComparisonTableRow("Basophilia", "Absent", "Prominent"),
                ComparisonTableRow("Philadelphia t(9;22)", "Negative", "Positive (BCR-ABL1)")
            ),
            flowchartSteps = listOf("Abnormal WBC Count", "Verify PBS for NRBCs (Correct WBC) & Clumping", "Compute ANC / ALC / AEC", "WBC >50,000 -> Check Toxic Changes, Basophils & LAP", "ANC <500 -> Critical Neutropenia Alert"),
            peripheralSmearEn = "Infectious mononucleosis shows large atypical lymphocytes (Downey cells) scalloping around RBCs. Leukemoid reaction exhibits toxic granulation & Dohle bodies without basophilia.",
            peripheralSmearHi = "EBV में बड़े डाउनी सेल दिखते हैं। ल्यूकेमॉइड रिएक्शन में टॉक्सिक ग्रैनुलेशन व डोले बॉडी बिना बेसोफीलिया के दिखती हैं।",
            highYieldPointsEn = listOf(
                "Corrected WBC = Uncorrected WBC x 100 / (100 + NRBCs per 100 WBCs).",
                "LAP score is HIGH in Leukemoid Reaction & Polycythemia Vera, and LOW in CML & PNH.",
                "Agranulocytosis = Absolute Neutrophil Count (ANC) < 500 /uL.",
                "Typhoid and Dengue fever classically cause Leukopenia."
            ),
            highYieldPointsHi = listOf(
                "संशोधित WBC = (WBC x 100) / (100 + NRBC)।",
                "LAP स्कोर ल्यूकेमॉइड में उच्च और CML में बहुत कम होता है।",
                "ANC < 500/uL = एग्रैनुलोसाइटोसिस।"
            ),
            revisionNotesEn = listOf(
                "ANC = Total WBC x (% Segs + % Bands) / 100.",
                "High LAP: Leukemoid, PV, Pregnancy; Low LAP: CML, PNH."
            ),
            revisionNotesHi = listOf(
                "उच्च LAP: ल्यूकेमॉइड, PV; निम्न LAP: CML, PNH।"
            )
        ),

        // CHAPTER 14
        masterChapter(
            id = "heme_14_leukemia",
            subjectId = "hematology",
            unitName = "Unit 3: Leukocytes & Hematologic Malignancies",
            orderIndex = 14,
            titleEn = "Leukemia: AML, ALL, CML and CLL",
            titleHi = "ल्यूकेमिया: AML, ALL, CML एवं CLL (रक्त कैंसर)",
            summaryEn = "Clonal neoplastic proliferations of marrow hematopoietic cells: AML (adults, Auer rods, MPO+, SBB+, CD13/CD33; APL M3 t(15;17) DIC), ALL (children, TdT+, Block PAS+, CD10/CD19), CML (t(9;22) Philadelphia chromosome BCR-ABL1, myelocyte peak, basophilia, low LAP), and CLL (elderly, smudge/basket cells, CD5+/CD19+/CD23+).",
            summaryHi = "ल्यूकेमिया अस्थि मज्जा का क्लोनल कैंसर है: AML (वयस्क, ऑअर रॉड्स, MPO+), ALL (बच्चे, TdT+, PAS+), CML (फिलाडेल्फिया t(9;22), बेसोफीलिया, कम LAP) और CLL (बुजुर्ग, स्मज सेल, CD5+/CD19+/CD23+)।",
            principleEn = "WHO defines Acute Leukemia as >=20% blasts in blood or bone marrow. Cytochemistry (MPO, SBB, PAS, NSE), Flow Cytometry, and Cytogenetics/FISH establish lineage and prognosis.",
            principleHi = "WHO के अनुसार >=20% ब्लास्ट एक्यूट ल्यूकेमिया है। साइटोकेमिस्ट्री (MPO, SBB, PAS), फ्लो साइटोमेट्री व साइटोजेनेटिक्स से निदान होता है।",
            procedureEn = "1. CBC + PBS for blasts, Auer rods, hiatus leukemicus, basophilia, or smudge cells.\n2. Bone marrow aspiration/biopsy confirming >=20% blasts.\n3. Cytochemistry: MPO/SBB+ (AML), Block PAS+ (ALL), NSE fluoride-sensitive (AML M4/M5).\n4. Flow cytometry & Cytogenetics (t(9;22), t(15;17)).",
            procedureHi = "1. CBC व स्मीयर -> 2. बोन मैरो (>=20% ब्लास्ट) -> 3. साइटोकेमिस्ट्री (MPO/SBB/PAS) -> 4. फ्लो साइटोमेट्री व साइटोजेनेटिक्स।",
            topics = listOf(
                topicNode("heme_14_t1", "Acute Myeloid Leukemia (AML) & APL (M3)", "एक्यूट मायलॉइड ल्यूकेमिया (AML)", "Adults; Myeloblasts with Auer rods, MPO+, SBB+, CD13+/CD33+/CD117+. APL (M3): t(15;17) PML-RARA, Faggot cells, DIC, ATRA therapy.", "वयस्क; ऑअर रॉड्स, MPO+, SBB+; AML-M3 में t(15;17), फैगट सेल व DIC।", listOf(
                    "Auer rods confirm Myeloblasts (AML) — NEVER seen in ALL" to "ऑअर रॉड्स केवल AML में दिखते हैं, ALL में नहीं",
                    "APL (M3) has t(15;17) PML-RARA treated with ATRA" to "AML-M3 में t(15;17) और ATRA उपचार होता है"
                )),
                topicNode("heme_14_t2", "Acute Lymphoblastic Leukemia (ALL)", "एक्यूट लिम्फोब्लास्टिक ल्यूकेमिया (ALL)", "Commonest childhood cancer (2-5 yrs); Lymphoblasts MPO-, SBB-, Block PAS+, TdT+, CD10 (CALLA)/CD19 (B-ALL).", "बच्चों में प्रमुख; MPO नेगेटिव, ब्लॉक PAS+, TdT+, CD10/CD19।", listOf(
                    "TdT is positive in >90% of ALL cases" to "TdT लगभग 90% ALL में पॉजिटिव होता है",
                    "FAB L3 (Burkitt-like) shows deep blue vacuolated lymphoblasts" to "FAB L3 में गहरे नीले वैक्यूल वाले ब्लास्ट दिखते हैं"
                )),
                topicNode("heme_14_t3", "CML & CLL (Chronic Leukemias)", "क्रॉनिक ल्यूकेमिया (CML एवं CLL)", "CML: t(9;22) Philadelphia BCR-ABL1 (Imatinib), massive splenomegaly, myelocyte peak, basophilia, low LAP. CLL: >5,000/uL clonal B-cells, elderly, smudge cells, CD5+/CD19+/CD23+.", "CML: t(9;22), बेसोफीलिया, कम LAP, इमैटिनिब। CLL: बुजुर्ग, स्मज सेल, CD5+/CD19+/CD23+।", listOf(
                    "CML phases: Chronic (<10% blasts) -> Accelerated -> Blast Crisis (>=20%)" to "CML के 3 चरण: क्रॉनिक -> एक्सीलरेटेड -> ब्लास्ट क्राइसिस",
                    "Smudge (basket) cells are fragile CLL lymphocytes crushed on smear" to "CLL में नाजुक लिम्फोसाइट्स से स्मज सेल बनती हैं"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Acute Leukemia Blast Cutoff", ">= 20% blasts (WHO)", "FAB historical cutoff was >=30%"),
                ReferenceRangeRow("CLL Clonal B-Cell Cutoff", ">= 5,000 /uL for >=3 months", "CD5+, CD19+, CD23+"),
                ReferenceRangeRow("CML Chronic Phase Blasts", "< 10% blasts (WBC often >1,00,000)", "LAP score <20; BCR-ABL1+")
            ),
            tableHeaders = listOf("Feature", "AML / ALL (Acute)", "CML / CLL (Chronic)"),
            tableRows = listOf(
                ComparisonTableRow("Peak Age", "AML: Adults | ALL: Children", "CML: Middle-aged | CLL: Elderly"),
                ComparisonTableRow("PBS Hallmark", "AML: Auer rods | ALL: Small blasts", "CML: Myelocyte bulge + Baso | CLL: Smudge cells"),
                ComparisonTableRow("Cytochemistry", "AML: MPO+/SBB+ | ALL: Block PAS+", "CML: Low LAP | CLL: Mature lymphoid"),
                ComparisonTableRow("Key Marker / Gene", "APL: t(15;17) | ALL: TdT+", "CML: t(9;22) | CLL: CD5+/19+/23+")
            ),
            flowchartSteps = listOf("Marked Leukocytosis / Cytopenias", "PBS: Blasts (>=20%) vs Mature Spectrum", "Bone Marrow Biopsy", "Cytochemistry (MPO, SBB, PAS, LAP)", "Flow Cytometry & Cytogenetics (t(9;22), t(15;17))"),
            peripheralSmearEn = "AML: Myeloblasts with pink needle-like Auer rods (Faggot cells in M3). ALL: Scant cytoplasm lymphoblasts, NO Auer rods. CML: All myeloid stages with myelocyte/neutrophil peaks + basophilia. CLL: Small 'soccer-ball' mature lymphocytes + abundant Smudge (Basket) cells.",
            peripheralSmearHi = "AML: ऑअर रॉड्स; ALL: बिना ऑअर रॉड लिम्फोब्लास्ट; CML: सभी मायलॉइड चरण + बेसोफीलिया; CLL: छोटे लिम्फोसाइट + स्मज सेल।",
            highYieldPointsEn = listOf(
                "WHO defines Acute Leukemia as >= 20% blasts in blood or bone marrow.",
                "Auer rods & MPO+ confirm AML; Block PAS+ & TdT+ confirm ALL.",
                "Philadelphia chromosome t(9;22) creates BCR-ABL1 fusion gene in >95% of CML.",
                "Smudge (Basket) cells + CD5+/CD19+/CD23+ are diagnostic hallmarks of CLL."
            ),
            highYieldPointsHi = listOf(
                "WHO मानक: >=20% ब्लास्ट = एक्यूट ल्यूकेमिया।",
                "ऑअर रॉड्स/MPO+ = AML; TdT+/PAS+ = ALL।",
                "t(9;22) फिलाडेल्फिया = CML; स्मज सेल = CLL।"
            ),
            revisionNotesEn = listOf(
                "AML = MPO+, Auer rods, CD13/33; APL (M3) = t(15;17), DIC, ATRA.",
                "ALL = Children, TdT+, CD10/19, PAS+; CML = t(9;22), Low LAP; CLL = Smudge cells."
            ),
            revisionNotesHi = listOf(
                "AML: ऑअर रॉड्स/MPO+; ALL: बच्चे/TdT+; CML: t(9;22); CLL: स्मज सेल।"
            )
        ),

        // CHAPTER 15
        masterChapter(
            id = "heme_15_lymphoma_myeloma",
            subjectId = "hematology",
            unitName = "Unit 3: Leukocytes & Hematologic Malignancies",
            orderIndex = 15,
            titleEn = "Lymphoma and Multiple Myeloma",
            titleHi = "लिम्फोमा एवं मल्टीपल मायलोमा",
            summaryEn = "Solid lymphoid tumors: Hodgkin Lymphoma (Reed-Sternberg 'owl-eye' cells, CD15+/CD30+, contiguous nodal spread) vs Non-Hodgkin Lymphoma (DLBCL, Follicular t(14;18), Burkitt t(8;14) 'starry sky'). Multiple Myeloma is clonal bone marrow plasma cell neoplasia producing M-protein (IgG/IgA), Bence-Jones light chains in urine, CRAB features, Rouleaux formation, and ESR >100 mm/hr.",
            summaryHi = "हॉजकिन लिम्फोमा (रीड-स्टर्नबर्ग 'आउल-आई' सेल, CD15+/CD30+) बनाम नॉन-हॉजकिन लिम्फोमा (फॉलिकुलर t(14;18), बर्किट t(8;14) 'स्टारी स्काई')। मल्टीपल मायलोमा प्लाज्मा सेल कैंसर है जिसमें M-स्पाइक, बेंस-जोन्स प्रोटीन, रूलॉक्स और ESR >100 मिलते हैं।",
            principleEn = "Monoclonal immunoglobulin (M-protein) in Multiple Myeloma neutralizes RBC negative surface charge (zeta potential), producing coin-stack Rouleaux formation and sky-high ESR (>100 mm/hr).",
            principleHi = "मायलोमा का M-प्रोटीन RBC पर जम कर सिक्कों की ढेरी जैसा रूलॉक्स फॉर्मेशन और अत्यधिक ESR (>100 mm/hr) उत्पन्न करता है।",
            procedureEn = "1. Multiple Myeloma: PBS (Rouleaux), ESR (>100), SPEP (sharp gamma M-spike), Immunofixation, Urine Bence-Jones heat test (precipitates 40-60°C, redissolves 100°C, reappears on cooling), Bone marrow (>=10% clonal plasma cells).\n2. Lymphoma: Excisional lymph node biopsy + IHC (HL: CD15+, CD30+; NHL: CD20+).",
            procedureHi = "मायलोमा: रूलॉक्स, ESR >100, SPEP M-स्पाइक, मूत्र बेंस-जोन्स हीट टेस्ट (40-60°C अवक्षेप, 100°C घुलता है) व बोन मैरो (>=10% प्लाज्मा सेल)। लिम्फोमा: लिम्फ नोड बायोप्सी + IHC।",
            topics = listOf(
                topicNode("heme_15_t1", "Hodgkin Lymphoma (HL)", "हॉजकिन लिम्फोमा", "Reed-Sternberg binucleated 'owl-eye' cells (CD15+, CD30+, CD45-), painless cervical nodes, Pel-Ebstein fever; Nodular Sclerosis most common subtype.", "रीड-स्टर्नबर्ग कोशिकाएं (CD15+/CD30+), नोडुलर स्क्लेरोसिस सबसे सामान्य प्रकार।", listOf(
                    "Classic RS cells are CD15+, CD30+, PAX5+ and CD45 negative" to "क्लासिक RS सेल CD15+ और CD30+ होती हैं",
                    "Lymphocyte-Predominant HL shows 'popcorn cells' (CD20+)" to "लिम्फोसाइट-प्रीडॉमिनेन्ट HL में 'पॉपकॉर्न सेल' दिखती हैं"
                )),
                topicNode("heme_15_t2", "Non-Hodgkin Lymphoma (NHL)", "नॉन-हॉजकिन लिम्फोमा", "85% B-cell; DLBCL (most common), Follicular t(14;18) BCL-2, Mantle cell t(11;14) Cyclin D1, Burkitt t(8;14) c-MYC ('Starry-sky').", "DLBCL, फॉलिकुलर t(14;18), मेंटल सेल t(11;14), बर्किट t(8;14) 'स्टारी स्काई'।", listOf(
                    "Burkitt lymphoma: EBV-linked, t(8;14), 'Starry-sky' macrophages" to "बर्किट लिम्फोमा में t(8;14) और 'स्टारी-स्काई' पैटर्न दिखता है",
                    "Excisional lymph node biopsy is gold standard for Lymphoma" to "लिम्फोमा निदान हेतु पूर्ण लिम्फ नोड बायोप्सी गोल्ड स्टैंडर्ड है"
                )),
                topicNode("heme_15_t3", "Multiple Myeloma & Bence-Jones Protein", "मल्टीपल मायलोमा एवं बेंस-जोन्स प्रोटीन", "CRAB (HyperCalcemia, Renal failure, Anemia, punched-out Bone lesions); IgG > IgA; M-spike; Bence-Jones kappa/lambda light chains; Mott/Flame cells; reversed A:G ratio.", "CRAB मानदंड, M-स्पाइक, बेंस-जोन्स प्रोटीन, पंच्ड-आउट बोन लीजन, मॉट सेल।", listOf(
                    "Bence-Jones light chains precipitate at 40-60°C & dissolve at 100°C (missed by routine dipstick!)" to "बेंस-जोन्स प्रोटीन 40-60°C पर जमता व 100°C पर घुलता है (डिपस्टिक से छूटता है)",
                    "Serum Alkaline Phosphatase (ALP) is classically NORMAL in myeloma lytic lesions" to "मायलोमा में एल्केलाइन फॉस्फेटेज (ALP) सामान्य रहता है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Marrow Plasma Cells", "< 5% (Normal)", ">= 10% clonal plasma cells in Myeloma"),
                ReferenceRangeRow("Serum M-Protein Spike", "Absent (0 g/dL)", ">= 3.0 g/dL + CRAB = Multiple Myeloma"),
                ReferenceRangeRow("ESR in Myeloma", "Typically > 100 mm/1st hr", "Due to intense Rouleaux formation")
            ),
            tableHeaders = listOf("Feature", "Hodgkin Lymphoma", "Multiple Myeloma"),
            tableRows = listOf(
                ComparisonTableRow("Hallmark Cell", "Reed-Sternberg ('Owl-Eye')", "Clonal Plasma cell (Clock-face, Mott/Russell)"),
                ComparisonTableRow("Markers / Protein", "CD15+, CD30+ (CD45-)", "CD38+, CD138+, M-spike (IgG/IgA)"),
                ComparisonTableRow("Key Test", "Excisional Lymph Node Biopsy", "Marrow >=10%, SPEP, Bence-Jones urine"),
                ComparisonTableRow("PBS / Imaging", "Eosinophilia; Mediastinal mass", "Rouleaux + ESR >100; Punched-out skull")
            ),
            flowchartSteps = listOf("Elderly + Bone Pain + Anemia + ESR >100", "PBS: Prominent Rouleaux + Bluish Background", "SPEP & Immunofixation -> M-Spike", "Urine Bence-Jones Heat Test & Serum FLC", "Bone Marrow (>=10% Plasma Cells) + CRAB Check"),
            peripheralSmearEn = "Multiple Myeloma PBS shows striking coin-stack Rouleaux formation on a bluish proteinaceous background; bone marrow shows eccentric plasma cells with clock-face chromatin, Russell bodies (Mott/grape cells), and Dutcher bodies.",
            peripheralSmearHi = "मायलोमा स्मीयर में रूलॉक्स फॉर्मेशन व नीली पृष्ठभूमि और मज्जा में क्लॉक-फेस क्रोमैटिन वाली प्लाज्मा कोशिकाएं व मॉट सेल दिखती हैं।",
            highYieldPointsEn = listOf(
                "Reed-Sternberg ('Owl-eye') giant cells (CD15+, CD30+) are diagnostic of Classic Hodgkin Lymphoma.",
                "Bence-Jones proteins precipitate at 40-60°C and redissolve at 100°C; routine albumin dipsticks MISS them.",
                "Multiple Myeloma CRAB: HyperCalcemia, Renal failure, Anemia, punched-out Bone lesions (Normal ALP).",
                "Burkitt Lymphoma = t(8;14) c-MYC with 'Starry-sky' histology."
            ),
            highYieldPointsHi = listOf(
                "रीड-स्टर्नबर्ग (CD15+, CD30+) हॉजकिन लिम्फोमा की पहचान हैं।",
                "बेंस-जोन्स प्रोटीन 40-60°C पर जमता व 100°C पर घुलता है।",
                "मल्टीपल मायलोमा: रूलॉक्स, ESR >100, M-स्पाइक और CRAB।"
            ),
            revisionNotesEn = listOf(
                "HL = Reed-Sternberg (CD15/30); Burkitt = t(8;14) Starry-sky; Follicular = t(14;18).",
                "Myeloma = >=10% plasma cells + M-spike + Rouleaux + Bence-Jones + Reversed A:G ratio."
            ),
            revisionNotesHi = listOf(
                "मायलोमा में A:G अनुपात उलट जाता है और डिपस्टिक बेंस-जोन्स नहीं पकड़ता।"
            )
        ),

        // CHAPTER 16
        masterChapter(
            id = "heme_16_platelets",
            subjectId = "hematology",
            unitName = "Unit 4: Platelets, Hemostasis & Coagulation",
            orderIndex = 16,
            titleEn = "Platelets: Formation, Structure and Functions",
            titleHi = "प्लेटलेट्स: निर्माण, संरचना एवं कार्य (थ्रॉम्बोपोएसिस)",
            summaryEn = "Platelets (2-4 um anucleate fragments) bud from bone marrow Megakaryocytes under Thrombopoietin (TPO) control with a 7-10 day lifespan. Covers endomitosis, surface receptors (GP Ib adhesion via vWF; GP IIb/IIIa aggregation via Fibrinogen), alpha & dense granules, primary hemostasis, and 1% Ammonium Oxalate manual counting.",
            summaryHi = "प्लेटलेट्स (2-4 um) अस्थि मज्जा के मेगाकैरियोसाइट्स से TPO के नियंत्रण में बनते हैं (जीवनकाल 7-10 दिन)। इसमें एंडोमाइटोसिस, GP Ib (vWF), GP IIb/IIIa (फाइब्रिनोजेन), अल्फा/डेंस कणिकाएं और 1% अमोनियम ऑक्सालेट काउंटिंग विधि शामिल हैं।",
            principleEn = "Platelets adhere to exposed collagen via GP Ib + vWF, activate and secrete ADP/TxA2/Ca2+, and aggregate via Fibrinogen bridging GP IIb/IIIa receptors to form the primary hemostatic plug.",
            principleHi = "प्लेटलेट्स GP Ib व vWF से चिपकते हैं (Adhesion) और फाइब्रिनोजेन व GP IIb/IIIa द्वारा आपस में जुड़कर (Aggregation) प्लेटलेट प्लग बनाते हैं।",
            procedureEn = "Manual Platelet Count (1% Ammonium Oxalate):\n1. Dilute EDTA blood 1:20 or 1:100 in 1% Ammonium Oxalate (lyses RBCs completely).\n2. Charge Neubauer chamber, incubate 15 min in moist Petri dish.\n3. Count central large square under 40x.\n4. PBS Check: Avg platelets per 100x oil field x 15,000-20,000 /uL.",
            procedureHi = "1% अमोनियम ऑक्सालेट (RBC घोलता है) में तनु रक्त को न्यूबॉयर चैंबर में 15 मिनट नम पेट्री डिश में रखकर 40x पर गिनें। स्मीयर अनुमान = प्रति 100x फील्ड प्लेटलेट x 15,000-20,000।",
            topics = listOf(
                topicNode("heme_16_t1", "Megakaryopoiesis & TPO", "मेगाकैरियोपोएसिस एवं TPO", "Megakaryocyte (50-100 um, largest marrow cell, polyploid via endomitosis); 1 megakaryocyte yields ~1,000-4,000 platelets; 1/3 stored in spleen.", "मेगाकैरियोसाइट अस्थि मज्जा की सबसे बड़ी कोशिका (50-100 um) है; 1/3 प्लेटलेट्स प्लीहा में संचित।", listOf(
                    "Platelet lifespan = 7-10 days" to "प्लेटलेट्स का जीवनकाल 7-10 दिन होता है",
                    "Thrombopoietin (TPO) is made primarily in the Liver" to "थ्रॉम्बोपोएटिन (TPO) मुख्यतः लिवर में बनता है"
                )),
                topicNode("heme_16_t2", "Receptors & Granules", "रिसेप्टर्स एवं कणिकाएं", "GP Ib (adhesion — Bernard-Soulier giant platelets), GP IIb/IIIa (aggregation — Glanzmann), Alpha granules (vWF, PF4, Fibrinogen, PDGF), Dense granules (ADP, ATP, Ca2+, Serotonin).", "GP Ib (बर्नार्ड-सोलियर), GP IIb/IIIa (ग्लैंजमैन), अल्फा व डेंस कणिकाएं।", listOf(
                    "Platelet Factor 3 (PF3) supplies phospholipid surface for coagulation" to "PF3 कोआगुलेशन के लिए फॉस्फोलिपिड सतह देता है",
                    "Aspirin irreversibly blocks COX-1 -> inhibits TxA2 synthesis" to "एस्पिरिन COX-1 को रोककर TxA2 निर्माण बंद करता है"
                )),
                topicNode("heme_16_t3", "Counting Methods & MPV", "काउंटिंग विधियां एवं MPV", "1% Ammonium Oxalate (ICSH reference), Rees-Ecker fluid, Automated impedance/optical counts, MPV (7.5-11.5 fL).", "1% अमोनियम ऑक्सालेट, रीस-एकर द्रव, ऑटो-एनालाइजर और MPV।", listOf(
                    "Normal 100x OIF has 7-20 platelets (~1 per 10-20 RBCs)" to "सामान्य 100x फील्ड में 7-20 प्लेटलेट्स दिखती हैं",
                    "High MPV indicates young active platelets (e.g., ITP)" to "ITP में युवा बड़ी प्लेटलेट्स से MPV बढ़ जाता है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Platelet Count", "1,50,000 - 4,50,000 /uL", "150 - 450 x 10^9/L"),
                ReferenceRangeRow("Platelet Lifespan", "7 - 10 days", "1/3 pooled in spleen"),
                ReferenceRangeRow("Mean Platelet Volume (MPV)", "7.5 - 11.5 fL", "High in ITP & Bernard-Soulier; Low in Wiskott-Aldrich")
            ),
            tableHeaders = listOf("Platelet Structure", "Key Ligand / Content", "Disorder if Defective"),
            tableRows = listOf(
                ComparisonTableRow("GP Ib-IX-V", "vWF (Adhesion)", "Bernard-Soulier Syndrome (Giant platelets)"),
                ComparisonTableRow("GP IIb/IIIa", "Fibrinogen (Aggregation)", "Glanzmann Thrombasthenia"),
                ComparisonTableRow("Alpha Granules", "vWF, PF4, Fibrinogen, PDGF", "Gray Platelet Syndrome"),
                ComparisonTableRow("Dense Granules", "ADP, ATP, Ca2+, Serotonin", "Storage Pool Deficiency")
            ),
            flowchartSteps = listOf("Endothelial Injury", "Adhesion (Collagen -> vWF -> GP Ib)", "Activation & Shape Change", "Granule Secretion (ADP, TxA2, Ca2+)", "Aggregation (Fibrinogen + GP IIb/IIIa)", "Primary Hemostatic Plug"),
            peripheralSmearEn = "Normal platelets are 2-4 um pale-blue fragments with purple granules (7-20 per 100x OIF). Always scan feathered edge for EDTA platelet clumps or satellitism. Giant platelets (>RBC size) suggest ITP or Bernard-Soulier syndrome.",
            peripheralSmearHi = "सामान्य प्लेटलेट्स 2-4 um (7-20 प्रति 100x फील्ड) दिखती हैं। कम काउंट पर स्मीयर किनारे EDTA क्लंपिंग या विशाल प्लेटलेट्स जांचें।",
            highYieldPointsEn = listOf(
                "GP Ib = Adhesion (Bernard-Soulier, giant platelets); GP IIb/IIIa = Aggregation (Glanzmann).",
                "1% Ammonium Oxalate is the preferred manual platelet diluting fluid.",
                "Megakaryocyte is the largest bone marrow cell (50-100 um) maturing by Endomitosis.",
                "PBS platelet estimate = Average platelets per 100x oil field x 15,000-20,000 /uL."
            ),
            highYieldPointsHi = listOf(
                "GP Ib = अधिशोषण (बर्नार्ड-सोलियर); GP IIb/IIIa = एग्रीगेशन (ग्लैंजमैन)।",
                "मैनुअल काउंट हेतु 1% अमोनियम ऑक्सालेट सर्वोत्तम है।",
                "प्लेटलेट्स का जीवनकाल 7-10 दिन होता है।"
            ),
            revisionNotesEn = listOf(
                "Bernard-Soulier = Big platelets, Ristocetin fails; Glanzmann = Normal size, ADP/Collagen fail.",
                "1/3 of platelets are sequestered in spleen -> Splenectomy causes thrombocytosis."
            ),
            revisionNotesHi = listOf(
                "बर्नार्ड-सोलियर = बड़ी प्लेटलेट्स; ग्लैंजमैन = GP IIb/IIIa दोष।"
            )
        ),

        // CHAPTER 17
        masterChapter(
            id = "heme_17_thrombocytopenia_cytosis",
            subjectId = "hematology",
            unitName = "Unit 4: Platelets, Hemostasis & Coagulation",
            orderIndex = 17,
            titleEn = "Thrombocytopenia and Thrombocytosis",
            titleHi = "थ्रॉम्बोसाइटोपीनिया एवं थ्रॉम्बोसाइटोसिस",
            summaryEn = "Thrombocytopenia (<1,50,000/uL) causes mucocutaneous bleeding (petechiae, purpura, epistaxis) due to decreased marrow production, increased destruction (ITP, Dengue, TTP/HUS, DIC, HIT), splenic sequestration, or EDTA pseudothrombocytopenia. Thrombocytosis (>4,50,000/uL) divides into Reactive (IDA, infection, post-splenectomy) vs Primary Essential Thrombocythemia (JAK2 V617F / CALR).",
            summaryHi = "प्लेटलेट्स <1,50,000/uL को थ्रॉम्बोसाइटोपीनिया (डेंगू, ITP, DIC, TTP) और >4,50,000/uL को थ्रॉम्बोसाइटोसिस (रिएक्टिव — IDA/संक्रमण बनाम एसेंशियल थ्रॉम्बोसाइथेमिया JAK2+) कहते हैं।",
            principleEn = "Always rule out EDTA-induced Pseudothrombocytopenia before reporting low platelets by checking PBS feathered edge for clumps/satellitism and recollecting in Light Blue 3.2% Citrate tube (multiply count by 1.1).",
            principleHi = "कम प्लेटलेट रिपोर्ट से पहले स्मीयर पर EDTA क्लंपिंग जांचें; क्लंप होने पर सिट्रेट ट्यूब में दोबारा जांच कर 1.1 से गुणा करें।",
            procedureEn = "1. Check EDTA tube for micro-clots & inspect PBS feathered edge.\n2. If clumps/satellitism present -> redraw in 3.2% Na-Citrate -> Citrate Platelet Count x 1.1.\n3. Assess MPV, giant platelets (ITP), schistocytes (TTP/DIC), blasts (Leukemia).\n4. For persistent thrombocytosis (>450k): test Ferritin, CRP/ESR, then JAK2 V617F / CALR.",
            procedureHi = "1. ट्यूब व स्मीयर पर क्लंप जांचें। 2. क्लंप होने पर सिट्रेट ट्यूब x 1.1। 3. ITP में बड़े प्लेटलेट्स; TTP/DIC में शिस्टोसाइट्स। 4. थ्रॉम्बोसाइटोसिस में फेरिटिन, CRP व JAK2 जांचें।",
            topics = listOf(
                topicNode("heme_17_t1", "Causes & Thresholds of Thrombocytopenia", "थ्रॉम्बोसाइटोपीनिया के कारण एवं स्तर", "ITP (anti-GP IIb/IIIa IgG, normal PT/APTT, high MPV), Dengue, TTP (ADAMTS13 <10%), DIC, HIT (anti-PF4 thrombosis), Aplastic anemia. Spontaneous bleeding <20,000/uL.", "ITP (बढ़ा MPV, सामान्य PT/APTT), डेंगू, TTP, DIC, HIT; <20,000 पर स्वतः रक्तस्राव खतरा।", listOf(
                    "HIT causes thrombocytopenia with paradoxical arterial/venous THROMBOSIS" to "HIT में प्लेटलेट्स घटने के साथ थक्का (थ्रॉम्बोसिस) बनता है",
                    "TTP shows Schistocytes + Thrombocytopenia with NORMAL PT/APTT" to "TTP में शिस्टोसाइट्स के साथ PT/APTT सामान्य रहते हैं"
                )),
                topicNode("heme_17_t2", "EDTA Pseudothrombocytopenia & Dengue", "EDTA स्यूडोथ्रॉम्बोसाइटोपीनिया एवं डेंगू", "EDTA exposes GP IIb/IIIa -> in vitro clumping -> redraw in 3.2% Citrate (x1.1). Dengue: thrombocytopenia + leukopenia + rising Hematocrit (plasma leakage).", "EDTA क्लंपिंग का समाधान सिट्रेट ट्यूब (x1.1) है। डेंगू में कम प्लेटलेट + कम WBC + बढ़ा PCV।", listOf(
                    "Citrate dilution correction factor = 1.1" to "सिट्रेट ट्यूब में 1.1 से गुणा किया जाता है",
                    "Rising Hematocrit (>20%) + falling platelets warns of Dengue Hemorrhagic Fever" to "बढ़ता PCV और घटते प्लेटलेट्स डेंगू के चेतावनी संकेत हैं"
                )),
                topicNode("heme_17_t3", "Reactive vs Essential Thrombocythemia", "रिएक्टिव बनाम प्राइमरी थ्रॉम्बोसाइटोसिस", "Reactive (>80%): IDA, infection, inflammation, post-splenectomy. Essential Thrombocythemia (ET): clonal MPN, platelets >450k-1000k, JAK2 V617F (~55%), CALR, MPL.", "रिएक्टिव (IDA, संक्रमण, स्प्लीनेक्टॉमी) बनाम एसेंशियल थ्रॉम्बोसाइथेमिया (JAK2+)।", listOf(
                    "IDA is a top benign cause of reactive thrombocytosis" to "आयरन की कमी रिएक्टिव थ्रॉम्बोसाइटोसिस का सामान्य कारण है",
                    "Extreme thrombocytosis (>1 million) can cause acquired vWD bleeding" to ">10 लाख प्लेटलेट्स में एक्वायर्ड vWD से रक्तस्राव हो सकता है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Mild / Moderate Thrombocytopenia", "50,000 - 1,50,000 /uL", "Surgical risk <50,000 /uL"),
                ReferenceRangeRow("Critical Thrombocytopenia", "< 20,000 /uL (<10k Critical)", "High spontaneous CNS/GI bleed risk"),
                ReferenceRangeRow("Thrombocytosis Cutoff", "> 4,50,000 /uL", "Rule out IDA & inflammation first")
            ),
            tableHeaders = listOf("Disorder", "Platelets & PBS", "PT / APTT & Distinguishing Clue"),
            tableRows = listOf(
                ComparisonTableRow("ITP", "Low; Giant platelets (High MPV)", "PT/APTT Normal; Increased marrow megakaryocytes"),
                ComparisonTableRow("TTP / HUS", "Low; Schistocytes", "PT/APTT Normal; ADAMTS13 <10%"),
                ComparisonTableRow("DIC", "Low; Schistocytes", "PT & APTT Prolonged; High D-Dimer; Low Fibrinogen"),
                ComparisonTableRow("EDTA Artifact", "Falsely low; Clumps/Satellitism", "Normal in 3.2% Citrate (x1.1)")
            ),
            flowchartSteps = listOf("Low Platelet Flag (<1,50,000/uL)", "Check Tube Clots & PBS Feathered Edge", "Clumps Seen -> Redraw 3.2% Citrate (x1.1)", "True Low -> Assess Schistocytes, Giant Plts, Blasts", "Order PT, APTT, D-Dimer, Dengue Panel", "Critical Alert if <20,000 /uL"),
            peripheralSmearEn = "PBS confirms true vs pseudo thrombocytopenia: Clumps/satellitism = EDTA artifact; Giant platelets = ITP; Schistocytes = TTP/DIC; Plasmacytoid lymphocytes = Dengue; Huge platelet sheets = Essential Thrombocythemia.",
            peripheralSmearHi = "क्लंप (EDTA आर्टिफैक्ट), विशाल प्लेटलेट्स (ITP), शिस्टोसाइट्स (TTP/DIC), प्लाज्मासाइटॉइड लिम्फोसाइट (डेंगू)।",
            highYieldPointsEn = listOf(
                "EDTA pseudothrombocytopenia is corrected by redrawing in 3.2% Sodium Citrate and multiplying platelet count by 1.1.",
                "ITP shows prolonged Bleeding Time with NORMAL PT and APTT.",
                "TTP (ADAMTS13 deficiency) shows MAHA schistocytes & thrombocytopenia with NORMAL PT/APTT.",
                "JAK2 V617F is positive in ~55% of Essential Thrombocythemia."
            ),
            highYieldPointsHi = listOf(
                "EDTA स्यूडोथ्रॉम्बोसाइटोपीनिया में सिट्रेट ट्यूब x 1.1 करें।",
                "ITP व TTP में PT और APTT सामान्य रहते हैं।"
            ),
            revisionNotesEn = listOf(
                "Dengue triad: Thrombocytopenia + Leukopenia + Hemoconcentration (rising PCV).",
                "Always check PBS feathered edge before calling a critical low platelet count."
            ),
            revisionNotesHi = listOf(
                "डेंगू त्रय: कम प्लेटलेट्स + कम WBC + बढ़ा PCV।"
            )
        ),

        // CHAPTER 18
        masterChapter(
            id = "heme_18_hemostasis",
            subjectId = "hematology",
            unitName = "Unit 4: Platelets, Hemostasis & Coagulation",
            orderIndex = 18,
            titleEn = "Hemostasis and Coagulation",
            titleHi = "हेमोस्टैसिस एवं रक्त स्कंदन (कोआगुलेशन)",
            summaryEn = "Four coordinated phases arresting bleeding while preserving vascular patency: Vasoconstriction, Primary Hemostasis (platelet plug), Secondary Hemostasis (fibrin mesh), and Fibrinolysis (plasmin) balanced by natural anticoagulants (Antithrombin III, Protein C, Protein S, TFPI). Covers Bleeding Time (Ivy & Duke), Clotting Time (Lee & White), Hess Tourniquet test, and Clot Retraction.",
            summaryHi = "हेमोस्टैसिस के 4 चरण: वाहिका संकुचन, प्राथमिक हेमोस्टैसिस (प्लेटलेट प्लग), द्वितीयक हेमोस्टैसिस (फाइब्रिन थक्का) व फाइब्रिनोलाइसिस (प्लाज्मिन)। इसमें BT (आइवी/ड्यूक), CT (ली-व्हाइट), हेस टेस्ट व प्राकृतिक एंटीकोआगुलेंट (AT-III, प्रोटीन C/S) शामिल हैं।",
            principleEn = "Bleeding Time tests Primary Hemostasis (vessels + platelets); Clotting Time tests overall Secondary Hemostasis; Plasmin cleaves cross-linked fibrin into D-Dimers and FDPs.",
            principleHi = "BT प्राथमिक हेमोस्टैसिस व CT द्वितीयक हेमोस्टैसिस जांचता है। प्लाज्मिन फाइब्रिन थक्के को घोलता है।",
            procedureEn = "1. Ivy BT (Preferred): 40 mmHg cuff on upper arm, forearm puncture, blot every 30 sec (Normal 2-7 min); Duke method earlobe (1-3 min).\n2. Lee & White CT: 3 glass tubes (1 mL each) at 37°C, tilt every 30 sec (Normal 5-11 min).\n3. Hess Test: BP cuff midway SBP/DBP x 5 min -> >10-20 petechiae/2.5 cm circle = positive.",
            procedureHi = "आइवी BT (40 mmHg, सामान्य 2-7 मिनट), ड्यूक BT (1-3 मिनट), ली-व्हाइट CT (37°C, 3 ग्लास ट्यूब, 5-11 मिनट), हेस टूर्निकेट टेस्ट।",
            topics = listOf(
                topicNode("heme_18_t1", "Four Stages of Hemostasis", "हेमोस्टैसिस के चार चरण", "Vasoconstriction -> Primary platelet plug -> Secondary fibrin clot -> Fibrinolysis. Healthy endothelium secretes PGI2, NO, Thrombomodulin.", "वाहिका संकुचन -> प्लेटलेट प्लग -> फाइब्रिन थक्का -> फाइब्रिनोलाइसिस।", listOf(
                    "PGI2 (Prostacyclin) & Nitric Oxide inhibit platelet aggregation in intact vessels" to "स्वस्थ वाहिका में PGI2 व NO प्लेटलेट जमने से रोकते हैं",
                    "Clot retraction requires functional platelets & fibrinogen" to "क्लॉट रिट्रैक्शन हेतु सक्रिय प्लेटलेट्स आवश्यक हैं"
                )),
                topicNode("heme_18_t2", "Natural Anticoagulants & Fibrinolysis", "प्राकृतिक एंटीकोआगुलेंट एवं फाइब्रिनोलाइसिस", "Antithrombin III (inhibits IIa, Xa; activated by Heparin), Protein C & S (Vitamin K-dependent; degrade Va & VIIIa), t-PA -> Plasmin -> D-Dimer.", "AT-III, प्रोटीन C व S (विटामिन K निर्भर, Va/VIIIa को रोकते हैं), प्लाज्मिन।", listOf(
                    "Factor V Leiden resists Activated Protein C -> commonest inherited thrombophilia" to "फैक्टर V लीडेन सबसे सामान्य वंशानुगत थ्रॉम्बोफीलिया है",
                    "D-Dimer arises ONLY from cross-linked fibrin breakdown" to "D-डाइमर केवल क्रॉस-लिंक्ड फाइब्रिन के टूटने से बनता है"
                )),
                topicNode("heme_18_t3", "Primary vs Secondary Bleeding Disorders", "प्राथमिक बनाम द्वितीयक रक्तस्राव विकार", "Primary (Platelets/vWF): Petechiae, purpura, epistaxis, prolonged BT. Secondary (Factors): Hemarthrosis, deep hematomas, prolonged PT/APTT. vWD prolongs BOTH BT & APTT!", "प्राथमिक = पेटिकी/बढ़ा BT; द्वितीयक = जोड़ों में रक्तस्राव/बढ़ा PT-APTT; vWD में BT व APTT दोनों बढ़े।", listOf(
                    "vWF mediates platelet adhesion AND stabilizes Factor VIII in plasma" to "vWF प्लेटलेट चिपकने व फैक्टर VIII को स्थिर रखने दोनों का काम करता है",
                    "Ivy method is preferred over Duke method for Bleeding Time" to "आइवी BT विधि ड्यूक विधि से बेहतर है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Ivy Bleeding Time", "2 - 7 minutes", "40 mmHg cuff; preferred standardized method"),
                ReferenceRangeRow("Duke Bleeding Time", "1 - 3 minutes", "Earlobe/finger prick"),
                ReferenceRangeRow("Lee & White Clotting Time", "5 - 11 minutes (37°C)", "Insensitive for mild factor defects")
            ),
            tableHeaders = listOf("Feature", "Primary Hemostasis Defect", "Secondary Hemostasis Defect"),
            tableRows = listOf(
                ComparisonTableRow("Component", "Vessels, Platelets, vWF", "Coagulation Factors"),
                ComparisonTableRow("Bleed Site", "Skin/Mucosa (Petechiae, Purpura)", "Deep (Hemarthrosis, Hematoma)"),
                ComparisonTableRow("Lab Pattern", "Prolonged BT, Low/Dysfunctional Plts", "Prolonged PT / APTT / TT")
            ),
            flowchartSteps = listOf("Vessel Injury", "Vasoconstriction", "Primary Hemostasis (Platelet Plug -> BT)", "Secondary Hemostasis (Fibrin -> PT/APTT)", "Clot Retraction", "Fibrinolysis (Plasmin -> D-Dimer)"),
            peripheralSmearEn = "PBS correlates hemostasis abnormalities: thrombocytopenia explains prolonged BT; schistocytes + thrombocytopenia point to DIC; normal platelets + normal PBS suggest isolated factor deficiency.",
            peripheralSmearHi = "कम प्लेटलेट्स बढ़े BT की और शिस्टोसाइट्स + कम प्लेटलेट्स DIC की पुष्टि करते हैं।",
            highYieldPointsEn = listOf(
                "Ivy BT (40 mmHg, 2-7 min) is more reliable than Duke BT (1-3 min).",
                "Protein C and S are Vitamin K-dependent natural anticoagulants inactivating Va & VIIIa.",
                "von Willebrand Disease (vWD) prolongs BOTH Bleeding Time and APTT.",
                "D-Dimer comes ONLY from Factor XIIIa cross-linked fibrin."
            ),
            highYieldPointsHi = listOf(
                "आइवी BT (2-7 मिनट) ड्यूक BT (1-3 मिनट) से बेहतर है।",
                "प्रोटीन C व S विटामिन K निर्भर प्राकृतिक एंटीकोआगुलेंट हैं।",
                "vWD में BT और APTT दोनों बढ़े होते हैं।"
            ),
            revisionNotesEn = listOf(
                "BT↑ only = Platelet defect; APTT↑ only = Hemophilia A/B; Both BT↑ & APTT↑ = vWD."
            ),
            revisionNotesHi = listOf(
                "केवल BT↑ = प्लेटलेट; केवल APTT↑ = हीमोफीलिया; दोनों↑ = vWD।"
            )
        ),

        // CHAPTER 19
        masterChapter(
            id = "heme_19_coagulation_pathways",
            subjectId = "hematology",
            unitName = "Unit 4: Platelets, Hemostasis & Coagulation",
            orderIndex = 19,
            titleEn = "Coagulation Pathways and Coagulation Factors",
            titleHi = "रक्त स्कंदन मार्ग एवं क्लॉटिंग फैक्टर्स",
            summaryEn = "Thirteen numbered clotting factors (Factor VI does not exist) organized into Intrinsic (XII, XI, IX, VIII -> APTT), Extrinsic (Tissue Factor III + VII -> PT), and Common Pathways (X, V, II, I, XIII). Covers Vitamin K-dependent factors (II, VII, IX, X), labile factors (V, VIII), shortest half-life (Factor VII), Hemophilia A/B/C, Factor XII (no bleeding), and Factor XIII (5M Urea clot solubility).",
            summaryHi = "13 क्लॉटिंग फैक्टर (VI अनुपस्थित): इंट्रिंसिक (XII, XI, IX, VIII — APTT), एक्सट्रिंसिक (III + VII — PT), कॉमन (X, V, II, I, XIII)। इसमें विटामिन K निर्भर (II, VII, IX, X), लेबाइल (V, VIII), हीमोफीलिया A/B/C और फैक्टर XIII (5M यूरिया टेस्ट) शामिल हैं।",
            principleEn = "Almost all factors are synthesized in the Liver; Vitamin K gamma-carboxylates Factors II, VII, IX, X (+ Protein C/S) for Ca2+ binding. Factor XIIIa cross-links soluble fibrin into an insoluble stable clot.",
            principleHi = "अधिकांश फैक्टर लिवर में बनते हैं। विटामिन K फैक्टर II, VII, IX, X का गामा-कार्बोक्सिलेशन करता है। फैक्टर XIII फाइब्रिन को स्थिर करता है।",
            procedureEn = "1. Isolated PT↑ -> Factor VII.\n2. Isolated APTT↑ -> Factor VIII, IX, XI, XII, or Lupus Anticoagulant.\n3. 1:1 Mixing Study (Patient PPP + Normal Pooled Plasma): Corrects = Factor Deficiency; Fails to correct = Inhibitor.\n4. Factor XIII Screening: 5M Urea Clot Solubility Test (dissolves <24 h in FXIII deficiency).",
            procedureHi = "1. केवल PT↑ = फैक्टर VII। 2. केवल APTT↑ = VIII, IX, XI, XII। 3. 1:1 मिक्सिंग स्टडी: सुधरे = कमी; न सुधरे = इन्हिबिटर। 4. फैक्टर XIII: 5M यूरिया क्लॉट सॉल्युबिलिटी टेस्ट।",
            topics = listOf(
                topicNode("heme_19_t1", "All 13 Clotting Factors & Groups", "सभी 13 क्लॉटिंग फैक्टर्स", "I Fibrinogen, II Prothrombin, III Tissue Factor, IV Ca2+, V Labile, (VI absent), VII Stable, VIII Hemophilia A, IX Christmas (B), X Stuart-Prower, XI PTA (C), XII Hageman, XIII Fibrin-Stabilizing.", "फैक्टर I से XIII (VI अनुपस्थित); विटामिन K (II, VII, IX, X), लेबाइल (V, VIII)।", listOf(
                    "Factor VII has SHORTEST half-life (4-6 h) -> PT rises FIRST" to "फैक्टर VII की अर्ध-आयु सबसे कम (4-6 घंटे) होती है",
                    "Factors V & VIII are Labile Factors (degrade in stored bank blood)" to "फैक्टर V व VIII संग्रहित रक्त में जल्दी नष्ट होते हैं"
                )),
                topicNode("heme_19_t2", "Intrinsic, Extrinsic & Common Pathways", "इंट्रिंसिक, एक्सट्रिंसिक एवं कॉमन मार्ग", "Intrinsic (12->11->9+8->10, APTT); Extrinsic (3+7->10, PT); Common (10+5->Prothrombin II->Thrombin IIa->Fibrinogen I->Fibrin->XIIIa).", "इंट्रिंसिक (APTT): 12,11,9,8; एक्सट्रिंसिक (PT): 3,7; कॉमन: 10,5,2,1।", listOf(
                    "Tenase (IXa+VIIIa+Ca2+PF3) activates Factor X" to "टेनेज कॉम्प्लेक्स फैक्टर X को सक्रिय करता है",
                    "Prothrombinase (Xa+Va+Ca2+PF3) converts Prothrombin -> Thrombin" to "प्रोथ्रॉम्बिनेज प्रोथ्रॉम्बिन को थ्रॉम्बिन में बदलता है"
                )),
                topicNode("heme_19_t3", "Hemophilia A/B/C, Factor XII & Factor XIII", "हीमोफीलिया एवं विशेष फैक्टर कमी", "Hemophilia A (VIII, X-linked), B (IX, X-linked), C (XI, AR). Factor XII deficiency prolongs APTT with NO bleeding. Factor XIII deficiency has NORMAL PT & APTT (diagnosed by 5M Urea test).", "हीमोफीलिया A (VIII), B (IX), C (XI); फैक्टर XII में रक्तस्राव नहीं; फैक्टर XIII में PT/APTT सामान्य।", listOf(
                    "Factor XII deficiency causes extreme APTT prolongation with ZERO bleeding" to "फैक्टर XII की कमी में रक्तस्राव नहीं होता",
                    "Factor XIII deficiency: NORMAL PT/APTT/TT -> positive 5M Urea Clot Solubility test" to "फैक्टर XIII की जांच 5M यूरिया क्लॉट सॉल्युबिलिटी टेस्ट से होती है"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Factor I (Fibrinogen)", "200 - 400 mg/dL", "Highest plasma concentration of clotting factors"),
                ReferenceRangeRow("Factor VIII / IX Activity", "50 - 150%", "<1% Severe | 1-5% Moderate | 5-40% Mild Hemophilia"),
                ReferenceRangeRow("5M Urea Clot Solubility", "Insoluble > 24 hours", "Dissolves <24 h in Factor XIII deficiency")
            ),
            tableHeaders = listOf("Pathway", "Factors", "Test & Clinical Note"),
            tableRows = listOf(
                ComparisonTableRow("Intrinsic", "XII, XI, IX, VIII", "APTT | Hemophilia A/B, UFH Heparin"),
                ComparisonTableRow("Extrinsic", "III (TF) + VII", "PT/INR | Warfarin, early Liver disease"),
                ComparisonTableRow("Common", "X, V, II, I", "Both PT & APTT | DIC, severe Liver failure"),
                ComparisonTableRow("Cross-Linking", "Factor XIII", "5M Urea test | PT & APTT Normal")
            ),
            flowchartSteps = listOf("Intrinsic (XII->XI->IX+VIII) | Extrinsic (III+VII)", "Factor X Activation", "Prothrombinase (Xa+Va+Ca2+PF3)", "Prothrombin (II) -> Thrombin (IIa)", "Fibrinogen (I) -> Soluble Fibrin", "Factor XIIIa -> Stable Cross-Linked Fibrin"),
            peripheralSmearEn = "In isolated coagulation factor deficiencies (Hemophilia A, B, C, Factor VII, Factor XIII), PBS and platelet count are completely NORMAL — distinguishing them from DIC/TTP.",
            peripheralSmearHi = "हीमोफीलिया और एकल फैक्टर कमी में स्मीयर व प्लेटलेट काउंट बिल्कुल सामान्य रहते हैं।",
            highYieldPointsEn = listOf(
                "Vitamin K-dependent clotting factors = II, VII, IX, X ('1972') + Protein C & S.",
                "Factor VI does NOT exist; Factor IV = Ca2+; Factor IX = Christmas; Factor XII = Hageman.",
                "Factor VII has shortest half-life (4-6 h); Factors V & VIII are Labile factors.",
                "Factor XIII deficiency has NORMAL PT/APTT -> diagnosed by 5M Urea Clot Solubility."
            ),
            highYieldPointsHi = listOf(
                "विटामिन K निर्भर फैक्टर: II, VII, IX, X (ट्रिक: 1972) + प्रोटीन C, S।",
                "फैक्टर VI मौजूद नहीं है; फैक्टर XIII की जांच 5M यूरिया टेस्ट से होती है।"
            ),
            revisionNotesEn = listOf(
                "Intrinsic = 12,11,9,8 (APTT); Extrinsic = 3,7 (PT); Common = 10,5,2,1 (Both).",
                "Hemophilia A = VIII (X-linked); Hemophilia B = IX (X-linked)."
            ),
            revisionNotesHi = listOf(
                "हीमोफीलिया A = फैक्टर VIII; हीमोफीलिया B = फैक्टर IX।"
            )
        ),

        // CHAPTER 20
        masterChapter(
            id = "heme_20_pt_inr_aptt_ddimer",
            subjectId = "hematology",
            unitName = "Unit 4: Platelets, Hemostasis & Coagulation",
            orderIndex = 20,
            titleEn = "PT, INR, APTT, TT and D-Dimer",
            titleHi = "PT, INR, APTT, TT एवं D-डाइमर जांचें",
            summaryEn = "Core coagulation assays on 3.2% Na-Citrate (1:9) Platelet-Poor Plasma (PPP): PT & INR (Warfarin monitoring, Extrinsic+Common), APTT (Unfractionated Heparin monitoring, Intrinsic+Common), Thrombin Time (TT — fibrinogen conversion), Fibrinogen (Clauss), and D-Dimer (fibrinolysis, DVT/PE exclusion, DIC).",
            summaryHi = "3.2% सोडियम सिट्रेट (1:9) PPP पर प्रमुख कोआगुलेशन जांचें: PT व INR (वॉरफेरिन निगरानी), APTT (हेपरिन निगरानी), TT (फाइब्रिनोजेन), और D-डाइमर (DVT/PE व DIC)।",
            principleEn = "PT adds Tissue Thromboplastin + CaCl2 at 37°C; INR = (Patient PT / MNPT)^ISI. APTT adds phospholipid + contact activator (kaolin/silica/ellagic acid) + CaCl2. TT adds exogenous Thrombin. D-Dimer measures cross-linked fibrin fragments via latex immunoturbidimetry.",
            principleHi = "INR = (रोगी PT / सामान्य PT)^ISI। APTT में फॉस्फोलिपिड + काओलिन/सिलिका + CaCl2 मिलाते हैं। D-डाइमर क्रॉस-लिंक्ड फाइब्रिन के टुकड़े मापता है।",
            procedureEn = "1. Fill Light Blue 3.2% Na-Citrate tube to EXACT 9:1 mark (adjust citrate if Hct >55%).\n2. Centrifuge 1500g x 15 min -> Platelet-Poor Plasma (<10,000 platelets/uL).\n3. Run PT/INR, APTT, TT, D-Dimer at 37°C within 4 h (keep at room temp; NEVER refrigerate whole blood -> cold activates Factor VII!).",
            procedureHi = "3.2% सिट्रेट ट्यूब (सटीक 9:1) को 15 मिनट सेंट्रीफ्यूज कर PPP निकालें और 37°C पर 4 घंटे के भीतर जांच करें। सैंपल को फ्रिज में न रखें।",
            topics = listOf(
                topicNode("heme_20_t1", "PT & INR Standardization", "PT एवं INR मानकीकरण", "Extrinsic + Common pathways; INR = (Patient PT / MNPT)^ISI; Warfarin therapeutic INR 2.0-3.0 (mechanical valves 2.5-3.5).", "INR = (रोगी PT / MNPT)^ISI; वॉरफेरिन लक्ष्य 2.0-3.0 (मैकेनिकल वाल्व 2.5-3.5)।", listOf(
                    "Warfarin is monitored by PT/INR" to "वॉरफेरिन की निगरानी PT/INR से होती है",
                    "Refrigeration causes cold activation of Factor VII (falsely short PT)" to "ठंड से फैक्टर VII सक्रिय होकर PT को गलत कम कर देता है"
                )),
                topicNode("heme_20_t2", "APTT & Thrombin Time (TT)", "APTT एवं थ्रॉम्बिन टाइम (TT)", "APTT monitors Unfractionated Heparin (1.5-2.5x control). LMWH monitored by Anti-Xa. TT prolonged by Heparin, low/abnormal Fibrinogen, FDPs (Reptilase time stays normal in Heparin!).", "APTT से UFH हेपरिन की निगरानी; LMWH की एंटी-Xa से। हेपरिन में TT बढ़ा पर रेप्टिलेज टाइम सामान्य रहता है।", listOf(
                    "Heparin prolongs APTT & TT while Reptilase Time remains NORMAL" to "हेपरिन में रेप्टिलेज टाइम सामान्य रहता है",
                    "Underfilled citrate tube (excess citrate) FALSELY PROLONGS PT & APTT" to "कम भरी सिट्रेट ट्यूब से PT व APTT गलत बढ़ जाते हैं"
                )),
                topicNode("heme_20_t3", "D-Dimer & DIC Panel", "D-डाइमर एवं DIC पैनल", "D-Dimer has high Negative Predictive Value (<0.5 ug/mL FEU rules out DVT/PE). DIC: PT↑, APTT↑, TT↑, D-Dimer↑↑, Fibrinogen↓, Platelets↓.", "सामान्य D-डाइमर (<0.5) DVT/PE को बाहर करता है। DIC में PT/APTT/D-डाइमर उच्च व प्लेटलेट्स/फाइब्रिनोजेन कम होते हैं।", listOf(
                    "D-Dimer rises in DVT, PE, DIC, sepsis, trauma, pregnancy & malignancy" to "D-डाइमर DVT, PE, DIC, सेप्सिस और गर्भावस्था में बढ़ता है",
                    "Lupus Anticoagulant prolongs APTT in vitro yet causes THROMBOSIS in vivo" to "ल्यूपस एंटीकोआगुलेंट में APTT बढ़ता है पर शरीर में थक्के बनते हैं"
                ))
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Prothrombin Time (PT)", "11 - 14 seconds", "Report with Control & INR"),
                ReferenceRangeRow("INR", "Normal 0.8-1.2 | Warfarin 2.0-3.0", "Mechanical valve 2.5-3.5 | Critical >5.0"),
                ReferenceRangeRow("APTT", "25 - 35 seconds", "UFH target 1.5-2.5x baseline"),
                ReferenceRangeRow("TT & D-Dimer", "TT: 14-19 sec | D-Dimer: <0.5 ug/mL FEU", "Fibrinogen: 200-400 mg/dL")
            ),
            tableHeaders = listOf("Condition / Drug", "PT / INR", "APTT & Key Clue"),
            tableRows = listOf(
                ComparisonTableRow("Warfarin / Vit K Def.", "PROLONGED", "Normal/mild ↑; Monitor INR"),
                ComparisonTableRow("UFH Heparin", "Normal/mild ↑", "PROLONGED + TT↑; Reptilase Normal"),
                ComparisonTableRow("Hemophilia A / B", "Normal", "PROLONGED; Corrects on 1:1 mixing"),
                ComparisonTableRow("Acute DIC", "PROLONGED", "APTT↑, TT↑, D-Dimer↑↑, Fibrinogen↓, Plts↓")
            ),
            flowchartSteps = listOf("3.2% Citrate Tube (Exact 9:1 Fill)", "Centrifuge -> Platelet-Poor Plasma", "Run PT/INR, APTT, TT, D-Dimer at 37°C", "Prolonged -> 1:1 Mixing Study", "Critical INR (>5.0) Alert"),
            peripheralSmearEn = "Simultaneous PT↑, APTT↑, and D-Dimer↑↑ warrant immediate PBS review for Schistocytes and Thrombocytopenia to confirm Acute DIC.",
            peripheralSmearHi = "PT, APTT और D-डाइमर एक साथ बढ़े होने पर स्मीयर पर शिस्टोसाइट्स व कम प्लेटलेट्स देख DIC की पुष्टि करें।",
            highYieldPointsEn = listOf(
                "INR = (Patient PT / MNPT)^ISI monitors Warfarin; APTT monitors Unfractionated Heparin.",
                "Exact 9:1 blood:3.2% citrate ratio is mandatory; underfilling or Hct >55% falsely prolongs PT/APTT.",
                "D-Dimer has high Negative Predictive Value to exclude DVT/PE and is markedly elevated in DIC."
            ),
            highYieldPointsHi = listOf(
                "INR वॉरफेरिन के लिए और APTT अनफ्रैक्शनेटेड हेपरिन के लिए है।",
                "कम भरी सिट्रेट ट्यूब या Hct >55% से PT/APTT गलत रूप से बढ़ जाते हैं।"
            ),
            revisionNotesEn = listOf(
                "Light Blue tube (3.2% Citrate 1:9) -> PPP (<10k platelets) -> Run <4 h at room temp.",
                "DIC: PT↑, APTT↑, TT↑, D-Dimer↑↑, Platelets↓, Fibrinogen↓."
            ),
            revisionNotesHi = listOf(
                "DIC: PT↑, APTT↑, TT↑, D-डाइमर↑↑, प्लेटलेट्स↓, फाइब्रिनोजेन↓।"
            )
        )
    )
}
