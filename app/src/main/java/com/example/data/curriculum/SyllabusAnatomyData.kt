package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 8: Human Anatomy & Physiology (12 chapters).
 */
object SyllabusAnatomyData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "anat_systems_overview",
            subjectId = "anatomy_physiology",
            unitName = "Unit 1: Cellular & Tissue Organization",
            order = 1,
            titleEn = "Cell Structure, Organelles, Homeostasis & Primary Tissues",
            titleHi = "कोशिका संरचना, कोशिकांग, होमियोस्टेसिस एवं प्रमुख ऊतक",
            summaryEn = "Eukaryotic cell organelles (Mitochondria powerhouse, Ribosomes protein synthesis, RER/SER, Golgi packaging, Lysosomes suicide bags, Nucleus), Cell membrane fluid mosaic model, Transport (Diffusion, Osmosis, Na+/K+ ATPase pump), and 4 primary tissues (Epithelial, Connective, Muscular, Nervous).",
            summaryHi = "कोशिकांग (माइटोकॉन्ड्रिया, राइबोसोम, लाइसोसोम, गॉल्जीकाय), कोशिका झिल्ली परिवहन (Na+/K+ पंप) तथा 4 प्रमुख ऊतक (एपिथीलियल, संयोजी, पेशीय, तंत्रिका)।",
            principleEn = "Sodium-Potassium ATPase pumps 3 Na+ OUT and 2 K+ INTO the cell per ATP hydrolyzed, maintaining resting membrane potential (~ -70 mV) and osmotic balance.",
            principleHi = "Na+/K+ ATPase पंप प्रति ATP 3 Na+ बाहर और 2 K+ अंदर भेजकर कोशिका विभव व परासरण संतुलन बनाए रखता है।",
            procedureEn = "Identify tissue types microscopically (Squamous, Cuboidal, Columnar, Pseudostratified ciliated, Transitional urothelium) and recognize isotonic (0.9% NaCl) vs hypotonic/hypertonic effects on RBCs.",
            procedureHi = "सूक्ष्मदर्शी पर एपिथीलियल ऊतकों व 0.9% NaCl आइसोटोनिक विलयन के प्रभाव की पहचान करें।",
            topicPairs = listOf(
                Triple("Cell Organelles & Membrane Transport", "कोशिकांग एवं झिल्ली परिवहन", listOf("Mitochondria (ATP/Krebs), Lysosome (Hydrolytic enzymes), Golgi (Packaging)" to "माइटोकॉन्ड्रिया (ATP), लाइसोसोम (आत्मघाती थैली), गॉल्जी", "Na+/K+ Pump: 3 Na+ out, 2 K+ in (Active transport)" to "Na+/K+ पंप: 3 Na+ बाहर, 2 K+ अंदर")),
                Triple("Four Primary Body Tissues", "शरीर के चार प्रमुख ऊतक", listOf("Epithelial (Transitional in Urinary Bladder), Connective (Blood/Bone)" to "एपिथीलियल (मूत्राशय में ट्रांजिशनल) व संयोजी (रक्त/हड्डी)", "Muscular (Skeletal, Cardiac, Smooth) & Nervous (Neuron/Glia)" to "पेशीय (कंकाल, हृदय, चिकनी) एवं तंत्रिका ऊतक"))
            ),
            hyEn = listOf("Lysosomes contain acid hydrolases and are called 'Suicidal Bags' of the cell.", "Transitional epithelium (Urothelium) lines the renal pelvis, ureters, and urinary bladder.", "Na+/K+ ATPase moves 3 Na+ out and 2 K+ in using ATP."),
            hyHi = listOf("लाइसोसोम को कोशिका की 'आत्मघाती थैली' कहा जाता है।", "मूत्राशय की भीतरी परत ट्रांजिशनल एपिथीलियम (यूरोथीलियम) से बनी होती है।"),
            revEn = listOf("0.9% NaCl (Normal Saline) & 5% Dextrose are isotonic to human plasma (~290 mOsm/L).", "Blood is a specialized fluid connective tissue."),
            revHi = listOf("रक्त एक विशेष तरल संयोजी ऊतक है।")
        ),
        quickChapter(
            id = "anat_musculoskeletal",
            subjectId = "anatomy_physiology",
            unitName = "Unit 1: Cellular & Tissue Organization",
            order = 2,
            titleEn = "Skeletal System (206 Bones), Joints & Muscular Physiology",
            titleHi = "कंकाल तंत्र (206 हड्डियाँ), जोड़ एवं पेशीय कार्यिकी",
            summaryEn = "Axial (80 bones: Skull 22, Vertebral column 26, Ribs 24 + Sternum 1, Hyoid, Ear ossicles 6) vs Appendicular skeleton (126 bones), Bone cells (Osteoblasts, Osteocytes, Osteoclasts), Synovial joints, Sarcomere (Actin & Myosin sliding filament theory), and Neuromuscular junction (Acetylcholine).",
            summaryHi = "अक्षीय (80) व उपांगीय (126) कंकाल, कुल 206 हड्डियाँ, अस्थि कोशिकाएं, साइनोवियल जोड़ तथा पेशी संकुचन (एक्टिन-मायोसिन व एसिटाइलकोलीन)।",
            principleEn = "Sliding filament mechanism: Ca2+ released from Sarcoplasmic Reticulum binds Troponin C, exposing Actin sites for Myosin cross-bridge cycling powered by ATP.",
            principleHi = "कैल्शियम (Ca2+) ट्रोपोनिन-C से जुड़कर एक्टिन और मायोसिन के स्लाइडिंग संकुचन को प्रारंभ करता है।",
            procedureEn = "Correlate anatomical landmarks for clinical procedures: Iliac crest (Posterior Superior Iliac Spine) for Bone Marrow biopsy, L3-L4/L4-L5 interspace for Lumbar Puncture (CSF).",
            procedureHi = "बोन मैरो बायोप्सी (इलियक क्रेस्ट) व लम्बर पंक्चर (L3-L4 / L4-L5) के शारीरिक स्थलों को समझें।",
            topicPairs = listOf(
                Triple("Human Skeleton (206 Bones) & Landmarks", "मानव कंकाल (206 हड्डियाँ) एवं क्लिनिकल स्थल", listOf("Longest bone = Femur; Smallest = Stapes (middle ear)" to "सबसे लंबी = फीमर; सबसे छोटी = स्टेपीज (कान)", "Vertebrae: C7, T12, L5, S1 (5 fused), Co1 (4 fused)" to "कशेरुकाएं: C7, T12, L5, सैक्रम, कॉक्सिक्स")),
                Triple("Muscle Contraction & Neuromuscular Junction", "पेशी संकुचन एवं न्यूरोमस्कुलर जंक्शन", listOf("Sarcomere = Z-line to Z-line (Functional unit of muscle)" to "सार्कोमीयर (Z से Z लाइन) पेशी की कार्यात्मक इकाई", "Calcium binds Troponin C; NMJ neurotransmitter = Acetylcholine" to "Ca2+ ट्रोपोनिन-C से जुड़ता है; न्यूरोट्रांसमीटर = एसिटाइलकोलीन"))
            ),
            hyEn = listOf("Adult human skeleton has 206 bones (80 Axial + 126 Appendicular); Stapes is smallest, Femur is longest.", "Spinal cord ends at L1-L2 in adults -> Lumbar puncture is safely performed at L3-L4 or L4-L5.", "Troponin C binds Calcium (Ca2+) to initiate muscle contraction."),
            hyHi = listOf("वयस्क शरीर में 206 हड्डियाँ होती हैं; फीमर सबसे लंबी और स्टेपीज सबसे छोटी है।", "लम्बर पंक्चर (CSF) वयस्क में L3-L4 या L4-L5 स्तर पर किया जाता है।"),
            revEn = listOf("Osteoblasts build bone (ALP+); Osteoclasts resorb bone (ACP+).", "Cardiac muscle has intercalated discs & involuntary rhythmicity."),
            revHi = listOf("ऑस्टियोब्लास्ट हड्डी बनाते हैं और ऑस्टियोक्लास्ट हड्डी का अवशोषण करते हैं।")
        ),
        quickChapter(
            id = "anat_cardiovascular",
            subjectId = "anatomy_physiology",
            unitName = "Unit 2: Cardiovascular & Respiratory Systems",
            order = 3,
            titleEn = "Cardiovascular System, Heart Valves, ECG & Blood Pressure",
            titleHi = "हृदय एवं परिसंचरण तंत्र, वाल्व, ECG तथा रक्तचाप",
            summaryEn = "4 heart chambers & valves (Tricuspid, Pulmonary, Mitral/Bicuspid, Aortic), Conducting system (SA node pacemaker -> AV node -> Bundle of His -> Purkinje fibers), Cardiac cycle (0.8 sec; Lub S1 / Dub S2), Cardiac Output (HR x SV = ~5 L/min), ECG waves (P, QRS, T), and Antecubital fossa venipuncture veins (Median Cubital).",
            summaryHi = "हृदय के 4 कक्ष व वाल्व, SA नोड (पेसमेकर), हृदय चक्र (0.8 सेकंड), कार्डियक आउटपुट (5 L/min), ECG तरंगें एवं फ्लेबोटॉमी नसें (मीडियन क्यूबिटल वेन)।",
            principleEn = "SA node in right atrium generates impulses at 60-100 bpm. Normal BP = 120/80 mmHg; Pulse Pressure = SBP - DBP (~40 mmHg). Median Cubital Vein is first-choice for venipuncture (well-anchored, least painful).",
            principleHi = "SA नोड हृदय का प्राकृतिक पेसमेकर है। सामान्य BP 120/80 mmHg होता है। रक्त संग्रहण हेतु मीडियन क्यूबिटल वेन सर्वोत्तम है।",
            procedureEn = "Identify Antecubital Fossa veins in priority order for phlebotomy: 1. Median Cubital Vein -> 2. Cephalic Vein -> 3. Basilic Vein (avoid basilic if possible due to nearby brachial artery & median nerve).",
            procedureHi = "रक्त संग्रहण हेतु नसों की प्राथमिकता: 1. मीडियन क्यूबिटल -> 2. सिफैलिक -> 3. बेसिलिक वेन।",
            topicPairs = listOf(
                Triple("Heart Anatomy, Conducting System & ECG", "हृदय संरचना, चालन तंत्र एवं ECG", listOf("SA Node = Natural Pacemaker; AV Node = 0.1s delay" to "SA नोड = प्राकृतिक पेसमेकर; AV नोड", "ECG: P = Atrial depol; QRS = Ventricular depol; T = Ventricular repol" to "ECG: P (अलिंद), QRS (निलय संकुचन), T (निलय शिथिलन)")),
                Triple("Venipuncture Anatomy & Hemodynamics", "वेनिपंक्चर एनाटॉमी एवं रक्तचाप", listOf("Phlebotomy 1st choice = Median Cubital Vein" to "रक्त संग्रहण की पहली पसंद = मीडियन क्यूबिटल वेन", "Cardiac Output = Stroke Volume (70 mL) x HR (72) ~ 5 L/min" to "कार्डियक आउटपुट = 70 mL x 72 ~ 5 लीटर/मिनट"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Normal Adult BP", "< 120 / 80 mmHg", "Pulse pressure = ~40 mmHg"),
                ReferenceRangeRow("Cardiac Output / Cycle", "~5.0 L/min | 0.8 sec", "S1 (AV valve closure) / S2 (Semilunar closure)")
            ),
            hyEn = listOf("Median Cubital Vein in the antecubital fossa is the 1st choice vein for venipuncture.", "SA node (Right Atrium) is the natural pacemaker of the heart.", "Pulmonary Artery carries DEOXYGENATED blood; Pulmonary Vein carries OXYGENATED blood."),
            hyHi = listOf("वेनिपंक्चर के लिए मीडियन क्यूबिटल वेन पहली पसंद है।", "SA नोड को हृदय का प्राकृतिक पेसमेकर कहते हैं।"),
            revEn = listOf("Mitral (Bicuspid) valve is between Left Atrium & Left Ventricle.", "S1 ('Lub') = AV valves close; S2 ('Dub') = Aortic & Pulmonary valves close."),
            revHi = listOf("S1 (लब) AV वाल्व बंद होने और S2 (डब) सेमिल्यूनर वाल्व बंद होने से उत्पन्न होता है।")
        ),
        quickChapter(
            id = "anat_respiratory",
            subjectId = "anatomy_physiology",
            unitName = "Unit 2: Cardiovascular & Respiratory Systems",
            order = 4,
            titleEn = "Respiratory System, Lung Volumes, Gas Exchange & O2-Hb Curve",
            titleHi = "श्वसन तंत्र, फेफड़ों के आयतन, गैस विनिमय एवं O2-Hb वक्र",
            summaryEn = "Upper & lower airways, Alveoli (Type I gas exchange, Type II Surfactant — Dipalmitoyl Lecithin), Spirometry Lung Volumes (Tidal Volume 500 mL, Vital Capacity ~4600 mL, Residual Volume 1200 mL), O2 transport (97% OxyHb), CO2 transport (70% Bicarbonate / Hamburger Chloride Shift), and Bohr/Haldane effects.",
            summaryHi = "वायुमार्ग, एल्वियोलाई (टाइप II सर्फेक्टेंट), स्पाइरोमेट्री (टाइडल वॉल्यूम 500 mL, वाइटल कैपेसिटी), O2 व CO2 परिवहन (70% बाइकार्बोनेट व क्लोराइड शिफ्ट)।",
            principleEn = "O2-Hb dissociation curve is Sigmoid; RIGHT shift (releases O2 to tissues) occurs with 'CADET face Right': High CO2, Acid (low pH), 2,3-DPG, Exercise, High Temperature. Majority of CO2 (70%) travels in plasma as HCO3-.",
            principleHi = "O2-Hb वक्र सिग्मॉयड होता है; अधिक CO2, कम pH, 2,3-DPG व तापमान इसे दाईं ओर (Right shift) खिसकाकर ऊतकों को O2 देते हैं।",
            procedureEn = "Correlate respiratory physiology with Arterial Blood Gas (ABG) interpretation (PaO2 80-100 mmHg, PaCO2 35-45 mmHg, SaO2 95-100%) and sputum sample quality.",
            procedureHi = "श्वसन कार्यिकी को ABG मानों (PaO2 80-100, PaCO2 35-45 mmHg) के साथ समझें।",
            topicPairs = listOf(
                Triple("Alveolar Surfactant & Lung Volumes", "सर्फेक्टेंट एवं फेफड़ों के आयतन", listOf("Type II Pneumocytes secrete Surfactant (prevents alveolar collapse)" to "टाइप II न्यूमोसाइट्स सर्फेक्टेंट स्रावित करते हैं", "Tidal Volume = 500 mL; Dead Space = 150 mL; RV = 1200 mL" to "टाइडल वॉल्यूम = 500 mL; डेड स्पेस = 150 mL")),
                Triple("Oxygen & CO2 Transport", "ऑक्सीजन एवं CO2 परिवहन", listOf("Right shift of O2-Hb curve: High CO2, Acid, 2,3-DPG, Temp (Bohr)" to "दायां विस्थापन: अधिक CO2, अम्लता, 2,3-DPG, तापमान", "CO2 transport: 70% Bicarbonate (Carbonic Anhydrase), 23% Carbamino, 7% Dissolved" to "70% CO2 बाइकार्बोनेट के रूप में परिवहित होती है"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Respiratory Rate (Adult)", "12 - 20 breaths/min", "Tidal Volume = 500 mL"),
                ReferenceRangeRow("Vital Capacity (VC)", "3500 - 4800 mL", "IRV + TV + ERV (cannot measure RV by spirometry)")
            ),
            hyEn = listOf("70% of CO2 in blood is transported as Bicarbonate (HCO3-) via RBC Carbonic Anhydrase & Chloride Shift.", "Type II alveolar pneumocytes secrete Pulmonary Surfactant (Dipalmitoyl phosphatidylcholine / Lecithin).", "Right lung has 3 lobes; Left lung has 2 lobes and cardiac notch."),
            hyHi = listOf("रक्त में 70% CO2 बाइकार्बोनेट (HCO3-) के रूप में जाती है।", "टाइप II न्यूमोसाइट्स सर्फेक्टेंट बनाते हैं।"),
            revEn = listOf("Residual Volume (~1200 mL) CANNOT be measured by simple spirometry.", "Medulla oblongata & Pons house respiratory control centers."),
            revHi = listOf("श्वसन नियंत्रण केंद्र मेडुला ऑब्लोंगाटा व पॉन्स में होते हैं।")
        ),
        quickChapter(
            id = "anat_digestive_liver",
            subjectId = "anatomy_physiology",
            unitName = "Unit 3: Digestive, Renal & Endocrine Systems",
            order = 5,
            titleEn = "Digestive System, GI Enzymes, Liver & Pancreatic Physiology",
            titleHi = "पाचन तंत्र, एंजाइम, यकृत (लिवर) एवं अग्न्याशय कार्यिकी",
            summaryEn = "GI tract layers, Salivary Amylase (Ptyalin), Stomach cells (Parietal -> HCl & Intrinsic Factor for Vitamin B12; Chief -> Pepsinogen; G-cells -> Gastrin), Small intestine absorption (Duodenum Iron/Calcium, Jejunum nutrients, Terminal Ileum B12 & Bile salts), Liver functions (Bile, Urea, Clotting factors, Albumin), and Exocrine Pancreas (Trypsin, Lipase, Amylase).",
            summaryHi = "लार एमाइलेज, आमाशय कोशिकाएं (पैराइटल -> HCl व इंट्रिंसिक फैक्टर, चीफ -> पेप्सिनोजेन), छोटी आंत अवशोषण (आयरन ड्यूओडेनम, B12 इलियम), यकृत एवं अग्न्याशय।",
            principleEn = "Parietal (Oxyntic) cells secrete HCl and Intrinsic Factor (Castle's IF), essential for Vitamin B12 absorption in the Terminal Ileum; deficiency causes Pernicious Megaloblastic Anemia.",
            principleHi = "आमाशय की पैराइटल कोशिकाएं HCl व इंट्रिंसिक फैक्टर बनाती हैं जो टर्मिनल इलियम में विटामिन B12 के अवशोषण हेतु आवश्यक है।",
            procedureEn = "Relate organ physiology directly to lab diagnostics: Gastric HCl/B12 -> Megaloblastic anemia; Hepatocytes -> AST/ALT/Albumin/Bilirubin; Pancreas -> Serum Amylase & Lipase.",
            procedureHi = "अंगों की कार्यिकी को लैब परीक्षणों (B12, LFT, एमाइलेज, लाइपेज) से जोड़कर याद रखें।",
            topicPairs = listOf(
                Triple("Stomach Cells & Intestinal Absorption", "आमाशय कोशिकाएं एवं आंत में अवशोषण", listOf("Parietal cells = HCl + Intrinsic Factor; Chief = Pepsinogen" to "पैराइटल = HCl + इंट्रिंसिक फैक्टर; चीफ = पेप्सिनोजेन", "Iron absorbed in Duodenum; Vitamin B12 & Bile Salts in Terminal Ileum" to "आयरन ड्यूओडेनम में; विटामिन B12 टर्मिनल इलियम में अवशोषित")),
                Triple("Liver & Exocrine Pancreas", "यकृत (लिवर) एवं अग्न्याशय के कार्य", listOf("Liver = Largest internal gland (~1.5 kg), produces bile (no enzymes)" to "यकृत शरीर की सबसे बड़ी ग्रंथि है (पित्त में एंजाइम नहीं होते)", "Pancreas: Enterokinase activates Trypsinogen -> Trypsin" to "एंटरोकाइनेज ट्रिप्सिनोजेन को ट्रिप्सिन में सक्रिय करता है"))
            ),
            hyEn = listOf("Iron is predominantly absorbed in the Duodenum; Vitamin B12 and Bile Salts in the Terminal Ileum.", "Bile contains Bile Salts for fat emulsification but contains NO digestive enzymes.", "Kupffer cells are specialized resident macrophages lining liver sinusoids."),
            hyHi = listOf("आयरन का अवशोषण ड्यूओडेनम में और विटामिन B12 का टर्मिनल इलियम में होता है।", "पित्त (Bile) में कोई पाचक एंजाइम नहीं होता।"),
            revEn = listOf("Parietal (Oxyntic) cells -> HCl + Intrinsic Factor.", "Brunner's glands (alkaline mucus) are characteristic of Duodenum."),
            revHi = listOf("ब्रूनर ग्रंथियां ड्यूओडेनम में पाई जाती हैं।")
        ),
        quickChapter(
            id = "anat_renal_urinary",
            subjectId = "anatomy_physiology",
            unitName = "Unit 3: Digestive, Renal & Endocrine Systems",
            order = 6,
            titleEn = "Renal Anatomy, Nephron Physiology, GFR & RAAS System",
            titleHi = "वृक्क (किडनी) संरचना, नेफ्रॉन कार्यिकी, GFR एवं RAAS तंत्र",
            summaryEn = "Nephron (~1 million/kidney: Glomerulus, Bowman's capsule, PCT, Loop of Henle countercurrent multiplier, DCT, Collecting Duct), GFR (~125 mL/min or 180 L/day), Juxtaglomerular Apparatus (Renin -> RAAS), ADH (Vasopressin) on Collecting Duct, Erythropoietin (EPO), and 1-alpha-hydroxylation of Vitamin D.",
            summaryHi = "नेफ्रॉन संरचना (PCT, हेनले लूप, DCT, कलेक्टिंग डक्ट), GFR (125 mL/min), JGA (रेनिन-RAAS), ADH, एरिथ्रोपोइटिन एवं विटामिन D सक्रियण।",
            principleEn = "PCT reabsorbs 100% of filtered Glucose & Amino acids (renal threshold for glucose ~180 mg/dL) and ~65% of Na+/water. ADH acts on Collecting Duct (Aquaporin-2) to concentrate urine; Aldosterone acts on DCT/CD to reabsorb Na+ & excrete K+.",
            principleHi = "PCT 100% ग्लूकोज का पुनः अवशोषण करता है (रीनल थ्रेशोल्ड ~180 mg/dL)। ADH कलेक्टिंग डक्ट पर जल अवशोषण बढ़ाकर मूत्र सांद्रित करता है।",
            procedureEn = "Connect Nephron physiology to KFT & Urinalysis: Creatinine/eGFR estimates Glomerular Filtration; Specific Gravity/Osmolality assesses Tubular Concentration.",
            procedureHi = "क्रिएटिनिन/eGFR ग्लोमेरुलर फिल्ट्रेशन और विशिष्ट गुरुत्व ट्यूबुलर कार्यक्षमता को दर्शाते हैं।",
            topicPairs = listOf(
                Triple("Nephron Segments & Urine Formation", "नेफ्रॉन के भाग एवं मूत्र निर्माण", listOf("GFR = 125 mL/min (~180 L/day); >99% reabsorbed -> 1.5 L urine" to "GFR = 125 mL/min (180 लीटर/दिन -> 1.5 लीटर मूत्र)", "PCT: 100% Glucose/AA reabsorption; Loop of Henle: Countercurrent" to "PCT: ग्लूकोज पुनः अवशोषण; हेनले लूप: काउंटरकरंट")),
                Triple("Renal Hormones (RAAS, ADH, EPO)", "वृक्क हार्मोन (RAAS, ADH, EPO)", listOf("JGA secretes Renin -> Angiotensin II -> Aldosterone (raises BP)" to "JGA रेनिन स्रावित करता है (RAAS रक्तचाप नियंत्रण)", "Kidneys produce Erythropoietin (RBC production) & Calcitriol (Active Vit D)" to "किडनी EPO व सक्रिय विटामिन D (कैल्सिट्रियोल) बनाती है"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Normal GFR", "90 - 125 mL/min/1.73 m^2", "CKD Stage 5 (ESRD) < 15 mL/min"),
                ReferenceRangeRow("Renal Threshold for Glucose", "~180 mg/dL", "Glycosuria appears when blood glucose > 180 mg/dL")
            ),
            hyEn = listOf("Nephron is the structural and functional unit of the kidney (~1 million per kidney).", "Normal GFR = 125 mL/min (180 L/day); Renal threshold for glucose = 180 mg/dL.", "Peritubular interstitial cells of the kidney secrete Erythropoietin (EPO) -> CKD causes normocytic anemia."),
            hyHi = listOf("नेफ्रॉन किडनी की संरचनात्मक व कार्यात्मक इकाई है।", "सामान्य GFR 125 mL/min और ग्लूकोज का रीनल थ्रेशोल्ड 180 mg/dL है।"),
            revEn = listOf("Inulin clearance is the gold standard for GFR; Creatinine clearance is used clinically.", "ADH deficiency causes Diabetes Insipidus (polyuria with very low specific gravity)."),
            revHi = listOf("ADH की कमी से डायबिटीज इन्सिपिडस (अधिक पतला मूत्र) होता है।")
        ),
        quickChapter(
            id = "anat_endocrine",
            subjectId = "anatomy_physiology",
            unitName = "Unit 3: Digestive, Renal & Endocrine Systems",
            order = 7,
            titleEn = "Endocrine System (Pituitary, Thyroid, Parathyroid, Adrenal & Pancreas)",
            titleHi = "अंतःस्रावी तंत्र (पिट्यूटरी, थायरॉयड, पैराथायरॉयड, एड्रीनल एवं अग्न्याशय)",
            summaryEn = "Hypothalamus-Pituitary axis (Anterior: GH, TSH, ACTH, FSH, LH, Prolactin; Posterior stores ADH & Oxytocin), Thyroid (T3, T4, Calcitonin), Parathyroid (PTH raises Ca2+, lowers PO4), Adrenal Cortex (GFR: Aldosterone, Cortisol, Androgens) & Medulla (Adrenaline), and Islets of Langerhans (Alpha Glucagon, Beta Insulin, Delta Somatostatin).",
            summaryHi = "पिट्यूटरी (मास्टर ग्रंथि), थायरॉयड (T3/T4/कैल्सिटोनिन), पैराथायरॉयड (PTH), एड्रीनल (एल्डोस्टीरोन, कॉर्टिसोल, एड्रीनेलिन) तथा लैंगरहैंस द्वीप (इंसुलिन/ग्लूकागॉन)।",
            principleEn = "Endocrine glands are ductless and secrete hormones directly into blood regulated by Negative Feedback loops (e.g., high T3/T4 suppresses pituitary TSH).",
            principleHi = "अंतःस्रावी ग्रंथियां नलिकाविहीन होती हैं और नेगेटिव फीडबैक नियंत्रण से हार्मोन स्रावित करती हैं।",
            procedureEn = "Note circadian/collection requirements: Cortisol peaks at 8 AM (collect 8 AM & 4 PM); ACTH/PTH require chilled EDTA plasma; Prolactin requires stress-free morning sample.",
            procedureHi = "कॉर्टिसोल सुबह 8 बजे अधिकतम होता है; ACTH व PTH के लिए ठंडा EDTA प्लाज्मा आवश्यक है।",
            topicPairs = listOf(
                Triple("Pituitary, Thyroid & Parathyroid", "पिट्यूटरी, थायरॉयड एवं पैराथायरॉयड", listOf("Posterior Pituitary stores Hypothalamic ADH & Oxytocin" to "पश्च पिट्यूटरी ADH व ऑक्सीटोसिन संग्रहीत करती है", "PTH increases serum Ca2+ & decreases Phosphate; Calcitonin lowers Ca2+" to "PTH कैल्शियम बढ़ाता है; कैल्सिटोनिन घटाता है")),
                Triple("Adrenal Gland & Pancreatic Islets", "एड्रीनल ग्रंथि एवं अग्न्याशय के लैंगरहैंस द्वीप", listOf("Adrenal Cortex Zones (GFR): Glomerulosa (Aldo), Fasciculata (Cortisol), Reticularis" to "एड्रीनल कॉर्टेक्स: एल्डोस्टीरोन, कॉर्टिसोल, एंड्रोजन", "Pancreas: Beta cells = Insulin (lowers glucose); Alpha = Glucagon" to "बीटा कोशिका = इंसुलिन; अल्फा = ग्लूकागॉन"))
            ),
            hyEn = listOf("Anterior Pituitary ('Master Gland') secretes GH, TSH, ACTH, FSH, LH, Prolactin; Posterior Pituitary releases ADH & Oxytocin made in Hypothalamus.", "Pancreatic Beta cells secrete Insulin (ONLY hypoglycemic hormone); Alpha cells secrete Glucagon.", "Adrenal cortex mnemonic GFR (Salt, Sugar, Sex): Glomerulosa = Aldosterone, Fasciculata = Cortisol, Reticularis = Androgens."),
            hyHi = listOf("पिट्यूटरी को मास्टर ग्रंथि कहते हैं; ADH व ऑक्सीटोसिन हाइपोथैलेमस में बनते हैं।", "अग्न्याशय की बीटा कोशिकाएं इंसुलिन स्रावित करती हैं।"),
            revEn = listOf("Cushing's = Excess Cortisol; Addison's = Adrenal insufficiency; Pheochromocytoma = Excess Catecholamines (VMA/Metanephrines).", "Parafollicular C-cells of Thyroid secrete Calcitonin."),
            revHi = listOf("थायरॉयड की पैराफॉलिकुलर C-कोशिकाएं कैल्सिटोनिन बनाती हैं।")
        ),
        quickChapter(
            id = "anat_nervous_system",
            subjectId = "anatomy_physiology",
            unitName = "Unit 4: Nervous, Sensory & Reproductive Systems",
            order = 8,
            titleEn = "Nervous System, Brain, Meninges, CSF Circulation & Cranial Nerves",
            titleHi = "तंत्रिका तंत्र, मस्तिष्क, मेनिन्जेस, CSF परिसंचरण एवं कपाल तंत्रिकाएं",
            summaryEn = "Neuron structure & Myelin sheath (Schwann cells PNS / Oligodendrocytes CNS), Brain lobes (Frontal motor/Broca, Parietal sensory, Occipital vision, Temporal hearing/Wernicke), Cerebellum (balance), Medulla (vital centers), Meninges (Dura, Arachnoid, Pia), CSF production by Choroid Plexus (150 mL total, 500 mL/day), and 12 Cranial Nerves.",
            summaryHi = "न्यूरॉन व मायलिन, मस्तिष्क के भाग (सेरीब्रम, सेरीबेलम, मेडुला), मेनिन्जेस, कोरॉयड प्लेक्सस द्वारा CSF निर्माण (150 mL) तथा 12 कपाल तंत्रिकाएं।",
            principleEn = "CSF is secreted by Choroid Plexus in lateral/3rd/4th ventricles, circulates through subarachnoid space, and is absorbed into venous blood via Arachnoid Villi/Granulations.",
            principleHi = "CSF मस्तिष्क के कोरॉयड प्लेक्सस से बनता है, सब-अरैक्नॉइड स्थान में बहता है और अरैक्नॉइड विलाई द्वारा अवशोषित होता है।",
            procedureEn = "Collect CSF by lumbar puncture into 3 sterile numbered tubes (Tube 1: Biochemistry, Tube 2: Microbiology, Tube 3: Cell count/Hematology) to differentiate traumatic tap from SAH.",
            procedureHi = "लम्बर पंक्चर से CSF 3 स्टेराइल ट्यूबों में लें: ट्यूब 1 बायोकेमिस्ट्री, ट्यूब 2 माइक्रोबायोलॉजी, ट्यूब 3 सेल काउंट।",
            topicPairs = listOf(
                Triple("Brain Regions, Meninges & CSF Flow", "मस्तिष्क के भाग, मेनिन्जेस एवं CSF प्रवाह", listOf("Meninges outer to inner (DAP): Dura -> Arachnoid -> Pia mater" to "मेनिन्जेस बाहर से अंदर: ड्यूरा -> अरैक्नॉइड -> पिया मेटर", "CSF secreted by Choroid Plexus (~0.35 mL/min, total volume ~150 mL)" to "CSF कोरॉयड प्लेक्सस से बनता है (कुल ~150 mL)")),
                Triple("12 Cranial Nerves & Autonomic System", "12 कपाल तंत्रिकाएं एवं स्वायत्त तंत्रिका तंत्र", listOf("CN I Olfactory, II Optic, VII Facial, VIII Vestibulocochlear, X Vagus" to "प्रमुख कपाल तंत्रिकाएं: ऑप्टिक (II), फेशियल (VII), वेगस (X)", "Sympathetic (Fight/Flight, Noradrenaline) vs Parasympathetic (Rest, ACh)" to "सिम्पेथेटिक बनाम पैरासिम्पेथेटिक तंत्र"))
            ),
            hyEn = listOf("CSF is produced by the Choroid Plexus in the brain ventricles (~500 mL/day; steady volume ~150 mL).", "Vagus Nerve (CN X) is the longest cranial nerve providing parasympathetic supply to thorax & abdomen.", "Cerebellum coordinates balance, posture, and fine motor movements; Medulla controls heart rate & respiration."),
            hyHi = listOf("CSF का निर्माण कोरॉयड प्लेक्सस में होता है (कुल आयतन ~150 mL)।", "वेगस (CN X) सबसे लंबी कपाल तंत्रिका है।"),
            revEn = listOf("Oligodendrocytes myelinate CNS axons; Schwann cells myelinate PNS axons.", "Broca's area (Frontal) = Motor speech; Wernicke's (Temporal) = Speech comprehension."),
            revHi = listOf("सेरीबेलम शरीर का संतुलन नियंत्रित करता है।")
        ),
        quickChapter(
            id = "anat_reproductive",
            subjectId = "anatomy_physiology",
            unitName = "Unit 4: Nervous, Sensory & Reproductive Systems",
            order = 9,
            titleEn = "Male & Female Reproductive Systems, Menstrual Cycle & Pregnancy hCG",
            titleHi = "नर एवं मादा प्रजनन तंत्र, मासिक चक्र एवं गर्भावस्था (hCG)",
            summaryEn = "Male reproductive anatomy (Testes: Sertoli cells support sperm, Leydig cells secrete Testosterone; Seminal vesicles secrete Fructose; Prostate PSA), Female anatomy (Ovary, Fallopian tube fertilization in Ampulla, Uterus), 28-day Menstrual cycle (LH surge triggers Ovulation on Day 14), Placenta & Beta-hCG.",
            summaryHi = "नर प्रजनन तंत्र (सर्टोली व लेडिग कोशिकाएं, फ्रक्टोज, प्रोस्टेट), मादा प्रजनन तंत्र (फैलोपियन ट्यूब निषेचन), मासिक चक्र (LH सर्ज — दिन 14 ओव्यूलेशन) एवं Beta-hCG।",
            principleEn = "LH surge on Day 13-14 induces Ovulation. After fertilization in the Ampulla of Fallopian tube and implantation, Syncytiotrophoblast secretes Beta-hCG (doubles every 48 hr in early pregnancy, detected in urine/serum pregnancy tests).",
            principleHi = "दिन 14 पर LH सर्ज से ओव्यूलेशन होता है। निषेचन के बाद सिंसिटियोट्रोफोब्लास्ट Beta-hCG बनाता है जिससे प्रेग्नेंसी टेस्ट पॉजिटिव आता है।",
            procedureEn = "Perform Urine Pregnancy Test (UPT) on first-morning concentrated urine (detects >= 25 mIU/mL Beta-hCG). Correlate Seminal Fructose (Seliwanoff test) with seminal vesicle patency.",
            procedureHi = "प्रेग्नेंसी टेस्ट (UPT) सुबह के पहले मूत्र से करें (>= 25 mIU/mL Beta-hCG)। वीर्य में फ्रक्टोज सेमिनल वेसिकल दर्शाता है।",
            topicPairs = listOf(
                Triple("Male Reproductive Physiology & Semen", "नर प्रजनन कार्यिकी एवं वीर्य", listOf("Leydig cells = Testosterone; Sertoli cells = Blood-testis barrier & Inhibin" to "लेडिग कोशिकाएं = टेस्टोस्टेरोन; सर्टोली = शुक्राणु पोषण", "Seminal Vesicles provide Fructose (energy) & ~60-70% semen volume" to "सेमिनल वेसिकल वीर्य को फ्रक्टोज व 60-70% आयतन देते हैं")),
                Triple("Menstrual Cycle & Pregnancy Hormones", "मासिक चक्र एवं गर्भावस्था हार्मोन", listOf("Ovulation = LH surge (~14 days before next menses); Corpus Luteum = Progesterone" to "LH सर्ज से ओव्यूलेशन; कॉर्पस ल्यूटियम प्रोजेस्टेरोन बनाता है", "Fertilization occurs in Ampulla; Beta-hCG from Syncytiotrophoblast" to "निषेचन एम्पुला में होता है; Beta-hCG प्लेसेंटा से बनता है"))
            ),
            hyEn = listOf("Leydig (Interstitial) cells of testes secrete Testosterone; Seminal vesicles secrete Fructose.", "Fertilization normally occurs in the Ampulla of the Fallopian tube.", "Beta-hCG is secreted by Syncytiotrophoblast and peaks at 8-10 weeks of gestation."),
            hyHi = listOf("टेस्टिस की लेडिग कोशिकाएं टेस्टोस्टेरोन और सेमिनल वेसिकल फ्रक्टोज बनाते हैं।", "निषेचन सामान्यतः फैलोपियन ट्यूब के एम्पुला में होता है।"),
            revEn = listOf("LH surge triggers ovulation; Progesterone dominates luteal/secretory phase.", "Sperm count < 15-16 million/mL = Oligozoospermia."),
            revHi = listOf("ओव्यूलेशन LH सर्ज के कारण होता है।")
        ),
        quickChapter(
            id = "anat_special_senses_skin",
            subjectId = "anatomy_physiology",
            unitName = "Unit 4: Nervous, Sensory & Reproductive Systems",
            order = 10,
            titleEn = "Special Senses (Eye, Ear) & Integumentary System (Skin)",
            titleHi = "ज्ञानेंद्रियां (आंख, कान) एवं त्वचा तंत्र (इंटेग्युमेंटरी सिस्टम)",
            summaryEn = "Eye layers (Sclera/Cornea, Choroid/Iris, Retina: Rods dim light Rhodopsin vs Cones color/bright light, Fovea centralis sharpest vision), Ear (Middle ear ossicles Malleus-Incus-Stapes, Inner ear Cochlea Organ of Corti hearing & Semicircular canals balance), and Skin layers (Epidermis 5 strata, Dermis, Melanin, Vitamin D synthesis, thermoregulation).",
            summaryHi = "नेत्र संरचना (रॉड्स व कोन्स, फोविया), कान (मैलियस-इंकस-स्टेपीज, कॉक्लिया/ऑर्गन ऑफ कॉर्टी), तथा त्वचा की परतें (एपिडर्मिस, डर्मिस, मेलेनिन, विटामिन D)।",
            principleEn = "Retinal Rods contain Rhodopsin (Vitamin A/Retinaldehyde) for night/scotopic vision; Cones mediate color/photopic vision. Skin is the body's largest organ (~15% body weight).",
            principleHi = "रेटिना के रॉड्स (रोडोप्सिन, विटामिन A) रात्रि दृष्टि व कोन्स रंग दृष्टि के लिए उत्तरदायी हैं। त्वचा शरीर का सबसे बड़ा अंग है।",
            procedureEn = "Collect skin scrapings from active border of fungal lesions (10% KOH) and perform slit-skin smear from earlobes/eyebrows for Mycobacterium leprae.",
            procedureHi = "फंगल संक्रमण में त्वचा के किनारे से स्क्रैपिंग (10% KOH) व कुष्ठ जांच में कान की लोब से स्लिट-स्किन स्मीयर लें।",
            topicPairs = listOf(
                Triple("Eye & Ear Physiology", "नेत्र एवं कर्ण कार्यिकी", listOf("Rods (Rhodopsin/Vit A) = Night vision; Cones = Color vision; Fovea = Sharpest" to "रॉड्स = रात्रि दृष्टि; कोन्स = रंग दृष्टि; फोविया = तीक्ष्णतम दृष्टि", "Organ of Corti (Cochlea) = Hearing; Semicircular canals = Balance" to "ऑर्गन ऑफ कॉर्टी = श्रवण; सेमीसर्कुलर कैनाल = संतुलन")),
                Triple("Skin Layers & Functions", "त्वचा की परतें एवं कार्य", listOf("Epidermis (Keratinocytes, Melanocytes) -> Dermis -> Hypodermis" to "एपिडर्मिस -> डर्मिस -> हाइपोडर्मिस", "UV-B light converts 7-Dehydrocholesterol in skin to Vitamin D3" to "UV-B प्रकाश से त्वचा में विटामिन D3 बनता है"))
            ),
            hyEn = listOf("Organ of Corti in the Cochlea is the receptor for Hearing.", "Rods contain Rhodopsin (Vitamin A derivative) -> deficiency causes Night Blindness (Nyctalopia).", "Skin is the largest organ of the human body; Cornea is avascular (transparent, transplanted without HLA matching)."),
            hyHi = listOf("कान के कॉक्लिया में स्थित ऑर्गन ऑफ कॉर्टी सुनने का अंग है।", "कॉर्निया में रक्त वाहिकाएं नहीं होतीं (अवैस्कुलर)।"),
            revEn = listOf("Ear ossicles order (outer to inner): Malleus -> Incus -> Stapes (MIS).", "Aqueous humor drainage blockage raises IOP -> Glaucoma."),
            revHi = listOf("मध्य कर्ण की 3 अस्थियां: मैलियस, इंकस और स्टेपीज।")
        ),
        quickChapter(
            id = "anat_lymphatic_blood",
            subjectId = "anatomy_physiology",
            unitName = "Unit 5: Body Fluids & Applied Lab Anatomy",
            order = 11,
            titleEn = "Blood Composition, Plasma vs Serum & Lymphatic System",
            titleHi = "रक्त संरचना, प्लाज्मा बनाम सीरम एवं लसीका तंत्र",
            summaryEn = "Total blood volume (~7-8% body weight, ~5 L in 70 kg adult), Plasma (55% — water 91%, Albumin, Globulin, Fibrinogen) vs Serum (Plasma MINUS Fibrinogen & clotting factors), Formed elements (45%: RBC, WBC, Platelets), Spleen ('graveyard of RBCs'), Thoracic duct, and Lymph nodes.",
            summaryHi = "कुल रक्त आयतन (~5 लीटर), प्लाज्मा (55%) बनाम सीरम (बिना फाइब्रिनोजेन), रक्त कणिकाएं (45%), प्लीहा (RBC का कब्रिस्तान) एवं लसीका तंत्र।",
            principleEn = "Plasma is obtained by centrifuging ANTICOAGULATED blood (contains Fibrinogen); Serum is obtained from CLOTTED blood (lacks Fibrinogen, Factors II, V, VIII). Albumin maintains 75-80% of Plasma Oncotic Pressure.",
            principleHi = "एंटीकोगुलेंट युक्त रक्त से प्लाज्मा (फाइब्रिनोजेन सहित) और जमे हुए रक्त से सीरम (बिना फाइब्रिनोजेन) मिलता है। एल्ब्यूमिन ऑन्कोटिक दाब बनाए रखता है।",
            procedureEn = "Allow plain/SST clot tubes to stand 20-30 min at room temperature before centrifuging at 3000 rpm for 10 min to prevent latent fibrin threads in serum.",
            procedureHi = "प्लेन/SST ट्यूब को 20-30 मिनट थक्का जमने दें, फिर 3000 rpm पर 10 मिनट सेंट्रीफ्यूज कर साफ सीरम अलग करें।",
            topicPairs = listOf(
                Triple("Plasma vs Serum & Blood Volume", "प्लाज्मा बनाम सीरम एवं रक्त आयतन", listOf("Serum = Plasma minus Fibrinogen & Clotting Factors (II, V, VIII)" to "सीरम = प्लाज्मा - फाइब्रिनोजेन एवं थक्का कारक", "Total Blood Volume ~ 70 mL/kg (~5 L adult); pH = 7.35 - 7.45" to "रक्त आयतन ~5 लीटर; रक्त का pH = 7.35 - 7.45")),
                Triple("Lymphatic Organs & Spleen", "लसीका अंग एवं प्लीहा (स्प्लीन)", listOf("Spleen = Largest lymphoid organ & Graveyard of senescent RBCs (120 d)" to "प्लीहा सबसे बड़ा लसीका अंग व RBC का कब्रिस्तान है", "Thoracic duct drains 3/4th of body lymph into Left Subclavian Vein" to "थोरैसिक डक्ट बायीं सबक्लेवियन वेन में लसीका ले जाती है"))
            ),
            hyEn = listOf("Serum = Plasma minus Fibrinogen (and consumed clotting factors II, V, VIII).", "Blood pH is strictly maintained between 7.35 and 7.45 (slightly alkaline).", "Spleen is the largest lymphoid organ and destroys aged (120-day) RBCs."),
            hyHi = listOf("सीरम = प्लाज्मा माइनस फाइब्रिनोजेन।", "मानव रक्त का सामान्य pH 7.35 से 7.45 (हल्का क्षारीय) होता है।"),
            revEn = listOf("Albumin provides ~80% of plasma colloid osmotic (oncotic) pressure.", "Total Body Water = 60% of body weight (40% ICF, 20% ECF)."),
            revHi = listOf("कुल शरीर जल 60% होता है (40% अंतःकोशिकीय, 20% बाह्यकोशिकीय)।")
        ),
        quickChapter(
            id = "anat_terminology_body_cavities",
            subjectId = "anatomy_physiology",
            unitName = "Unit 5: Body Fluids & Applied Lab Anatomy",
            order = 12,
            titleEn = "Anatomical Terminology, Planes, Body Cavities & Serous Membranes",
            titleHi = "शारीरिक शब्दावली, तल (Planes), शरीर गुहाएं एवं सीरस झिल्लियां",
            summaryEn = "Anatomical position, directional terms (Anterior/Posterior, Medial/Lateral, Proximal/Distal), Body planes (Sagittal, Coronal/Frontal, Transverse/Axial), Body cavities (Cranial, Thoracic — Pleural & Pericardial, Abdominopelvic — Peritoneal), and Serous fluid effusions.",
            summaryHi = "एनाटॉमिकल पोजीशन, दिशात्मक शब्द, शरीर के तल (सजाइटल, कोरोनल, ट्रांसवर्स), शरीर गुहाएं (प्लूरल, पेरीकार्डियल, पेरीटोनियल) एवं सीरस तरल।",
            principleEn = "Serous membranes have Parietal (cavity wall) and Visceral (organ surface) layers enclosing a potential space with tiny lubricating serous fluid (excess accumulation = Pleural effusion, Pericardial effusion, Ascites).",
            principleHi = "सीरस झिल्लियों (प्ल्यूरा, पेरीकार्डियम, पेरीटोनियम) के बीच अतिरिक्त तरल जमा होने को इफ्यूजन या एसाइटिस कहते हैं।",
            procedureEn = "Apply anatomical planes when documenting gross histopathology specimens (e.g., transverse section of appendix, sagittal bisection of kidney) and serous cavity fluid aspirations (Thoracocentesis, Paracentesis).",
            procedureHi = "हिस्टोपैथोलॉजी ग्रॉसिंग व प्लूरल/एसाइटिक फ्लूइड नमूना लेबलिंग में सही शारीरिक शब्दावली का उपयोग करें।",
            topicPairs = listOf(
                Triple("Anatomical Planes & Directional Terms", "शारीरिक तल एवं दिशात्मक शब्द", listOf("Sagittal (Left/Right), Coronal (Front/Back), Transverse (Upper/Lower)" to "सजाइटल (बायां/दायां), कोरोनल (आगे/पीछे), ट्रांसवर्स (ऊपर/नीचे)", "Proximal (Closer to trunk) vs Distal (Farther from trunk)" to "प्रॉक्सिमल (निकट) बनाम डिस्टल (दूर)")),
                Triple("Body Cavities & Serous Fluid Aspirations", "शरीर गुहाएं एवं सीरस तरल आकांक्षा", listOf("Pleura (Lungs -> Thoracocentesis); Pericardium (Heart)" to "प्ल्यूरा (फेफड़े -> थोरैकोसेंटेसिस); पेरीकार्डियम (हृदय)", "Peritoneum (Abdomen -> Paracentesis for Ascitic fluid)" to "पेरीटोनियम (उदर -> एसाइटिक फ्लूइड हेतु पैरासेंटेसिस)"))
            ),
            hyEn = listOf("Sagittal plane divides body into Left & Right; Coronal into Anterior & Posterior; Transverse into Superior & Inferior.", "Ascitic fluid is aspirated from the Peritoneal cavity (Paracentesis); Pleural fluid via Thoracocentesis.", "Diaphragm separates the Thoracic cavity from the Abdominopelvic cavity."),
            hyHi = listOf("सजाइटल तल बाएं-दाएं, कोरोनल आगे-पीछे और ट्रांसवर्स ऊपर-नीचे बांटता है।", "डायाफ्राम वक्ष गुहा को उदर गुहा से अलग करता है।"),
            revEn = listOf("9 abdominal regions: Right Hypochondrium contains Liver & Gallbladder; Right Iliac Fossa contains Appendix.", "Pericardial sac encloses the heart."),
            revHi = listOf("अपेंडिक्स राइट इलियक फोसा में स्थित होता है।")
        )
    )
}
