package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 5: Histopathology & Cytology (11 chapters).
 */
object SyllabusHistopathologyData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "histo_fixation_fixatives",
            subjectId = "histopathology_cytology",
            unitName = "Unit 1: Fixation & Decalcification",
            order = 1,
            titleEn = "Tissue Fixation, Neutral Buffered Formalin & Special Fixatives",
            titleHi = "ऊतक फिक्सेशन, न्यूट्रल बफर्ड फॉर्मेलिन एवं विशेष फिक्सेटिव",
            summaryEn = "Aims of fixation (prevent autolysis & putrefaction, harden tissue, preserve morphology), 10% Neutral Buffered Formalin (NBF, pH 7.0, 10-20x volume), Bouin's fluid, Zenker's fluid, Carnoy's fluid, Glutaraldehyde (Electron Microscopy), and Formalin pigment removal.",
            summaryHi = "फिक्सेशन के उद्देश्य, 10% न्यूट्रल बफर्ड फॉर्मेलिन (10-20 गुना आयतन), बोइन फ्लूइड, जेंकर, कार्नॉय तथा इलेक्ट्रॉन माइक्रोस्कोपी हेतु ग्लूटारल्डिहाइड।",
            principleEn = "Formaldehyde forms cross-links (methylene bridges) between protein amino groups. Routine 10% formalin is prepared by diluting 10 mL of commercial 40% formaldehyde stock in 90 mL water/buffer (actual 4% HCHO).",
            principleHi = "फॉर्मल्डिहाइड प्रोटीन के बीच क्रॉस-लिंक बनाकर ऊतक को स्थिर करता है। 10% फॉर्मेलिन में 10 mL (40% स्टॉक) + 90 mL पानी/बफर होता है।",
            procedureEn = "Immerse biopsy immediately in 10% NBF at 15-20 times the tissue volume. Keep slice thickness 3-5 mm for optimal penetration (~1 mm/hr). Fix for 12-24 hours.",
            procedureHi = "बायोप्सी को तुरंत ऊतक के आयतन के 15-20 गुना 10% NBF में डालें (मोटाई 3-5 mm, समय 12-24 घंटे)।",
            topicPairs = listOf(
                Triple("Routine & Special Fixatives", "सामान्य एवं विशेष फिक्सेटिव", listOf("10% NBF = Routine gold standard (15-20x tissue volume)" to "10% NBF = रूटीन मानक (15-20 गुना आयतन)", "Bouin's (Testis/GI), Carnoy's (Glycogen/Rapid), Glutaraldehyde (EM)" to "बोइन (टेस्टिस), कार्नॉय (ग्लाइकोजन), ग्लूटारल्डिहाइड (EM)")),
                Triple("Fixation Artifacts & Secondary Fixation", "फिक्सेशन दोष एवं निवारण", listOf("Acid Formalin Hematin pigment -> removed by Alcoholic Picric Acid" to "फॉर्मेलिन पिगमेंट -> अल्कोहलिक पिक्रिक एसिड से हटाते हैं", "Mercury pigment (Zenker) -> removed by Lugol's Iodine + Hypo" to "मर्करी पिगमेंट -> लुगोल आयोडीन से हटाते हैं"))
            ),
            headers = listOf("Fixative", "Key Constituents", "Best Application"),
            rows = listOf(
                ComparisonTableRow("10% NBF", "40% Formaldehyde (100 mL) + Phosphate buffer (900 mL)", "Universal routine histopathology & IHC"),
                ComparisonTableRow("Bouin's Fluid", "Picric acid + Formalin + Glacial Acetic Acid", "Testicular, GI & Embryonic biopsies"),
                ComparisonTableRow("Carnoy's Fluid", "Absolute alcohol + Chloroform + Acetic acid", "Rapid fixation, Glycogen & Cytology"),
                ComparisonTableRow("Glutaraldehyde (2.5%)", "Glutaraldehyde in cacodylate/phosphate buffer", "Electron Microscopy (Ultrastructure)")
            ),
            hyEn = listOf("Routine 10% formalin actually contains 4% formaldehyde gas in water.", "Ideal fixative-to-tissue volume ratio is 15:1 to 20:1.", "2.5% Glutaraldehyde + Osmium tetroxide is the fixative of choice for Electron Microscopy."),
            hyHi = listOf("10% फॉर्मेलिन में वास्तव में 4% फॉर्मल्डिहाइड होता है।", "फिक्सेटिव और ऊतक का आदर्श अनुपात 15:1 से 20:1 है।"),
            revEn = listOf("Bouin's fluid gives yellow color (Picric acid) and is best for Testis.", "Formalin pigment is removed by saturated alcoholic picric acid."),
            revHi = listOf("बोइन फ्लूइड टेस्टिस बायोप्सी के लिए सर्वोत्तम है।")
        ),
        quickChapter(
            id = "histo_decalcification",
            subjectId = "histopathology_cytology",
            unitName = "Unit 1: Fixation & Decalcification",
            order = 2,
            titleEn = "Decalcification of Bone & Calcified Tissues",
            titleHi = "अस्थि एवं कैल्सीकृत ऊतकों का डीकैल्सीफिकेशन",
            summaryEn = "Removal of calcium salts from bone/teeth after fixation using Strong acids (5-10% Nitric acid, Gooding-Stewart), Weak acids (Formic acid), Chelating agents (10% EDTA — preserves enzymes & IHC), Ion-exchange resins, and Endpoint determination (X-ray gold standard, Calcium oxalate chemical test).",
            summaryHi = "फिक्सेशन के बाद हड्डी से कैल्शियम हटाना: प्रबल अम्ल (नाइट्रिक एसिड), दुर्बल अम्ल (फॉर्मिक एसिड), EDTA कीलेशन तथा एंडपॉइंट जांच (एक्स-रे, रासायनिक परीक्षण)।",
            principleEn = "Acids convert insoluble calcium salts into soluble calcium ions; EDTA binds Ca2+ via chelation at neutral pH (7.0-7.4), giving superior nuclear staining and IHC preservation.",
            principleHi = "अम्ल कैल्शियम को घुलनशील बनाते हैं; EDTA उदासीन pH पर Ca2+ को बांधकर सबसे अच्छी स्टेनिंग और IHC सुरक्षित रखता है।",
            procedureEn = "Fix bone completely first, saw to 3-5 mm slices, immerse in decalcifier with daily changes, check endpoint via X-ray (most reliable) or Ammonium Oxalate test (no white precipitate = complete), then neutralize and wash.",
            procedureHi = "पहले हड्डी को फिक्स करें, फिर डीकैल्सीफायर में रखें और एक्स-रे या अमोनियम ऑक्सालेट से पूर्णता की जांच करें।",
            topicPairs = listOf(
                Triple("Decalcifying Agents", "डीकैल्सीफिकेशन अभिकर्मक", listOf("5-10% Nitric Acid = Fastest (destroys nuclear stain if prolonged)" to "नाइट्रिक एसिड = सबसे तेज", "10% EDTA = Slowest but best for IHC, Bone Marrow & Electron Microscopy" to "EDTA = धीमा पर IHC व बोन मैरो के लिए सर्वोत्तम")),
                Triple("Endpoint Detection Methods", "पूर्णता (एंडपॉइंट) की जांच", listOf("Radiography (X-Ray) = Most accurate & reliable gold standard" to "रेडियोग्राफी (X-Ray) = सबसे सटीक मानक", "Chemical Test: Ammonium Hydroxide + Ammonium Oxalate" to "रासायनिक जांच: अमोनियम ऑक्सालेट (सफेद अवक्षेप न बनना)"))
            ),
            hyEn = listOf("Radiography (X-Ray) is the most reliable method to determine the endpoint of decalcification.", "EDTA is a chelating agent that preserves tissue antigens (IHC) and bone marrow morphology best.", "Never decalcify unfixed bone — always complete fixation first."),
            hyHi = listOf("डीकैल्सीफिकेशन की पूर्णता जांचने की सबसे सटीक विधि X-Ray (रेडियोग्राफी) है।", "बोन मैरो व IHC के लिए EDTA सर्वोत्तम डीकैल्सीफायर है।"),
            revEn = listOf("Needle probing damages tissue — avoid for routine endpoint checks.", "Over-decalcification causes loss of basophilic (Hematoxylin) nuclear staining."),
            revHi = listOf("अधिक डीकैल्सीफिकेशन से केंद्रक की हेमाटॉक्सिलिन स्टेनिंग खराब होती है।")
        ),
        quickChapter(
            id = "histo_tissue_processing_stains",
            subjectId = "histopathology_cytology",
            unitName = "Unit 2: Tissue Processing & Microtomy",
            order = 3,
            titleEn = "Tissue Processing, Paraffin Embedding & H&E Staining",
            titleHi = "टिश्यू प्रोसेसिंग, पैराफिन एम्बेडिंग एवं H&E स्टेनिंग",
            summaryEn = "Complete tissue processing sequence: Fixation -> Dehydration (ascending alcohol 70-100%) -> Clearing (Xylene/Chloroform) -> Infiltration & Embedding (Paraffin wax MP 56-58 C) -> Microtomy -> Routine Hematoxylin & Eosin (H&E) staining.",
            summaryHi = "ऊतक प्रोसेसिंग क्रम: फिक्सेशन -> डिहाइड्रेशन (अल्कोहल) -> क्लियरिंग (जाइलीन) -> इम्प्रैग्नेशन व एम्बेडिंग (पैराफिन 56-58 C) -> H&E स्टेनिंग।",
            principleEn = "Water is immiscible with paraffin wax; graded alcohols remove water (dehydration), Xylene removes alcohol and is miscible with wax (clearing). In H&E, basic Hematoxylin stains acidic DNA/nuclei blue-purple; acidic Eosin stains basic cytoplasm pink.",
            principleHi = "पानी व पैराफिन आपस में नहीं मिलते, इसलिए अल्कोहल (डिहाइड्रेशन) व जाइलीन (क्लियरिंग) उपयोग करते हैं। H&E में हेमाटॉक्सिलिन केंद्रक को नीला और इओसिन साइटोप्लाज्म को गुलाबी रंगता है।",
            procedureEn = "Process in automated tissue processor (14-16 hr), embed in molten paraffin (56-58 C) using L-molds/cassettes, cool on cold plate, cut 3-5 um sections, float on 45 C water bath, deparaffinize in Xylene, hydrate, stain Harris Hematoxylin -> 1% Acid alcohol -> Blueing -> 1% Eosin -> Dehydrate -> Clear -> Mount in DPX.",
            procedureHi = "टिश्यू प्रोसेसर के बाद 56-58 C पैराफिन में ब्लॉक बनाएं, 3-5 um सेक्शन काटें, H&E स्टेन कर DPX में माउंट करें।",
            topicPairs = listOf(
                Triple("Automated Tissue Processing & Embedding", "स्वचालित टिश्यू प्रोसेसिंग एवं एम्बेडिंग", listOf("Dehydration: 70% -> 80% -> 95% -> Absolute Alcohol" to "डिहाइड्रेशन: बढ़ता अल्कोहल (70% से 100%)", "Clearing: Xylene (routine) or Chloroform; Wax MP: 56-58 C" to "क्लियरिंग: जाइलीन; पैराफिन गलनांक: 56-58 C")),
                Triple("H&E Staining & Mountants (DPX)", "H&E स्टेनिंग एवं माउंटेंट (DPX)", listOf("Hematoxylin (Hematin + Alum mordant) -> Nuclei Blue" to "हेमाटॉक्सिलिन (मोर्डेंट: एलम) -> केंद्रक नीला", "Eosin -> Cytoplasm/Collagen Pink; Mountant: DPX (RI 1.52)" to "इओसिन -> साइटोप्लाज्म गुलाबी; माउंटेंट: DPX"))
            ),
            flowchartSteps = listOf("1. Fixation (10% NBF)", "2. Dehydration (Graded Alcohol)", "3. Clearing (Xylene)", "4. Wax Impregnation (56-58 C)", "5. Embedding & Cooling", "6. Microtomy (3-5 um) & H&E Stain"),
            ranges = listOf(
                ReferenceRangeRow("Paraffin Wax Melting Point", "56 - 58 C", "Set wax bath 2-3 C above MP (60 C)"),
                ReferenceRangeRow("Routine Section Thickness", "3 - 5 micrometers", "Kidney/Lymph node = 2-3 um; Brain = 8-10 um")
            ),
            hyEn = listOf("Melting point of routine histopathology paraffin wax is 56-58 C.", "Hematoxylin itself is NOT a dye — it must be oxidized (ripened) to Hematin and combined with a mordant (Alum/Iron).", "Water bath temperature for floating paraffin ribbons should be 45-50 C (5-10 C below wax MP)."),
            hyHi = listOf("रूटीन पैराफिन वैक्स का गलनांक 56-58 C होता है।", "हेमाटॉक्सिलिन ऑक्सीकरण के बाद हेमाटिन बनकर अभिरंजन करता है।"),
            revEn = listOf("DPX = Distyrene, Plasticizer (Tricresyl phosphate), Xylene.", "Blueing converts red acid-hematin into insoluble blue-purple lake using Scott's tap water."),
            revHi = listOf("DPX का पूरा नाम डिस्टायरीन, प्लास्टिसाइजर व जाइलीन है।")
        ),
        quickChapter(
            id = "histo_microtomy_knives",
            subjectId = "histopathology_cytology",
            unitName = "Unit 2: Tissue Processing & Microtomy",
            order = 4,
            titleEn = "Microtomes, Knives, Sectioning & Troubleshooting Artifacts",
            titleHi = "माइक्रोटोम, नाइफ, सेक्शनिंग एवं आर्टिफैक्ट निवारण",
            summaryEn = "Types of Microtomes (Rotary — most common, Sliding/Sledge for celloidin/brain, Rocking, Cryostat for frozen sections, Ultramicrotome for EM), knife profiles (Plano-concave, Bi-concave, Wedge), Honing vs Stropping, clearance angle (5-10 deg), and troubleshooting chatter, venetian blinds, and scoring.",
            summaryHi = "माइक्रोटोम के प्रकार (रोटरी, स्लाइडिंग, क्रायोस्टेट, अल्ट्रामैक्रोटोम), नाइफ प्रोफाइल, होनिंग/स्ट्रॉपिंग, क्लीयरेंस एंगल (5-10 डिग्री) एवं सेक्शन दोष निवारण।",
            principleEn = "Rotary microtome converts wheel rotation into vertical block motion with micrometer feed (1-60 um). Honing removes nicks on coarse abrasive stone (heel-to-toe); Stropping polishes edge on leather (toe-to-heel).",
            principleHi = "रोटरी माइक्रोटोम सबसे सामान्य है। होनिंग से धार की खामियां दूर होती हैं (हील-से-टो) और स्ट्रॉपिंग से पॉलिश (टो-से-हील) होती है।",
            procedureEn = "Chill paraffin block on ice, trim face at 10-15 um, cut ribbons at 4 um with clearance angle 5-10 deg, transfer ribbon to 45 C water bath, pick on Mayer's Egg Albumin / Poly-L-lysine coated slide, dry in 60 C oven.",
            procedureHi = "ब्लॉक को बर्फ पर ठंडा करें, 4 um रिबन काटें (एंगल 5-10 डिग्री), 45 C वाटर बाथ पर फैलाएं और स्लाइड पर लें।",
            topicPairs = listOf(
                Triple("Types of Microtomes & Knives", "माइक्रोटोम एवं नाइफ के प्रकार", listOf("Rotary (Paraffin routine); Cryostat (Frozen -20 C); Ultramicrotome (EM 50-100 nm)" to "रोटरी (रूटीन), क्रायोस्टेट (-20 C), अल्ट्रामैक्रोटोम (EM)", "Honing (Heel -> Toe) vs Stropping (Toe -> Heel)" to "होनिंग (हील से टो) बनाम स्ट्रॉपिंग (टो से हील)")),
                Triple("Sectioning Artifacts & Adhesives", "सेक्शनिंग दोष एवं स्लाइड एडहेसिव", listOf("Score lines = Nicked blade; Chatter = Loose blade/hard block" to "स्कोर लाइन = खराब ब्लेड; चैटर = ढीला ब्लेड", "Adhesives: Mayer's Egg Albumin, Poly-L-Lysine, APES (IHC)" to "एडहेसिव: मेयर एग एल्ब्यूमिन, पॉली-L-लाइसिन"))
            ),
            hyEn = listOf("Rotary (Minot) microtome is the most widely used microtome for routine paraffin blocks.", "Honing direction = Edge first, Heel to Toe; Stropping direction = Back first, Toe to Heel.", "Ultramicrotome uses Glass or Diamond knives to cut 50-100 nm sections for Electron Microscopy."),
            hyHi = listOf("रूटीन पैराफिन ब्लॉक के लिए रोटरी माइक्रोटोम सबसे ज्यादा उपयोग होता है।", "इलेक्ट्रॉन माइक्रोस्कोपी के लिए अल्ट्रामैक्रोटोम में ग्लास या डायमंड नाइफ उपयोग होती है।"),
            revEn = listOf("Clearance angle = 5-10 degrees; Rake angle ~ 20-30 degrees.", "Poly-L-Lysine / Silane (APES) coated slides prevent detachment during IHC antigen retrieval."),
            revHi = listOf("IHC स्लाइड के लिए पॉली-L-लाइसिन या APES कोटिंग उपयोग होती है।")
        ),
        quickChapter(
            id = "histo_special_stains",
            subjectId = "histopathology_cytology",
            unitName = "Unit 3: Special Stains & Frozen Sections",
            order = 5,
            titleEn = "Special Histochemical Stains (PAS, Masson, Reticulin, Amyloid, Fat)",
            titleHi = "विशेष हिस्टोकेमिकल स्टेन (PAS, मैसन ट्राइक्रोम, रेटिकुलिन, एमिलॉइड, फैट)",
            summaryEn = "Carbohydrates (PAS — Magenta, Alcian Blue, Mucicarmine), Connective tissue (Masson Trichrome — Collagen blue, Muscle red; Van Gieson; Verhoeff Elastic; Gordon-Sweets Reticulin), Amyloid (Congo Red — Apple-green birefringence), Lipids (Oil Red O / Sudan Black B on frozen), Iron (Perl's Prussian Blue), Melanin (Masson-Fontana), Microorganisms (GMS, Fite-Faraco).",
            summaryHi = "PAS (ग्लाइकोजन/बेसमेंट मेम्ब्रेन), मैसन ट्राइक्रोम (कोलेजन नीला), कांगो रेड (एमिलॉइड: एप्पल-ग्रीन बायरफ्रिंजेंस), ऑयल रेड O (फैट), पर्ल प्रशियन ब्लू (आयरन)।",
            principleEn = "PAS oxidizes 1,2-glycol groups with Periodic Acid to aldehydes, which react with Schiff reagent to produce Magenta color. Congo Red binds beta-pleated amyloid fibrils showing apple-green birefringence under polarized light.",
            principleHi = "PAS में पीरियोडिक एसिड ग्लाइकोल को एल्डिहाइड में बदलता है जो शिफ अभिकर्मक से मैजेंटा रंग देता है। कांगो रेड पोलराइज्ड लाइट में एप्पल-ग्रीन चमक देता है।",
            procedureEn = "For Fat stains (Oil Red O / Sudan III), NEVER use routine paraffin sections (alcohol/xylene dissolve lipids) — always use unfixed/formalin-fixed Cryostat frozen sections.",
            procedureHi = "वसा (फैट) स्टेनिंग के लिए हमेशा फ्रोजन सेक्शन उपयोग करें क्योंकि अल्कोहल व जाइलीन फैट को घोल देते हैं।",
            topicPairs = listOf(
                Triple("Carbohydrate, Collagen & Amyloid Stains", "कार्बोहाइड्रेट, कोलेजन एवं एमिलॉइड स्टेन", listOf("PAS (Magenta): Glycogen, Fungi, Basement Membrane" to "PAS (मैजेंटा): ग्लाइकोजन, कवक, बेसमेंट मेम्ब्रेन", "Congo Red: Amyloid (Apple-green birefringence under polarized light)" to "कांगो रेड: एमिलॉइड (एप्पल-ग्रीन बायरफ्रिंजेंस)")),
                Triple("Pigment, Iron & Lipid Stains", "पिगमेंट, आयरन एवं लिपिड स्टेन", listOf("Perl's Prussian Blue: Hemosiderin (Fe3+) turns bright blue" to "पर्ल प्रशियन ब्लू: हीमोसिडेरिन (आयरन) नीला", "Oil Red O / Sudan IV (Frozen section only): Neutral lipids" to "ऑयल रेड O / सुदान IV (केवल फ्रोजन सेक्शन): वसा"))
            ),
            headers = listOf("Target Substance", "Special Stain", "Positive Color / Finding"),
            rows = listOf(
                ComparisonTableRow("Glycogen / Fungi", "PAS (Periodic Acid-Schiff)", "Bright Magenta / Purple-red"),
                ComparisonTableRow("Collagen vs Muscle", "Masson's Trichrome", "Collagen = Blue; Muscle = Red"),
                ComparisonTableRow("Amyloid", "Congo Red (Polarized)", "Apple-green birefringence"),
                ComparisonTableRow("Hemosiderin (Iron)", "Perl's Prussian Blue", "Deep Prussian Blue"),
                ComparisonTableRow("Neutral Fat", "Oil Red O (Frozen)", "Bright Red / Orange-red")
            ),
            hyEn = listOf("Congo Red under polarized light shows pathognomonic Apple-Green Birefringence for Amyloid.", "Fat stains (Oil Red O, Sudan Black) MUST be done on frozen sections (Xylene dissolves fat).", "Fite-Faraco stain is the special stain for Mycobacterium leprae in tissue sections."),
            hyHi = listOf("एमिलॉइड के लिए कांगो रेड पोलराइज्ड लाइट में एप्पल-ग्रीन बायरफ्रिंजेंस देता है।", "फैट स्टेन (ऑयल रेड O) केवल फ्रोजन सेक्शन पर किए जाते हैं।"),
            revEn = listOf("Masson-Fontana stains Melanin black; GMS stains Fungi black.", "Von Kossa stains Calcium black."),
            revHi = listOf("वॉन कोसा स्टेन कैल्शियम को काला रंगता है।")
        ),
        quickChapter(
            id = "histo_frozen_section",
            subjectId = "histopathology_cytology",
            unitName = "Unit 3: Special Stains & Frozen Sections",
            order = 6,
            titleEn = "Frozen Section Technique (Cryostat) & Intraoperative Consultation",
            titleHi = "फ्रोजन सेक्शन तकनीक (क्रायोस्टेट) एवं इंट्राऑपरेटिव जांच",
            summaryEn = "Indications for frozen sections (rapid intraoperative margin evaluation in 15-20 min, lipid/enzyme histochemistry, immunofluorescence), OCT (Optimal Cutting Temperature) embedding compound, Cryostat temperature (-20 C to -25 C), rapid H&E/Toluidine Blue staining, and contraindications (TB/Prion/bone).",
            summaryHi = "ऑपरेशन के दौरान 15-20 मिनट में त्वरित रिपोर्ट हेतु क्रायोस्टेट (-20 से -25 C), OCT कंपाउंड, रैपिड H&E तथा सावधानियां।",
            principleEn = "Rapid freezing turns tissue water into ice, providing solid support without dehydration or wax embedding, preserving heat-sensitive enzymes and lipids.",
            principleHi = "तेज हिमीकरण ऊतक के पानी को बर्फ बनाकर बिना वैक्स के सेक्शन काटने योग्य ठोस बनाता है और एंजाइम/फैट सुरक्षित रखता है।",
            procedureEn = "Receive FRESH unfixed tissue (never in formalin!), orient on chuck with OCT compound, snap-freeze at -20 C, cut 5-7 um sections in Cryostat, immediately fix slide in 95% alcohol, stain rapid H&E (~2-3 min).",
            procedureHi = "ताजा अनफिक्स्ड ऊतक लें (फॉर्मेलिन में नहीं!), OCT के साथ -20 C पर जमाएं, 5-7 um सेक्शन काटकर तुरंत 95% अल्कोहल में फिक्स कर रैपिड H&E करें।",
            topicPairs = listOf(
                Triple("Cryostat Operation & OCT Compound", "क्रायोस्टेट संचालन एवं OCT कंपाउंड", listOf("Fresh unfixed tissue in OCT at -20 to -25 C" to "ताजा ऊतक OCT में -20 से -25 C पर", "Fatty tissue requires colder temp (-30 C)" to "वसायुक्त ऊतक हेतु अधिक ठंड (-30 C)")),
                Triple("Indications & Contraindications", "उपयोग एवं निषेध", listOf("Indications: Surgical margins, Sentinel lymph node, Fat/Enzyme" to "उपयोग: सर्जिकल मार्जिन, सेंटिनल नोड, फैट स्टेन", "Avoid: Suspected TB, HIV/Prion high-risk aerosols, Calcified bone" to "निषेध: टीबी, प्रायोन संक्रमण, कैल्सीकृत हड्डी"))
            ),
            hyEn = listOf("Tissue for Frozen Section MUST be sent FRESH (unfixed, no formalin) in dry container or moist saline gauze.", "Routine Cryostat cabinet temperature is -20 C to -25 C.", "OCT = Optimal Cutting Temperature compound (Polyvinyl alcohol + Polyethylene glycol)."),
            hyHi = listOf("फ्रोजन सेक्शन के लिए ऊतक हमेशा ताजा (बिना फॉर्मेलिन के) भेजा जाता है।", "क्रायोस्टेट का सामान्य तापमान -20 C से -25 C होता है।"),
            revEn = listOf("Frozen section turnaround time (TAT) target = 15-20 minutes.", "Anti-roll plate prevents curling of frozen sections on cryostat knife."),
            revHi = listOf("फ्रोजन सेक्शन की रिपोर्ट 15-20 मिनट में दी जाती है।")
        ),
        quickChapter(
            id = "histo_exfoliative_cytology",
            subjectId = "histopathology_cytology",
            unitName = "Unit 4: Cytopathology",
            order = 7,
            titleEn = "Exfoliative Cytology, Pap Smear & Bethesda System",
            titleHi = "एक्सफोलिएटिव साइटोलॉजी, पैप स्मीयर एवं बेथेस्डा प्रणाली",
            summaryEn = "Cervical Pap smear (Ayre spatula + Cytobrush from Transformation Zone), Liquid-Based Cytology (ThinPrep/SurePath), Wet fixation in 95% Ethanol (within seconds to prevent air-drying artifact), Papanicolaou staining (Harris Hematoxylin, OG-6, EA-50), and Bethesda reporting (NILM, ASC-US, LSIL, HSIL, SCC).",
            summaryHi = "सर्वाइकल पैप स्मीयर (आयर स्पैचुला, साइटोब्रश), LBC, 95% एथेनॉल वेट फिक्सेशन, पैपनिकोलाउ स्टेन (OG-6, EA-50) एवं बेथेस्डा वर्गीकरण।",
            principleEn = "Pap stain uses Harris Hematoxylin (nuclei blue), Orange G-6 (keratinized/superficial cells bright orange), and EA-50 (intermediate/parabasal cells blue-green; superficial eosinophilic pink).",
            principleHi = "पैप स्टेन में हेमाटॉक्सिलिन केंद्रक को नीला, OG-6 केराटिन को नारंगी तथा EA-50 साइटोप्लाज्म को गुलाबी/नीला-हरा रंगता है।",
            procedureEn = "Collect cells from squamocolumnar junction (Transformation Zone), spread evenly, plunge IMMEDIATELY into 95% Ethanol for 15-30 min (wet fixation), perform Pap staining, clear in Xylene, mount in DPX.",
            procedureHi = "ट्रांसफॉर्मेशन जोन से स्मीयर बनाकर तुरंत 95% एथेनॉल में फिक्स करें (सूखने न दें), फिर पैप स्टेन कर DPX में माउंट करें।",
            topicPairs = listOf(
                Triple("Pap Stain Components & Wet Fixation", "पैप स्टेन घटक एवं वेट फिक्सेशन", listOf("95% Ethanol immediate wet fixation (prevents air-drying)" to "95% एथेनॉल में तत्काल वेट फिक्सेशन", "OG-6 (Keratin/Superficial Orange) & EA-50 (Eosin + Light Green + Bismarck Brown)" to "OG-6 (नारंगी) व EA-50 (गुलाबी/हरा)")),
                Triple("Bethesda System & LBC", "बेथेस्डा प्रणाली एवं लिक्विड-बेस्ड साइटोलॉजी", listOf("NILM, ASC-US, LSIL (Koilocytes/HPV), HSIL, SCC" to "NILM, ASC-US, LSIL (कोइलोसाइट), HSIL", "LBC (ThinPrep / SurePath) allows reflex HPV DNA testing" to "LBC से एक ही नमूने में HPV टेस्ट संभव"))
            ),
            hyEn = listOf("95% Ethanol is the standard wet fixative for Pap smears — NEVER let Pap smears air-dry before fixation.", "Koilocytes (perinuclear halo + wrinkled raisinoid nucleus) are hallmark of HPV infection (LSIL).", "OG-6 stains keratin bright orange; EA-50 stains superficial squamous cells pink and parabasal/intermediate cells blue-green."),
            hyHi = listOf("पैप स्मीयर के लिए 95% एथेनॉल मानक वेट फिक्सेटिव है।", "कोइलोसाइट्स (पेरिन्यूक्लियर हेलो) HPV संक्रमण की पहचान हैं।"),
            revEn = listOf("Transformation Zone (endocervical/squamocolumnar junction) is mandatory for adequate Pap smear.", "Bethesda System is used for both Cervical Cytology and Thyroid FNAC."),
            revHi = listOf("बेथेस्डा प्रणाली सर्वाइकल पैप स्मीयर व थायरॉयड FNAC दोनों में उपयोग होती है।")
        ),
        quickChapter(
            id = "histo_fnac_fluids",
            subjectId = "histopathology_cytology",
            unitName = "Unit 4: Cytopathology",
            order = 8,
            titleEn = "FNAC, Fluid Cytology & Cell Block Preparation",
            titleHi = "FNAC, फ्लूइड साइटोलॉजी एवं सेल ब्लॉक तकनीक",
            summaryEn = "Fine Needle Aspiration Cytology (22-25 G needle, 10 mL syringe, Cameco holder), Air-dried smears (MGG / Giemsa / Diff-Quik for cytoplasm & background) vs Wet-fixed smears (Pap / H&E for nuclear detail), Cytospin preparation for CSF/effusions, and Plasma-Thrombin Cell Block for IHC.",
            summaryHi = "FNAC (22-25 G सुई), एयर-ड्राइड MGG/गिम्सा बनाम वेट-फिक्स्ड पैप स्मीयर, साइटोस्पिन एवं IHC हेतु सेल ब्लॉक तकनीक।",
            principleEn = "Air-dried Romanowsky stains (MGG/Giemsa) highlight cytoplasmic granules, mucin, colloid, and stromal background; Alcohol-fixed Pap/H&E gives crisp chromatin and nucleolar detail.",
            principleHi = "एयर-ड्राइड MGG स्टेन साइटोप्लाज्म व बैकग्राउंड और अल्कोहल-फिक्स्ड पैप स्टेन केंद्रक की स्पष्ट संरचना दिखाता है।",
            procedureEn = "Prepare both air-dried (for MGG) and 95% ethanol wet-fixed smears (for Pap/H&E) from every FNAC pass. For serous effusions, spin in Cytospin and prepare Plasma-Thrombin cell block from residual button.",
            procedureHi = "प्रत्येक FNAC में एयर-ड्राइड (MGG हेतु) व वेट-फिक्स्ड (पैप हेतु) दोनों स्मीयर बनाएं; शेष अवसाद से सेल ब्लॉक तैयार करें।",
            topicPairs = listOf(
                Triple("FNAC Procedure & Dual Staining", "FNAC विधि एवं दोहरी स्टेनिंग", listOf("22-25 Gauge needle (Fine needle <= 22G); Thyroid/Lymph node/Breast" to "22-25 गेज सुई (थायरॉयड, ब्रेस्ट, लिम्फ नोड)", "MGG/Giemsa (Air-dried) + Pap/H&E (95% Ethanol wet-fixed)" to "MGG (एयर-ड्राइड) + पैप (95% एथेनॉल)")),
                Triple("Cytospin & Cell Block", "साइटोस्पिन एवं सेल ब्लॉक", listOf("Cytospin concentrates low-cellularity CSF/Urine onto small circle" to "साइटोस्पिन कम कोशिका वाले CSF/फ्लूइड को केंद्रित करता है", "Cell Block allows paraffin sectioning, Special Stains & IHC" to "सेल ब्लॉक से पैराफिन सेक्शन व IHC संभव होता है"))
            ),
            hyEn = listOf("MGG (May-Grunwald-Giemsa) requires AIR-DRIED smears; Pap stain requires 95% Ethanol WET-FIXED smears.", "FNAC uses fine needles of 22 to 25 Gauge.", "Cell block turns cytology sediment into a formalin-fixed paraffin block suitable for IHC."),
            hyHi = listOf("MGG स्टेन के लिए एयर-ड्राइड और पैप स्टेन के लिए वेट-फिक्स्ड स्मीयर चाहिए।", "FNAC में 22-25 गेज की पतली सुई उपयोग होती है।"),
            revEn = listOf("Non-aspiration (Zajdela) technique reduces blood dilution in vascular organs like Thyroid.", "Alcohol fixation causes slight nuclear shrinkage; air-drying enlarges cells."),
            revHi = listOf("थायरॉयड जैसे अंगों में बिना सक्शन वाली (जजडेला) तकनीक से रक्त कम आता है।")
        ),
        quickChapter(
            id = "histo_ihc_if",
            subjectId = "histopathology_cytology",
            unitName = "Unit 5: Advanced Histopathology",
            order = 9,
            titleEn = "Immunohistochemistry (IHC) & Direct Immunofluorescence (DIF)",
            titleHi = "इम्यूनोहिस्टोकेमिस्ट्री (IHC) एवं इम्यूनोफ्लोरेसेंस (DIF)",
            summaryEn = "IHC principle (antigen-antibody + HRP enzyme + DAB brown chromogen), Heat-Induced Epitope Retrieval (HIER in Citrate pH 6.0 / Tris-EDTA pH 9.0), endogenous peroxidase blocking (3% H2O2), key tumor markers (CK, Vimentin, LCA/CD45, S100, ER/PR/HER2, Ki-67), and Direct Immunofluorescence (Renal/Skin biopsy in Michel's medium).",
            summaryHi = "IHC सिद्धांत (DAB भूरा रंग), एंटीजन रिट्रीवल (सिट्रेट pH 6.0 / EDTA pH 9.0), प्रमुख ट्यूमर मार्कर (CK, LCA, ER/PR/HER2) एवं मिशेल माध्यम में इम्यूनोफ्लोरेसेंस।",
            principleEn = "Formalin cross-linking masks tissue antigens; Heat-Induced Epitope Retrieval (HIER) unmasks epitopes so primary antibodies bind. HRP + DAB yields insoluble brown deposit at antigen site.",
            principleHi = "फॉर्मेलिन से छिपे एंटीजन को HIER (गर्मी) द्वारा पुनः उजागर किया जाता है। HRP + DAB अभिक्रिया से भूरा रंग बनता है।",
            procedureEn = "Mount 3 um sections on Poly-L-lysine/APES slides -> Deparaffinize -> HIER -> Block peroxidase (3% H2O2) -> Primary Ab -> Secondary HRP Polymer -> DAB chromogen -> Hematoxylin counterstain.",
            procedureHi = "APES स्लाइड पर 3 um सेक्शन -> डीपैराफिनाइज -> HIER -> 3% H2O2 ब्लॉक -> प्राइमरी/सेकेंडरी एंटीबॉडी -> DAB -> हेमाटॉक्सिलिन।",
            topicPairs = listOf(
                Triple("IHC Steps & Key Tumor Markers", "IHC चरण एवं प्रमुख ट्यूमर मार्कर", listOf("Cytokeratin (Carcinoma), Vimentin (Sarcoma), LCA/CD45 (Lymphoma)" to "साइटोकेराटिन (कार्सिनोमा), विमेंटिन (सार्कोमा), LCA (लिम्फोमा)", "Breast Cancer Panel: ER, PR, HER2/neu, Ki-67" to "स्तन कैंसर पैनल: ER, PR, HER2, Ki-67")),
                Triple("Direct Immunofluorescence (DIF)", "डायरेक्ट इम्यूनोफ्लोरेसेंस (DIF)", listOf("Transport biopsy in Michel's Transport Medium (NOT formalin)" to "मिशेल ट्रांसपोर्ट मीडियम में भेजें (फॉर्मेलिन में नहीं)", "FITC-tagged IgG, IgA, IgM, C3 for Renal & Bullous Skin diseases" to "गुर्दे व त्वचा बायोप्सी में IgG, IgA, IgM, C3 जांच"))
            ),
            hyEn = listOf("Biopsy for Direct Immunofluorescence (Renal/Skin) must be transported in Michel's medium (NEVER formalin).", "DAB (3,3'-Diaminobenzidine) produces a permanent brown color with HRP enzyme in IHC.", "Key IHC triad: Cytokeratin = Epithelial (Carcinoma), Vimentin = Mesenchymal (Sarcoma), CD45/LCA = Lymphoid (Lymphoma)."),
            hyHi = listOf("इम्यूनोफ्लोरेसेंस बायोप्सी हमेशा मिशेल मीडियम में भेजी जाती है (फॉर्मेलिन में नहीं)।", "IHC में DAB क्रोमोजन से भूरा रंग बनता है।"),
            revEn = listOf("Always run positive and negative controls with every IHC batch.", "S-100 & HMB-45 are markers for Melanoma; Desmin for Muscle."),
            revHi = listOf("S-100 व HMB-45 मेलानोमा के मार्कर हैं।")
        ),
        quickChapter(
            id = "histo_grossing_museum",
            subjectId = "histopathology_cytology",
            unitName = "Unit 5: Advanced Histopathology",
            order = 10,
            titleEn = "Grossing Room Protocol, Specimen Reception & Museum Techniques",
            titleHi = "ग्रॉसिंग प्रोटोकॉल, नमूना पंजीकरण एवं म्यूजियम तकनीक",
            summaryEn = "Specimen accessioning (unique H-number, matching patient ID & requisition), grossing instruments & cut-up room ventilation (formalin fumes safety), Kaiserling I-II-III museum mounting technique (restoring natural color in spirit & mounting in glycerol/Perspex jar), and retention periods for slides/blocks.",
            summaryHi = "नमूना पंजीकरण (H-नंबर), ग्रॉसिंग व फॉर्मेलिन सुरक्षा, कैसरलिंग I-II-III म्यूजियम माउंटिंग तकनीक एवं स्लाइड/ब्लॉक संरक्षण अवधि।",
            principleEn = "Kaiserling's method fixes specimen in Kaiserling I (formalin + potassium acetate + nitrate), restores natural red color in Kaiserling II (80% alcohol), and preserves permanently in Kaiserling III (glycerol + potassium acetate).",
            principleHi = "कैसरलिंग विधि में I फिक्सेशन, II (80% अल्कोहल) प्राकृतिक रंग वापसी और III (ग्लिसरॉल) स्थायी संरक्षण करता है।",
            procedureEn = "Verify 2 patient identifiers + site + fixative at reception, ink surgical margins (India ink / tissue dyes), slice solid organs at 3-5 mm into labeled cassettes, and archive paraffin blocks & stained slides per NABL/CAP guidelines.",
            procedureHi = "नमूने की पहचान जांचें, सर्जिकल मार्जिन पर इंक लगाएं, 3-5 mm टुकड़े कैसेट में लें तथा ब्लॉक व स्लाइड सुरक्षित रखें।",
            topicPairs = listOf(
                Triple("Grossing & Margin Inking", "ग्रॉसिंग एवं मार्जिन इंकिंग", listOf("Accessioning: Unique Histo Number + Tissue Cassette labeling" to "अद्वितीय हिस्टो नंबर व कैसेट लेबलिंग", "Surgical margin inking with India Ink / Tissue marking dyes" to "सर्जिकल मार्जिन पर इंडिया इंक का उपयोग")),
                Triple("Kaiserling Museum Mounting", "कैसरलिंग म्यूजियम माउंटिंग", listOf("Kaiserling I (Fix) -> Kaiserling II (80% Alcohol color restore) -> Kaiserling III (Mount)" to "कैसरलिंग I -> II (रंग वापसी) -> III (स्थायी माउंट)", "Mounted in Perspex (Acrylic) jars sealed with Perspex cement" to "पर्सपेक्स जार में सील कर संरक्षण"))
            ),
            hyEn = listOf("Kaiserling II (80% Ethyl Alcohol) restores natural tissue color in Pathology Museum specimens.", "Kaiserling III (Glycerol + Potassium acetate) is the final mounting fluid in Perspex museum jars.", "NABL requires long-term archival of paraffin blocks and histopathology slides (typically 5-10+ years)."),
            hyHi = listOf("कैसरलिंग II (80% अल्कोहल) म्यूजियम नमूने का प्राकृतिक रंग वापस लाता है।", "अंतिम माउंटिंग कैसरलिंग III (ग्लिसरॉल युक्त) में की जाती है।"),
            revEn = listOf("Never accept unlabeled histopathology biopsies without strict clinician verification.", "Formalin exposure permissible limit (OSHA PEL) = 0.75 ppm (8-hr TWA)."),
            revHi = listOf("बिना लेबल वाला बायोप्सी नमूना बिना डॉक्टर सत्यापन के स्वीकार न करें।")
        ),
        quickChapter(
            id = "histo_electron_microscopy_qc",
            subjectId = "histopathology_cytology",
            unitName = "Unit 5: Advanced Histopathology",
            order = 11,
            titleEn = "Electron Microscopy Tissue Prep & Histopathology QC",
            titleHi = "इलेक्ट्रॉन माइक्रोस्कोपी ऊतक तैयारी एवं हिस्टोपैथोलॉजी QC",
            summaryEn = "TEM tissue preparation (1 mm^3 cubes, 2.5% Glutaraldehyde primary + 1% Osmium tetroxide secondary fixation, Epoxy resin / Araldite embedding, Ultramicrotome 50-100 nm on copper grids, Uranyl acetate & Lead citrate staining) and Histopathology QC (preventing floaters/cross-contamination, water bath cleaning, staining controls).",
            summaryHi = "TEM ऊतक तैयारी (1 mm^3 टुकड़े, ग्लूटारल्डिहाइड + ऑस्मियम टेट्रॉक्साइड, एपॉक्सी रेजिन, कॉपर ग्रिड) एवं हिस्टोपैथोलॉजी QC (फ्लोटर्स रोकथाम)।",
            principleEn = "Electron beam has ultra-short wavelength giving ~0.2 nm resolution; heavy metals (Osmium, Uranyl acetate, Lead citrate) scatter electrons to create ultrastructural contrast.",
            principleHi = "इलेक्ट्रॉन किरण की अत्यंत कम तरंगदैर्घ्य 0.2 nm रिज़ॉल्यूशन देती है; भारी धातुएं (ऑस्मियम, यूरेनिल एसिटेट) कॉन्ट्रास्ट बनाती हैं।",
            procedureEn = "Dice fresh tissue to 1 mm^3 in 2.5% Glutaraldehyde, post-fix in 1% OsO4, embed in Epon/Araldite, cut semi-thin (1 um, Toluidine blue) then ultra-thin (60-80 nm) on copper grid. Skim routine water bath between EVERY block to eliminate tissue floaters.",
            procedureHi = "1 mm^3 ऊतक को ग्लूटारल्डिहाइड व OsO4 में फिक्स कर एपॉक्सी में ब्लॉक बनाएं। रूटीन वाटर बाथ को हर ब्लॉक के बाद साफ करें।",
            topicPairs = listOf(
                Triple("Electron Microscopy Preparation", "इलेक्ट्रॉन माइक्रोस्कोपी तैयारी", listOf("Primary Fixative: 2.5% Glutaraldehyde; Secondary: 1% OsO4" to "प्राइमरी: ग्लूटारल्डिहाइड; सेकेंडरी: ऑस्मियम टेट्रॉक्साइड", "Embedding: Epon / Araldite resin; Stain: Uranyl acetate & Lead citrate" to "एम्बेडिंग: एपॉक्सी रेजिन; स्टेन: यूरेनिल एसिटेट व लेड सिट्रेट")),
                Triple("Histopathology Quality Control", "हिस्टोपैथोलॉजी क्वालिटी कंट्रोल", listOf("Prevent Floaters: Clean water bath surface after every block" to "फ्लोटर्स रोकथाम: हर ब्लॉक के बाद वाटर बाथ साफ करें", "Daily H&E control slide & reagent change logs" to "दैनिक H&E कंट्रोल स्लाइड एवं अभिकर्मक लॉग"))
            ),
            hyEn = listOf("Tissue floaters (cross-contamination on slide) are mainly caused by dirty water bath or forceps.", "Electron microscopy requires 1 mm^3 tissue blocks fixed in 2.5% Glutaraldehyde + 1% Osmium tetroxide.", "Semi-thin (1 um) EM scout sections are stained with Toluidine Blue."),
            hyHi = listOf("गंदे वाटर बाथ के कारण स्लाइड पर टिश्यू फ्लोटर्स (क्रॉस-कंटैमिनेशन) आ जाते हैं।", "इलेक्ट्रॉन माइक्रोस्कोपी में 1 mm^3 ऊतक ग्लूटारल्डिहाइड व ऑस्मियम टेट्रॉक्साइड में फिक्स करते हैं।"),
            revEn = listOf("Copper grids hold ultra-thin (50-100 nm) EM sections.", "Change Tissue Processor alcohols & xylene on fixed block-count schedule."),
            revHi = listOf("EM के अल्ट्रा-थिन सेक्शन कॉपर ग्रिड पर रखे जाते हैं।")
        )
    )
}
