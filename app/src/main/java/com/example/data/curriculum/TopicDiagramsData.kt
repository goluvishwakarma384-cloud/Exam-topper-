package com.example.data.curriculum

import com.example.R
import com.example.data.model.DiagramItem
import com.example.data.model.DiagramLabel
import com.example.data.model.DifficultyLevel
import com.example.data.model.FlowchartNode
import com.example.data.model.QuestionItem
import com.example.data.model.VerificationStatus

/**
 * Topic-wise integrated medical diagrams, illustrations, and flowcharts.
 * Every diagram is mapped 1-to-1 to a real Subject -> Chapter -> Topic in SyllabusSeedData.
 * Preserves all 16 original diagram IDs and adds 7 core MLT topic diagrams (23 total, zero duplicates).
 */
object TopicDiagramsData {

    private fun dMcq(
        id: String,
        subjectId: String,
        chapterId: String,
        difficulty: DifficultyLevel,
        qEn: String,
        qHi: String,
        optEn: List<String>,
        optHi: List<String>,
        correctIndex: Int,
        expEn: String,
        expHi: String
    ): QuestionItem = QuestionItem(
        id = id,
        subjectId = subjectId,
        chapterId = chapterId,
        verificationStatus = VerificationStatus.PRACTICE_BANK,
        sourceLabel = "Topic Diagram Concept MCQ",
        difficulty = difficulty,
        questionEn = qEn,
        questionHi = qHi,
        optionsEn = optEn,
        optionsHi = optHi,
        correctIndex = correctIndex,
        explanationEn = expEn,
        explanationHi = expHi
    )

    val diagrams: List<DiagramItem> = listOf(
        // ===================== CLINICAL BIOCHEMISTRY (7 Diagrams) =====================
        DiagramItem(
            id = "diag_glycolysis",
            subjectId = "clinical_biochemistry",
            chapterId = "biochem_glycolysis",
            topicId = "biochem_glyc_t1",
            titleEn = "Glycolysis Pathway (Embden-Meyerhof)",
            titleHi = "ग्लाइकोलाइसिस पथ (एम्ब्डेन-मेयरहॉफ पथ)",
            category = "Biochemistry",
            captionEn = "Fig: Cytoplasmic glycolysis showing the 3 irreversible regulatory steps (Hexokinase, PFK-1, Pyruvate Kinase) and Enolase inhibition by Sodium Fluoride (Grey-top tube).",
            captionHi = "चित्र: साइटोप्लाज्मिक ग्लाइकोलाइसिस पथ — 3 अपरिवर्तनीय चरण (हेक्सोकाइनेज, PFK-1, पायरुवेट काइनेज) तथा सोडियम फ्लोराइड द्वारा एनोलेज का अवरोध।",
            illustrationRes = R.drawable.img_diagram_glycolysis_1796977170012,
            visualKey = "glycolysis_pathway",
            explanationEn = "Occurs in the CYTOPLASM of all cells. Converts 1 Glucose (6C) into 2 Pyruvate (aerobic, net 7 ATP) or 2 Lactate (anaerobic in RBCs, net 2 ATP). Key irreversible rate-limiting enzyme is Phosphofructokinase-1 (PFK-1). Sodium Fluoride (NaF) inhibits Enolase to prevent in-vitro glucose fall.",
            explanationHi = "यह सभी कोशिकाओं के साइटोप्लाज्म में होता है। 1 ग्लूकोज से 2 पायरुवेट (एरोबिक, 7 ATP) या 2 लैक्टेट (एनएरोबिक — RBC में, शुद्ध 2 ATP) बनता है। दर-सीमित एंजाइम PFK-1 है और सोडियम फ्लोराइड एनोलेज को रोकता है।",
            flowNodes = listOf(
                FlowchartNode("Glucose -> Glucose-6-P", "Hexokinase / Glucokinase (Irreversible, -1 ATP)", 0xFF0B57A4),
                FlowchartNode("Fructose-6-P -> Fructose-1,6-BP", "PFK-1 (Rate-Limiting Committed Step, -1 ATP)", 0xFFC62828),
                FlowchartNode("Glyceraldehyde-3-P -> 1,3-BPG", "G3P Dehydrogenase (+2 NADH)", 0xFF00798C),
                FlowchartNode("2-Phosphoglycerate -> PEP", "Enolase (INHIBITED by Sodium Fluoride — Grey Top!)", 0xFFD97706),
                FlowchartNode("PEP -> Pyruvate / Lactate", "Pyruvate Kinase (Irreversible, +2 Net ATP Anaerobic)", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Site: Cytoplasm", "स्थान: साइटोप्लाज्म", "Only ATP pathway in mature RBCs (which lack mitochondria).", "परिपक्व RBCs में ऊर्जा का एकमात्र स्रोत।"),
                DiagramLabel(2, "PFK-1 (Rate-Limiting)", "PFK-1 (दर-सीमित एंजाइम)", "Activated by AMP & Fructose-2,6-BP; inhibited by ATP & Citrate.", "AMP द्वारा सक्रिय तथा ATP व साइट्रेट द्वारा अवरुद्ध।"),
                DiagramLabel(3, "NaF Inhibition Site", "NaF अवरोधन बिंदु", "Fluoride inhibits Enolase in grey-top tubes to stop 5-7%/hr glucose loss.", "फ्लोराइड एनोलेज को रोककर सैंपल में ग्लूकोज घटने से बचाता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_glyc_1",
                    subjectId = "clinical_biochemistry",
                    chapterId = "biochem_glycolysis",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which enzyme in the Glycolysis diagram is inhibited by Sodium Fluoride (NaF) in grey-top blood glucose tubes?",
                    qHi = "ग्रे-टॉप ग्लूकोज ट्यूब में सोडियम फ्लोराइड (NaF) ग्लाइकोलाइसिस के किस एंजाइम को रोकता है?",
                    optEn = listOf("Hexokinase", "PFK-1", "Enolase", "Pyruvate Kinase"),
                    optHi = listOf("हेक्सोकाइनेज", "PFK-1", "एनोलेज", "पायरुवेट काइनेज"),
                    correctIndex = 2,
                    expEn = "Fluoride forms a Magnesium-fluorophosphate complex that inhibits Enolase (2-PG -> PEP), preventing in-vitro glycolysis.",
                    expHi = "फ्लोराइड एनोलेज एंजाइम (2-PG -> PEP) को अवरुद्ध करके ग्लूकोज की खपत रोकता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_krebs",
            subjectId = "clinical_biochemistry",
            chapterId = "biochem_tca_cycle",
            topicId = "biochem_tca_t1",
            titleEn = "Krebs Cycle (TCA / Citric Acid Cycle)",
            titleHi = "क्रेब्स चक्र (TCA / साइट्रिक एसिड चक्र)",
            category = "Biochemistry",
            captionEn = "Fig: Mitochondrial matrix cyclic oxidation of Acetyl-CoA (2C) yielding 3 NADH, 1 FADH2, 1 GTP (= 10 ATP per turn) and 2 CO2.",
            captionHi = "चित्र: माइटोकॉन्ड्रियल मैट्रिक्स में एसिटाइल-CoA का चक्रीय ऑक्सीकरण — प्रति चक्र 3 NADH, 1 FADH2, 1 GTP (10 ATP) व 2 CO2।",
            visualKey = "tca_cycle",
            explanationEn = "Occurs in the MITOCHONDRIAL MATRIX (strictly aerobic). Oxidizes Acetyl-CoA (2C) + Oxaloacetate (4C) -> Citrate (6C). Each turn yields 3 NADH (7.5 ATP), 1 FADH2 (1.5 ATP), 1 GTP (1 ATP) = 10 ATP total. Rate-limiting enzyme: Isocitrate Dehydrogenase. Succinate Dehydrogenase is the only membrane-bound TCA enzyme (Complex II).",
            explanationHi = "माइटोकॉन्ड्रियल मैट्रिक्स में होने वाला एरोबिक चक्र। प्रति चक्र 3 NADH, 1 FADH2 और 1 GTP (कुल 10 ATP) उत्पन्न होते हैं। दर-सीमित एंजाइम आइसोसाइट्रेट डिहाइड्रोजनेज है।",
            flowNodes = listOf(
                FlowchartNode("Acetyl-CoA (2C) + OAA (4C) -> Citrate (6C)", "Citrate Synthase (Entry step)", 0xFF0B57A4),
                FlowchartNode("Isocitrate -> Alpha-Ketoglutarate", "Isocitrate DH (Rate-Limiting, +1 NADH, -CO2)", 0xFFC62828),
                FlowchartNode("Alpha-KG -> Succinyl-CoA", "Alpha-KG DH (+1 NADH, -CO2; needs B1, B2, B3, B5, Lipoate)", 0xFF00798C),
                FlowchartNode("Succinyl-CoA -> Succinate -> Fumarate", "+1 GTP (Substrate-level) & +1 FADH2 (Complex II)", 0xFF0E8A5F),
                FlowchartNode("Malate -> Oxaloacetate (OAA)", "Malate DH (+1 NADH) -> Cycle Repeats", 0xFF6D28D9)
            ),
            labels = listOf(
                DiagramLabel(1, "Energy Yield per Acetyl-CoA", "प्रति चक्र ऊर्जा", "3 NADH (7.5) + 1 FADH2 (1.5) + 1 GTP (1) = 10 ATP.", "कुल 10 ATP प्रति एसिटाइल-CoA (1 ग्लूकोज से 2 चक्र = 20 ATP)।"),
                DiagramLabel(2, "Succinate Dehydrogenase", "सक्सिनेट डिहाइड्रोजनेज", "Only TCA enzyme embedded in Inner Mitochondrial Membrane (ETC Complex II); inhibited by Malonate.", "माइटोकॉन्ड्रियल झिल्ली में स्थित एकमात्र TCA एंजाइम (कॉम्प्लेक्स II)।"),
                DiagramLabel(3, "Amphibolic Pathway", "एम्फीबोलिक मार्ग", "Provides intermediates for heme (Succinyl-CoA), gluconeogenesis (OAA), and fatty acids (Citrate).", "कैटाबोलिज्म और एनाबोलिज्म दोनों में भूमिका।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_tca_1",
                    subjectId = "clinical_biochemistry",
                    chapterId = "biochem_tca_cycle",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which enzyme of the TCA cycle is embedded in the inner mitochondrial membrane as Complex II of the ETC?",
                    qHi = "TCA चक्र का कौन सा एंजाइम आंतरिक माइटोकॉन्ड्रियल झिल्ली में ETC कॉम्प्लेक्स-II के रूप में स्थित होता है?",
                    optEn = listOf("Citrate synthase", "Isocitrate dehydrogenase", "Succinate dehydrogenase", "Malate dehydrogenase"),
                    optHi = listOf("साइट्रेट सिंथेज", "आइसोसाइट्रेट डिहाइड्रोजनेज", "सक्सिनेट डिहाइड्रोजनेज", "मैलेट डिहाइड्रोजनेज"),
                    correctIndex = 2,
                    expEn = "All TCA enzymes are soluble in mitochondrial matrix except Succinate Dehydrogenase, which is bound to the inner membrane (Complex II).",
                    expHi = "सक्सिनेट डिहाइड्रोजनेज को छोड़कर सभी TCA एंजाइम मैट्रिक्स में घुले होते हैं।"
                )
            )
        ),
        DiagramItem(
            id = "diag_urea_cycle",
            subjectId = "clinical_biochemistry",
            chapterId = "biochem_urea_cycle",
            topicId = "biochem_urea_t1",
            titleEn = "Urea Cycle (Krebs-Henseleit Cycle)",
            titleHi = "यूरिया चक्र (क्रेब्स-हेन्सलीट चक्र)",
            category = "Biochemistry",
            captionEn = "Fig: Two-compartment hepatic Urea Cycle showing Mitochondrial steps (CPS-I, OTC) and Cytosolic steps (ASS, ASL, Arginase) linked to TCA via Fumarate.",
            captionHi = "चित्र: यकृत में यूरिया चक्र — माइटोकॉन्ड्रियल चरण (CPS-I, OTC) और साइटोसोलिक चरण (ASS, ASL, आर्जिनेज)।",
            visualKey = "urea_cycle",
            explanationEn = "Detoxifies toxic Ammonia (NH3) into water-soluble Urea exclusively in the LIVER. First 2 steps occur in Mitochondria; remaining 3 steps occur in Cytoplasm. Rate-limiting enzyme: CPS-I (activated by N-Acetylglutamate). Consumes 3 ATP (4 high-energy phosphate bonds).",
            explanationHi = "यकृत (Liver) में विषैले अमोनिया को जल-घुलनशील यूरिया में बदलता है। प्रथम 2 चरण माइटोकॉन्ड्रिया में तथा शेष 3 साइटोप्लाज्म में होते हैं। दर-सीमित एंजाइम CPS-I है।",
            flowNodes = listOf(
                FlowchartNode("1. NH3 + CO2 + 2 ATP -> Carbamoyl-P", "CPS-I (Mitochondria • Rate-limiting • NAG activated)", 0xFFC62828),
                FlowchartNode("2. Carbamoyl-P + Ornithine -> Citrulline", "Ornithine Transcarbamoylase (Mitochondria -> Cytosol)", 0xFF0B57A4),
                FlowchartNode("3. Citrulline + Aspartate -> Argininosuccinate", "Argininosuccinate Synthetase (Cytosol, -1 ATP -> AMP)", 0xFF00798C),
                FlowchartNode("4. Argininosuccinate -> Arginine + Fumarate", "Argininosuccinate Lyase (Fumarate links to TCA!)", 0xFF6D28D9),
                FlowchartNode("5. Arginine + H2O -> Urea + Ornithine", "Arginase (Cytosol) -> Urea excreted by Kidney", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Organ Site: Liver", "स्थान: यकृत (Liver)", "Synthesized exclusively in Liver; excreted by Kidneys (Serum Urea 15-40 mg/dL).", "निर्माण यकृत में तथा उत्सर्जन गुर्दों द्वारा।"),
                DiagramLabel(2, "2 Nitrogen Sources", "दो नाइट्रोजन स्रोत", "1st N from free Ammonia (NH3), 2nd N from Aspartate; Carbon from CO2/HCO3-.", "एक अमोनिया से, एक एस्पार्टेट से तथा कार्बन CO2 से।"),
                DiagramLabel(3, "Urea-TCA Bicycle", "यूरिया-TCA कड़ी", "Fumarate released by ASL enters Krebs cycle (Krebs bicycle).", "फ्यूमरेट यूरिया चक्र को क्रेब्स चक्र से जोड़ता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_urea_1",
                    subjectId = "clinical_biochemistry",
                    chapterId = "biochem_urea_cycle",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which two enzymes of the Urea Cycle operate inside the hepatic Mitochondria?",
                    qHi = "यूरिया चक्र के कौन से दो एंजाइम यकृत के माइटोकॉन्ड्रिया में कार्य करते हैं?",
                    optEn = listOf("CPS-I and Ornithine Transcarbamoylase (OTC)", "Arginase and Argininosuccinate Lyase", "CPS-II and Arginase", "ASS and ASL"),
                    optHi = listOf("CPS-I और ऑर्निथिन ट्रांसकार्बामोइलेज (OTC)", "आर्जिनेज और आर्जिनिनोसक्सिनेट लाइएज", "CPS-II और आर्जिनेज", "ASS और ASL"),
                    correctIndex = 0,
                    expEn = "Steps 1 (CPS-I) and 2 (OTC) occur in mitochondria; steps 3, 4, and 5 occur in hepatocyte cytosol.",
                    expHi = "प्रथम दो चरण (CPS-I व OTC) माइटोकॉन्ड्रिया में और शेष तीन साइटोसोल में होते हैं।"
                )
            )
        ),
        DiagramItem(
            id = "diag_lipid_metabolism",
            subjectId = "clinical_biochemistry",
            chapterId = "biochem_lipid_metabolism",
            topicId = "biochem_lipid_t1",
            titleEn = "Lipid Metabolism: Beta-Oxidation & Lipoprotein Transport",
            titleHi = "लिपिड चयापचय: बीटा-ऑक्सीकरण एवं लाइपोप्रोटीन परिवहन",
            category = "Biochemistry",
            captionEn = "Fig: Carnitine shuttle fatty acid Beta-oxidation (Mitochondria), HMG-CoA cholesterol/ketone synthesis, and Lipoprotein transport (Chylomicron -> VLDL -> LDL -> HDL).",
            captionHi = "चित्र: कार्निटाइन शटल द्वारा वसीय अम्ल का बीटा-ऑक्सीकरण, कीटोन/कोलेस्ट्रॉल संश्लेषण तथा लाइपोप्रोटीन परिवहन।",
            visualKey = "lipid_metabolism",
            explanationEn = "Long-chain fatty acids cross the mitochondrial membrane via the Carnitine Shuttle (CPT-I is rate-limiting) and undergo Beta-oxidation to Acetyl-CoA (1 Palmitate 16C = 106 net ATP). Excess Acetyl-CoA forms Ketone bodies in liver mitochondria or Cholesterol via HMG-CoA Reductase. Exogenous TG is carried by Chylomicrons, endogenous TG by VLDL, cholesterol to tissues by LDL, and reverse cholesterol transport by HDL.",
            explanationHi = "लंबी श्रृंखला के फैटी एसिड कार्निटाइन शटल (CPT-I) द्वारा माइटोकॉन्ड्रिया में प्रवेश कर बीटा-ऑक्सीकरण से एसिटाइल-CoA बनाते हैं। काइलोमाइक्रॉन बाहरी TG, VLDL आंतरिक TG, LDL ऊतकों को कोलेस्ट्रॉल और HDL रिवर्स कोलेस्ट्रॉल ट्रांसपोर्ट करता है।",
            flowNodes = listOf(
                FlowchartNode("Fatty Acid Activation + Carnitine Shuttle", "CPT-I (Rate-limiting for Beta-Oxidation; inhibited by Malonyl-CoA)", 0xFF0B57A4),
                FlowchartNode("Mitochondrial Beta-Oxidation Spiral", "Oxidation -> Hydration -> Oxidation -> Thiolysis -> Acetyl-CoA (106 ATP/Palmitate)", 0xFF00798C),
                FlowchartNode("Ketogenesis vs Cholesterol Synthesis", "Ketones (Acetoacetate, Beta-OHB) | HMG-CoA Reductase (Statins inhibit)", 0xFFD97706),
                FlowchartNode("Lipoprotein Pathway (Friedewald Formula)", "Chylomicron (TG) -> VLDL -> LDL (Bad, ApoB-100) <-> HDL (Good, ApoA-I)", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Carnitine Shuttle (CPT-I)", "कार्निटाइन शटल (CPT-I)", "Transports long-chain acyl-CoA into mitochondrial matrix; rate-limiting step.", "लंबी श्रृंखला के फैटी एसिड को माइटोकॉन्ड्रिया में पहुंचाता है।"),
                DiagramLabel(2, "HMG-CoA Reductase", "HMG-CoA रिडक्टेज", "Rate-limiting enzyme of Cholesterol synthesis (ER); inhibited by Statins.", "कोलेस्ट्रॉल संश्लेषण का दर-सीमित एंजाइम (स्टैटिन द्वारा अवरुद्ध)।"),
                DiagramLabel(3, "HDL Reverse Transport", "HDL रिवर्स ट्रांसपोर्ट", "LCAT (activated by ApoA-I) esterifies cholesterol for hepatic clearance.", "ऊतकों से अतिरिक्त कोलेस्ट्रॉल को लिवर में वापस ले जाता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_lipid_1",
                    subjectId = "clinical_biochemistry",
                    chapterId = "biochem_lipid_metabolism",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which apolipoprotein activates LCAT on HDL for reverse cholesterol transport?",
                    qHi = "रिवर्स कोलेस्ट्रॉल ट्रांसपोर्ट के लिए HDL पर कौन सा एपोलिपोप्रोटीन LCAT को सक्रिय करता है?",
                    optEn = listOf("Apo B-100", "Apo B-48", "Apo A-I", "Apo C-II"),
                    optHi = listOf("एपो B-100", "एपो B-48", "एपो A-I", "एपो C-II"),
                    correctIndex = 2,
                    expEn = "Apo A-I is the major structural protein of HDL and activates LCAT; Apo C-II activates Lipoprotein Lipase (LPL).",
                    expHi = "Apo A-I HDL का मुख्य प्रोटीन है और LCAT को सक्रिय करता है; Apo C-II LPL को सक्रिय करता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_lft_kft",
            subjectId = "clinical_biochemistry",
            chapterId = "biochem_bilirubin",
            topicId = "biochem_bili_t1",
            titleEn = "Bilirubin Metabolism Pathway (Heme to Excretion)",
            titleHi = "बिलिरुबिन चयापचय पथ (हीम से उत्सर्जन तक)",
            category = "Biochemistry",
            captionEn = "Fig: Reticuloendothelial heme breakdown -> Unconjugated Bilirubin-Albumin -> Hepatic UDP-GT conjugation -> Bile -> Stercobilin (stool) & Urobilinogen (urine).",
            captionHi = "चित्र: हीम का विघटन -> अनकॉन्जुगेटेड बिलिरुबिन -> यकृत में UDP-GT कॉन्जुगेशन -> पित्त -> स्टर्कोबिलिन व यूरोबिलिनोजेन।",
            visualKey = "bilirubin_pathway",
            explanationEn = "Senescent RBCs release Heme -> Biliverdin (Heme oxygenase) -> Unconjugated Bilirubin (Indirect, water-insoluble, bound to Albumin) -> Hepatic conjugation via UDP-Glucuronosyltransferase (UDP-GT) -> Conjugated Bilirubin (Direct, water-soluble) -> Bile -> Intestine (converted by flora to Urobilinogen & brown Stercobilin). Diazo (Van den Bergh) test differentiates direct vs indirect bilirubin.",
            explanationHi = "पुरानी RBC के हीम से अनकॉन्जुगेटेड (इनडायरेक्ट, अघुलनशील) बिलिरुबिन बनता है जो एल्ब्यूमिन के साथ लिवर में जाकर UDP-GT एंजाइम द्वारा कॉन्जुगेटेड (डायरेक्ट, जल-घुलनशील) बनता है और पित्त से आंत में उत्सर्जित होता है।",
            flowNodes = listOf(
                FlowchartNode("1. Senescent RBC -> Heme -> Biliverdin", "Spleen / RES via Heme Oxygenase", 0xFFC62828),
                FlowchartNode("2. Unconjugated Bilirubin + Albumin", "Indirect (Water-insoluble) • Cannot enter urine", 0xFFD97706),
                FlowchartNode("3. Hepatic Conjugation (UDP-GT)", "Bilirubin Diglucuronide (Direct, Water-soluble)", 0xFF0B57A4),
                FlowchartNode("4. Biliary Excretion -> Gut Flora", "Converted to Urobilinogen (Enterohepatic circulation)", 0xFF00798C),
                FlowchartNode("5. Stercobilin (Stool) & Urobilin (Urine)", "Stool brown color & yellow urine pigment", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Pre-Hepatic (Hemolytic)", "प्री-हिपैटिक (हीमोलिटिक)", "Raised Indirect Bilirubin; Urine bilirubin ABSENT (acholuric); High Urobilinogen.", "इनडायरेक्ट बिलिरुबिन बढ़ता है; मूत्र में बिलिरुबिन अनुपस्थित।"),
                DiagramLabel(2, "Post-Hepatic (Obstructive)", "पोस्ट-हिपैटिक (ऑब्सट्रक्टिव)", "Raised Direct Bilirubin + Marked ALP; Dark urine (Bilirubin+); Clay-colored stool.", "डायरेक्ट बिलिरुबिन व ALP बढ़ता है; मिट्टी जैसा सफेद मल।"),
                DiagramLabel(3, "Van den Bergh Reaction", "वैन डेन बर्ग अभिक्रिया", "Direct = immediate red-purple with Diazo; Indirect requires Methanol/Accelerator.", "डायरेक्ट तुरंत रंग देता है; इनडायरेक्ट के लिए मेथेनॉल आवश्यक है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_bili_1",
                    subjectId = "clinical_biochemistry",
                    chapterId = "biochem_bilirubin",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which hepatic enzyme conjugates indirect bilirubin with glucuronic acid to make it water-soluble?",
                    qHi = "कौन सा यकृत एंजाइम इनडायरेक्ट बिलिरुबिन को जल-घुलनशील डायरेक्ट बिलिरुबिन में बदलता है?",
                    optEn = listOf("Heme oxygenase", "Biliverdin reductase", "UDP-Glucuronosyltransferase (UDP-GT)", "Alkaline phosphatase"),
                    optHi = listOf("हीम ऑक्सीजनेज", "बिलिवर्डिन रिडक्टेज", "UDP-ग्लुकुरोनोसिलट्रांसफरेज (UDP-GT)", "एल्कलाइन फॉस्फेटेज"),
                    correctIndex = 2,
                    expEn = "UDP-Glucuronosyltransferase (UGT1A1) conjugates bilirubin with glucuronic acid; its deficiency causes Gilbert / Crigler-Najjar syndrome.",
                    expHi = "UDP-GT बिलिरुबिन का कॉन्जुगेशन करता है; इसकी कमी से गिल्बर्ट व क्रिग्लर-नज्जर सिंड्रोम होता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_lft_flowchart",
            subjectId = "clinical_biochemistry",
            chapterId = "biochem_lft",
            topicId = "biochem_lft_t1",
            titleEn = "Liver Function Test (LFT) Diagnostic Flowchart",
            titleHi = "लिवर फंक्शन टेस्ट (LFT) नैदानिक फ्लोचार्ट",
            category = "Biochemistry",
            captionEn = "Fig: Clinical LFT diagnostic decision tree separating Hepatocellular Injury (ALT/AST >> ALP) vs Cholestatic/Obstructive Pattern (ALP/GGT >> ALT) and Synthetic Function (Albumin, PT).",
            captionHi = "चित्र: LFT निदान फ्लोचार्ट — हिपैटोसेलुलर क्षति (ALT/AST अधिक) बनाम कोलेस्टैटिक/ऑब्सट्रक्टिव पैटर्न (ALP/GGT अधिक) और सिंथेटिक कार्य (एल्ब्यूमिन, PT)।",
            visualKey = "lft_flowchart",
            explanationEn = "LFT evaluates 3 pillars: (1) Excretory (Total/Direct/Indirect Bilirubin), (2) Hepatocellular vs Cholestatic Enzymes (ALT is more liver-specific than AST; AST:ALT > 2 suggests Alcoholic Liver Disease; ALP + GGT confirm hepatobiliary cholestasis vs bone ALP where GGT is normal), and (3) Synthetic Capacity (Serum Albumin 3.5-5.0 g/dL, Prothrombin Time).",
            explanationHi = "LFT तीन मुख्य पहलुओं की जांच करता है: बिलिरुबिन उत्सर्जन, एंजाइम पैटर्न (ALT/AST लिवर कोशिका क्षति व ALP/GGT पित्त अवरोध दर्शाते हैं), तथा संश्लेषण क्षमता (एल्ब्यूमिन व PT)।",
            flowNodes = listOf(
                FlowchartNode("Step 1: Elevated Bilirubin?", "Direct > 50% = Hepatic/Obstructive | Indirect > 80% = Hemolytic/Gilbert", 0xFF0B57A4),
                FlowchartNode("Step 2A: ALT & AST Markedly Raised", "Hepatocellular Injury (Viral Hepatitis: ALT > AST; Alcoholic: AST:ALT > 2)", 0xFFC62828),
                FlowchartNode("Step 2B: ALP & GGT Markedly Raised", "Cholestatic / Obstructive Jaundice (Normal GGT -> Bone origin ALP)", 0xFFD97706),
                FlowchartNode("Step 3: Synthetic Reserve Check", "Low Albumin (<3.5 g/dL), Reversed A:G Ratio & Prolonged PT = Chronic Liver Failure", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "De Ritis Ratio (AST:ALT)", "डी रिटिस अनुपात (AST:ALT)", "AST:ALT > 2 strongly favors Alcoholic Hepatitis; ALT > AST favors Acute Viral Hepatitis.", "AST:ALT > 2 अल्कोहलिक हेपेटाइटिस का संकेत है।"),
                DiagramLabel(2, "GGT Confirmation", "GGT द्वारा पुष्टि", "Differentiates hepatic ALP elevation (GGT high) from bone ALP (GGT normal).", "लिवर और हड्डी के बढ़े ALP में अंतर करता है।"),
                DiagramLabel(3, "Synthetic Markers", "संश्लेषण मार्कर", "Prothrombin Time (earliest acute marker) and Albumin (half-life ~20 days, chronic marker).", "PT तीव्र क्षति और एल्ब्यूमिन दीर्घकालिक लिवर रोग दर्शाता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_lft_1",
                    subjectId = "clinical_biochemistry",
                    chapterId = "biochem_lft",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which enzyme should be measured alongside elevated Alkaline Phosphatase (ALP) to confirm hepatobiliary (cholestatic) rather than bone origin?",
                    qHi = "बढ़े हुए ALP का स्रोत लिवर (पित्त अवरोध) है या हड्डी, इसकी पुष्टि किस एंजाइम से की जाती है?",
                    optEn = listOf("Serum Amylase", "Gamma-Glutamyl Transferase (GGT)", "Creatine Kinase (CK)", "Acid Phosphatase"),
                    optHi = listOf("सीरम एमाइलेज", "गामा-ग्लूटामिल ट्रांसफरेज (GGT)", "क्रिएटिन काइनेज (CK)", "एसिड फॉस्फेटेज"),
                    correctIndex = 1,
                    expEn = "GGT rises in parallel with ALP in hepatobiliary obstruction but remains normal in bone disorders.",
                    expHi = "पित्त अवरोध में ALP के साथ GGT भी बढ़ता है, जबकि हड्डी रोग में GGT सामान्य रहता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_kft_flowchart",
            subjectId = "clinical_biochemistry",
            chapterId = "biochem_kft",
            topicId = "biochem_kft_t1",
            titleEn = "Kidney Function Test (KFT) & Nephron Filtration Flowchart",
            titleHi = "किडनी फंक्शन टेस्ट (KFT) एवं नेफ्रॉन निस्यंदन फ्लोचार्ट",
            category = "Biochemistry",
            captionEn = "Fig: Glomerular Filtration (GFR / Creatinine Clearance), Tubular Reabsorption/Secretion, and Prerenal vs Intrinsic vs Postrenal Azotemia evaluation.",
            captionHi = "चित्र: ग्लोमेरुलर फिल्ट्रेशन (GFR / क्रिएटिनिन क्लीयरेंस), ट्यूबुलर कार्य एवं प्री-रीनल, इंट्रिंसिक व पोस्ट-रीनल एज़ोटेमिया मूल्यांकन।",
            visualKey = "kft_flowchart",
            explanationEn = "KFT assesses Glomerular Filtration (Serum Creatinine 0.6-1.2 mg/dL via Jaffe's reaction, BUN/Urea 15-40 mg/dL, Creatinine Clearance C = U x V / P, Cystatin C) and Tubular Function (Urine Specific Gravity, Osmolality, Microalbuminuria 30-300 mg/day). BUN:Creatinine ratio > 20:1 indicates Prerenal Azotemia (dehydration), whereas 10-15:1 indicates Intrinsic renal damage.",
            explanationHi = "KFT ग्लोमेरुलर फिल्ट्रेशन (सीरम क्रिएटिनिन — जैफे अभिक्रिया, यूरिया, क्रिएटिनिन क्लीयरेंस) और ट्यूबुलर कार्य (विशिष्ट गुरुत्व, माइक्रोएल्ब्यूमिन्यूरिया) का आकलन करता है।",
            flowNodes = listOf(
                FlowchartNode("1. Glomerulus (Filtration Barrier)", "GFR ~125 mL/min • Inulin (Gold Standard) | Creatinine Clearance (Routine)", 0xFF0B57A4),
                FlowchartNode("2. Serum Creatinine (Jaffe's Picrate)", "Normal: 0.6-1.2 mg/dL • Rises only when >50% GFR is lost", 0xFF00798C),
                FlowchartNode("3. BUN : Creatinine Ratio", "> 20:1 = Prerenal (Dehydration) | 10-15:1 = Intrinsic ATN", 0xFFD97706),
                FlowchartNode("4. Tubular & Early Diabetic Check", "Microalbuminuria (30-300 mg/24h) = Earliest Diabetic Nephropathy marker", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Creatinine Clearance", "क्रिएटिनिन क्लीयरेंस", "C = (U x V) / P; Normal 90-125 mL/min/1.73m2.", "सूत्र: (U x V) / P; सामान्य 90-125 mL/min।"),
                DiagramLabel(2, "Jaffe's Alkaline Picrate", "जैफे अभिक्रिया", "Creatinine + Alkaline Picric Acid -> Orange-red complex measured at 520 nm.", "क्रिएटिनिन + क्षारीय पिक्रिक एसिड -> नारंगी-लाल रंग (520 nm)।"),
                DiagramLabel(3, "Microalbuminuria", "माइक्रोएल्ब्यूमिन्यूरिया", "30-300 mg/24h (ACR 30-300 mg/g) — earliest reversible marker of diabetic nephropathy.", "डायबिटिक नेफ्रोपैथी का सबसे प्रारंभिक सूचक।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_kft_1",
                    subjectId = "clinical_biochemistry",
                    chapterId = "biochem_kft",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which classic chemical reagent reacts with Serum Creatinine in Jaffe's method to form an orange-red complex?",
                    qHi = "जैफे विधि में सीरम क्रिएटिनिन किस अभिकर्मक के साथ नारंगी-लाल रंग बनाता है?",
                    optEn = listOf("Diacetyl Monoxime (DAM)", "Alkaline Picric Acid", "Biuret Reagent", "Diazo Reagent"),
                    optHi = listOf("डाईएसीटाइल मोनोक्सिम (DAM)", "क्षारीय पिक्रिक एसिड", "बायूरेट अभिकर्मक", "डायज़ो अभिकर्मक"),
                    correctIndex = 1,
                    expEn = "Jaffe's reaction uses Alkaline Picric Acid (sodium picrate) to yield an orange-red Janovsky complex read at 520 nm.",
                    expHi = "जैफे अभिक्रिया में क्षारीय पिक्रिक एसिड क्रिएटिनिन के साथ नारंगी-लाल रंग (520 nm) देता है।"
                )
            )
        ),

        // ===================== HEMATOLOGY (6 Diagrams) =====================
        DiagramItem(
            id = "diag_hematopoiesis",
            subjectId = "hematology",
            chapterId = "heme_03_hematopoiesis",
            topicId = "heme_03_t2",
            titleEn = "Hematopoiesis (Blood Cell Lineage Tree)",
            titleHi = "हीमेटोपोएसिस (रक्त कोशिका निर्माण वृक्ष)",
            category = "Hematology",
            captionEn = "Fig: Differentiation of Pluripotent Hematopoietic Stem Cell (CD34+) in Red Bone Marrow into Common Myeloid (RBC, Platelets, Granulocytes, Monocytes) and Common Lymphoid (T, B, NK) lineages.",
            captionHi = "चित्र: अस्थि मज्जा में प्लूरीपोटेंट स्टेम सेल (CD34+) का मायलॉइड (RBC, प्लेटलेट्स, ग्रैनुलोसाइट्स, मोनोसाइट्स) और लिम्फॉइड (T, B, NK) वंशों में विभेदन।",
            illustrationRes = R.drawable.img_diagram_hematopoiesis_1796961380642,
            visualKey = "hematopoiesis_tree",
            explanationEn = "Hematopoiesis is the formation of all blood cellular components from a Pluripotent Hematopoietic Stem Cell (CD34+) in the red bone marrow, branching into Common Myeloid Progenitor (RBCs, Platelets, Granulocytes, Monocytes) and Common Lymphoid Progenitor (T, B, NK cells). Fetal sites shift sequentially: Yolk Sac -> Liver/Spleen -> Bone Marrow.",
            explanationHi = "हीमेटोपोएसिस अस्थि मज्जा में प्लूरीपोटेंट स्टेम सेल (CD34+) से मायलॉइड (RBC, प्लेटलेट्स, ग्रैनुलोसाइट्स) और लिम्फॉइड (T, B, NK कोशिकाएं) रक्त कोशिकाओं के निर्माण की प्रक्रिया है।",
            flowNodes = listOf(
                FlowchartNode("Pluripotent HSC (CD34+)", "Red Bone Marrow (Self-renewing Stem Cell)", 0xFF0B57A4),
                FlowchartNode("Common Myeloid Progenitor (CMP / CFU-GEMM)", "Erythrocytes, Megakaryocytes (Platelets), Granulocytes, Monocytes", 0xFF00798C),
                FlowchartNode("Common Lymphoid Progenitor (CLP)", "B-Lymphocytes (Plasma cells), T-Lymphocytes (Thymus), NK Cells", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Pluripotent HSC (CD34+)", "प्लूरीपोटेंट स्टेम सेल", "Self-renewing stem cell giving rise to all blood lineages.", "सभी रक्त कोशिकाओं की जनक कोशिका।"),
                DiagramLabel(2, "Myeloid Lineage (CMP)", "मायलॉइड वंश", "Produces Erythrocytes (EPO), Megakaryocytes (TPO), Granulocytes (G-CSF) & Monocytes.", "RBC, प्लेटलेट्स, ग्रैनुलोसाइट्स व मोनोसाइट्स बनाती है।"),
                DiagramLabel(3, "Lymphoid Lineage (CLP)", "लिम्फॉइड वंश", "Produces B-cells (Bone marrow) and T-cells (Thymus maturation).", "B और T लिम्फोसाइट्स तथा NK कोशिकाएं बनाती है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_hema_1",
                    subjectId = "hematology",
                    chapterId = "heme_03_hematopoiesis",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which surface marker is the classic identifier of Hematopoietic Stem Cells (HSCs)?",
                    qHi = "हीमेटोपोएटिक स्टेम सेल (HSC) की पहचान के लिए कौन सा मार्कर प्रसिद्ध है?",
                    optEn = listOf("CD4", "CD8", "CD34", "CD20"),
                    optHi = listOf("CD4", "CD8", "CD34", "CD20"),
                    correctIndex = 2,
                    expEn = "CD34 is the hallmark cell-surface glycoprotein marker for hematopoietic stem/progenitor cells.",
                    expHi = "CD34 हीमेटोपोएटिक स्टेम सेल का प्रमुख मार्कर है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_rbc_maturation",
            subjectId = "hematology",
            chapterId = "heme_05_rbc_morphology",
            topicId = "heme_05_t1",
            titleEn = "RBC Maturation (Erythropoiesis Stages)",
            titleHi = "लाल रक्त कोशिका परिपक्वता (एरिथ्रोपोएसिस चरण)",
            category = "Hematology",
            captionEn = "Fig: 6-stage Erythropoiesis from Pronormoblast (20 um, basophilic) to Mature Erythrocyte (7.2 um biconcave disc), highlighting Hb onset and nuclear extrusion.",
            captionHi = "चित्र: एरिथ्रोपोएसिस के 6 चरण — प्रोनॉर्मोब्लास्ट (20 um) से परिपक्व RBC (7.2 um) तक हीमोग्लोबिन निर्माण व केंद्रक निष्कासन।",
            visualKey = "rbc_maturation",
            explanationEn = "Regulated by Erythropoietin (from renal peritubular cells), erythropoiesis takes ~7 days. Cell size progressively decreases, chromatin condenses, cytoplasm shifts from deep blue (RNA) to pink (Hemoglobin), and the pyknotic nucleus is extruded at the Orthochromatic Normoblast stage to form a Reticulocyte.",
            explanationHi = "किडनी के एरिथ्रोपोएटिन द्वारा नियंत्रित एरिथ्रोपोएसिस में ~7 दिन लगते हैं। कोशिका का आकार घटता है, साइटोप्लाज्म नीले से गुलाबी होता है और ऑर्थोक्रोमैटिक नॉर्मोब्लास्ट स्तर पर केंद्रक बाहर निकल जाता है।",
            flowNodes = listOf(
                FlowchartNode("1. Pronormoblast (Proerythroblast)", "14-20 um • Deep basophilic cytoplasm • Nucleoli present", 0xFF0B57A4),
                FlowchartNode("2. Basophilic Normoblast", "12-16 um • No nucleoli • Intense blue cytoplasm", 0xFF1565C0),
                FlowchartNode("3. Polychromatic Normoblast", "10-14 um • First Hb synthesis • Last mitotic stage", 0xFF00798C),
                FlowchartNode("4. Orthochromatic Normoblast", "8-10 um • Pyknotic ink-drop nucleus -> Extruded", 0xFFD97706),
                FlowchartNode("5. Reticulocyte -> Mature RBC", "Residual RNA (Supravital stain) -> 7.2 um biconcave disc (120 days)", 0xFFC62828)
            ),
            labels = listOf(
                DiagramLabel(1, "Hemoglobinization Stage", "हीमोग्लोबिन निर्माण चरण", "First visible hemoglobin appears in Polychromatic Normoblast (also last dividing stage).", "पॉलीक्रोमैटिक नॉर्मोब्लास्ट में पहली बार हीमोग्लोबिन दिखता है।"),
                DiagramLabel(2, "Nuclear Extrusion", "केंद्रक निष्कासन", "Nucleus is expelled from Orthochromatic Normoblast to form Reticulocyte.", "ऑर्थोक्रोमैटिक नॉर्मोब्लास्ट से केंद्रक निकलकर रेटिकुलोसाइट बनता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_rbc_1",
                    subjectId = "hematology",
                    chapterId = "heme_05_rbc_morphology",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "At which stage of erythropoiesis does hemoglobin synthesis first become microscopically visible?",
                    qHi = "एरिथ्रोपोएसिस के किस चरण में सबसे पहले हीमोग्लोबिन दिखाई देता है?",
                    optEn = listOf("Pronormoblast", "Polychromatic normoblast", "Reticulocyte", "Mature erythrocyte"),
                    optHi = listOf("प्रोनॉर्मोब्लास्ट", "पॉलीक्रोमैटिक नॉर्मोब्लास्ट", "रेटिकुलोसाइट", "परिपक्व RBC"),
                    correctIndex = 1,
                    expEn = "Polychromatic (intermediate) normoblast shows mixed blue (RNA) and pink (first Hb) cytoplasm.",
                    expHi = "पॉलीक्रोमैटिक नॉर्मोब्लास्ट में पहली बार हीमोग्लोबिन संश्लेषण दिखाई देता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_hemoglobin_structure",
            subjectId = "hematology",
            chapterId = "heme_06_hemoglobin",
            topicId = "heme_06_t1",
            titleEn = "Hemoglobin Structure (Tetramer & Heme Fe2+ Group)",
            titleHi = "हीमोग्लोबिन संरचना (टेट्रामर एवं हीम Fe2+ समूह)",
            category = "Hematology",
            captionEn = "Fig: Adult Hemoglobin A (HbA = alpha2-beta2) tetramer (~64.5 kDa) containing 4 Protoporphyrin IX Heme rings, each coordinating 1 Ferrous (Fe2+) ion to reversibly bind 4 O2 molecules.",
            captionHi = "चित्र: वयस्क हीमोग्लोबिन A (HbA = अल्फा2-बीटा2) टेट्रामर — 4 प्रोतोपोर्फाइरिन IX हीम वलय जिनमें फेरस (Fe2+) आयन 4 O2 अणुओं को बांधता है।",
            visualKey = "hemoglobin_structure",
            explanationEn = "Each Hemoglobin molecule is a tetramer of 4 Globin polypeptide chains (HbA = alpha2-beta2 97%, HbA2 = alpha2-delta2 2.5%, HbF = alpha2-gamma2 <1%) + 4 Heme groups (Protoporphyrin IX + central Fe2+ ferrous iron). One Hb molecule reversibly binds 4 O2 molecules (1 g Hb carries 1.34 mL O2). Oxidation of Fe2+ to Fe3+ forms Methemoglobin (cannot carry O2).",
            explanationHi = "हीमोग्लोबिन 4 ग्लोबिन श्रृंखलाओं (HbA = अल्फा2-बीटा2) और 4 हीम समूहों (प्रोतोपोर्फाइरिन IX + Fe2+) से बना होता है। Fe2+ का Fe3+ में ऑक्सीकरण मेटहीमोग्लोबिन बनाता है जो ऑक्सीजन नहीं ले जा सकता।",
            flowNodes = listOf(
                FlowchartNode("4 Globin Chains (Tetramer)", "HbA (a2b2 97%) | HbA2 (a2d2 2.5%) | HbF (a2g2 <1%)", 0xFF0B57A4),
                FlowchartNode("4 Heme Prosthetic Groups", "Protoporphyrin IX (4 Pyrrole rings) + 1 Ferrous Iron (Fe2+)", 0xFFC62828),
                FlowchartNode("Cooperative O2 Binding", "Sigmoid O2 Dissociation Curve • 1 Hb binds 4 O2 (1 g = 1.34 mL O2)", 0xFF00798C),
                FlowchartNode("Hb Estimation (Cyanmethemoglobin)", "Drabkin's Reagent (K3Fe(CN)6 + KCN) read at 540 nm", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Ferrous Iron (Fe2+)", "फेरस आयरन (Fe2+)", "Must remain in +2 reduced state to bind O2; Fe3+ = Methemoglobin (chocolate brown blood).", "ऑक्सीजन बांधने के लिए आयरन Fe2+ अवस्था में होना अनिवार्य है।"),
                DiagramLabel(2, "HbA vs HbF", "HbA बनाम HbF", "HbF (alpha2-gamma2) has higher O2 affinity (lower 2,3-BPG binding) and is alkali-resistant.", "HbF की ऑक्सीजन बंधुता अधिक होती है और यह क्षार-प्रतिरोधी है।"),
                DiagramLabel(3, "2,3-BPG Right Shift", "2,3-BPG राइट शिफ्ट", "High 2,3-BPG, high CO2, low pH (Bohr effect), and high Temp shift ODC to Right (unloads O2).", "अधिक CO2, अम्लीय pH व 2,3-BPG ऊतकों को O2 छोड़ने में मदद करते हैं।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_hb_1",
                    subjectId = "hematology",
                    chapterId = "heme_06_hemoglobin",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which globin chain composition forms major adult Hemoglobin A (HbA)?",
                    qHi = "मुख्य वयस्क हीमोग्लोबिन A (HbA) किन ग्लोबिन श्रृंखलाओं से बना होता है?",
                    optEn = listOf("2 Alpha + 2 Gamma", "2 Alpha + 2 Beta", "2 Alpha + 2 Delta", "2 Beta + 2 Gamma"),
                    optHi = listOf("2 अल्फा + 2 गामा", "2 अल्फा + 2 बीटा", "2 अल्फा + 2 डेल्टा", "2 बीटा + 2 गामा"),
                    correctIndex = 1,
                    expEn = "Adult HbA (96-98%) consists of 2 alpha and 2 beta chains; HbA2 is alpha2-delta2 and HbF is alpha2-gamma2.",
                    expHi = "HbA में 2 अल्फा और 2 बीटा श्रृंखलाएं होती हैं (HbA2 = अल्फा2-डेल्टा2, HbF = अल्फा2-गामा2)।"
                )
            )
        ),
        DiagramItem(
            id = "diag_wbc_maturation",
            subjectId = "hematology",
            chapterId = "heme_12_wbc_morphology",
            topicId = "heme_12_t1",
            titleEn = "WBC Maturation (Granulopoiesis Stages)",
            titleHi = "श्वेत रक्त कोशिका परिपक्वता (ग्रैनुलोपोएसिस चरण)",
            category = "Hematology",
            captionEn = "Fig: 6-stage Myeloid Granulopoiesis from Myeloblast -> Promyelocyte (Primary granules) -> Myelocyte (Specific granules, last mitosis) -> Metamyelocyte -> Band -> Segmented Neutrophil.",
            captionHi = "चित्र: ग्रैनुलोपोएसिस के 6 चरण — मायलोब्लास्ट से सेगमेंटेड न्यूट्रोफिल (2-5 लोब) तक केंद्रक एवं कणिकाओं का विकास।",
            visualKey = "wbc_maturation",
            explanationEn = "Myeloid granulocyte maturation progresses through 6 stages: Myeloblast (no granules, nucleoli) -> Promyelocyte (primary azurophilic MPO+ granules) -> Myelocyte (secondary specific granules; LAST mitotic stage) -> Metamyelocyte (kidney-bean nucleus) -> Band/Stab form (horseshoe) -> Segmented Neutrophil (2-5 lobes).",
            explanationHi = "ग्रैनुलोपोएसिस के 6 चरण: मायलोब्लास्ट -> प्रोमायलोसाइट (प्राथमिक कणिकाएं) -> मायलोसाइट (विशिष्ट कणिकाएं, अंतिम विभाजनशील अवस्था) -> मेटामयलोसाइट -> बैंड फॉर्म -> सेगमेंटेड न्यूट्रोफिल।",
            flowNodes = listOf(
                FlowchartNode("1. Myeloblast", "15-20 um • Fine chromatin, 2-5 nucleoli, NO granules", 0xFF0B57A4),
                FlowchartNode("2. Promyelocyte", "Primary (Azurophilic / Myeloperoxidase+) granules appear", 0xFF1565C0),
                FlowchartNode("3. Myelocyte", "Secondary specific granules • LAST dividing (mitotic) stage", 0xFF00798C),
                FlowchartNode("4. Metamyelocyte", "Indented kidney-bean nucleus • Non-dividing maturation pool", 0xFF0E8A5F),
                FlowchartNode("5. Band Cell -> Segmented Neutrophil", "Horseshoe -> 2-5 lobes (Left shift = infection; >5 lobes = B12/Folate def.)", 0xFF6D28D9)
            ),
            labels = listOf(
                DiagramLabel(1, "Myelocyte Milestone", "मायलोसाइट चरण", "Last stage capable of mitosis; specific neutrophilic/eosinophilic/basophilic granules appear.", "माइटोसिस की अंतिम अवस्था जिसमें विशिष्ट कणिकाएं बनती हैं।"),
                DiagramLabel(2, "Shift to Left vs Right", "शिफ्ट टू लेफ्ट बनाम राइट", "Left shift = increased band/metamyelocytes in bacterial sepsis; Right shift = hypersegmented (>5 lobes) in Megaloblastic anemia.", "लेफ्ट शिफ्ट = बैक्टीरियल संक्रमण; राइट शिफ्ट = मेगालोब्लास्टिक एनीमिया।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_wbc_1",
                    subjectId = "hematology",
                    chapterId = "heme_12_wbc_morphology",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which is the LAST stage of granulopoiesis capable of mitotic cell division?",
                    qHi = "ग्रैनुलोपोएसिस का कौन सा अंतिम चरण समसूत्री विभाजन (माइटोसिस) करने में सक्षम होता है?",
                    optEn = listOf("Promyelocyte", "Myelocyte", "Metamyelocyte", "Band neutrophil"),
                    optHi = listOf("प्रोमायलोसाइट", "मायलोसाइट", "मेटामयलोसाइट", "बैंड न्यूट्रोफिल"),
                    correctIndex = 1,
                    expEn = "Myeloblast, Promyelocyte, and Myelocyte form the mitotic pool; Metamyelocyte onward is non-dividing.",
                    expHi = "मायलोसाइट विभाजनशील चरण की अंतिम अवस्था है; मेटामयलोसाइट विभाजित नहीं होता।"
                )
            )
        ),
        DiagramItem(
            id = "diag_coagulation",
            subjectId = "hematology",
            chapterId = "heme_19_coagulation_pathways",
            topicId = "heme_19_t2",
            titleEn = "Coagulation Cascade (Intrinsic, Extrinsic & Common)",
            titleHi = "रक्त स्कंदन कैस्केड (इंट्रिंसिक, एक्सट्रिंसिक एवं कॉमन मार्ग)",
            category = "Hematology",
            captionEn = "Fig: Y-shaped Coagulation Cascade mapping Intrinsic Pathway (XII->XI->IX+VIII, aPTT) and Extrinsic Pathway (TF III + VII, PT/INR) converging into Common Pathway (X+V -> II -> I -> XIII cross-linked Fibrin).",
            captionHi = "चित्र: रक्त स्कंदन कैस्केड — इंट्रिंसिक मार्ग (aPTT) व एक्सट्रिंसिक मार्ग (PT/INR) का कॉमन मार्ग (X, V, II, I, XIII) में संगम।",
            visualKey = "coagulation_cascade",
            explanationEn = "Extrinsic pathway (Tissue Factor III + Factor VII + Ca2+, measured by PT/INR) and Intrinsic pathway (Factors XII -> XI -> IX + VIII + PF3 + Ca2+, measured by aPTT) converge on the Common pathway (Factor X + V -> Prothrombin II to Thrombin IIa -> Fibrinogen I to Fibrin monomer -> Cross-linked stable Fibrin Clot via Factor XIII).",
            explanationHi = "एक्सट्रिंसिक मार्ग (Factor VII -> PT) और इंट्रिंसिक मार्ग (XII, XI, IX, VIII -> aPTT) मिलकर कॉमन मार्ग (X, V, II, I) द्वारा फाइब्रिन थक्का बनाते हैं जिसे फैक्टर XIII स्थायी करता है।",
            flowNodes = listOf(
                FlowchartNode("Extrinsic Pathway (Tested by PT / INR)", "Tissue Factor (III) + Factor VII + Ca2+ (IV)", 0xFF0B57A4),
                FlowchartNode("Intrinsic Pathway (Tested by aPTT)", "XII -> XI -> IX + VIII + PF3 + Ca2+", 0xFF00798C),
                FlowchartNode("Common Pathway (PT & aPTT)", "Factor Xa + Factor Va + Ca2+ -> Prothrombinase Complex", 0xFF6D28D9),
                FlowchartNode("Prothrombin (II) -> Thrombin (IIa)", "Cleaves soluble Fibrinogen (I) -> Fibrin Monomer (Ia)", 0xFFD97706),
                FlowchartNode("Factor XIII (Fibrin Stabilizing)", "Cross-linked insoluble stable Fibrin Clot (5M Urea test)", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Vitamin K-Dependent Factors", "विटामिन K निर्भर फैक्टर्स", "Factors II, VII, IX, X (plus anticoagulant Proteins C & S); inhibited by Warfarin.", "फैक्टर II, VII, IX, X (एवं प्रोटीन C, S) विटामिन K पर निर्भर हैं।"),
                DiagramLabel(2, "Factor IV = Calcium (Ca2+)", "फैक्टर IV = कैल्शियम", "Essential bridge in both pathways; chelated by 3.2% Sodium Citrate (1:9 blue-top).", "थक्का बनने हेतु आवश्यक; सिट्रेट ट्यूब (1:9) इसे बांधकर रक्त जमने से रोकती है।"),
                DiagramLabel(3, "PT vs aPTT Monitoring", "PT बनाम aPTT मॉनिटरिंग", "PT/INR monitors Warfarin (Extrinsic/Common); aPTT monitors Unfractionated Heparin & Hemophilia A/B.", "PT/INR वारफेरिन के लिए तथा aPTT हेपरिन व हीमोफीलिया के लिए।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_coag_1",
                    subjectId = "hematology",
                    chapterId = "heme_19_coagulation_pathways",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which coagulation factor is known as the Fibrin Stabilizing Factor?",
                    qHi = "कौन सा कोआगुलेशन फैक्टर 'फाइब्रिन स्टेबिलाइजिंग फैक्टर' कहलाता है?",
                    optEn = listOf("Factor VIII", "Factor X", "Factor XII", "Factor XIII"),
                    optHi = listOf("फैक्टर VIII", "फैक्टर X", "फैक्टर XII", "फैक्टर XIII"),
                    correctIndex = 3,
                    expEn = "Factor XIII cross-links fibrin strands to form a stable clot insoluble in 5M urea.",
                    expHi = "फैक्टर XIII फाइब्रिन तंतुओं को जोड़कर स्थायी थक्का बनाता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_blood_cell_morphology",
            subjectId = "hematology",
            chapterId = "heme_24_pbs_examination",
            topicId = "topic_pbs_reporting",
            titleEn = "Peripheral Blood Cell Morphology Atlas (Leishman Stain)",
            titleHi = "पेरिफेरल ब्लड सेल मॉर्फोलॉजी एटलस (लीशमैन स्टेन)",
            category = "Hematology",
            captionEn = "Fig: Labeled Romanowsky/Leishman-stained peripheral blood smear identification guide showing Erythrocyte (RBC), Neutrophil, Eosinophil, Basophil, Lymphocyte, Monocyte, and Platelets.",
            captionHi = "चित्र: लीशमैन-स्टेन पेरिफेरल ब्लड स्मियर पहचान चार्ट — एरिथ्रोसाइट, न्यूट्रोफिल, इओसिनोफिल, बेसोफिल, लिम्फोसाइट, मोनोसाइट और प्लेटलेट्स।",
            illustrationRes = R.drawable.img_diagram_blood_cells_1796977172190,
            visualKey = "blood_cell_morphology",
            explanationEn = "Accurate 100-cell Differential Leukocyte Count (DLC) on Leishman-stained PBS relies on nuclear shape and cytoplasmic granulation: Neutrophils (40-70%, 2-5 lobes), Lymphocytes (20-40%, dense round nucleus, scant sky-blue rim), Monocytes (2-8%, largest WBC, kidney nucleus, ground-glass cytoplasm), Eosinophils (1-6%, bilobed, bright orange-red granules), Basophils (0-1%, coarse purple-black granules), and Platelets (2-4 um purple fragments).",
            explanationHi = "लीशमैन स्टेन पर DLC पहचान: न्यूट्रोफिल (2-5 लोब), लिम्फोसाइट (गोल गाढ़ा केंद्रक), मोनोसाइट (सबसे बड़ा WBC, किडनी आकार केंद्रक), इओसिनोफिल (नारंगी-लाल कण), बेसोफिल (गहरे बैंगनी कण) और प्लेटलेट्स।",
            flowNodes = listOf(
                FlowchartNode("Erythrocyte (RBC • 7.2 um)", "Anucleate pink biconcave disc with central 1/3 pallor", 0xFFC62828),
                FlowchartNode("Granulocytes (Neut / Eos / Baso)", "Neut: 2-5 lobes | Eos: Bilobed orange | Baso: Obscuring dark purple granules", 0xFF6D28D9),
                FlowchartNode("Agranulocytes (Lymph / Mono)", "Lymph: Round dense nucleus (~RBC size) | Mono: Largest (15-20 um), kidney nucleus", 0xFF0B57A4),
                FlowchartNode("Platelets (Thrombocytes • 2-4 um)", "7-20 platelets/OIF (x 15,000-20,000 = rough count/uL)", 0xFF00798C)
            ),
            labels = listOf(
                DiagramLabel(1, "RBC Reference Ruler", "RBC आकार संदर्भ", "Normal RBC (7.2 um) matches the diameter of a Small Lymphocyte nucleus.", "सामान्य RBC (7.2 um) छोटे लिम्फोसाइट केंद्रक के बराबर होता है।"),
                DiagramLabel(2, "Eosinophil vs Basophil", "इओसिनोफिल बनाम बेसोफिल", "Eosinophils have bright reddish-orange granules (allergy/parasites); Basophils have heparin/histamine dark purple granules.", "इओसिनोफिल में नारंगी-लाल और बेसोफिल में गहरे बैंगनी कण होते हैं।"),
                DiagramLabel(3, "Largest Normal WBC", "सबसे बड़ा सामान्य WBC", "Monocyte (15-20 um) with folded/kidney-shaped nucleus and grayish vacuolated cytoplasm.", "मोनोसाइट पेरिफेरल रक्त की सबसे बड़ी सामान्य श्वेत कोशिका है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_pbs_1",
                    subjectId = "hematology",
                    chapterId = "heme_24_pbs_examination",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "On a Leishman-stained peripheral smear, which leukocyte has a bilobed nucleus with bright orange-red eosinophilic granules?",
                    qHi = "लीशमैन-स्टेन पेरिफेरल स्मियर पर किस श्वेत रक्त कोशिका में द्वि-लोब्ड केंद्रक और चमकीले नारंगी-लाल कण दिखते हैं?",
                    optEn = listOf("Neutrophil", "Eosinophil", "Basophil", "Monocyte"),
                    optHi = listOf("न्यूट्रोफिल", "इओसिनोफिल", "बेसोफिल", "मोनोसाइट"),
                    correctIndex = 1,
                    expEn = "Eosinophils classically exhibit a bilobed (spectacle-shaped) nucleus and coarse reddish-orange cytoplasmic granules.",
                    expHi = "इओसिनोफिल में द्वि-लोब्ड (चश्मे जैसा) केंद्रक और चमकदार नारंगी-लाल कणिकाएं होती हैं।"
                )
            )
        ),

        // ===================== MEDICAL MICROBIOLOGY (4 Diagrams) =====================
        DiagramItem(
            id = "diag_staining",
            subjectId = "medical_microbiology",
            chapterId = "micro_sterilization_staining_media",
            topicId = "micro_sterilization_staining_media_t2",
            titleEn = "Gram Staining Step-by-Step Flowchart",
            titleHi = "ग्राम स्टेनिंग चरणबद्ध फ्लोचार्ट",
            category = "Microbiology",
            captionEn = "Fig: 4-reagent Gram Staining sequence showing Crystal Violet -> Gram's Iodine (Mordant) -> Acetone/Alcohol (Decolorizer) -> Safranin (Counterstain) yielding Purple Gram+ vs Pink Gram-.",
            captionHi = "चित्र: ग्राम स्टेनिंग के 4 चरण — क्रिस्टल वायलेट -> ग्राम आयोडीन -> एसीटोन/अल्कोहल -> सैफ्रेनिन (बैंगनी ग्राम+ बनाम गुलाबी ग्राम-)।",
            visualKey = "gram_staining",
            explanationEn = "Gram stain (Hans Christian Gram, 1884) differentiates bacteria by cell wall peptidoglycan thickness. Thick peptidoglycan in Gram-positive bacteria traps the Crystal Violet-Iodine (CV-I) complex resisting decolorization (Purple/Violet), while thin peptidoglycan + lipid outer membrane in Gram-negative bacteria loses CV-I and takes up Safranin counterstain (Pink/Red).",
            explanationHi = "ग्राम स्टेन कोशिका भित्ति में पेप्टिडोग्लाइकन की मोटाई के आधार पर जीवाणुओं को अलग करता है। ग्राम-पॉजिटिव बैंगनी और ग्राम-निगेटिव गुलाबी/लाल दिखते हैं।",
            flowNodes = listOf(
                FlowchartNode("Step 1: Primary Stain — Crystal Violet (1 min)", "Both Gram+ and Gram- stain Violet/Purple", 0xFF6D28D9),
                FlowchartNode("Step 2: Mordant — Gram's Iodine (1 min)", "Forms insoluble CV-I complex inside cell wall", 0xFF92400E),
                FlowchartNode("Step 3: Decolorizer — Acetone / 95% Alcohol (10-20s)", "CRITICAL STEP: Gram+ stays Purple; Gram- becomes Colorless", 0xFF00798C),
                FlowchartNode("Step 4: Counterstain — Safranin / Dil. Carbol Fuchsin (30s)", "Gram+ = Violet/Purple | Gram- = Pink/Red (100x Oil)", 0xFFC62828)
            ),
            labels = listOf(
                DiagramLabel(1, "Most Critical Step", "सबसे संवेदनशील चरण", "Decolorization with Acetone/Alcohol: over-decolorization turns Gram+ falsely pink.", "डीकलराइजेशन सबसे महत्वपूर्ण है — अधिक समय रखने पर ग्राम+ भी गुलाबी दिख सकते हैं।"),
                DiagramLabel(2, "Gram's Iodine Role", "ग्राम आयोडीन की भूमिका", "Acts as a Mordant binding Crystal Violet into a large CV-I complex.", "मॉर्डेंट के रूप में CV-I कॉम्प्लेक्स बनाता है।"),
                DiagramLabel(3, "Classic Exam Examples", "प्रमुख उदाहरण", "Gram+ Cocci: Staph, Strep | Gram- Bacilli: E. coli, Salmonella, Pseudomonas.", "ग्राम+ कोकाई: स्टैफ, स्ट्रेप | ग्राम- बैसिलाई: E. coli, साल्मोनेला।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_gram_1",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "What is the exact role of Gram's Iodine in the Gram Staining procedure?",
                    qHi = "ग्राम स्टेनिंग प्रक्रिया में ग्राम आयोडीन की क्या भूमिका होती है?",
                    optEn = listOf("Primary stain", "Mordant (fixes dye complex)", "Decolorizer", "Counterstain"),
                    optHi = listOf("प्राथमिक स्टेन", "मॉर्डेंट (रंग को स्थिर करना)", "डीकलराइजर", "काउंटरस्टेन"),
                    correctIndex = 1,
                    expEn = "Gram's Iodine acts as a mordant forming a large insoluble Crystal Violet-Iodine complex inside thick Gram+ cell walls.",
                    expHi = "ग्राम आयोडीन मॉर्डेंट का कार्य कर क्रिस्टल वायलेट के साथ अघुलनशील कॉम्प्लेक्स बनाता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_zn_staining",
            subjectId = "medical_microbiology",
            chapterId = "micro_mycobacteria_anaerobes",
            topicId = "micro_mycobacteria_anaerobes_t1",
            titleEn = "Ziehl-Neelsen (AFB) Acid-Fast Staining Flowchart",
            titleHi = "जील-नीलसन (ZN / AFB) एसिड-फास्ट स्टेनिंग फ्लोचार्ट",
            category = "Microbiology",
            captionEn = "Fig: 3-step Ziehl-Neelsen staining showing Hot 1% Carbol Fuchsin -> Acid Decolorization (20% H2SO4 for M. tb / 5% for M. leprae) -> 0.1% Methylene Blue yielding bright pink beaded AFB rods on a blue background.",
            captionHi = "चित्र: जील-नीलसन (ZN) स्टेनिंग — गर्म कार्बोल फुक्सिन -> 20% H2SO4 (टीबी) / 5% H2SO4 (कुष्ठ) -> मेथिलीन ब्लू (नीली पृष्ठभूमि पर लाल-गुलाबी AFB)।",
            visualKey = "zn_staining",
            explanationEn = "Mycobacteria resist Gram staining because their lipid-rich cell wall contains Mycolic Acid. Heating 1% Carbol Fuchsin softens the waxy wall so dye penetrates; once cooled, Acid-Fast Bacilli (AFB) resist decolorization by 20% H2SO4 (M. tuberculosis) or 5% H2SO4 (M. leprae) and appear as bright red/pink curved beaded rods against a Methylene Blue background.",
            explanationHi = "माइकोबैक्टीरिया की कोशिका भित्ति में मोमी माइकोलिक एसिड होता है। गर्म कार्बोल फुक्सिन भित्ति में प्रवेश कर 20% H2SO4 (टीबी) से धुलाई का प्रतिरोध करता है, जिससे AFB नीली पृष्ठभूमि पर चमकदार लाल-गुलाबी छड़ों के रूप में दिखते हैं।",
            flowNodes = listOf(
                FlowchartNode("Step 1: Primary Stain — 1% Carbol Fuchsin + Heat (5 min)", "Heat gently until steam rises (do NOT boil/dry) -> Penetrates mycolic acid", 0xFFC62828),
                FlowchartNode("Step 2: Acid Decolorizer — 20% H2SO4 (2-3 min)", "M. tb = 20% H2SO4 | M. leprae = 5% H2SO4 | Nocardia = 1% H2SO4", 0xFFD97706),
                FlowchartNode("Step 3: Counterstain — 0.1% Methylene Blue (1-2 min)", "Background cells & non-AFB stain Blue", 0xFF0B57A4),
                FlowchartNode("Result & NTEP Grading (100x Oil)", "Bright Pink/Red curved beaded rods (AFB) on Blue background (Scanty / 1+ / 2+ / 3+)", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Mycolic Acid Barrier", "माइकोलिक एसिड परत", "High-molecular-weight lipid responsible for acid-fastness of Mycobacteria.", "माइकोबैक्टीरिया के एसिड-फास्ट गुण का मुख्य कारण।"),
                DiagramLabel(2, "H2SO4 Concentrations", "H2SO4 की सांद्रता", "20% for M. tuberculosis, 5% for M. leprae, 1% for Nocardia & Cryptosporidium.", "टीबी के लिए 20%, कुष्ठ के लिए 5% तथा नोकार्डिया के लिए 1% H2SO4।"),
                DiagramLabel(3, "Kinyoun Cold Method", "किन्योन कोल्ड विधि", "Uses higher Phenol & Carbol Fuchsin concentration without heating.", "गर्म किए बिना एसिड-फास्ट स्टेनिंग की कोल्ड विधि।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_zn_1",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_mycobacteria_anaerobes",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which concentration of Sulfuric Acid (H2SO4) is used as decolorizer in Ziehl-Neelsen staining for Mycobacterium leprae?",
                    qHi = "माइकोबैक्टीरियम लेप्री (कुष्ठ) की ZN स्टेनिंग में कितने प्रतिशत H2SO4 का उपयोग किया जाता है?",
                    optEn = listOf("1% H2SO4", "5% H2SO4", "20% H2SO4", "50% H2SO4"),
                    optHi = listOf("1% H2SO4", "5% H2SO4", "20% H2SO4", "50% H2SO4"),
                    correctIndex = 1,
                    expEn = "M. leprae is less acid-fast than M. tuberculosis, so 5% H2SO4 is used (vs 20% H2SO4 for M. tuberculosis).",
                    expHi = "M. लेप्री के लिए 5% H2SO4 और M. ट्यूबरकुलोसिस के लिए 20% H2SO4 उपयोग होता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_bacterial_class",
            subjectId = "medical_microbiology",
            chapterId = "micro_intro_morphology",
            topicId = "micro_intro_morphology_t1",
            titleEn = "Bacterial Classification Tree (Gram & Morphology)",
            titleHi = "जीवाणु वर्गीकरण वृक्ष (ग्राम स्टेन एवं आकारिकी)",
            category = "Microbiology",
            captionEn = "Fig: Rapid benchtop bacterial classification tree branching by Gram Stain (Positive vs Negative), Shape (Cocci vs Bacilli), and Key Biochemical Tests (Catalase, Coagulase, MacConkey, Oxidase).",
            captionHi = "चित्र: जीवाणु वर्गीकरण चार्ट — ग्राम स्टेन, आकृति (कोकाई/बैसिलाई) तथा कैटालेज, कोगुलेज, मैककॉन्की व ऑक्सीडेज परीक्षण।",
            visualKey = "bacterial_classification",
            explanationEn = "Rapid identification flowchart used in clinical microbiology benches: Gram-Positive Cocci (Catalase+ Staphylococcus vs Catalase- Streptococcus), Gram-Positive Bacilli (Spore-forming Bacillus/Clostridium vs Non-spore Corynebacterium), Gram-Negative Cocci (Neisseria diplococci), and Gram-Negative Bacilli (Lactose fermenters vs Non-fermenters on MacConkey).",
            explanationHi = "ग्राम स्टेन और जैवरासायनिक परीक्षणों (कैटालेज, कोगुलेज, ऑक्सीडेज, मैककॉन्की) के आधार पर रोगजनक जीवाणुओं की त्वरित पहचान का चार्ट।",
            flowNodes = listOf(
                FlowchartNode("Gram+ Cocci (Purple Spheres)", "Catalase(+): Staph (Coag+ = S. aureus) | Catalase(-): Streptococcus", 0xFF6D28D9),
                FlowchartNode("Gram+ Bacilli (Purple Rods)", "Spore: Bacillus (Aerobic), Clostridium (Anaerobic) | Non-spore: Corynebacterium", 0xFF0B57A4),
                FlowchartNode("Gram- Cocci (Pink Kidney Diplococci)", "Neisseria gonorrhoeae (Glucose+) & N. meningitidis (Glucose+ Maltose+)", 0xFFD97706),
                FlowchartNode("Gram- Bacilli (Pink Rods on MacConkey)", "Pink LF: E. coli, Klebsiella | Pale NLF: Salmonella, Shigella, Pseudomonas (Oxidase+)", 0xFF00798C)
            ),
            labels = listOf(
                DiagramLabel(1, "Catalase Split", "कैटालेज विभाजन", "3% H2O2 bubbles = Staphylococcus (+); No bubbles = Streptococcus (-).", "कैटालेज टेस्ट स्टैफिलोकोकस (+) व स्ट्रेप्टोकोकस (-) को अलग करता है।"),
                DiagramLabel(2, "IMViC for Enterobacteriaceae", "IMViC परीक्षण", "E. coli: + + - - | Klebsiella pneumoniae: - - + +.", "E. coli (++--) तथा Klebsiella (--++)।"),
                DiagramLabel(3, "Oxidase Positive GNB", "ऑक्सीडेज पॉजिटिव", "Pseudomonas, Vibrio, Neisseria, Campylobacter (purple within 10s).", "स्यूडोमोनास, विब्रियो और निसेरिया ऑक्सीडेज पॉजिटिव हैं।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_bact_1",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_intro_morphology",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which rapid biochemical test separates Gram-positive Staphylococcus (clusters) from Streptococcus (chains)?",
                    qHi = "कौन सा त्वरित परीक्षण ग्राम-पॉजिटिव स्टैफिलोकोकस को स्ट्रेप्टोकोकस से अलग करता है?",
                    optEn = listOf("Oxidase test", "Catalase test (3% H2O2)", "Indole test", "Urease test"),
                    optHi = listOf("ऑक्सीडेज टेस्ट", "कैटालेज टेस्ट (3% H2O2)", "इंडोल टेस्ट", "यूरिएज टेस्ट"),
                    correctIndex = 1,
                    expEn = "Staphylococci produce Catalase enzyme that breaks H2O2 into water and oxygen bubbles; Streptococci are Catalase-negative.",
                    expHi = "स्टैफिलोकोकस कैटालेज-पॉजिटिव (बुलबुले) जबकि स्ट्रेप्टोकोकस कैटालेज-निगेटिव होता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_culture_media",
            subjectId = "medical_microbiology",
            chapterId = "micro_sterilization_staining_media",
            topicId = "micro_sterilization_staining_media_t3",
            titleEn = "Culture Media Classification & Plate Identification Atlas",
            titleHi = "कल्चर मीडिया वर्गीकरण एवं अगर प्लेट पहचान चार्ट",
            category = "Microbiology",
            captionEn = "Fig: Visual color-coded Culture Media Atlas & Classification Chart — Agar specs, Enriched (Blood α/β/γ, Chocolate X & V), Enrichment (Liquid), Differential (MacConkey Pink/Pale, CLED Yellow/Blue), Selective (TCBS, LJ, MSA, Thayer-Martin), Transport & Anaerobic (RCM).",
            captionHi = "चित्र: रंग-कोडित कल्चर मीडिया एटलस व वर्गीकरण चार्ट — अगर गुण, एनरिच्ड (ब्लड/चॉकलेट), एनरिचमेंट (तरल), डिफरेंशियल (मैककॉन्की, CLED), सेलेक्टिव (TCBS, LJ, MSA, थेयर-मार्टिन), ट्रांसपोर्ट एवं एनएरोबिक (RCM)।",
            visualKey = "culture_media",
            explanationEn = "Complete visual identification of diagnostic culture media: Agar-Agar (from Gelidium red algae, inert; 1.5–2% solid, 0.2–0.5% semi-solid, melts 98°C, solidifies 42°C). Enriched Solid Media = Blood Agar (5% sheep blood: α green, β clear, γ none) & Chocolate Agar (heated 75–80°C releasing X Hemin & V NAD; Satellitism). Enrichment Media are ALWAYS LIQUID (Selenite-F, Tetrathionate, APW pH 8.6). Differential = MacConkey (Neutral Red: Pink LF vs Pale NLF) & CLED (Bromothymol Blue: Yellow LF vs Blue NLF, prevents Proteus swarming in urine). Selective Solid = TCBS (Yellow V. cholerae), LJ (Malachite green, inspissated for M. tb), MSA (7.5% NaCl, Yellow S. aureus), Thayer-Martin (VCN for Neisseria), SDA (pH 5.6 Fungi). Anaerobic = RCM Broth (Pink saccharolytic C. perfringens vs Black proteolytic C. tetani) & Special = MHA (4 mm, 0.5 McFarland AST).",
            explanationHi = "नैदानिक कल्चर मीडिया की संपूर्ण दृश्य पहचान: अगर-अगर (Gelidium लाल शैवाल, 1.5–2% ठोस, 0.2–0.5% अर्ध-ठोस, 98°C पर पिघलना, 42°C पर जमना)। एनरिच्ड (ठोस) = ब्लड अगर (α/β/γ हीमोलिसिस) व चॉकलेट अगर (X व V फैक्टर, सैटेलाइटिज़्म)। एनरिचमेंट सदैव तरल (सेलेनाइट-F, APW pH 8.6)। डिफरेंशियल = मैककॉन्की (गुलाबी LF / फीका NLF) व CLED (पीला LF / नीला NLF — मूत्र कल्चर में प्रोटियस स्वार्मिंग रोकता है)। सेलेक्टिव = TCBS (पीला विब्रियो), LJ (TB), MSA (7.5% NaCl), थेयर-मार्टिन (VCN), SDA (pH 5.6)। एनएरोबिक = RCM (गुलाबी C. perfringens / काला C. tetani) व AST = MHA (4 mm)।",
            flowNodes = listOf(
                FlowchartNode("1. Consistency & Agar-Agar (Gelidium)", "Liquid (0%) | Semi-solid (0.2–0.5%: Motility/Transport) | Solid (1.5–2%) | Melts 98°C, Sets 42°C", 0xFF0B57A4),
                FlowchartNode("2. Enriched (SOLID) vs Enrichment (LIQUID)", "Enriched: Blood (α/β/γ), Chocolate (X & V), Loeffler | Enrichment: Selenite-F, Tetrathionate, APW pH 8.6", 0xFFC62828),
                FlowchartNode("3. Differential / Indicator Plates", "MacConkey (Neutral Red): Pink LF / Pale NLF | CLED (Urine): Yellow LF / Blue NLF (No Proteus swarming)", 0xFFD81B60),
                FlowchartNode("4. Selective Solid Media", "TCBS (Yellow V. cholerae) | LJ (Inspissated M. tb) | MSA (7.5% NaCl S. aureus) | Thayer-Martin (VCN) | SDA (pH 5.6)", 0xFF0E8A5F),
                FlowchartNode("5. Transport Media (Non-Nutritive)", "Cary-Blair & VR (Vibrio) | Stuart & Amies Charcoal (Neisseria) | BGS (Salmonella/Shigella) | VTM (2–8°C)", 0xFF6A1B9A),
                FlowchartNode("6. Anaerobic & Special Diagnostic", "RCM Broth: Pink (C. perfringens) vs Black (C. tetani) | MHA (4 mm, 0.5 McFarland AST) | TSI (10:10:1)", 0xFF795548)
            ),
            labels = listOf(
                DiagramLabel(1, "CLED Agar (Urine Gold Standard)", "CLED अगर (मूत्र कल्चर गोल्ड स्टैंडर्ड)", "Electrolyte deficiency prevents Proteus swarming; Bromothymol Blue turns Yellow for LF (E. coli) & Blue for NLF.", "इलेक्ट्रोलाइट की कमी से प्रोटियस स्वार्मिंग रुकती है; LF पीली व NLF नीली कॉलोनी देती हैं।"),
                DiagramLabel(2, "MacConkey Agar", "मैककॉन्की अगर", "Bile salts + Crystal Violet inhibit Gram+ bacteria; Neutral Red turns Pink with LF & Pale/Colorless with NLF.", "बाइल सॉल्ट ग्राम+ को रोकते हैं; न्यूट्रल रेड LF को गुलाबी व NLF को फीका दिखाता है।"),
                DiagramLabel(3, "Enrichment vs Enriched Rule", "एनरिचमेंट बनाम एनरिच्ड नियम", "Enrichment media are ALWAYS LIQUID (Selenite-F, APW pH 8.6); Enriched media are SOLID (Blood, Chocolate, Loeffler).", "एनरिचमेंट सदैव तरल (सेलेनाइट-F, APW) तथा एनरिच्ड ठोस (ब्लड/चॉकलेट अगर) होते हैं।"),
                DiagramLabel(4, "Agar-Agar Thermal & % Specs", "अगर-अगर तापमान व सांद्रता", "Derived from red algae Gelidium (inert): Solid 1.5–2%, Semi-solid 0.2–0.5%, Anti-swarm 6%; melts 98°C, solidifies 42°C.", "लाल शैवाल Gelidium से प्राप्त: ठोस 1.5–2%, अर्ध-ठोस 0.2–0.5%; 98°C पर पिघलता व 42°C पर जमता है।"),
                DiagramLabel(5, "Chocolate Agar & Satellitism", "चॉकलेट अगर एवं सैटेलाइटिज़्म", "Blood heated to 75–80°C releases X (Hemin) & V (NAD) for H. influenzae & Neisseria; S. aureus supplies Factor V on Blood agar.", "75–80°C पर गर्म रक्त से X व V कारक मुक्त होते हैं; ब्लड अगर पर S. aureus के पास H. influenzae उगना सैटेलाइटिज़्म है।"),
                DiagramLabel(6, "RCM Anaerobic Color Code", "RCM एनएरोबिक रंग कोड", "Robertson's Cooked Meat: Pink meat = Saccharolytic (C. perfringens); Black foul-smelling meat = Proteolytic (C. tetani).", "RCM ब्रॉथ में गुलाबी = सैकेरोलिटिक (C. perfringens) और काला दुर्गंधयुक्त = प्रोटियोलिटिक (C. tetani)।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_media_1",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which culture medium is the gold standard for routine urine cultures because it prevents swarming of Proteus species?",
                    qHi = "रूटीन मूत्र कल्चर का गोल्ड स्टैंडर्ड कौन सा मीडिया है जो प्रोटियस जीवाणु की स्वार्मिंग को रोकता है?",
                    optEn = listOf("Blood Agar", "Chocolate Agar", "CLED Agar", "TCBS Agar"),
                    optHi = listOf("ब्लड अगर", "चॉकलेट अगर", "CLED अगर", "TCBS अगर"),
                    correctIndex = 2,
                    expEn = "CLED (Cystine-Lactose-Electrolyte-Deficient) agar lacks electrolytes, thereby inhibiting Proteus swarming while supporting both Gram+ and Gram- uropathogens (Yellow LF, Blue NLF).",
                    expHi = "CLED अगर में इलेक्ट्रोलाइट्स नहीं होते, जिससे प्रोटियस की स्वार्मिंग रुक जाती है (LF पीली, NLF नीली कॉलोनी)।"
                ),
                dMcq(
                    id = "dmcq_media_2",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which of the following is an ENRICHMENT medium (liquid broth) used to isolate Salmonella and Shigella from stool?",
                    qHi = "निम्नलिखित में से कौन सा एक एनरिचमेंट माध्यम (तरल ब्रॉथ) है जिसका उपयोग मल से साल्मोनेला व शिगेला पृथक करने में होता है?",
                    optEn = listOf("Blood Agar", "Chocolate Agar", "Selenite-F Broth", "Lowenstein-Jensen Medium"),
                    optHi = listOf("ब्लड अगर", "चॉकलेट अगर", "सेलेनाइट-F ब्रॉथ", "लोवेनस्टीन-जेन्सन माध्यम"),
                    correctIndex = 2,
                    expEn = "Enrichment media are ALWAYS liquid broths (Selenite-F, Tetrathionate, Alkaline Peptone Water) that suppress commensals while boosting pathogens. Blood and Chocolate agar are solid Enriched media.",
                    expHi = "एनरिचमेंट मीडिया सदैव तरल होते हैं (सेलेनाइट-F, टेट्राथायोनेट, APW); ब्लड व चॉकलेट अगर ठोस एनरिच्ड मीडिया हैं।"
                ),
                dMcq(
                    id = "dmcq_media_3",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Agar-Agar used in solid culture media is obtained from red marine algae (Gelidium). What are its melting and solidifying temperatures?",
                    qHi = "ठोस कल्चर मीडिया में प्रयुक्त अगर-अगर लाल समुद्री शैवाल (Gelidium) से मिलता है। इसका पिघलने व जमने का तापमान क्या है?",
                    optEn = listOf("Melts at 60°C, solidifies at 37°C", "Melts at 98°C, solidifies at 42°C", "Melts at 121°C, solidifies at 56°C", "Melts at 80°C, solidifies at 20°C"),
                    optHi = listOf("60°C पर पिघलना, 37°C पर जमना", "98°C पर पिघलना, 42°C पर जमना", "121°C पर पिघलना, 56°C पर जमना", "80°C पर पिघलना, 20°C पर जमना"),
                    correctIndex = 1,
                    expEn = "Agar-Agar melts at 98°C and solidifies at 42°C, allowing blood or heat-sensitive supplements to be mixed safely at 45–50°C. Concentration: 1.5–2% solid, 0.2–0.5% semi-solid.",
                    expHi = "अगर-अगर 98°C पर पिघलता है और 42°C पर जमता है, जिससे 45–50°C पर रक्त सुरक्षित रूप से मिलाया जा सकता है।"
                ),
                dMcq(
                    id = "dmcq_media_4",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Haemophilus influenzae requires Factors X (Hemin) and V (NAD) for growth. Which medium provides both directly and what is its growth around S. aureus on Blood Agar called?",
                    qHi = "Haemophilus influenzae को X (हीमिन) व V (NAD) फैक्टर चाहिए। कौन सा मीडिया दोनों सीधे देता है और ब्लड अगर पर S. aureus के पास इसकी वृद्धि क्या कहलाती है?",
                    optEn = listOf("MacConkey Agar; Swarming", "Chocolate Agar; Satellitism", "TCBS Agar; Metachromasia", "CLED Agar; Hemodigestion"),
                    optHi = listOf("मैककॉन्की अगर; स्वार्मिंग", "चॉकलेट अगर; सैटेलाइटिज़्म", "TCBS अगर; मेटाक्रोमेसिया", "CLED अगर; हीमोडाइजेशन"),
                    correctIndex = 1,
                    expEn = "Heating Blood Agar to 75–80°C produces Chocolate Agar, lysing RBCs to release both Factor X and Factor V. On Blood Agar, S. aureus lyses RBCs to supply Factor V, producing Satellitism of H. influenzae.",
                    expHi = "75–80°C पर गर्म चॉकलेट अगर X व V दोनों कारक मुक्त करता है। ब्लड अगर पर S. aureus के आसपास H. influenzae की वृद्धि 'सैटेलाइटिज़्म' कहलाती है।"
                ),
                dMcq(
                    id = "dmcq_media_5",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    difficulty = DifficultyLevel.HARD,
                    qEn = "In Robertson's Cooked Meat (RCM) anaerobic broth, what color change is produced by Saccharolytic (Clostridium perfringens) vs Proteolytic (Clostridium tetani) organisms?",
                    qHi = "रॉबर्टसन कुक्ड मीट (RCM) एनएरोबिक ब्रॉथ में सैकेरोलिटिक (C. perfringens) बनाम प्रोटियोलिटिक (C. tetani) जीवाणु कौन सा रंग परिवर्तन करते हैं?",
                    optEn = listOf("Saccharolytic = Black; Proteolytic = Pink", "Saccharolytic = Pink (with gas); Proteolytic = Black (foul odor)", "Both turn the meat bright Green", "Neither changes the color of meat"),
                    optHi = listOf("सैकेरोलिटिक = काला; प्रोटियोलिटिक = गुलाबी", "सैकेरोलिटिक = गुलाबी (गैस सहित); प्रोटियोलिटिक = काला (दुर्गंधयुक्त)", "दोनों मांस को हरा करते हैं", "कोई रंग परिवर्तन नहीं होता"),
                    correctIndex = 1,
                    expEn = "In RCM broth, saccharolytic anaerobes like C. perfringens ferment muscle glycogen to turn meat PINK with gas, while proteolytic anaerobes like C. tetani digest meat turning it BLACK with a foul smell.",
                    expHi = "RCM ब्रॉथ में सैकेरोलिटिक (C. perfringens) मांस को गुलाबी (गैस सहित) और प्रोटियोलिटिक (C. tetani) काला व दुर्गंधयुक्त बना देते हैं।"
                ),
                dMcq(
                    id = "dmcq_media_6",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which pair correctly matches the Selective Medium with its Target Pathogen and characteristic appearance / pH?",
                    qHi = "कौन सा युग्म सेलेक्टिव मीडिया और उसके लक्षित रोगजनक / विशेषता को सही ढंग से सुमेलित करता है?",
                    optEn = listOf("TCBS Agar (pH 8.6) -> Vibrio cholerae (Yellow sucrose-fermenting colonies)", "Sabouraud Dextrose Agar (pH 8.6) -> Mycobacterium tuberculosis", "Lowenstein-Jensen Medium (Autoclaved) -> Staphylococcus aureus", "Thayer-Martin Medium (7.5% NaCl) -> Salmonella Typhi"),
                    optHi = listOf("TCBS अगर (pH 8.6) -> Vibrio cholerae (पीली सुक्रोज-किण्वक कॉलोनी)", "SDA अगर (pH 8.6) -> M. tuberculosis", "LJ मीडिया (ऑटोक्लेव्ड) -> S. aureus", "थेयर-मार्टिन (7.5% NaCl) -> S. Typhi"),
                    correctIndex = 0,
                    expEn = "TCBS Agar (pH 8.6) is selective for Vibrio cholerae, producing bright YELLOW sucrose-fermenting colonies (V. parahaemolyticus = green). Note: SDA is acidic pH 5.6 for Fungi; LJ is inspissated for M. tb; Thayer-Martin has VCN for Neisseria.",
                    expHi = "TCBS अगर (pH 8.6) पर Vibrio cholerae सुक्रोज किण्वन से पीली कॉलोनी बनाता है। (SDA pH 5.6 कवक हेतु, LJ इंस्पिसेटेड TB हेतु व थेयर-मार्टिन VCN निसेरिया हेतु)।"
                )
            )
        ),

        // ===================== IMMUNOLOGY & SEROLOGY (2 Diagrams) =====================
        DiagramItem(
            id = "diag_ag_ab_reaction",
            subjectId = "immunology_serology",
            chapterId = "immuno_ag_ab_reactions",
            topicId = "immuno_ag_ab_reactions_t1",
            titleEn = "Antigen-Antibody Reaction (Marrack's Lattice & Zone Phenomenon)",
            titleHi = "एंटीजन-एंटीबॉडी अभिक्रिया (लैटिस परिकल्पना एवं ज़ोन घटना)",
            category = "Immunology",
            captionEn = "Fig: Heidelberger-Kendall Precipitin Curve illustrating Prozone (Antibody excess -> False Negative), Zone of Equivalence (Optimal Lattice & Visible Precipitation), and Postzone (Antigen excess).",
            captionHi = "चित्र: प्रेसिपिटिन वक्र — प्रोज़ोन (अधिक एंटीबॉडी -> फाल्स निगेटिव), समतुल्यता क्षेत्र (इष्टतम लैटिस निर्माण) तथा पोस्टज़ोन (अधिक एंटीजन)।",
            visualKey = "ag_ab_reaction",
            explanationEn = "Visible Precipitation (soluble Ag) and Agglutination (particulate Ag) require optimal multivalent cross-linking (Marrack's Lattice Hypothesis) at the Zone of Equivalence. Excess Antibody causes the Prozone Phenomenon (false-negative VDRL/Widal/Brucella; resolved by serial serum dilution). Excess Antigen causes the Postzone Phenomenon.",
            explanationHi = "दृश्यमान प्रेसिपिटेशन व एग्लूटिनेशन केवल समतुल्यता क्षेत्र (Zone of Equivalence) में लैटिस बनने से होता है। अधिक एंटीबॉडी से प्रोज़ोन घटना (फाल्स निगेटिव) होती है जिसे सीरम डाइल्यूट कर दूर किया जाता है।",
            flowNodes = listOf(
                FlowchartNode("Prozone (Antibody Excess)", "No large lattice forms -> FALSE NEGATIVE! Fix: Serial dilution of serum", 0xFFC62828),
                FlowchartNode("Zone of Equivalence (Optimal Ag : Ab)", "Maximum cross-linked Lattice -> Peak visible Precipitate / Agglutination", 0xFF0E8A5F),
                FlowchartNode("Postzone (Antigen Excess)", "Small soluble complexes -> Weak/Negative reaction", 0xFFD97706),
                FlowchartNode("Serology Applications", "Precipitation (VDRL, Ouchterlony) | Agglutination (Widal, Blood Group, Coombs)", 0xFF0B57A4)
            ),
            labels = listOf(
                DiagramLabel(1, "Prozone Phenomenon", "प्रोज़ोन घटना", "Antibody excess blocks cross-linking causing false-negative VDRL/Widal in undiluted serum.", "अधिक एंटीबॉडी के कारण अनडाइल्यूटेड सीरम में फाल्स निगेटिव परिणाम।"),
                DiagramLabel(2, "Zone of Equivalence", "समतुल्यता क्षेत्र", "Optimal Ag:Ab ratio forming maximal insoluble lattice (Marrack's Hypothesis).", "इष्टतम अनुपात में सर्वाधिक लैटिस और स्पष्ट रिएक्शन।"),
                DiagramLabel(3, "Precipitation vs Agglutination", "प्रेसिपिटेशन बनाम एग्लूटिनेशन", "Precipitation uses SOLUBLE antigen (VDRL); Agglutination uses PARTICULATE antigen (RBC/Latex/Bacteria).", "प्रेसिपिटेशन में घुलनशील एंटीजन और एग्लूटिनेशन में कणीय एंटीजन होता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_agab_1",
                    subjectId = "immunology_serology",
                    chapterId = "immuno_ag_ab_reactions",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "A false-negative VDRL or Widal test due to excess antibodies in undiluted serum is known as:",
                    qHi = "अनडाइल्यूटेड सीरम में अधिक एंटीबॉडी के कारण VDRL या विडाल टेस्ट का फाल्स-निगेटिव आना क्या कहलाता है?",
                    optEn = listOf("Postzone phenomenon", "Prozone phenomenon", "Zone of equivalence", "Complement fixation"),
                    optHi = listOf("पोस्टज़ोन घटना", "प्रोज़ोन घटना", "समतुल्यता क्षेत्र", "कॉम्प्लीमेंट फिक्सेशन"),
                    correctIndex = 1,
                    expEn = "Prozone phenomenon results from antibody excess preventing lattice cross-linking and is overcome by diluting the serum.",
                    expHi = "प्रोज़ोन घटना अधिक एंटीबॉडी के कारण होती है; सीरम को डाइल्यूट करने पर परीक्षण पॉजिटिव आ जाता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_elisa",
            subjectId = "immunology_serology",
            chapterId = "immuno_ab_elisa_serology",
            topicId = "immuno_ab_elisa_serology_t1",
            titleEn = "ELISA Principle (Sandwich & Indirect Assay)",
            titleHi = "एलिसा (ELISA) परीक्षण का सिद्धांत (सैंडविच एवं इनडायरेक्ट)",
            category = "Immunology",
            captionEn = "Fig: Step-by-step ELISA microtiter well mechanism — Coating, Sample Ag/Ab capture, HRP Enzyme Conjugate, and TMB Substrate color development read at 450 nm.",
            captionHi = "चित्र: एलिसा माइक्रोटाइटर वेल प्रक्रिया — कोटिंग, सैंपल बाइंडिंग, HRP एंजाइम कॉन्जुगेट और TMB सब्सट्रेट रंग विकास (450 nm)।",
            illustrationRes = R.drawable.img_diagram_elisa_pcr_1796961382078,
            visualKey = "elisa_principle",
            explanationEn = "Enzyme-Linked Immunosorbent Assay detects antigens (Sandwich ELISA, e.g., HBsAg, Dengue NS1) or antibodies (Indirect ELISA, e.g., Anti-HIV, Anti-HCV). An enzyme-conjugated antibody (HRP or ALP) cleaves a colorless chromogenic substrate (TMB) into a colored product measured spectrophotometrically at 450 nm after adding H2SO4 stop solution.",
            explanationHi = "एलिसा एंटीजन (सैंडविच — HBsAg, NS1) या एंटीबॉडी (इनडायरेक्ट — HIV, HCV) की जांच करता है। HRP एंजाइम रंगहीन TMB सब्सट्रेट को रंगीन उत्पाद में बदलता है जिसे 450 nm पर पढ़ा जाता है।",
            flowNodes = listOf(
                FlowchartNode("1. Coating Polystyrene Microtiter Well", "Capture Antigen (Indirect) or Capture Antibody (Sandwich) immobilized", 0xFF0B57A4),
                FlowchartNode("2. Sample Addition & Washing", "Patient target Ag/Ab binds specifically; wash removes unbound proteins", 0xFF00798C),
                FlowchartNode("3. Enzyme Conjugate (HRP / ALP)", "Secondary Ab linked to Horseradish Peroxidase binds immunocomplex", 0xFFD97706),
                FlowchartNode("4. Substrate (TMB) -> Stop (H2SO4)", "Blue -> Yellow color measured at 450 nm on ELISA Reader", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Sandwich ELISA", "सैंडविच एलिसा", "Detects Antigen (e.g., HBsAg, Dengue NS1, Beta-hCG).", "एंटीजन की पहचान (HBsAg, डेंगू NS1)।"),
                DiagramLabel(2, "Indirect ELISA", "इनडायरेक्ट एलिसा", "Detects Antibody (e.g., Anti-HIV, Anti-HCV, IgM).", "एंटीबॉडी की पहचान (HIV, HCV)।"),
                DiagramLabel(3, "HRP + TMB Readout", "HRP + TMB रीडिंग", "Color intensity is directly proportional to concentration (except Competitive ELISA = inverse).", "रंग की तीव्रता सान्द्रता के समानुपाती होती है (कॉम्पिटिटिव ELISA में व्युत्क्रमानुपाती)।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_elisa_1",
                    subjectId = "immunology_serology",
                    chapterId = "immuno_ab_elisa_serology",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which enzyme is most widely used as a conjugate label in clinical ELISA kits?",
                    qHi = "क्लिनिकल ELISA किट में सबसे अधिक उपयोग होने वाला एंजाइम कौन सा है?",
                    optEn = listOf("Amylase", "Horseradish Peroxidase (HRP)", "Urease", "Lipase"),
                    optHi = listOf("एमाइलेज", "हॉर्सरैडिश पेरोक्सीडेज (HRP)", "यूरिएज", "लाइपेज"),
                    correctIndex = 1,
                    expEn = "HRP with TMB substrate (read at 450 nm after H2SO4 stop) is the most common enzyme-substrate conjugate in diagnostic ELISA.",
                    expHi = "HRP और TMB सब्सट्रेट का उपयोग सबसे अधिक ELISA किट में होता है।"
                )
            )
        ),

        // ===================== MEDICAL GENETICS (2 Diagrams) =====================
        DiagramItem(
            id = "diag_dna_replication",
            subjectId = "medical_genetics",
            chapterId = "genetics_dna_pcr_chromosomes",
            topicId = "genetics_dna_pcr_chromosomes_t1",
            titleEn = "DNA Replication (Semiconservative Fork)",
            titleHi = "DNA प्रतिकृति (सेमी-कंजर्वेटिव रेप्लिकेशन फोर्क)",
            category = "Genetics",
            captionEn = "Fig: Semiconservative DNA Replication Fork showing Helicase unwinding, Topoisomerase, Leading strand (5'->3' continuous), and Lagging strand (Okazaki fragments joined by DNA Ligase).",
            captionHi = "चित्र: DNA रेप्लिकेशन फोर्क — हेलिकेज, टोपोआइसोमरेज, लीडिंग स्ट्रैंड (5'->3') और लैगिंग स्ट्रैंड (ओकाज़ाकी खंड व DNA लाइगेज)।",
            visualKey = "dna_replication",
            explanationEn = "Occurs in the S-phase of cell cycle. Helicase unwinds dsDNA, Topoisomerase relieves supercoiling, Primase lays RNA primer, DNA Polymerase synthesizes strictly 5' -> 3' continuously on Leading strand and discontinuously as Okazaki fragments on Lagging strand, finally sealed by DNA Ligase.",
            explanationHi = "कोशिका चक्र के S-चरण में होता है। हेलिकेज DNA खोलता है, DNA पॉलीमरेज 5' से 3' दिशा में लीडिंग व लैगिंग (ओकाज़ाकी खंड) स्ट्रैंड बनाता है जिन्हें DNA लाइगेज जोड़ता है।",
            flowNodes = listOf(
                FlowchartNode("1. Unwinding: Helicase + SSB Proteins", "Breaks H-bonds; Topoisomerase removes supercoiling stress", 0xFF0B57A4),
                FlowchartNode("2. Priming: RNA Primase", "Synthesizes short RNA primer with free 3'-OH group", 0xFF00798C),
                FlowchartNode("3. Elongation: DNA Polymerase (5' -> 3')", "Leading strand continuous; Lagging strand = Okazaki fragments", 0xFF6D28D9),
                FlowchartNode("4. Proofreading & Ligation: DNA Ligase", "Seals Okazaki nicks via phosphodiester bonds", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Synthesis Direction: 5' -> 3'", "दिशा: 5' से 3'", "All DNA polymerases synthesize strictly 5' to 3' reading template 3' to 5'.", "सभी DNA पॉलीमरेज केवल 5' से 3' दिशा में नया स्ट्रैंड बनाते हैं।"),
                DiagramLabel(2, "Okazaki Fragments", "ओकाज़ाकी खंड", "Short lagging-strand fragments joined by DNA Ligase.", "लैगिंग स्ट्रैंड के छोटे खंड जिन्हें लाइगेज जोड़ता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_dna_1",
                    subjectId = "medical_genetics",
                    chapterId = "genetics_dna_pcr_chromosomes",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which enzyme seals the nicks between Okazaki fragments on the lagging strand during DNA replication?",
                    qHi = "DNA प्रतिकृति के दौरान लैगिंग स्ट्रैंड के ओकाज़ाकी खंडों को कौन सा एंजाइम जोड़ता है?",
                    optEn = listOf("Helicase", "RNA Primase", "DNA Ligase", "Topoisomerase"),
                    optHi = listOf("हेलिकेज", "RNA प्राइमेज", "DNA लाइगेज", "टोपोआइसोमरेज"),
                    correctIndex = 2,
                    expEn = "DNA Ligase forms phosphodiester bonds joining adjacent Okazaki fragments into a continuous DNA strand.",
                    expHi = "DNA लाइगेज फॉस्फोडाइएस्टर बंध बनाकर ओकाज़ाकी खंडों को जोड़ता है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_pcr",
            subjectId = "medical_genetics",
            chapterId = "genetics_pcr_molecular",
            topicId = "genetics_pcr_molecular_t1",
            titleEn = "PCR Process (Thermal Cycling Amplification)",
            titleHi = "पीसीआर (PCR) प्रक्रिया एवं थर्मल साइकिल",
            category = "Molecular",
            captionEn = "Fig: 3-step Polymerase Chain Reaction thermal cycle — Denaturation (94-95 C), Primer Annealing (50-65 C), and Taq Polymerase Extension (72 C) yielding 2^n exponential copies.",
            captionHi = "चित्र: PCR थर्मल साइकिल के 3 चरण — डीनेचुरेशन (94-95 C), प्राइमर एनीलिंग (50-65 C) और टैक पॉलीमरेज एक्सटेंशन (72 C) से 2^n प्रतियां।",
            illustrationRes = R.drawable.img_diagram_pcr_1796977171546,
            visualKey = "pcr_process",
            explanationEn = "Invented by Kary Mullis (1983), PCR exponentially amplifies target DNA (2^n copies in n cycles) through 30-40 repeating thermal cycles: Denaturation (94-95 C), Primer Annealing (50-65 C), and Extension (72 C via heat-stable Taq DNA Polymerase from Thermus aquaticus + Mg2+ cofactor).",
            explanationHi = "कैरी मुलिस द्वारा आविष्कृत PCR 3 ताप चरणों द्वारा DNA की लाखों (2^n) प्रतियां बनाता है: डीनेचुरेशन (94-95 C), एनीलिंग (50-65 C) और टैक पॉलीमरेज द्वारा एक्सटेंशन (72 C)।",
            flowNodes = listOf(
                FlowchartNode("Step 1: Denaturation (94 - 95 C)", "Double-stranded DNA melts into 2 single-stranded templates", 0xFFC62828),
                FlowchartNode("Step 2: Primer Annealing (50 - 65 C)", "Forward & Reverse primers bind complementary target flanks", 0xFF0B57A4),
                FlowchartNode("Step 3: Extension (72 C)", "Thermostable Taq DNA Polymerase + dNTPs + Mg2+ extends 5'->3'", 0xFF0E8A5F),
                FlowchartNode("Repeat 30 - 40 Cycles -> 2^n Amplicons", "Detected via Agarose Gel or Real-Time qPCR (Ct value)", 0xFF6D28D9)
            ),
            labels = listOf(
                DiagramLabel(1, "Taq DNA Polymerase", "टैक DNA पॉलीमरेज", "Isolated from Thermus aquaticus; survives 95 C denaturation without losing activity.", "थर्मस एक्वाटिकस से प्राप्त ताप-स्थिर एंजाइम (72 C पर सक्रिय)।"),
                DiagramLabel(2, "RT-PCR (RNA Viruses)", "RT-PCR", "Reverse Transcriptase converts viral RNA (SARS-CoV-2, HIV, HCV) to cDNA first.", "वायरल RNA को पहले cDNA में बदलकर प्रवर्धित करता है।"),
                DiagramLabel(3, "Ct Value in qPCR", "Ct मान (रियल-टाइम PCR)", "Lower Ct value indicates higher initial viral/target load.", "कम Ct मान अधिक वायरल लोड दर्शाता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_pcr_1",
                    subjectId = "medical_genetics",
                    chapterId = "genetics_pcr_molecular",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "Which temperature corresponds to the Taq DNA Polymerase Extension step in a standard PCR thermal cycle?",
                    qHi = "मानक PCR थर्मल साइकिल में टैक पॉलीमरेज एक्सटेंशन चरण का तापमान कितना होता है?",
                    optEn = listOf("37 C", "55 C", "72 C", "95 C"),
                    optHi = listOf("37 C", "55 C", "72 C", "95 C"),
                    correctIndex = 2,
                    expEn = "Standard PCR steps: Denaturation at 94-95 C, Annealing at 50-65 C, and Extension at 72 C (optimum for Taq polymerase).",
                    expHi = "डीनेचुरेशन 95 C, एनीलिंग 55-60 C और टैक पॉलीमरेज एक्सटेंशन 72 C पर होता है।"
                )
            )
        ),

        // ===================== LABORATORY INSTRUMENTS (2 Diagrams) =====================
        DiagramItem(
            id = "diag_microscope",
            subjectId = "lab_instruments",
            chapterId = "inst_microscope_photometry_centrifuge",
            topicId = "inst_microscope_photometry_centrifuge_t1",
            titleEn = "Compound Light Microscope Anatomy",
            titleHi = "कम्पाउंड लाइट माइक्रोस्कोप की संरचना",
            category = "Instruments",
            captionEn = "Fig: Labeled Binocular Brightfield Microscope highlighting Ocular (10x), Nosepiece Objectives (4x/10x/40x/100x Oil), Mechanical Stage, Abbe Condenser, Iris Diaphragm, and Coarse/Fine Focus.",
            captionHi = "चित्र: कम्पाउंड लाइट माइक्रोस्कोप के नामांकित भाग — ऑक्यूलर (10x), ऑब्जेक्टिव लेंस (100x ऑयल), स्टेज, एब्बे कंडेंसर एवं आइरिस डायफ्राम।",
            illustrationRes = R.drawable.img_diagram_microscope_1796961384511,
            visualKey = "compound_microscope",
            explanationEn = "Standard brightfield binocular microscope uses two lens systems (Ocular 10x + Objectives 4x/10x/40x/100x oil = max 1000x magnification; resolution ~0.2 um). Abbe Condenser and Iris Diaphragm control illumination cone and contrast; Cedarwood oil (RI 1.515) matches glass to prevent light refraction at 100x.",
            explanationHi = "कम्पाउंड माइक्रोस्कोप में दो लेंस प्रणालियां (ऑक्यूलर 10x और ऑब्जेक्टिव 10x/40x/100x, अधिकतम 1000x) होती हैं। 100x लेंस पर सीडरवुड ऑयल (RI 1.515) प्रकाश अपवर्तन रोकता है।",
            flowNodes = listOf(
                FlowchartNode("LED Illuminator -> Abbe Condenser", "Focuses light cone; Iris controls contrast (Up for 100x, Down for wet mount)", 0xFFD97706),
                FlowchartNode("Mechanical Stage & Stained Slide", "X-Y Vernier knobs scan smear in battlement track", 0xFF00798C),
                FlowchartNode("Objectives (4x, 10x, 40x, 100x Oil)", "Primary real inverted image (100x White Ring + Cedarwood Oil)", 0xFF0B57A4),
                FlowchartNode("Ocular / Eyepiece (10x)", "Final virtual magnified image (Max 1000x; Resolution 0.2 um)", 0xFF0E8A5F)
            ),
            labels = listOf(
                DiagramLabel(1, "Ocular Lens (Eyepiece)", "नेत्रिका लेंस (10x)", "Magnifies primary image 10x (Total = Objective x Ocular).", "प्राथमिक प्रतिबिंब को 10 गुना बड़ा करता है।"),
                DiagramLabel(2, "100x Oil Immersion Lens", "100x ऑयल इमर्शन लेंस", "White color band; uses Cedarwood/Immersion oil (RI 1.515) for DLC & Gram smears.", "सफेद रिंग; सीडरवुड ऑयल के साथ DLC व ग्राम स्मीयर देखने हेतु।"),
                DiagramLabel(3, "Abbe Condenser & Iris", "एब्बे कंडेंसर व आइरिस", "Raised high with open iris for 100x stained smears; lowered for wet mounts.", "स्टेन स्लाइड के लिए ऊपर, वेट माउंट के लिए नीचे रखा जाता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_mic_1",
                    subjectId = "lab_instruments",
                    chapterId = "inst_microscope_photometry_centrifuge",
                    difficulty = DifficultyLevel.EASY,
                    qEn = "What is the resolving power (limit of resolution) of a standard compound light microscope?",
                    qHi = "एक मानक कम्पाउंड लाइट माइक्रोस्कोप की विभेदन क्षमता (Resolving Power) कितनी होती है?",
                    optEn = listOf("2.0 mm", "0.2 um (200 nm)", "0.2 nm", "20 um"),
                    optHi = listOf("2.0 mm", "0.2 um (200 nm)", "0.2 nm", "20 um"),
                    correctIndex = 1,
                    expEn = "Brightfield light microscopes resolve down to ~0.2 micrometers (200 nm); Electron microscopes reach ~0.2 nm.",
                    expHi = "लाइट माइक्रोस्कोप की विभेदन सीमा ~0.2 माइक्रोमीटर (200 nm) होती है।"
                )
            )
        ),
        DiagramItem(
            id = "diag_lab_equipment",
            subjectId = "lab_instruments",
            chapterId = "inst_centrifuges",
            topicId = "inst_centrifuges_t1",
            titleEn = "Core Lab Instruments: Spectrophotometer & Centrifuge Schematic",
            titleHi = "प्रमुख लैब उपकरण: स्पेक्ट्रोफोटोमीटर एवं सेंट्रीफ्यूज आरेख",
            category = "Instruments",
            captionEn = "Fig: Optical Light Path of a Spectrophotometer (Lamp -> Monochromator -> Quartz/Glass Cuvette -> Photodetector) paired with Centrifuge Rotor Balancing & RCF (g-force) formula.",
            captionHi = "चित्र: स्पेक्ट्रोफोटोमीटर का प्रकाश पथ (लैंप -> मोनोक्रोमेटर -> क्यूवेट -> फोटोडिटेक्टर) और सेंट्रीफ्यूज रोटर संतुलन व RCF सूत्र।",
            visualKey = "lab_equipment",
            explanationEn = "Key working principles of core diagnostic instruments: Spectrophotometer optical path obeying Beer-Lambert's Law (A = e x c x l), Centrifuge Relative Centrifugal Force (RCF = 1.118 x 10^-5 x r x RPM^2) with diametrically opposite balancing, Autoclave moist heat (121 C / 15 psi / 15 min), and Hot Air Oven dry heat (160 C / 2 hr).",
            explanationHi = "स्पेक्ट्रोफोटोमीटर (बीयर-लैम्बर्ट नियम A = e x c x l), सेंट्रीफ्यूज का RCF सूत्र व संतुलन, तथा ऑटोक्लेव (121 C/15 psi) के कार्य सिद्धांत।",
            flowNodes = listOf(
                FlowchartNode("Spectrophotometer Path", "Tungsten/Deuterium Lamp -> Prism/Grating -> Cuvette (1 cm) -> Photocell -> Readout", 0xFF0B57A4),
                FlowchartNode("Centrifuge (RCF vs RPM)", "RCF = 1.118 x 10^-5 x r x RPM^2 • Always balance tubes opposite!", 0xFF00798C),
                FlowchartNode("Autoclave vs Hot Air Oven", "Autoclave: 121 C/15 psi/15 min | Oven: 160 C/2 hr (Glassware/Oils)", 0xFF0E8A5F),
                FlowchartNode("Micropipette Calibration", "Gravimetric check with distilled water; Reverse pipetting for viscous fluids", 0xFF6D28D9)
            ),
            labels = listOf(
                DiagramLabel(1, "Quartz vs Glass Cuvette", "क्वार्ट्ज बनाम ग्लास क्यूवेट", "Quartz cuvette is mandatory for UV (<340 nm); Glass absorbs UV light.", "UV रेंज (<340 nm) में क्वार्ट्ज क्यूवेट अनिवार्य है।"),
                DiagramLabel(2, "Centrifuge Balancing", "सेंट्रीफ्यूज संतुलन", "Always place equal-weight tubes diametrically opposite; never brake manually.", "समान वजन की ट्यूब हमेशा आमने-सामने रखें।"),
                DiagramLabel(3, "Beer-Lambert Law", "बीयर-लैम्बर्ट नियम", "Absorbance (A) = 2 - log(%T) is directly proportional to concentration & path length.", "अवशोषण (A) सान्द्रता व पथ लंबाई के समानुपाती होता है।")
            ),
            diagramMcqs = listOf(
                dMcq(
                    id = "dmcq_inst_1",
                    subjectId = "lab_instruments",
                    chapterId = "inst_centrifuges",
                    difficulty = DifficultyLevel.MODERATE,
                    qEn = "Which cuvette material is required for UV spectrophotometry below 340 nm?",
                    qHi = "340 nm से कम UV स्पेक्ट्रोफोटोमेट्री के लिए किस सामग्री के क्यूवेट की आवश्यकता होती है?",
                    optEn = listOf("Borosilicate glass", "Polystyrene plastic", "Quartz (fused silica)", "Soda-lime glass"),
                    optHi = listOf("बोरोसिलिकेट ग्लास", "पॉलीस्टायरीन प्लास्टिक", "क्वार्ट्ज (फ्यूज्ड सिलिका)", "सोडा-लाइम ग्लास"),
                    correctIndex = 2,
                    expEn = "Glass and plastic absorb UV wavelengths (<340 nm); Quartz cuvettes transmit UV light accurately.",
                    expHi = "कांच व प्लास्टिक UV किरणों को सोख लेते हैं, इसलिए <340 nm पर क्वार्ट्ज क्यूवेट उपयोग होता है।"
                )
            )
        )
    )

    fun diagramsForTopic(chapterId: String, topicId: String): List<DiagramItem> =
        diagrams.filter { it.chapterId == chapterId && it.topicId == topicId }

    fun diagramsForChapter(chapterId: String): List<DiagramItem> =
        diagrams.filter { it.chapterId == chapterId }

    fun diagramsForSubject(subjectId: String): List<DiagramItem> =
        diagrams.filter { it.subjectId == subjectId }
}
