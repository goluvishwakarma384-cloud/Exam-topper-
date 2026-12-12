package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 9: Medical Genetics (8 chapters).
 */
object SyllabusGeneticsData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "genetics_dna_pcr_chromosomes",
            subjectId = "medical_genetics",
            unitName = "Unit 1: Molecular Biology & Central Dogma",
            order = 1,
            titleEn = "DNA/RNA Structure, Replication, Transcription & Translation",
            titleHi = "DNA/RNA संरचना, प्रतिकृति (रेप्लिकेशन), ट्रांसक्रिप्शन एवं ट्रांसलेशन",
            summaryEn = "Watson-Crick double helix (Purines A,G vs Pyrimidines C,T,U; Chargaff's rule A=T 2 H-bonds, G=C 3 H-bonds), Semiconservative DNA replication (DNA Polymerase 5'->3', Leading vs Okazaki Lagging strand), Transcription (RNA Polymerase), Genetic Code (64 codons, AUG start, UAA/UAG/UGA stop), and Translation on Ribosomes.",
            summaryHi = "DNA द्विकुंडलिनी (प्यूरीन A,G व पिरिमिडीन C,T,U), अर्ध-संरक्षी प्रतिकृति, ट्रांसक्रिप्शन (DNA -> mRNA), आनुवंशिक कूट (AUG प्रारंभ; UAA, UAG, UGA समाप्ति) व प्रोटीन संश्लेषण।",
            principleEn = "Central Dogma (Francis Crick): DNA --(Transcription)--> mRNA --(Translation)--> Protein. Reverse Transcriptase in retroviruses (HIV) synthesizes cDNA from RNA.",
            principleHi = "सेंट्रल डोग्मा: DNA से mRNA (ट्रांसक्रिप्शन) और mRNA से प्रोटीन (ट्रांसलेशन)। रेट्रोवायरस में रिवर्स ट्रांसक्रिप्टेज RNA से DNA बनाता है।",
            procedureEn = "Extract genomic DNA from EDTA whole blood (spin-column silica or phenol-chloroform) and check purity via UV spectrophotometry at A260/A280 (pure DNA = 1.8; pure RNA = 2.0).",
            procedureHi = "EDTA रक्त से DNA निकालकर UV स्पेक्ट्रोफोटोमीटर पर A260/A280 अनुपात जांचें (शुद्ध DNA = 1.8; शुद्ध RNA = 2.0)।",
            topicPairs = listOf(
                Triple("DNA Double Helix & Central Dogma", "DNA संरचना एवं सेंट्रल डोग्मा", listOf("A=T (2 H-bonds), G≡C (3 H-bonds); RNA has Uracil instead of Thymine" to "A=T (2 H-बंध), G≡C (3 H-बंध); RNA में यूरेसिल होता है", "DNA Polymerase synthesizes strictly in 5' -> 3' direction" to "DNA पॉलीमरेज केवल 5' -> 3' दिशा में संश्लेषण करता है")),
                Triple("Genetic Code & Nucleic Acid Purity", "आनुवंशिक कूट एवं DNA शुद्धता", listOf("Start codon = AUG (Methionine); Stop = UAA, UAG, UGA" to "प्रारंभ कोडॉन = AUG; समाप्ति कोडॉन = UAA, UAG, UGA", "Pure DNA A260/A280 = 1.8; Pure RNA A260/A280 = 2.0" to "शुद्ध DNA का A260/A280 अनुपात 1.8 होता है"))
            ),
            hyEn = listOf("Start codon is AUG (codes for Methionine); Stop (Nonsense) codons are UAA, UAG, UGA.", "Pure DNA has an A260/A280 absorbance ratio of ~1.8 (RNA ~2.0).", "Okazaki fragments are synthesized on the lagging strand and joined by DNA Ligase."),
            hyHi = listOf("प्रारंभ कोडॉन AUG (मेथियोनिन) और समाप्ति कोडॉन UAA, UAG, UGA हैं।", "शुद्ध DNA का A260/A280 अनुपात लगभग 1.8 होता है।"),
            revEn = listOf("Chargaff's Rule: Purines (A+G) = Pyrimidines (T+C) in dsDNA.", "Introns are non-coding sequences removed by splicing; Exons are expressed."),
            revHi = listOf("इंट्रॉन नॉन-कोडिंग भाग हैं जिन्हें स्प्लाइसिंग द्वारा हटाया जाता है।")
        ),
        quickChapter(
            id = "genetics_chromosomes_karyotyping",
            subjectId = "medical_genetics",
            unitName = "Unit 2: Cytogenetics & Chromosomal Disorders",
            order = 2,
            titleEn = "Human Chromosomes, Karyotyping (G-Banding) & FISH",
            titleHi = "मानव क्रोमोसोम, कैरियोटाइपिंग (G-बैंडिंग) एवं FISH तकनीक",
            summaryEn = "46 human chromosomes (22 pairs autosomes + XX/XY), Denver/ISCN classification (Metacentric, Submetacentric, Acrocentric), Peripheral Blood Lymphocyte Karyotyping (Sodium Heparin tube, PHA mitogen, Colchicine metaphase arrest, Trypsin-Giemsa G-banding), Barr body (Lyon hypothesis), and FISH (Fluorescence In Situ Hybridization).",
            summaryHi = "46 मानव क्रोमोसोम, मेटासेंट्रिक/एक्रोसेंट्रिक वर्गीकरण, हेपरिन रक्त से कैरियोटाइपिंग (PHA, कोल्चिसिन मेटाफेज अरेस्ट, G-बैंडिंग), बार बॉडी तथा FISH।",
            principleEn = "Colchicine inhibits mitotic spindle microtubules, arresting dividing PHA-stimulated T-lymphocytes in METAPHASE when chromosomes are maximally condensed for G-banding.",
            principleHi = "कोल्चिसिन स्पिंडल फाइबर रोककर कोशिकाओं को मेटाफेज अवस्था में स्थिर कर देता है, जिससे स्पष्ट G-बैंडिंग कैरियोटाइप बनता है।",
            procedureEn = "Collect 3-5 mL venous blood in Sodium Heparin (Green top — NEVER EDTA for karyotyping!), culture 72 hr with Phytohemagglutinin (PHA), add Colchicine, hypotonic 0.075M KCl, fix in Carnoy's (3:1 Methanol:Acetic acid), stain Trypsin-Giemsa.",
            procedureHi = "कैरियोटाइपिंग के लिए सोडियम हेपरिन (हरा टॉप) में रक्त लें, PHA से 72 घंटे कल्चर कर कोल्चिसिन व G-बैंडिंग करें।",
            topicPairs = listOf(
                Triple("Karyotyping Steps & Anticoagulant", "कैरियोटाइपिंग के चरण एवं एंटीकोगुलेंट", listOf("Anticoagulant = Sodium Heparin (Green top); Mitogen = PHA" to "एंटीकोगुलेंट = सोडियम हेपरिन; माइटोजन = PHA", "Colchicine arrests cells in METAPHASE; G-banding uses Trypsin + Giemsa" to "कोल्चिसिन मेटाफेज अरेस्ट करता है; G-बैंडिंग = ट्रिप्सिन + गिम्सा")),
                Triple("Barr Body & FISH", "बार बॉडी एवं FISH तकनीक", listOf("Barr Bodies = Number of X chromosomes minus 1 (Normal Female = 1, Male = 0)" to "बार बॉडी = X की संख्या - 1 (सामान्य महिला = 1, पुरुष = 0)", "FISH uses fluorescent DNA probes for microdeletions & translocations" to "FISH फ्लोरोसेंट प्रोब से सूक्ष्म गुणसूत्रीय विकार पकड़ता है"))
            ),
            hyEn = listOf("Sodium Heparin (Green top) is the anticoagulant of choice for Karyotyping (EDTA kills live lymphocyte division).", "Colchicine arrests dividing cells in METAPHASE for karyotyping.", "Number of Barr bodies = Total X chromosomes minus 1 (Turner 45,XO = 0; Klinefelter 47,XXY = 1)."),
            hyHi = listOf("कैरियोटाइपिंग के लिए सोडियम हेपरिन (हरा टॉप) एंटीकोगुलेंट उपयोग होता है।", "कोल्चिसिन कोशिका विभाजन को मेटाफेज अवस्था में रोकता है।"),
            revEn = listOf("Hypotonic 0.075 M KCl swells lymphocytes so chromosomes spread cleanly on slides.", "Drumstick in female neutrophil is equivalent to Barr body."),
            revHi = listOf("महिला न्यूट्रोफिल में दिखने वाला ड्रमस्टिक बार बॉडी के समतुल्य है।")
        ),
        quickChapter(
            id = "genetics_chromosomal_syndromes",
            subjectId = "medical_genetics",
            unitName = "Unit 2: Cytogenetics & Chromosomal Disorders",
            order = 3,
            titleEn = "Numerical & Structural Chromosomal Abnormalities (Syndromes)",
            titleHi = "संख्यात्मक एवं संरचनात्मक गुणसूत्रीय विकार (सिंड्रोम)",
            summaryEn = "Aneuploidies via Nondisjunction: Down Syndrome (Trisomy 21 — 47,XX/XY,+21), Edwards (Trisomy 18), Patau (Trisomy 13), Turner Syndrome (45,X0 — webbed neck, Barr body 0), Klinefelter Syndrome (47,XXY — tall male, Barr body 1), Philadelphia Chromosome t(9;22) BCR-ABL in CML, and Cri-du-chat (5p deletion).",
            summaryHi = "डाउन सिंड्रोम (ट्राइसोमी 21), एडवर्ड्स (ट्राइसोमी 18), पटाऊ (ट्राइसोमी 13), टर्नर (45,X0), क्लाइनफेल्टर (47,XXY) एवं CML में फिलाडेल्फिया क्रोमोसोम t(9;22)।",
            principleEn = "Meiotic nondisjunction causes gain (Trisomy 2n+1) or loss (Monosomy 2n-1) of whole chromosomes; reciprocal translocation t(9;22) creates BCR-ABL fusion oncogene (constitutively active tyrosine kinase).",
            principleHi = "अर्धसूत्री नॉन-डिसजंक्शन से ट्राइसोमी/मोनोसोमी होती है; t(9;22) ट्रांसलोकेशन से CML में BCR-ABL फिलाडेल्फिया क्रोमोसोम बनता है।",
            procedureEn = "Screen prenatal Trisomy 21 using First-Trimester Dual Marker (PAPP-A low, Free Beta-hCG high + NT scan) or Second-Trimester Quadruple Test (AFP low, uE3 low, hCG high, Inhibin-A high) and confirm via NIPT / Amniocentesis.",
            procedureHi = "प्रसवपूर्व डाउन सिंड्रोम स्क्रीनिंग डुअल/क्वाड्रुपल मार्कर और NIPT/एम्नियोसेंटेसिस द्वारा की जाती है।",
            topicPairs = listOf(
                Triple("Autosomal & Sex Chromosome Aneuploidies", "ऑटोसोमल एवं लिंग क्रोमोसोम विकार", listOf("Down (Trisomy 21), Edwards (Trisomy 18), Patau (Trisomy 13)" to "डाउन (21), एडवर्ड्स (18), पटाऊ (13)", "Turner (45,X0 — Female, 0 Barr) vs Klinefelter (47,XXY — Male, 1 Barr)" to "टर्नर (45,X0) बनाम क्लाइनफेल्टर (47,XXY)")),
                Triple("Structural Translocations & Deletions", "संरचनात्मक विकार (ट्रांसलोकेशन व डिलीशन)", listOf("Philadelphia Chromosome: t(9;22) BCR-ABL -> CML" to "फिलाडेल्फिया क्रोमोसोम: t(9;22) -> CML", "t(15;17) PML-RARA -> APL (M3); 5p- deletion -> Cri-du-chat" to "t(15;17) -> APL; 5p डिलीशन -> क्राई-डू-चैट"))
            ),
            headers = listOf("Syndrome / Disorder", "Karyotype / Defect", "Key Lab / Clinical Feature"),
            rows = listOf(
                ComparisonTableRow("Down Syndrome", "47,XX/XY,+21", "Most common trisomy; Simian crease; Low AFP / High hCG"),
                ComparisonTableRow("Turner Syndrome", "45,X0", "Short female, webbed neck, 0 Barr bodies"),
                ComparisonTableRow("Klinefelter Syndrome", "47,XXY", "Tall male, gynecomastia, 1 Barr body, azoospermia"),
                ComparisonTableRow("CML", "t(9;22)(q34;q11)", "Philadelphia chromosome (BCR-ABL1 fusion)")
            ),
            hyEn = listOf("Down Syndrome = Trisomy 21; Edwards = Trisomy 18; Patau = Trisomy 13.", "Turner Syndrome (45,X0) has 0 Barr bodies; Klinefelter Syndrome (47,XXY) has 1 Barr body.", "Philadelphia Chromosome t(9;22) BCR-ABL is the hallmark of Chronic Myeloid Leukemia (CML)."),
            hyHi = listOf("डाउन सिंड्रोम = ट्राइसोमी 21; टर्नर = 45,X0; क्लाइनफेल्टर = 47,XXY।", "फिलाडेल्फिया क्रोमोसोम t(9;22) क्रॉनिक मायलॉयड ल्यूकेमिया (CML) में मिलता है।"),
            revEn = listOf("Down Syndrome Quadruple screen: Low AFP, Low Estriol, High hCG, High Inhibin-A.", "NIPT analyzes cell-free fetal DNA (cffDNA) from maternal plasma."),
            revHi = listOf("NIPT माँ के प्लाज्मा में मौजूद भ्रूण के सेल-फ्री DNA की जांच करता है।")
        ),
        quickChapter(
            id = "genetics_mendelian_inheritance",
            subjectId = "medical_genetics",
            unitName = "Unit 3: Inheritance Patterns & Mutations",
            order = 4,
            titleEn = "Mendelian Inheritance Patterns, Pedigree & Mitochondrial Genetics",
            titleHi = "मेंडेलियन वंशागति, वंशावली विश्लेषण एवं माइटोकॉन्ड्रियल आनुवंशिकी",
            summaryEn = "Autosomal Dominant (every generation, Marfan, Huntington, Familial Hypercholesterolemia), Autosomal Recessive (skips generations, consanguinity, Sickle Cell, Thalassemia, PKU, Cystic Fibrosis), X-Linked Recessive (Hemophilia A/B, G6PD deficiency, Color blindness — no male-to-male transmission), and Maternal Mitochondrial inheritance.",
            summaryHi = "ऑटोसोमल डोमिनेंट, ऑटोसोमल रिसेसिव (सिकल सेल, थैलेसीमिया, PKU), X-लिंक्ड रिसेसिव (हीमोफीलिया, G6PD, वर्णांधता) एवं मातृ माइटोकॉन्ड्रियल वंशागति।",
            principleEn = "In X-linked recessive disorders, carrier mothers transmit to 50% of sons (affected) and 50% of daughters (carriers); affected fathers NEVER transmit to sons (no male-to-male transmission) but ALL daughters are obligate carriers.",
            principleHi = "X-लिंक्ड रिसेसिव रोगों में पिता से पुत्र को रोग कभी नहीं जाता; माँ वाहक होती है। माइटोकॉन्ड्रियल रोग केवल माँ से सभी संतानों में जाते हैं।",
            procedureEn = "Construct 3-generation genetic pedigrees using standard symbols (Square = male, Circle = female, Filled = affected, Double horizontal line = consanguinity) to calculate carrier recurrence risk.",
            procedureHi = "मानक प्रतीकों (वर्ग = पुरुष, वृत्त = महिला, भरी आकृति = रोगी) से वंशावली बनाकर रोग की वंशागति पहचानें।",
            topicPairs = listOf(
                Triple("Autosomal & X-Linked Disorders", "ऑटोसोमल एवं X-लिंक्ड विकार", listOf("AR: Sickle Cell Anemia, Beta-Thalassemia, PKU, Cystic Fibrosis" to "ऑटोसोमल रिसेसिव: सिकल सेल, थैलेसीमिया, PKU", "XLR: Hemophilia A/B, G6PD Deficiency, Duchenne MD, Color Blindness" to "X-लिंक्ड रिसेसिव: हीमोफीलिया, G6PD कमी, वर्णांधता")),
                Triple("Non-Mendelian & Mitochondrial Inheritance", "माइटोकॉन्ड्रियल एवं गैर-मेंडेलियन वंशागति", listOf("Mitochondrial DNA is inherited 100% from MOTHER only" to "माइटोकॉन्ड्रियल DNA केवल माता से संतान में जाता है", "Codominance example: ABO Blood Group & Sickle Cell Trait (HbAS)" to "सह-प्रभाविता (Codominance): ABO रक्त समूह"))
            ),
            hyEn = listOf("Sickle Cell Anemia and Beta-Thalassemia are Autosomal Recessive (25% affected risk if both parents are carriers).", "Hemophilia A (Factor VIII), Hemophilia B (Factor IX), and G6PD deficiency are X-Linked Recessive.", "Mitochondrial genetic disorders (MELAS, LHON) show strictly MATERNAL inheritance."),
            hyHi = listOf("सिकल सेल एनीमिया व थैलेसीमिया ऑटोसोमल रिसेसिव हैं; हीमोफीलिया व G6PD X-लिंक्ड रिसेसिव हैं।", "माइटोकॉन्ड्रियल विकार केवल माता से प्राप्त होते हैं।"),
            revEn = listOf("Absence of male-to-male transmission is the classic pedigree clue for X-linked inheritance.", "ABO blood group exhibits both Multiple Alleles and Codominance."),
            revHi = listOf("ABO रक्त समूह सह-प्रभाविता (Codominance) का उत्कृष्ट उदाहरण है।")
        ),
        quickChapter(
            id = "genetics_mutations_iem",
            subjectId = "medical_genetics",
            unitName = "Unit 3: Inheritance Patterns & Mutations",
            order = 5,
            titleEn = "Gene Mutations & Inborn Errors of Metabolism (Newborn Screening)",
            titleHi = "जीन उत्परिवर्तन (म्यूटेशन) एवं जन्मजात चयापचय विकार (IEM)",
            summaryEn = "Point mutations (Silent, Missense — Sickle Cell Glu6Val, Nonsense — premature stop), Frameshift (insertion/deletion), Trinucleotide repeats, and Newborn Metabolic Screening (Guthrie Dried Blood Spot / Heel Prick at 48-72 hr) for PKU, Congenital Hypothyroidism, Galactosemia, G6PD, CAH, and Hemoglobinopathies.",
            summaryHi = "पॉइंट म्यूटेशन (मिसेंस — सिकल सेल, नॉनसेंस, साइलेंट), फ्रेमशिफ्ट तथा नवजात स्क्रीनिंग (एड़ी से ड्राई ब्लड स्पॉट) — PKU, हाइपोथायरॉइडिज्म, गैलेक्टोसीमिया।",
            principleEn = "Single base substitution (GAG -> GTG) in codon 6 of the Beta-globin gene replaces Glutamic acid with Valine (Missense mutation), causing Hemoglobin S polymerization under hypoxia.",
            principleHi = "बीटा-ग्लोबिन के छठे कोडॉन में ग्लूटामिक एसिड के स्थान पर वैलीन आने (मिसेंस म्यूटेशन) से सिकल सेल एनीमिया (HbS) होता है।",
            procedureEn = "Collect Newborn Screening Dried Blood Spot (DBS) on Whatman 903 filter paper via heel prick 48-72 hours after birth (after protein feeds); air-dry horizontally for TMS/ELISA assays.",
            procedureHi = "जन्म के 48-72 घंटे बाद शिशु की एड़ी से व्हाटमैन 903 फिल्टर पेपर पर ड्राई ब्लड स्पॉट (DBS) लें।",
            topicPairs = listOf(
                Triple("Types of Gene Mutations", "जीन उत्परिवर्तन (म्यूटेशन) के प्रकार", listOf("Missense: Changes amino acid (Sickle Cell Glu6Val)" to "मिसेंस: अमीनो एसिड बदलता है (सिकल सेल)", "Nonsense: Creates Stop codon (Beta0 Thalassemia); Frameshift: Indel" to "नॉनसेंस: स्टॉप कोडॉन बनता है; फ्रेमशिफ्ट: बेस जुड़ना/हटना")),
                Triple("Inborn Errors of Metabolism & NBS", "जन्मजात चयापचय विकार एवं नवजात स्क्रीनिंग", listOf("PKU (Phenylalanine Hydroxylase): Mousy odor, Guthrie / Ferric chloride" to "PKU: चूहे जैसी गंध, गथरी टेस्ट", "Congenital Hypothyroidism (TSH) — Most common preventable cause of ID" to "जन्मजात हाइपोथायरॉइडिज्म (TSH जांच)"))
            ),
            hyEn = listOf("Sickle Cell Anemia is a Missense point mutation substituting Valine for Glutamic acid at position 6 of Beta-globin.", "Phenylketonuria (PKU) is caused by Phenylalanine Hydroxylase deficiency -> mousy urine odor.", "Congenital Hypothyroidism is the most common preventable cause of intellectual disability (screened via newborn heel-prick TSH)."),
            hyHi = listOf("सिकल सेल एनीमिया मिसेंस म्यूटेशन (Glu -> Val) का उदाहरण है।", "नवजात स्क्रीनिंग (हील-प्रिक DBS) से जन्मजात हाइपोथायरॉइडिज्म व PKU की समय पर पहचान होती है।"),
            revEn = listOf("Alkaptonuria (Homogentisate oxidase deficiency): Urine turns black on standing.", "Maple Syrup Urine Disease (MSUD): Branched-chain ketoacid dehydrogenase deficiency."),
            revHi = listOf("एल्केप्टोन्यूरिया में मूत्र हवा में रखने पर काला पड़ जाता है।")
        ),
        quickChapter(
            id = "genetics_pcr_molecular",
            subjectId = "medical_genetics",
            unitName = "Unit 4: Molecular Diagnostics",
            order = 6,
            titleEn = "PCR, Real-Time qPCR, RT-PCR & Blotting Techniques (S/N/W)",
            titleHi = "PCR, रियल-टाइम qPCR, RT-PCR एवं ब्लॉटिंग तकनीक (सदर्न/नॉर्दर्न/वेस्टर्न)",
            summaryEn = "Kary Mullis PCR thermal cycling (Denaturation 94-95 C -> Annealing 50-65 C -> Extension 72 C using heat-stable Taq DNA Polymerase), Reverse Transcription RT-PCR (RNA viruses: HIV, HCV, SARS-CoV-2), Real-Time qPCR (Ct value inversely proportional to viral load), and Southern (DNA), Northern (RNA), Western (Protein) Blotting.",
            summaryHi = "PCR के 3 चरण (डीनेचुरेशन 95 C, एनीलिंग 55-65 C, एक्सटेंशन 72 C — Taq पॉलीमरेज), RT-PCR, qPCR (Ct मान) तथा सदर्न/नॉर्दर्न/वेस्टर्न ब्लॉटिंग।",
            principleEn = "Each PCR cycle doubles target DNA exponentially (2^n). In Real-Time qPCR, a LOWER Cycle Threshold (Ct) value indicates a HIGHER initial target/viral load. Mnemonic 'SNoW DRoP': Southern=DNA, Northern=RNA, Western=Protein.",
            principleHi = "प्रत्येक PCR चक्र में DNA दोगुना (2^n) होता है। qPCR में कम Ct मान अधिक वायरल लोड दर्शाता है। SNoW DRoP: सदर्न=DNA, नॉर्दर्न=RNA, वेस्टर्न=प्रोटीन।",
            procedureEn = "Maintain strict UNIDIRECTIONAL 3-room molecular workflow (1. Reagent Prep -> 2. Extraction -> 3. Amplification/Detection) with dedicated pipettes & barrier tips to prevent amplicon cross-contamination.",
            procedureHi = "संदूषण रोकने हेतु एकदिशीय 3-कमरा PCR कार्यप्रवाह (अभिकर्मक -> एक्सट्रैक्शन -> एम्प्लीफिकेशन) व फिल्टर टिप्स का उपयोग करें।",
            topicPairs = listOf(
                Triple("PCR Steps, Taq Polymerase & qPCR Ct Value", "PCR चरण, Taq पॉलीमरेज एवं qPCR Ct मान", listOf("Denaturation (95 C) -> Annealing (55-65 C) -> Extension (72 C)" to "डीनेचुरेशन (95 C) -> एनीलिंग -> एक्सटेंशन (72 C)", "Taq Polymerase from Thermus aquaticus; Lower Ct = Higher viral load" to "Taq पॉलीमरेज; कम Ct मान = अधिक वायरल लोड")),
                Triple("Blotting Techniques (SNoW DRoP)", "ब्लॉटिंग तकनीक (सदर्न, नॉर्दर्न, वेस्टर्न)", listOf("Southern Blot = DNA; Northern Blot = RNA; Western Blot = Protein" to "सदर्न = DNA; नॉर्दर्न = RNA; वेस्टर्न = प्रोटीन", "RT-PCR uses Reverse Transcriptase to convert viral RNA to cDNA first" to "RT-PCR में RNA को पहले cDNA में बदला जाता है"))
            ),
            flowchartSteps = listOf("1. Sample Nucleic Acid Extraction", "2. Denaturation (94-95 C: dsDNA -> ssDNA)", "3. Annealing (50-65 C: Primers bind)", "4. Extension (72 C: Taq Polymerase copies)", "5. Repeat 35-40 Cycles (Exponential 2^n)", "6. Real-Time Fluorescence / Ct Reading"),
            hyEn = listOf("PCR was invented by Kary Mullis (1983) using heat-stable Taq DNA polymerase from Thermus aquaticus.", "PCR 3-step temperatures: Denaturation 94-95 C, Annealing 50-65 C, Extension 72 C.", "SNoW DRoP mnemonic: Southern = DNA, Northern = RNA, Western = Protein."),
            hyHi = listOf("PCR का आविष्कार कैरी मुलिस ने किया (Taq पॉलीमरेज — थर्मस एक्वेटिकस)।", "SNoW DRoP: सदर्न = DNA, नॉर्दर्न = RNA, वेस्टर्न = प्रोटीन।"),
            revEn = listOf("Lower Ct (Cycle Threshold) = Higher nucleic acid concentration / viral load.", "Always include Positive, Negative (NTC), and Internal Control (IC) in every PCR run."),
            revHi = listOf("कम Ct मान अधिक वायरल लोड दर्शाता है।")
        ),
        quickChapter(
            id = "genetics_sequencing_crispr",
            subjectId = "medical_genetics",
            unitName = "Unit 4: Molecular Diagnostics",
            order = 7,
            titleEn = "DNA Sequencing (Sanger & NGS), RFLP, Microarray & CRISPR",
            titleHi = "DNA सीक्वेंसिंग (सैंगर व NGS), RFLP, माइक्रोएरे एवं CRISPR",
            summaryEn = "Sanger Chain-Termination Sequencing (ddNTPs — dideoxynucleotides), Next-Generation Sequencing (NGS — massive parallel sequencing for oncology & exome panels), Restriction Enzymes & RFLP, DNA Microarrays, and CRISPR-Cas9 gene editing.",
            summaryHi = "सैंगर सीक्वेंसिंग (ddNTPs), नेक्स्ट जनरेशन सीक्वेंसिंग (NGS), रिस्ट्रिक्शन एंजाइम (आणविक कैंची), RFLP एवं CRISPR-Cas9 जीन एडिटिंग।",
            principleEn = "Sanger sequencing uses fluorescently labeled dideoxynucleotides (ddNTPs lacking 3'-OH group) that terminate DNA elongation at specific bases. Restriction endonucleases ('molecular scissors') cleave dsDNA at palindromic sites.",
            principleHi = "सैंगर सीक्वेंसिंग में ddNTPs (3'-OH रहित) श्रृंखला को रोकते हैं। रिस्ट्रिक्शन एंजाइम DNA को विशिष्ट पैलिंड्रोमिक स्थलों पर काटते हैं।",
            procedureEn = "Select Sanger sequencing for targeted single-gene mutation confirmation, NGS for multi-gene cancer/hereditary panels, and Chromosomal Microarray (CMA) for developmental delay copy-number variants.",
            procedureHi = "एकल जीन पुष्टि हेतु सैंगर और मल्टी-जीन कैंसर पैनल हेतु NGS उपयोग किया जाता है।",
            topicPairs = listOf(
                Triple("Sanger Sequencing & NGS", "सैंगर सीक्वेंसिंग एवं NGS", listOf("Sanger uses ddNTP chain terminators (gold standard single-gene)" to "सैंगर में ddNTPs चेन टर्मिनेटर उपयोग होते हैं", "NGS sequences millions of DNA fragments simultaneously" to "NGS एक साथ लाखों DNA खंडों की सीक्वेंसिंग करता है")),
                Triple("Restriction Enzymes & CRISPR-Cas9", "रिस्ट्रिक्शन एंजाइम एवं CRISPR-Cas9", listOf("Restriction Endonucleases = Molecular Scissors (e.g., EcoRI)" to "रिस्ट्रिक्शन एंडोन्यूक्लिएज = आणविक कैंची (EcoRI)", "CRISPR-Cas9 = RNA-guided targeted genome editing" to "CRISPR-Cas9 = गाइड RNA आधारित जीन एडिटिंग"))
            ),
            hyEn = listOf("Sanger sequencing uses dideoxynucleotides (ddNTPs) which lack a 3'-OH group to terminate DNA synthesis.", "Restriction Endonucleases (like EcoRI, HindIII) are known as 'Molecular Scissors'.", "CRISPR-Cas9 uses a guide RNA (gRNA) and Cas9 nuclease for precision genome editing."),
            hyHi = listOf("सैंगर सीक्वेंसिंग में 3'-OH रहित ddNTPs उपयोग होते हैं।", "रिस्ट्रिक्शन एंडोन्यूक्लिएज को 'आणविक कैंची' कहा जाता है।"),
            revEn = listOf("STR (Short Tandem Repeat) profiling is the standard technique for DNA Fingerprinting & paternity testing.", "NGS enables Whole Exome Sequencing (WES) covering protein-coding exons."),
            revHi = listOf("DNA फिंगरप्रिंटिंग में STR प्रोफाइलिंग का उपयोग होता है।")
        ),
        quickChapter(
            id = "genetics_counseling_ethics",
            subjectId = "medical_genetics",
            unitName = "Unit 4: Molecular Diagnostics",
            order = 8,
            titleEn = "Genetic Counseling, Prenatal Diagnosis & Molecular Lab QC",
            titleHi = "आनुवंशिक परामर्श, प्रसवपूर्व निदान एवं मॉलिक्यूलर लैब QC",
            summaryEn = "Pre-marital Thalassemia/Sickle Cell carrier screening (HPLC HbA2 > 3.5%), Invasive Prenatal Diagnosis (CVS at 10-12 wks vs Amniocentesis at 15-18 wks), Non-Invasive Prenatal Testing (NIPT), PCPNDT Act ethics (sex determination strictly illegal in India), and Molecular lab contamination control (Uracil-DNA Glycosylase / UV / Directional flow).",
            summaryHi = "थैलेसीमिया वाहक जांच (HPLC HbA2 > 3.5%), CVS (10-12 सप्ताह) व एम्नियोसेंटेसिस (15-18 सप्ताह), PCPNDT अधिनियम एवं मॉलिक्यूलर लैब QC।",
            principleEn = "Prenatal genetic diagnosis detects severe fetal chromosomal/monogenic disorders early; in India, the PCPNDT Act strictly prohibits fetal sex determination and disclosure.",
            principleHi = "प्रसवपूर्व जांच केवल गंभीर आनुवंशिक विकारों के निदान हेतु है; भारत में PCPNDT अधिनियम के तहत भ्रूण लिंग जांच सख्त गैर-कानूनी है।",
            procedureEn = "Prevent false-positive PCR results by unidirectional workflow, UV-irradiating PCR workstations, cleaning surfaces with 1% freshly prepared sodium hypochlorite followed by 70% ethanol, and running No-Template Controls (NTC).",
            procedureHi = "फॉल्स-पॉजिटिव PCR रोकने हेतु UV लाइट, 1% सोडियम हाइपोक्लोराइट व नो-टेम्पलेट कंट्रोल (NTC) का उपयोग करें।",
            topicPairs = listOf(
                Triple("Prenatal Sampling & PCPNDT Ethics", "प्रसवपूर्व निदान एवं PCPNDT अधिनियम", listOf("CVS (10-12 weeks) vs Amniocentesis (15-18 weeks)" to "CVS (10-12 सप्ताह) बनाम एम्नियोसेंटेसिस (15-18 सप्ताह)", "PCPNDT Act (1994): Prohibits prenatal sex selection/determination" to "PCPNDT अधिनियम (1994): भ्रूण लिंग जांच पूर्णतः निषिद्ध")),
                Triple("Molecular Lab Quality Control", "मॉलिक्यूलर लैब क्वालिटी कंट्रोल", listOf("NTC (No-Template Control) detects reagent/amplicon contamination" to "NTC (नो-टेम्पलेट कंट्रोल) संदूषण पकड़ता है", "Internal Control (IC) rules out PCR inhibitors & extraction failure" to "इंटरनल कंट्रोल (IC) फॉल्स-निगेटिव से बचाता है"))
            ),
            hyEn = listOf("Chorionic Villus Sampling (CVS) is performed at 10-12 weeks; Amniocentesis at 15-18 weeks gestation.", "No-Template Control (NTC) detects amplicon contamination; Internal Control (IC) detects PCR inhibition/extraction failure.", "PCPNDT Act strictly prohibits prenatal fetal sex determination in India."),
            hyHi = listOf("CVS 10-12 सप्ताह पर और एम्नियोसेंटेसिस 15-18 सप्ताह पर किया जाता है।", "PCR में NTC संदूषण और IC एक्सट्रैक्शन/इनहिबिशन की जांच करता है।"),
            revEn = listOf("EDTA (Lavender) is best for DNA/RNA PCR; Heparin INHIBITS Taq DNA polymerase!", "Bleach (sodium hypochlorite) destroys contaminating DNA; alcohol alone does NOT destroy DNA."),
            revHi = listOf("हेपरिन PCR के Taq पॉलीमरेज को बाधित करता है, अतः PCR के लिए EDTA ट्यूब उपयोग करें।")
        )
    )
}
