package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusSubtopic
import com.example.data.model.SyllabusTopic

/**
 * Complete expanded syllabus for Subject 4: Medical Microbiology (16 chapters).
 */
object SyllabusMicrobiologyData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "micro_intro_morphology",
            subjectId = "medical_microbiology",
            unitName = "Unit 1: General Microbiology",
            order = 1,
            titleEn = "Bacterial Morphology, Anatomy & Growth Curve",
            titleHi = "जीवाणु की संरचना, आकारिकी एवं वृद्धि वक्र",
            summaryEn = "Prokaryotes vs Eukaryotes, Gram-positive vs Gram-negative cell wall (peptidoglycan, teichoic acid, LPS), capsule, flagella, pili, bacterial spores, and 4 phases of bacterial growth curve (Lag, Log, Stationary, Decline).",
            summaryHi = "प्रोकैरियोट व यूकैरियोट, ग्राम-पॉजिटिव/निगेटिव कोशिका भित्ति, कैप्सूल, फ्लैजेला, स्पोर तथा जीवाणु वृद्धि वक्र की 4 अवस्थाएं।",
            principleEn = "Gram-positive cell wall has thick peptidoglycan (15-80 nm) + teichoic acid; Gram-negative has thin peptidoglycan (2 nm) + outer LPS (endotoxin) membrane.",
            principleHi = "ग्राम-पॉजिटिव भित्ति में मोटा पेप्टिडोग्लाइकन व टीकोइक एसिड होता है; ग्राम-निगेटिव में बाहरी LPS (एंडोटॉक्सिन) झिल्ली होती है।",
            procedureEn = "Identify capsule via India Ink / Nigrosin negative staining, motility via Hanging Drop (10x/40x), and spores via Schaeffer-Fulton Malachite Green stain.",
            procedureHi = "कैप्सूल के लिए इंडिया इंक, गतिशीलता के लिए हैंगिंग ड्रॉप तथा स्पोर के लिए मैलाकाइट ग्रीन अभिरंजन करें।",
            topicPairs = listOf(
                Triple("Cell Wall, Capsule, Flagella & Spores", "कोशिका भित्ति, कैप्सूल, फ्लैजेला व स्पोर", listOf("Gram+ Peptidoglycan vs Gram- LPS Endotoxin" to "ग्राम+ पेप्टिडोग्लाइकन बनाम ग्राम- LPS एंडोटॉक्सिन", "Bacterial Spores: Dipicolinic acid + Calcium" to "जीवाणु स्पोर: डाइपिकोलिनिक एसिड व कैल्शियम")),
                Triple("Bacterial Growth Curve & Nutrition", "जीवाणु वृद्धि वक्र एवं पोषण", listOf("Lag -> Log (Exponential) -> Stationary -> Decline" to "लैग -> लॉग -> स्थिर -> पतन अवस्था", "Aerobes, Microaerophiles (Campylobacter), Anaerobes" to "एरोब्स, माइक्रोएरोफाइल्स व एनएरोब्स"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Generation Time (E. coli)", "20 minutes", "M. tuberculosis = 14-15 hours; M. leprae = 12-14 days")
            ),
            hyEn = listOf("Mycoplasma lacks a cell wall -> resistant to Penicillin & Beta-lactams.", "Bacterial spores are resistant due to Calcium Dipicolinate in cortex.", "Bacteria are most sensitive to antibiotics during the Log (Exponential) phase."),
            hyHi = listOf("माइकोप्लाज्मा में कोशिका भित्ति नहीं होती, अतः यह पेनिसिलिन प्रतिरोधी है।", "स्पोर की प्रतिरोधकता कैल्शियम डाइपिकोलिनेट के कारण होती है।"),
            revEn = listOf("Motility: Hanging drop, Dark ground, Semisolid agar (Craigie tube).", "Darting motility = Vibrio cholerae; Tumbling at 25 C = Listeria."),
            revHi = listOf("वाइब्रियो कॉलरी में डार्टिंग गतिशीलता होती है।")
        ),
        masterChapter(
            id = "micro_sterilization_staining_media",
            subjectId = "medical_microbiology",
            unitName = "Unit 1: General Microbiology",
            orderIndex = 2,
            titleEn = "Sterilization, Disinfection, Staining & Culture Media",
            titleHi = "विसंक्रमण (स्टेरिलाइजेशन), रोगाणुनाशन, अभिरंजन एवं संवर्धन माध्यम",
            summaryEn = "Complete Medical Laboratory Sterilization & Disinfection (Definitions, Physical vs Chemical Classification, Dry Heat/Hot Air Oven, Moist Heat/Pasteurization/Inspissation/Tyndallization/Autoclave, Membrane & HEPA Filtration, UV & Gamma Cold Sterilization, Chemical Sterilants, Spaulding Classification, Resistance Hierarchy, Controls & Biological Indicators) plus Gram/ZN/Albert Staining and Culture Media.",
            summaryHi = "संपूर्ण विसंक्रमण एवं रोगाणुनाशन (परिभाषाएँ, भौतिक व रासायनिक वर्गीकरण, हॉट एयर ओवन, पाश्चुरीकरण, इंस्पिसेशन, टिंडलाइजेशन, ऑटोक्लेव, निस्पंदन, UV व गामा विकिरण, रासायनिक विसंक्रामक, स्पाउल्डिंग वर्गीकरण एवं बायोलॉजिकल इंडिकेटर) तथा ग्राम/ZN/अल्बर्ट स्टेनिंग व कल्चर मीडिया।",
            principleEn = "Sterilization is an absolute process that destroys or removes ALL microorganisms including bacterial spores. Moist heat (Autoclave) kills rapidly by coagulating cellular proteins via latent heat of saturated steam, whereas dry heat (Hot Air Oven) acts slower by protein denaturation and oxidation. Filtration removes microbes mechanically, ionizing radiation breaks DNA, and chemical sterilants alkylate or cross-link proteins and nucleic acids. Gram stain depends on peptidoglycan thickness; ZN stain detects mycolic acid.",
            principleHi = "स्टेरिलाइजेशन (निर्जीवीकरण) एक पूर्ण प्रक्रिया है जो जीवाणु स्पोर सहित सभी सूक्ष्मजीवों को नष्ट करती है। नम ऊष्मा (ऑटोक्लेव) संतृप्त भाप की गुप्त ऊष्मा से प्रोटीन को जमाती है, जबकि शुष्क ऊष्मा (हॉट एयर ओवन) ऑक्सीकरण व प्रोटीन विकृतीकरण से कार्य करती है। निस्पंदन यांत्रिक रूप से जीवाणु हटाता है और गामा विकिरण DNA को तोड़ता है।",
            procedureEn = "1) Autoclave: Load loosely without blocking steam vents, run 121°C at 15 psi for 15 min (or 134°C at 30 psi for 3–5 min; 18 min for prions); verify with Bowie-Dick test (vacuum) & Geobacillus stearothermophilus biological strip.\n2) Hot Air Oven: Wrap dry glassware/instruments, hold at 160°C for 2 hr (or 180°C for 30 min), allow gradual cooling before opening; verify with Bacillus atrophaeus.\n3) Endoscopes: Pre-clean, immerse in 2% Glutaraldehyde (Cidex) for 20 min (HLD) or 10 hr (sterilization), rinse with sterile water.\n4) Gram Stain: Crystal Violet (1 min) -> Gram's Iodine (1 min) -> Acetone/Alcohol (10–20 sec) -> Safranin (30 sec). ZN Stain: Hot Carbol Fuchsin (5 min) -> 20% H2SO4 (M. tb) / 5% H2SO4 (M. leprae) -> Methylene Blue (1–2 min).",
            procedureHi = "1) ऑटोक्लेव: वस्तुओं को ढीला रखकर 121°C, 15 psi पर 15 मिनट चलाएं (प्रायन हेतु 134°C पर 18 मिनट); बोवी-डिक टेस्ट व जियोबैसिलस स्टीयरोथर्मोफिलस से जांच करें।\n2) हॉट एयर ओवन: कांच के बर्तन 160°C पर 2 घंटे (या 180°C पर 30 मिनट) रखें; बैसिलस एट्रोफियस से जांच करें।\n3) एंडोस्कोप: 2% ग्लूटारैल्डिहाइड (साइडेक्स) में 20 मिनट (HLD) या 10 घंटे (स्टेरिलाइजेशन) डुबोएं।\n4) ग्राम व ZN स्टेन मानक चरणों से करें।",
            topics = listOf(
                SyllabusTopic(
                    id = "micro_sterilization_staining_media_t1",
                    titleEn = "Sterilization, Disinfection & Biological Indicators (Complete Notes & Chart)",
                    titleHi = "विसंक्रमण (स्टेरिलाइजेशन), रोगाणुनाशन एवं बायोलॉजिकल इंडिकेटर (संपूर्ण नोट्स व चार्ट)",
                    summaryEn = "Sterilization is the complete destruction or removal of all forms of microorganisms including bacterial spores (an absolute term). Disinfection destroys vegetative pathogens on inanimate surfaces (usually excluding spores), whereas Antisepsis applies antimicrobials on living skin/tissue.",
                    summaryHi = "स्टेरिलाइजेशन (निर्जीवीकरण) का अर्थ जीवाणु स्पोर सहित सभी सूक्ष्मजीवों का पूर्ण विनाश या निष्कासन है। डिसइन्फेक्शन निर्जीव सतहों पर रोगजनक सूक्ष्मजीवों को नष्ट करता है, जबकि एंटीसेप्सिस जीवित त्वचा/ऊतक पर रोगाणुरोधी उपयोग की प्रक्रिया है।",
                    subtopics = listOf(
                        SyllabusSubtopic(
                            id = "micro_ster_sub_1",
                            titleEn = "1. Core Definitions & Terminology",
                            titleHi = "1. मूल परिभाषाएँ एवं शब्दावली",
                            notesEn = "• Sterilization: Complete destruction/removal of ALL microorganisms including bacterial spores (absolute term — sterile or non-sterile).\n• Disinfection: Destruction of pathogenic vegetative microbes on inanimate objects (usually excludes spores except high-level chemical sterilants).\n• Antisepsis: Application of antimicrobial agents on living skin/tissue (70% alcohol, povidone-iodine, chlorhexidine).\n• Bactericidal vs Bacteriostatic: Bactericidal kills bacteria permanently; bacteriostatic inhibits multiplication.\n• Thermal Death Time (TDT): Minimum time to kill all bacteria at a fixed temperature. D-Value: Time required to reduce microbial load by 90% (1 log10).",
                            notesHi = "• स्टेरिलाइजेशन (निर्जीवीकरण): जीवाणु स्पोर सहित सभी सूक्ष्मजीवों का पूर्ण विनाश।\n• डिसइन्फेक्शन (रोगाणुनाशन): निर्जीव वस्तुओं पर रोगजनक सूक्ष्मजीवों को नष्ट करना (सामान्यतः स्पोर को छोड़कर)।\n• एंटीसेप्सिस (रोगाणुरोधन): जीवित त्वचा/ऊतक पर 70% अल्कोहल, पोविडोन-आयोडीन या क्लोरहेक्सिडीन का उपयोग।\n• TDT: निश्चित तापमान पर सभी जीवाणु मारने का न्यूनतम समय। D-वैल्यू: जीवाणु संख्या 90% (1 log10) घटाने का समय।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_2",
                            titleEn = "2. Complete Classification Chart (Physical vs Chemical)",
                            titleHi = "2. स्टेरिलाइजेशन का संपूर्ण वर्गीकरण चार्ट (भौतिक बनाम रासायनिक)",
                            notesEn = "A. PHYSICAL METHODS:\n• Sunlight (natural UV rays)\n• Dry Heat: Red heat, Flaming, Incineration (850–1050°C), Hot Air Oven (160°C/2 hr)\n• Moist Heat (<100°C): Pasteurization, Water bath (56°C/60°C), Inspissation (80–85°C × 3 days)\n• Moist Heat (100°C): Boiling, Steaming, Tyndallization (100°C × 20 min × 3 days)\n• Moist Heat (>100°C): Autoclave — Steam under pressure (121°C, 15 psi, 15 min)\n• Filtration: Membrane filters (0.22 µm), HEPA filters (0.3 µm)\n• Radiation: Non-ionizing (UV 254–260 nm, IR) & Ionizing / Cold Sterilization (Gamma Co-60, X-rays, Electron beam)\n\nB. CHEMICAL METHODS:\n• Liquid: Aldehydes (2% Glutaraldehyde, Formaldehyde), Halogens (1% NaOCl, Iodine), Alcohols (70% Ethanol/Isopropanol), Phenols, Peracetic acid, H2O2\n• Gaseous: Ethylene Oxide (EtO), Formaldehyde gas, Hydrogen Peroxide Gas Plasma (STERRAD).",
                            notesHi = "A. भौतिक विधियाँ: सूर्य का प्रकाश, शुष्क ऊष्मा (रेड हीट, फ्लेमिंग, भस्मीकरण, हॉट एयर ओवन), नम ऊष्मा (<100°C पाश्चुरीकरण/इंस्पिसेशन, 100°C उबालना/टिंडलाइजेशन, >100°C ऑटोक्लेव), निस्पंदन (0.22 µm मेम्ब्रेन, HEPA), विकिरण (गैर-आयनीकरण UV एवं आयनीकरण कोल्ड स्टेरिलाइजेशन — गामा Co-60)।\nB. रासायनिक विधियाँ: तरल (2% ग्लूटारैल्डिहाइड, 1% सोडियम हाइपोक्लोराइट, 70% अल्कोहल, फिनोल, पेराएसिटिक एसिड) तथा गैसीय (इथिलीन ऑक्साइड EtO, फॉर्मैल्डिहाइड गैस, H2O2 प्लाज्मा STERRAD)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_3",
                            titleEn = "3. Dry Heat Sterilization & Hot Air Oven",
                            titleHi = "3. शुष्क ऊष्मा (Dry Heat) एवं हॉट एयर ओवन",
                            notesEn = "• Mechanism: Protein denaturation, oxidative damage & toxic effect of elevated electrolytes.\n• Hot Air Oven Holding Cycles: 160°C for 2 hours (standard), 170°C for 1 hour, or 180°C for 30 minutes.\n• Uses: Glassware (test tubes, Petri dishes, pipettes, flasks), metal surgical instruments (forceps, scissors, scalpels), liquid paraffin, oils, fats, glycerol, dusting powders, swabs.\n• Not suitable for: Rubber, plastics, culture media, surgical linen.\n• Controls: Chemical — Browne's tube No. 3 (green spot); Biological — Spores of Bacillus atrophaeus (formerly B. subtilis var. niger).\n• Other Dry Heat: Red heat (inoculating loops/wires), Flaming (tube mouths/slides), Incineration (850–1050°C for anatomical waste & soiled dressings — NEVER PVC plastics due to toxic dioxins).",
                            notesHi = "• क्रियाविधि: प्रोटीन विकृतीकरण एवं ऑक्सीडेटिव क्षति।\n• हॉट एयर ओवन मानक: 160°C पर 2 घंटे (या 170°C पर 1 घंटा, 180°C पर 30 मिनट)।\n• उपयोग: कांच के बर्तन, धातु के उपकरण (चिमटी, कैंची), तेल, ग्रीस, ग्लिसरॉल, लिक्विड पैराफिन व पाउडर (रबर/प्लास्टिक/कल्चर मीडिया के लिए नहीं)।\n• नियंत्रण: रासायनिक — ब्राउन ट्यूब नं. 3; बायोलॉजिकल इंडिकेटर — बैसिलस एट्रोफियस (B. subtilis) के स्पोर।\n• अन्य: रेड हीट (इनॉक्युलेटिंग लूप), फ्लेमिंग व भस्मीकरण (850–1050°C, PVC प्लास्टिक नहीं जलाते)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_4",
                            titleEn = "4. Moist Heat Below 100°C & At 100°C",
                            titleHi = "4. नम ऊष्मा (<100°C एवं 100°C विधियाँ)",
                            notesEn = "• Mechanism: Coagulation & denaturation of cellular proteins (much faster and at lower temperature than dry heat).\n• Pasteurization (Milk): Kills non-sporing pathogens (Coxiella burnetii, M. tuberculosis, Brucella, Salmonella). Holder method: 63°C for 30 min; Flash (HTST) method: 72°C for 15–20 sec followed by rapid cooling <=13°C. Adequacy check: Phosphatase test (alkaline phosphatase destroyed).\n• Inspissation: 80–85°C for 30 min on 3 consecutive days — used for egg/serum media (Lowenstein-Jensen medium, Loeffler's serum slope).\n• Water Bath: 60°C for 1 hr (vaccine bath); 56°C for 1 hr (inactivates serum complement).\n• Boiling (100°C for 10–30 min): Kills vegetative bacteria only — does NOT guarantee spore killing.\n• Tyndallization (Intermittent Steaming): 100°C for 20 min on 3 successive days (Day 1 kills vegetative forms -> overnight spores germinate -> Day 2 & 3 kill germinated cells). Used for heat-sensitive sugar media and gelatin.",
                            notesHi = "• क्रियाविधि: कोशिकीय प्रोटीन का स्कंदन (कोएगुलेशन)।\n• पाश्चुरीकरण: होल्डर विधि 63°C पर 30 मिनट; फ्लैश (HTST) विधि 72°C पर 15–20 सेकंड; जांच हेतु फॉस्फेटेज टेस्ट।\n• इंस्पिसेशन: 80–85°C पर 30 मिनट लगातार 3 दिन — अंडा/सीरम माध्यम (LJ मीडियम व लोफ्लर सीरम स्लोप) के लिए।\n• वाटर बाथ: 60°C पर 1 घंटा (वैक्सीन बाथ), 56°C पर 1 घंटा (सीरम कॉम्प्लिमेंट निष्क्रिय करने हेतु)।\n• टिंडलाइजेशन: 100°C पर 20 मिनट लगातार 3 दिन — शुगर मीडिया एवं जिलेटिन के लिए।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_5",
                            titleEn = "5. Moist Heat Above 100°C — Autoclave (Steam Under Pressure)",
                            titleHi = "5. नम ऊष्मा (>100°C) — ऑटोक्लेव (दाब के अंतर्गत भाप)",
                            notesEn = "• Principle: Increasing pressure raises water's boiling point, generating saturated steam that releases latent heat of condensation on cooler surfaces and rapidly coagulates microbial proteins & spores.\n• Standard Cycles:\n  – 121°C at 15 psi for 15 minutes (Standard routine cycle)\n  – 126°C at 20 psi for 10 minutes\n  – 134°C at 30 psi for 3–5 minutes (Flash cycle; 134°C for 18 min for Prions)\n• Uses: Culture media (except egg/serum/sugar), surgical linen, gowns, dressings, rubber gloves/tubing, aqueous solutions, instruments, infectious biomedical waste.\n• Controls:\n  – Physical: Pressure gauge & thermocouple chart.\n  – Chemical: Bowie-Dick test (checks air removal/vacuum efficiency in pre-vacuum autoclaves — does NOT prove sterility), Autoclave tape, Browne's tube No. 1/2.\n  – Biological (Gold Standard): Spores of Geobacillus stearothermophilus (incubated at 56°C).",
                            notesHi = "• सिद्धांत: दाब बढ़ाने से जल का क्वथनांक बढ़ता है; संतृप्त भाप की गुप्त ऊष्मा सूक्ष्मजीवों और स्पोर के प्रोटीन को तुरंत जमा देती है।\n• मानक चक्र: 121°C, 15 psi पर 15 मिनट (सामान्य); 126°C, 20 psi पर 10 मिनट; 134°C, 30 psi पर 3–5 मिनट (प्रायन हेतु 18 मिनट)।\n• उपयोग: कल्चर मीडिया, सर्जिकल लिनन, ड्रेसिंग, रबर ग्लव्स, जलीय घोल एवं संक्रामक बायोमेडिकल कचरा।\n• नियंत्रण: रासायनिक — बोवी-डिक टेस्ट (वैक्यूम/हवा निकासी की जांच), ऑटोक्लेव टेप; बायोलॉजिकल इंडिकेटर — जियोबैसिलस स्टीयरोथर्मोफिलस (56°C पर इनक्यूबेट)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_6",
                            titleEn = "6. Filtration Sterilization (Membrane & HEPA Filters)",
                            titleHi = "6. निस्पंदन (Filtration — मेम्ब्रेन एवं HEPA फिल्टर)",
                            notesEn = "• Principle: Mechanical removal of bacteria without heat; does NOT remove most viruses or Mycoplasma.\n• Membrane Filters (Cellulose acetate/nitrate): 0.22 µm pore size for sterilizing heat-labile liquids (serum, vaccines, antibiotic solutions, sugar solutions, urea). 0.45 µm used for water bacteriology.\n• HEPA Filters (High-Efficiency Particulate Air): Removes 99.97% of airborne particles >= 0.3 µm. Used in Biosafety Cabinets (BSC), Laminar Air Flow (LAF), and Operation Theatres.\n• Biological Indicators: Brevundimonas diminuta (0.22 µm filter) and Serratia marcescens (0.45 µm filter).",
                            notesHi = "• सिद्धांत: बिना ऊष्मा के यांत्रिक छानने से जीवाणु हटाना (अधिकांश वायरस व माइकोप्लाज्मा नहीं रुकते)।\n• मेम्ब्रेन फिल्टर (0.22 µm): ऊष्मा-संवेदनशील तरल (सीरम, एंटीबायोटिक, यूरिया, वैक्सीन) के लिए।\n• HEPA फिल्टर: 0.3 µm या बड़े 99.97% कण रोकता है — बायोसेफ्टी कैबिनेट (BSC), LAF व ऑपरेशन थिएटर में उपयोगी।\n• बायोलॉजिकल इंडिकेटर: ब्रेवुंडीमोनास डिमिनुटा (0.22 µm)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_7",
                            titleEn = "7. Radiation Sterilization (UV vs Ionizing Cold Sterilization)",
                            titleHi = "7. विकिरण (UV एवं आयनीकरण कोल्ड स्टेरिलाइजेशन)",
                            notesEn = "• Non-Ionizing Radiation (UV Rays, 254–260 nm): Induces thymine dimers in DNA. Poor penetration — used ONLY for surface and air disinfection (Operation Theatres, LAF hoods, Biosafety Cabinets).\n• Ionizing Radiation ('Cold Sterilization'): Gamma rays (Cobalt-60, 25 kGy), X-rays, Electron beams. High penetration with minimal heat rise; causes double-strand DNA breaks and free radicals.\n• Uses of Gamma Sterilization: Pre-packed disposable plastic syringes, IV sets, catheters, surgical gloves, sutures, bone grafts.\n• Biological Indicator (Ionizing): Spores of Bacillus pumilus.",
                            notesHi = "• गैर-आयनीकरण (UV किरणें, 254–260 nm): DNA में थाइमीन डाइमर बनाती हैं; प्रवेश क्षमता कम — केवल सतह व हवा (OT, BSC, LAF) हेतु।\n• आयनीकरण विकिरण ('कोल्ड स्टेरिलाइजेशन'): गामा किरणें (कोबाल्ट-60, 25 kGy), X-किरणें — उच्च प्रवेश क्षमता, DNA डबल-स्ट्रैंड तोड़ती हैं।\n• उपयोग: डिस्पोजेबल प्लास्टिक सिरिंज, कैथेटर, IV सेट, ग्लव्स व टांके।\n• बायोलॉजिकल इंडिकेटर: बैसिलस प्यूमिलस (Bacillus pumilus)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_8",
                            titleEn = "8. Chemical Sterilants & Disinfectants",
                            titleHi = "8. रासायनिक विसंक्रामक एवं रोगाणुनाशक (Chemical Agents)",
                            notesEn = "• 2% Glutaraldehyde (Cidex): Cross-links proteins; High-Level Disinfection in 20 min, true Chemical Sterilization in 10 hours. Best for heat-sensitive flexible endoscopes, bronchoscopes, cystoscopes & anesthesia tubing. (Alternative: 0.55% Ortho-phthalaldehyde / OPA, Peracetic acid).\n• Ethylene Oxide (EtO) Gas: Alkylating agent (37–55°C, 40–80% RH) for heart-lung machines, catheters, plastic implants. Flammable/toxic — requires aeration. Indicator: Bacillus atrophaeus.\n• Hydrogen Peroxide Gas Plasma (STERRAD): Low-temp (45–50°C), free-radical oxidation, safe byproducts (H2O + O2). Indicator: Geobacillus stearothermophilus.\n• Sodium Hypochlorite (NaOCl): 1% freshly prepared for HIV/HBV blood spills & BMW disinfection (10–20 min contact); 0.5% for routine surfaces.\n• Alcohols (70% Ethanol / Isopropanol): Best at 70% because water is required for protein denaturation (100% alcohol dehydrates outer wall and fails to penetrate). Skin antisepsis & thermometers; NOT sporicidal.",
                            notesHi = "• 2% ग्लूटारैल्डिहाइड (साइडेक्स): 20 मिनट में HLD तथा 10 घंटे में पूर्ण स्टेरिलाइजेशन — फ्लेक्सिबल एंडोस्कोप, ब्रोंकोस्कोप व सिस्टोस्कोप हेतु सर्वोत्तम।\n• इथिलीन ऑक्साइड (EtO) गैस: अल्किलीकरण द्वारा हार्ट-लंग मशीन व प्लास्टिक इम्प्लांट हेतु (इंडिकेटर: बैसिलस एट्रोफियस)।\n• H2O2 गैस प्लाज्मा (STERRAD): कम तापमान (45–50°C), सुरक्षित (इंडिकेटर: जियोबैसिलस स्टीयरोथर्मोफिलस)।\n• सोडियम हाइपोक्लोराइट: रक्त रिसाव (HIV/HBV) हेतु ताजा 1% घोल; सामान्य सतह हेतु 0.5%।\n• 70% अल्कोहल: 100% से बेहतर क्योंकि प्रोटीन विकृतीकरण हेतु जल आवश्यक है (स्पोर नहीं मारता)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_ster_sub_9",
                            titleEn = "9. Spaulding Classification, Resistance Order & Disinfectant Testing",
                            titleHi = "9. स्पाउल्डिंग वर्गीकरण, प्रतिरोध क्रम एवं डिसइन्फेक्टेंट परीक्षण",
                            notesEn = "• Spaulding Classification:\n  1) Critical Items (enter sterile tissue/vascular system — surgical instruments, needles, implants, cardiac catheters) -> STERILIZATION required.\n  2) Semi-Critical Items (contact mucous membranes/non-intact skin — endoscopes, laryngoscopes, ET tubes, thermometers) -> HIGH-LEVEL DISINFECTION (2% Glutaraldehyde, OPA, Peracetic acid).\n  3) Non-Critical Items (intact skin only — BP cuff, stethoscope, ECG leads, bedpans) -> INTERMEDIATE/LOW-LEVEL DISINFECTION (70% Alcohol, Hypochlorite, QAC).\n• Microbial Resistance Order (Highest -> Lowest): Prions > Bacterial Spores > Coccidia (Cryptosporidium) > Mycobacteria (M. tb) > Non-enveloped viruses > Fungi > Vegetative bacteria > Enveloped viruses (HIV, HBV — easiest to kill).\n• Prion Decontamination: Autoclave 134°C for 18 min OR 1N NaOH for 1 hr followed by autoclaving.\n• Disinfectant Efficacy Tests: Rideal-Walker test (phenol coefficient without organic matter), Chick-Martin test (in presence of organic matter like yeast), Kelsey-Sykes capacity test, and Maurer's In-Use test (checks hospital disinfectant contamination).",
                            notesHi = "• स्पाउल्डिंग वर्गीकरण:\n  1) क्रिटिकल (रक्त/बाँझ ऊतक — सर्जिकल उपकरण, सुई, इम्प्लांट): पूर्ण स्टेरिलाइजेशन।\n  2) सेमी-क्रिटिकल (म्यूकोसा — एंडोस्कोप, ET ट्यूब): हाई-लेवल डिसइन्फेक्शन (2% ग्लूटारैल्डिहाइड)।\n  3) नॉन-क्रिटिकल (सामान्य त्वचा — स्टेथोस्कोप, BP कफ): लो/इंटरमीडिएट डिसइन्फेक्शन।\n• प्रतिरोध क्रम (सर्वाधिक -> न्यूनतम): प्रायन > जीवाणु स्पोर > कॉक्सिडिया > माइकोबैक्टीरिया > नॉन-एनवेलप्ड वायरस > कवक > वेजिटेटिव जीवाणु > एनवेलप्ड वायरस (HIV/HBV)।\n• डिसइन्फेक्टेंट परीक्षण: राइडियल-वॉकर (फिनोल गुणांक), चिक-मार्टिन (कार्बनिक पदार्थ सहित), केल्सी-साइक्स व इन-यूज टेस्ट।"
                        )
                    )
                ),
                topicNode(
                    id = "micro_sterilization_staining_media_t2",
                    titleEn = "Gram Staining & Core Staining Techniques",
                    titleHi = "ग्राम स्टेनिंग एवं प्रमुख अभिरंजन तकनीकें",
                    summaryEn = "Gram stain (Crystal Violet -> Gram's Iodine -> Acetone-Alcohol -> Safranin), Ziehl-Neelsen Acid-Fast stain (20% H2SO4 for M. tb, 5% for M. leprae), and Albert stain for Corynebacterium diphtheriae metachromatic granules.",
                    summaryHi = "ग्राम स्टेन (क्रिस्टल वायलेट -> आयोडीन -> एसीटोन -> सैफ्रेनिन), ZN एसिड-फास्ट स्टेन (20% व 5% H2SO4) तथा डिप्थीरिया हेतु अल्बर्ट स्टेन।",
                    subtopics = listOf(
                        "Gram Stain: Crystal Violet (1 min) -> Gram's Iodine (1 min) -> Acetone-Alcohol (10-20 sec) -> Safranin (30 sec)" to "ग्राम स्टेन: क्रिस्टल वायलेट -> आयोडीन -> एसीटोन-अल्कोहल -> सैफ्रेनिन",
                        "Albert Stain (Diphtheria Babes-Ernst metachromatic granules) & ZN Acid-Fast overview" to "अल्बर्ट स्टेन (डिप्थीरिया के मेटाक्रोमेटिक कण) एवं ZN एसिड-फास्ट परिचय"
                    )
                ),
                SyllabusTopic(
                    id = "micro_sterilization_staining_media_t3",
                    titleEn = "Culture Media Identification & Classification",
                    titleHi = "संवर्धन माध्यम (कल्चर मीडिया) की पहचान एवं वर्गीकरण",
                    summaryEn = "Complete Culture Media theory & classification: Agar-Agar properties (Gelidium, 1.5–2% solid, melts 98°C, solidifies 42°C), Basal, Enriched (Blood/Chocolate/Loeffler), Enrichment (Liquid: Selenite-F, APW), Selective (Solid: TCBS, LJ, MSA, DCA/XLD, Thayer-Martin, Wilson-Blair, K-Tellurite, SDA), Differential (MacConkey, CLED), Transport (Cary-Blair, Amies, VR, BGS, VTM), Anaerobic (RCM, Thioglycollate) & Special media (MHA, TSI, Castaneda).",
                    summaryHi = "कल्चर मीडिया का संपूर्ण सिद्धांत एवं वर्गीकरण: अगर-अगर गुण (जेलिडियम, 1.5–2% ठोस, 98°C पर पिघलना, 42°C पर जमना), बेसल, एनरिच्ड (ब्लड/चॉकलेट/लोफलर), एनरिचमेंट (तरल: सेलेनाइट-F, APW), सेलेक्टिव (ठोस: TCBS, LJ, MSA, थेयर-मार्टिन, SDA), डिफरेंशियल (मैककॉन्की, CLED), ट्रांसपोर्ट, एनएरोबिक (RCM) एवं विशेष मीडिया (MHA, TSI)।",
                    subtopics = listOf(
                        SyllabusSubtopic(
                            id = "micro_media_sub_1",
                            titleEn = "1. Definition, Basic Composition & Agar-Agar Properties",
                            titleHi = "1. परिभाषा, मूल घटक एवं अगर-अगर (Agar-Agar) के गुण",
                            notesEn = "• Definition: Culture media are artificially prepared nutrient solutions or gels providing water, carbon, nitrogen, mineral salts, optimal pH (7.2–7.4), and growth factors required for in-vitro growth, isolation, and identification of microorganisms.\n• Basic Constituents:\n  1) Water (distilled/deionized): Essential solvent & source of H+/O2.\n  2) Peptone (1%): Partially digested protein providing nitrogen, amino acids & energy.\n  3) Meat / Yeast Extract (0.3–1%): Supplies water-soluble B-vitamins, carbohydrates & inorganic salts.\n  4) Electrolytes (NaCl 0.5%): Maintains isotonic osmotic balance.\n• Agar-Agar (Solidifying Agent — High-Yield):\n  • Source: Complex polysaccharide (agarose + agaropectin) extracted from red marine algae (seaweed) — Gelidium and Gracilaria.\n  • Nutritionally INERT: Has NO nutritive value and is not metabolized/liquefied by almost any pathogenic bacteria.\n  • Concentrations: Solid media = 1.5–2% (most routine plates 2%); Semi-solid media (motility & transport) = 0.2–0.5% (typically 0.4%); Anti-swarming concentration = 6% agar (inhibits Proteus swarming).\n  • Thermal Hysteresis: Melts at 98°C (boiling), remains liquid down to 45–50°C (safe to pour & mix blood at 50°C), and solidifies at 42°C.",
                            notesHi = "• परिभाषा: कल्चर मीडिया कृत्रिम पोषक घोल या जेल हैं जो प्रयोगशाला (in-vitro) में सूक्ष्मजीवों की वृद्धि, पृथक्करण एवं पहचान हेतु आवश्यक जल, कार्बन, नाइट्रोजन, लवण व उचित pH (7.2–7.4) प्रदान करते हैं।\n• मूल घटक: जल, पेप्टोन (1% — नाइट्रोजन स्रोत), मीट/यीस्ट एक्सट्रैक्ट (विटामिन व खनिज), तथा NaCl (0.5% — परासरण संतुलन)।\n• अगर-अगर (ठोस कारक — परीक्षा हेतु अति महत्वपूर्ण):\n  • स्रोत: लाल समुद्री शैवाल (Red marine algae) — Gelidium एवं Gracilaria।\n  • यह पोषक रूप से निष्क्रिय (Inert) है — जीवाणु इसे पचा नहीं सकते।\n  • सांद्रता: ठोस मीडिया = 1.5–2%; अर्ध-ठोस (मोटिलिटी/ट्रांसपोर्ट) = 0.2–0.5%; प्रोटियस स्वार्मिंग रोकने हेतु = 6% अगर।\n  • तापमान गुण: 98°C पर पिघलता है और 42°C पर जमता है (45–50°C पर रक्त मिलाना सुरक्षित है)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_2",
                            titleEn = "2. Complete Classification Chart of Culture Media",
                            titleHi = "2. कल्चर मीडिया का संपूर्ण वर्गीकरण चार्ट",
                            notesEn = "• A. Based on Physical Consistency:\n  1) Liquid Media (Broths — 0% Agar): Peptone water, Nutrient broth, Selenite-F, RCM broth (used for profuse growth, blood culture, enrichment; cannot isolate pure colonies).\n  2) Semi-Solid Media (0.2–0.5% Agar): Motility test agar (hanging drop alternative), Transport media (Stuart, Amies, Cary-Blair), Hugh-Leifson O-F medium.\n  3) Solid Media (1.5–2% Agar): Nutrient agar, Blood agar, MacConkey, CLED, TCBS, LJ (essential for isolated colonies, colony morphology & pure culture).\n• B. Based on Oxygen Requirement:\n  1) Aerobic Media: Nutrient agar, Blood agar, MacConkey agar.\n  2) Anaerobic Media: Robertson's Cooked Meat (RCM) broth, Thioglycollate broth, Brucella blood agar with hemin/vitamin K.\n• C. Based on Functional / Nutritional Use:\n  1) Simple / Basal Media (Nutrient agar, Peptone water)\n  2) Enriched Media — Solid + blood/serum/egg (Blood agar, Chocolate agar, Loeffler's serum slope)\n  3) Enrichment Media — Always LIQUID (Selenite-F, Tetrathionate, Alkaline Peptone Water)\n  4) Selective Media — Always SOLID (TCBS, LJ, MSA, DCA, XLD, Thayer-Martin, Wilson-Blair, K-Tellurite, SDA)\n  5) Differential / Indicator Media (MacConkey, CLED, Blood agar)\n  6) Transport Media (Stuart, Amies, Cary-Blair, VR, BGS, Pike's, VTM)\n  7) Sugar / Biochemical & AST Media (TSI, Peptone water sugars, Citrate, Urease, Mueller-Hinton Agar).",
                            notesHi = "• A. भौतिक अवस्था (Consistency) के आधार पर:\n  1) तरल (Liquid — 0% अगर): पेप्टोन वाटर, न्यूट्रिएंट ब्रॉथ, सेलेनाइट-F, RCM ब्रॉथ (ब्लड कल्चर व संवर्धन हेतु)।\n  2) अर्ध-ठोस (Semi-solid — 0.2–0.5% अगर): मोटिलिटी परीक्षण व ट्रांसपोर्ट मीडिया।\n  3) ठोस (Solid — 1.5–2% अगर): शुद्ध कॉलोनी पृथक्करण व आकारिकी पहचान हेतु।\n• B. ऑक्सीजन आवश्यकता के आधार पर: एरोबिक (न्यूट्रिएंट/ब्लड/मैककॉन्की) एवं एनएरोबिक (RCM ब्रॉथ, थायोग्लाइकोलेट ब्रॉथ)।\n• C. कार्य (Function) के आधार पर: (1) सिंपल/बेसल, (2) एनरिच्ड (ठोस), (3) एनरिचमेंट (सदैव तरल), (4) सेलेक्टिव (सदैव ठोस), (5) डिफरेंशियल/इंडिकेटर, (6) ट्रांसपोर्ट, (7) शुगर/बायोकेमिकल एवं AST मीडिया।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_3",
                            titleEn = "3. Simple (Basal) & Enriched Media (Blood, Chocolate, Loeffler)",
                            titleHi = "3. सिंपल (बेसल) एवं एनरिच्ड मीडिया (ब्लड, चॉकलेट, लोफलर)",
                            notesEn = "• Simple / Basal Media (grow non-fastidious bacteria like E. coli, S. aureus, Pseudomonas):\n  – Peptone Water (1% peptone + 0.5% NaCl): Base for Indole test & sugar fermentation.\n  – Nutrient Broth (Peptone water + 1% meat extract) & Nutrient Agar (Nutrient broth + 2% agar).\n• Enriched Media (Basal medium supplemented with blood, serum, or egg for fastidious organisms — SOLID):\n  1) Blood Agar (Nutrient agar + 5–10% defibrinated Sheep Blood added at 50°C): Both Enriched & Differential (shows hemolysis):\n     • Alpha (α) Hemolysis (Partial / Greenish discoloration): Streptococcus pneumoniae, Viridans streptococci.\n     • Beta (β) Hemolysis (Complete clear zone): Streptococcus pyogenes (Group A), S. agalactiae (Group B), Staphylococcus aureus.\n     • Gamma (γ) Hemolysis (No hemolysis): Enterococcus faecalis.\n  2) Chocolate Agar (Blood agar heated at 75–80°C until chocolate-brown): Heat lyses RBCs, releasing intracellular Factor X (Hemin) & Factor V (NAD) and destroys NADase. Gold standard for Haemophilus influenzae & Neisseria (gonorrhoeae, meningitidis).\n     • Satellitism Test: On Blood Agar, H. influenzae grows only as tiny colonies around a Staphylococcus aureus streak because S. aureus lyses RBCs and supplies Factor V (NAD).\n  3) Loeffler's Serum Slope (Nutrient broth + 3 parts horse/sheep serum + glucose, sterilized by Inspissation): Rapid growth (6–8 hr) & optimal metachromatic (Babes-Ernst) granule formation in Corynebacterium diphtheriae.",
                            notesHi = "• सिंपल/बेसल मीडिया: पेप्टोन वाटर (इंडोल व शुगर बेस), न्यूट्रिएंट ब्रॉथ व न्यूट्रिएंट अगर (असाधारण पोषण न मांगने वाले जीवाणुओं हेतु)।\n• एनरिच्ड मीडिया (फास्टिडियस जीवाणुओं हेतु रक्त/सीरम युक्त ठोस माध्यम):\n  1) ब्लड अगर (5% भेड़ का रक्त): एनरिच्ड व डिफरेंशियल दोनों — अल्फा (हरा आंशिक: S. pneumoniae), बीटा (पूर्ण पारदर्शी: S. pyogenes, S. aureus), गामा (कोई हीमोलिसिस नहीं: Enterococcus)।\n  2) चॉकलेट अगर (75–80°C पर गर्म ब्लड अगर): RBC टूटने से फैक्टर X (हीमिन) व फैक्टर V (NAD) मुक्त होते हैं — H. influenzae व Neisseria हेतु सर्वोत्तम। ब्लड अगर पर S. aureus के पास H. influenzae की वृद्धि को 'सैटेलाइटिज़्म' कहते हैं।\n  3) लोफलर सीरम स्लोप (इंस्पिसेशन द्वारा विसंक्रमित): C. diphtheriae की 6–8 घंटे में तीव्र वृद्धि व मेटाक्रोमेटिक कणों हेतु।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_4",
                            titleEn = "4. Enrichment Media (Always LIQUID — Clinical Stool Isolation)",
                            titleHi = "4. एनरिचमेंट मीडिया (सदैव तरल — मल से रोगजनक संवर्धन)",
                            notesEn = "• GOLDEN EXAM RULE: Enrichment Media are ALWAYS LIQUID BROTHS (unlike Enriched media which are solid). They contain inhibitory chemicals that suppress normal commensal flora (like E. coli in stool) while allowing target pathogens to multiply selectively before subculturing onto solid media.\n• Key Enrichment Broths:\n  1) Selenite-F Broth (Sodium selenite): Inhibits E. coli/coliforms and enriches Salmonella & Shigella from stool samples (subculture after 6–12 hr).\n  2) Tetrathionate Broth: Enriches Salmonella (especially S. Typhi & S. Paratyphi) while inhibiting coliforms.\n  3) Alkaline Peptone Water (APW — pH 8.6): High alkaline pH inhibits most gut flora and rapidly enriches Vibrio cholerae (subculture within 4–6 hr onto TCBS).\n  4) Gram-Negative (GN) Broth: Enriches Shigella & Salmonella.",
                            notesHi = "• सुनहरा परीक्षा नियम: एनरिचमेंट मीडिया सदैव तरल (LIQUID) होते हैं (जबकि एनरिच्ड ठोस होते हैं)। इनमें मौजूद अवरोधक रसायन मल के सामान्य जीवाणुओं (E. coli) को रोककर रोगजनक जीवाणु की संख्या बढ़ाते हैं।\n• प्रमुख एनरिचमेंट ब्रॉथ:\n  1) सेलेनाइट-F ब्रॉथ: मल से Salmonella एवं Shigella का संवर्धन।\n  2) टेट्राथायोनेट ब्रॉथ: Salmonella (विशेषकर S. Typhi) हेतु।\n  3) एल्कलाइन पेप्टोन वाटर (APW — pH 8.6): क्षारीय pH के कारण Vibrio cholerae का तीव्र संवर्धन (4–6 घंटे में TCBS पर सबकल्चर)।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_5",
                            titleEn = "5. Selective Media (Always SOLID — Pathogen-Specific Isolation)",
                            titleHi = "5. सेलेक्टिव मीडिया (सदैव ठोस — विशिष्ट रोगजनक पृथक्करण)",
                            notesEn = "• Selective Media are ALWAYS SOLID and contain selective inhibitory substances (dyes, salts, bile, antibiotics, high/low pH) to isolate a specific pathogen:\n  1) TCBS Agar (Thiosulfate-Citrate-Bile Salts-Sucrose, pH 8.6, Green): Selective for Vibrio. Sucrose-fermenting Vibrio cholerae -> YELLOW colonies; non-sucrose-fermenting V. parahaemolyticus -> GREEN colonies.\n  2) Lowenstein-Jensen (LJ) Medium (Coagulated whole egg + asparagine + glycerol + Malachite Green): Selective for Mycobacterium tuberculosis (rough, tough, buff colonies in 2–6 weeks). Malachite green inhibits contaminants. Sterilized by INSPISSATION (80–85°C × 30 min × 3 days) — NEVER autoclaved!\n  3) Mannitol Salt Agar (MSA — 7.5% NaCl + Mannitol + Phenol Red): High salt selects Staphylococci; Staphylococcus aureus ferments mannitol -> YELLOW colonies (S. epidermidis -> pink/red).\n  4) DCA (Deoxycholate Citrate Agar) & XLD (Xylose Lysine Deoxycholate): Selective for Salmonella (red/pale colonies with BLACK H2S center) & Shigella (red/pale without H2S).\n  5) Thayer-Martin Medium (Chocolate agar + VCN antibiotics: Vancomycin [kills Gram+], Colistin [kills Gram- rods], Nystatin [kills fungi]): Selective for Neisseria gonorrhoeae & N. meningitidis.\n  6) Wilson & Blair Bismuth Sulfite Agar: Selective for Salmonella Typhi -> Jet-black colonies with metallic sheen.\n  7) Potassium Tellurite Blood Agar (McLeod's): Selective for Corynebacterium diphtheriae -> Gray-black colonies (Gravis, Intermedius, Mitis).\n  8) Sabouraud Dextrose Agar (SDA — Acidic pH 5.6, high 4% dextrose + chloramphenicol/gentamicin): Selective for Fungi (Candida, Dermatophytes, Aspergillus).",
                            notesHi = "• सेलेक्टिव मीडिया सदैव ठोस (SOLID) होते हैं और इनमें रंजक, लवण, एंटीबायोटिक या विशेष pH मिलाकर वांछित जीवाणु को पृथक किया जाता है:\n  1) TCBS अगर (pH 8.6, हरा): Vibrio cholerae -> पीली कॉलोनी (सुक्रोज किण्वक); V. parahaemolyticus -> हरी कॉलोनी।\n  2) लोवेनस्टीन-जेन्सन (LJ) मीडिया (अंडा + मैलाकाइट ग्रीन): M. tuberculosis (2–6 सप्ताह में रफ-टफ-बफ कॉलोनी)। इसे केवल इंस्पिसेशन (80–85°C × 3 दिन) से विसंक्रमित करते हैं।\n  3) मैनिटॉल साल्ट अगर (MSA — 7.5% NaCl): S. aureus -> पीली कॉलोनी।\n  4) DCA एवं XLD अगर: Salmonella (काले H2S केंद्र सहित) व Shigella हेतु।\n  5) थेयर-मार्टिन मीडिया (चॉकलेट अगर + VCN: वैंकोमाइसिन, कोलिस्टिन, निस्टैटिन): Neisseria gonorrhoeae/meningitidis हेतु।\n  6) विल्सन-ब्लेयर अगर: S. Typhi (चमकदार जेट-ब्लैक कॉलोनी)।\n  7) पोटैशियम टेल्यूराइट ब्लड अगर: C. diphtheriae (काली-धूसर कॉलोनी)।\n  8) सैबुरॉड डेक्सट्रोज अगर (SDA — अम्लीय pH 5.6): कवक (Fungi) हेतु।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_6",
                            titleEn = "6. Differential / Indicator Media (MacConkey & CLED Agar)",
                            titleHi = "6. डिफरेंशियल / इंडिकेटर मीडिया (मैककॉन्की एवं CLED अगर)",
                            notesEn = "• Differential Media contain a carbohydrate + pH indicator so different bacteria produce distinct colony colors on the same plate:\n• 1) MacConkey Agar (Both Selective & Differential):\n  – Ingredients: Peptone, Lactose, Bile salts (0.5%) + Crystal Violet (inhibit Gram-positive bacteria), Neutral Red indicator.\n  – Lactose Fermenters (LF) produce acid -> pH drops -> PINK/RED colonies: E. coli (flat pink), Klebsiella (mucoid pink), Enterobacter, Citrobacter.\n  – Non-Lactose Fermenters (NLF) -> PALE / COLORLESS colonies: Salmonella, Shigella, Proteus, Pseudomonas, Vibrio, Yersinia.\n  – Late Lactose Fermenter (LLF): Shigella sonnei.\n• 2) CLED Agar (Cystine-Lactose-Electrolyte-Deficient) — GOLD STANDARD FOR URINE CULTURE:\n  – Indicator: Bromothymol Blue (greenish-blue plate).\n  – Lactose Fermenters (E. coli, Klebsiella) -> YELLOW colonies.\n  – Non-Lactose Fermenters (Proteus, Pseudomonas, Salmonella) -> BLUE / TRANSLUCENT colonies.\n  – Key Advantage: Supports both Gram+ (Staph, Enterococcus) & Gram- urinary pathogens, AND lack of electrolytes completely PREVENTS SWARMING of Proteus species, allowing accurate colony counting (CFU/mL) for UTI diagnosis!",
                            notesHi = "• डिफरेंशियल मीडिया में शर्करा और pH इंडिकेटर के कारण अलग-अलग जीवाणु भिन्न रंग की कॉलोनी बनाते हैं:\n• 1) मैककॉन्की अगर (सेलेक्टिव + डिफरेंशियल):\n  – घटक: लैक्टोज, बाइल सॉल्ट + क्रिस्टल वायलेट (ग्राम+ को रोकते हैं) तथा न्यूट्रल रेड इंडिकेटर।\n  – लैक्टोज किण्वक (LF) -> गुलाबी/लाल कॉलोनी (E. coli, Klebsiella)।\n  – नॉन-लैक्टोज किण्वक (NLF) -> फीकी/रंगहीन कॉलोनी (Salmonella, Shigella, Proteus, Pseudomonas)।\n• 2) CLED अगर (सिस्टीन-लैक्टोज-इलेक्ट्रोलाइट-डेफिशिएंट) — मूत्र कल्चर का गोल्ड स्टैंडर्ड:\n  – इंडिकेटर: ब्रोमोथाइमोल ब्लू | LF -> पीली कॉलोनी, NLF -> नीली कॉलोनी।\n  – मुख्य लाभ: इलेक्ट्रोलाइट की कमी के कारण Proteus की स्वार्मिंग रुकती है और ग्राम+ व ग्राम- दोनों मूत्र रोगजनक उगते हैं, जिससे सटीक कॉलोनी काउंट (CFU/mL) संभव होता है।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_7",
                            titleEn = "7. Transport Media (Specimen Preservation During Transit)",
                            titleHi = "7. ट्रांसपोर्ट मीडिया (परिवहन के दौरान नमूना संरक्षण)",
                            notesEn = "• Purpose: Non-nutritive, buffered semi-solid media designed to keep delicate pathogens viable during transport to the lab without allowing overgrowth of commensals or drying.\n• Essential Transport Media Chart:\n  1) Stuart's Transport Medium (Sodium thioglycollate + methylene blue): Neisseria gonorrhoeae, throat/wound swabs.\n  2) Amies Transport Medium (Stuart's + Activated Charcoal to neutralize toxic fatty acids): Neisseria, Bordetella, general clinical swabs.\n  3) Cary-Blair Medium (High pH 8.4) & Venkatraman-Ramakrishnan (VR) Medium (Crude sea salt + peptone, pH 8.6–8.8): Vibrio cholerae & enteric stool pathogens.\n  4) Buffered Glycerol Saline (BGS): Salmonella & Shigella (bacillary dysentery) — NOT suitable for Vibrio.\n  5) Pike's Medium (Blood broth + crystal violet + sodium azide): Streptococcus pyogenes from throat swabs.\n  6) Viral Transport Medium (VTM — Hank's BSS + protein/BSA + antibiotics/antifungals + phenol red, stored at 2–8°C): Influenza, SARS-CoV-2 & respiratory viruses.",
                            notesHi = "• उद्देश्य: गैर-पोषक, बफर्ड अर्ध-ठोस माध्यम जो प्रयोगशाला पहुंचने तक नाजुक रोगजनकों को जीवित रखते हैं और सामान्य जीवाणुओं की अतिरिक्त वृद्धि रोकते हैं।\n• प्रमुख ट्रांसपोर्ट मीडिया:\n  1) स्टुअर्ट एवं एमीज (चारकोल युक्त): Neisseria gonorrhoeae एवं सामान्य स्वैब।\n  2) कैरी-ब्लेयर (pH 8.4) एवं वेंकटरमन-रामकृष्णन (VR, pH 8.6–8.8): Vibrio cholerae (हैजा)।\n  3) बफर्ड ग्लिसरॉल सलाइन (BGS): Salmonella एवं Shigella (विब्रियो हेतु अनुपयुक्त)।\n  4) पाइक मीडिया: गले के स्वैब से Streptococcus pyogenes।\n  5) वायरल ट्रांसपोर्ट मीडियम (VTM — 2–8°C): इन्फ्लुएंजा, SARS-CoV-2 आदि वायरस हेतु।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_8",
                            titleEn = "8. Anaerobic Media (RCM, Thioglycollate) & Special Media (MHA, TSI, Castaneda)",
                            titleHi = "8. एनएरोबिक मीडिया (RCM, थायोग्लाइकोलेट) एवं विशेष मीडिया (MHA, TSI)",
                            notesEn = "• Anaerobic Media:\n  1) Robertson's Cooked Meat (RCM) Broth (Minced bullock heart meat + nutrient broth + liquid paraffin layer): Unsaturated fatty acids & glutathione (-SH groups) absorb O2 to maintain strict anaerobiosis.\n     • Saccharolytic Anaerobes (e.g., Clostridium perfringens) -> Meat turns PINK with gas (acidic).\n     • Proteolytic Anaerobes (e.g., Clostridium tetani, C. botulinum) -> Meat turns BLACK, digested with foul odor.\n  2) Thioglycollate Broth (Sodium thioglycollate reduces O2 + 0.05% agar + Resazurin indicator): Top oxygenated zone turns PINK; strict anaerobes grow at bottom, facultative anaerobes throughout.\n• Special Diagnostic Media:\n  3) Mueller-Hinton Agar (MHA): Standard medium for Kirby-Bauer Antibiotic Sensitivity Testing (AST) — Agar depth MUST be 4 mm, pH 7.2–7.4, low thymidine/thymine (for sulfonamides), standardized with 0.5 McFarland turbidity (1.5 × 10⁸ CFU/mL).\n  4) Triple Sugar Iron (TSI) Agar: Slant + Butt containing 10 parts Lactose : 10 parts Sucrose : 1 part Glucose (0.1%) + Ferrous sulfate (H2S blackening) + Phenol Red indicator.\n     • E. coli / Klebsiella = A/A + Gas, No H2S | Salmonella = K/A + H2S | Shigella = K/A, No Gas/H2S | Pseudomonas = K/K.\n  5) Castaneda Biphasic Medium (Liquid broth + solid slant in one bottle): Minimizes subculture contamination in Brucella blood culture.\n  6) Non-Cultivable Bacteria (Cannot grow on artificial cell-free culture media): Mycobacterium leprae (footpad of mice / 9-banded armadillo), Treponema pallidum (rabbit testis), Rickettsia & Chlamydia (obligate intracellular).",
                            notesHi = "• एनएरोबिक मीडिया:\n  1) रॉबर्टसन कुक्ड मीट (RCM) ब्रॉथ: असंतृप्त वसा अम्ल व ग्लूटाथायोन O2 सोखकर अवायवीय स्थिति बनाते हैं।\n     • सैकेरोलिटिक (C. perfringens) -> मांस गुलाबी (PINK) + गैस।\n     • प्रोटियोलिटिक (C. tetani, C. botulinum) -> मांस काला (BLACK) + दुर्गंध।\n  2) थायोग्लाइकोलेट ब्रॉथ: रेसज़ुरिन इंडिकेटर ऊपरी ऑक्सीजन परत को गुलाबी दिखाता है।\n• विशेष नैदानिक मीडिया:\n  3) म्यूलर-हिंटन अगर (MHA): कर्बी-बॉयर AST हेतु मानक (मोटाई 4 mm, pH 7.2–7.4, 0.5 मैकफारलैंड)।\n  4) ट्रिपल शुगर आयरन (TSI): लैक्टोज 10 : सुक्रोज 10 : ग्लूकोज 1 + फिनोल रेड + फेरस सल्फेट (H2S काला रंग)।\n  5) कास्टानेडा बाइफेजिक मीडिया: Brucella ब्लड कल्चर हेतु (एक ही बोतल में ठोस व तरल)।\n  6) अपाच्य/असंवर्धनीय जीवाणु (कृत्रिम मीडिया पर नहीं उगते): M. leprae (चूहे का फुटपैड/आर्माडिलो) एवं Treponema pallidum।"
                        ),
                        SyllabusSubtopic(
                            id = "micro_media_sub_9",
                            titleEn = "9. High-Yield Exam Points — 15 Golden One-Liners (MP Group 5 / AIIMS CRE / RRB / ESIC)",
                            titleHi = "9. हाई-यील्ड परीक्षा बिंदु — 15 गोल्डन वन-लाइनर्स (MP Group 5 / AIIMS / RRB / ESIC)",
                            notesEn = "1) Enrichment vs Enriched: Enrichment is ALWAYS LIQUID (Selenite-F, APW); Enriched is SOLID (Blood/Chocolate agar).\n2) Agar-Agar: Red marine algae (Gelidium); nutritionally inert; 1.5–2% solid, 0.2–0.5% semi-solid, 6% anti-swarming; melts 98°C, solidifies 42°C.\n3) Best Urine Culture Medium: CLED Agar (lacks electrolytes -> stops Proteus swarming; Yellow LF, Blue NLF).\n4) Antibiotic Sensitivity (Kirby-Bauer AST): Mueller-Hinton Agar (4 mm depth, pH 7.2–7.4, 0.5 McFarland).\n5) Satellitism: H. influenzae grows around S. aureus on Blood agar (Factor V supplied); Chocolate agar directly provides X (Hemin) & V (NAD).\n6) Vibrio cholerae Triad: Transport = Cary-Blair / VR; Enrichment = Alkaline Peptone Water (pH 8.6); Selective = TCBS (Yellow colonies).\n7) LJ Medium (M. tuberculosis): Malachite green inhibits contaminants; sterilized ONLY by Inspissation (80–85°C × 3 days).\n8) RCM Broth Colors: Pink = Saccharolytic (C. perfringens); Black = Proteolytic (C. tetani).\n9) Thayer-Martin VCN Antibiotics: Vancomycin (Gram+) + Colistin (Gram-) + Nystatin (Fungi) -> Neisseria gonorrhoeae.\n10) Fungal Selective Medium: Sabouraud Dextrose Agar (SDA) — Acidic pH 5.6 + 4% dextrose.\n11) TSI Sugar Ratio & Indicator: 10 Lactose : 10 Sucrose : 1 Glucose with Phenol Red indicator.\n12) MacConkey Indicator & Inhibitor: Neutral Red indicator; Bile salts + Crystal violet inhibit Gram-positive cocci.\n13) S. aureus Selective Medium: Mannitol Salt Agar (7.5% NaCl -> Yellow colonies).\n14) S. Typhi Jet-Black Metallic Sheen: Wilson & Blair Bismuth Sulfite Agar; Biphasic Brucella = Castaneda medium.\n15) Non-Cultivable on Artificial Media: Mycobacterium leprae & Treponema pallidum (NEVER grow on agar plates).",
                            notesHi = "1) एनरिचमेंट सदैव तरल (सेलेनाइट-F, APW) तथा एनरिच्ड ठोस (ब्लड/चॉकलेट अगर) होता है।\n2) अगर-अगर लाल शैवाल (Gelidium) से मिलता है — निष्क्रिय, 1.5–2% ठोस, 0.2–0.5% अर्ध-ठोस, 98°C पर पिघलता व 42°C पर जमता है।\n3) मूत्र कल्चर का सर्वश्रेष्ठ माध्यम: CLED अगर (प्रोटियस स्वार्मिंग रोकता है; LF पीला, NLF नीला)।\n4) कर्बी-बॉयर AST हेतु: म्यूलर-हिंटन अगर (4 mm मोटाई, 0.5 मैकफारलैंड)।\n5) सैटेलाइटिज़्म: H. influenzae को X (हीमिन) व V (NAD) फैक्टर चाहिए — चॉकलेट अगर सर्वोत्तम।\n6) Vibrio cholerae त्रयी: ट्रांसपोर्ट = कैरी-ब्लेयर/VR; एनरिचमेंट = APW (pH 8.6); सेलेक्टिव = TCBS (पीली कॉलोनी)।\n7) LJ मीडिया (TB): मैलाकाइट ग्रीन युक्त, केवल इंस्पिसेशन (80–85°C × 3 दिन) द्वारा विसंक्रमित।\n8) RCM ब्रॉथ: गुलाबी = सैकेरोलिटिक (C. perfringens); काला = प्रोटियोलिटिक (C. tetani)।\n9) थेयर-मार्टिन (Neisseria): VCN एंटीबायोटिक्स (वैंकोमाइसिन, कोलिस्टिन, निस्टैटिन)।\n10) कवक हेतु: SDA अगर (अम्लीय pH 5.6)।\n11) TSI शर्करा अनुपात: 10 लैक्टोज : 10 सुक्रोज : 1 ग्लूकोज (फिनोल रेड)।\n12) मैककॉन्की: न्यूट्रल रेड इंडिकेटर, बाइल सॉल्ट ग्राम+ को रोकते हैं।\n13) S. aureus सेलेक्टिव: MSA (7.5% NaCl — पीली कॉलोनी)।\n14) S. Typhi चमकदार काला: विल्सन-ब्लेयर अगर; Brucella बाइफेजिक: कास्टानेडा मीडिया।\n15) कृत्रिम मीडिया पर न उगने वाले जीवाणु: M. leprae एवं Treponema pallidum।"
                        )
                    )
                )
            ),
            normalRanges = listOf(
                ReferenceRangeRow("Autoclave (Standard)", "121°C, 15 psi, 15 min", "Routine media, linen, rubber, BMW (Bio-indicator: G. stearothermophilus)"),
                ReferenceRangeRow("Autoclave (Flash / Prions)", "134°C, 30 psi, 3–5 min (18 min Prions)", "Unwrapped instruments; 18 min + 1N NaOH for Prion inactivation"),
                ReferenceRangeRow("Hot Air Oven (Dry Heat)", "160°C for 2 hr / 170°C 1 hr / 180°C 30 min", "Glassware, forceps, oils, powders (Bio-indicator: B. atrophaeus)"),
                ReferenceRangeRow("Pasteurization (Milk)", "Holder: 63°C × 30 min | Flash: 72°C × 15–20 sec", "Verified by Phosphatase test (alkaline phosphatase destroyed)"),
                ReferenceRangeRow("Inspissation & Tyndallization", "80–85°C × 30 min × 3d | 100°C × 20 min × 3d", "Inspissation: LJ & Loeffler; Tyndallization: Sugar & Gelatin media"),
                ReferenceRangeRow("Membrane & HEPA Filters", "Membrane: 0.22 µm | HEPA: 0.3 µm (99.97%)", "Heat-labile serum/antibiotics & Biosafety Cabinet air"),
                ReferenceRangeRow("Gamma Radiation & UV", "Gamma Co-60: 25 kGy | UV: 254–260 nm", "Cold sterilization of disposables (B. pumilus) vs OT surface UV"),
                ReferenceRangeRow("2% Glutaraldehyde & NaOCl", "Cidex: 20 min HLD / 10 hr Sterile | NaOCl: 1%", "Flexible endoscopes vs HIV/HBV blood spills"),
                ReferenceRangeRow("Agar-Agar Concentration", "Solid: 1.5–2% | Semi-solid: 0.2–0.5% | 6% Anti-swarm", "Source: Gelidium red algae; Melts 98°C, Solidifies 42°C (Inert)"),
                ReferenceRangeRow("Mueller-Hinton Agar (AST)", "Depth: 4 mm | pH: 7.2–7.4 | 0.5 McFarland", "Kirby-Bauer disc diffusion (0.5 McFarland = 1.5 × 10⁸ CFU/mL)"),
                ReferenceRangeRow("Media Selective pH Extremes", "SDA (Fungi): pH 5.6 | APW & TCBS (Vibrio): pH 8.6", "Acidic pH suppresses bacteria on SDA; Alkaline pH selects Vibrio"),
                ReferenceRangeRow("TSI Agar Sugar Ratio", "Lactose 10 : Sucrose 10 : Glucose 1 (0.1%)", "Indicator: Phenol Red; H2S detector: Ferrous sulfate (black butt)")
            ),
            tableHeaders = listOf("Method / Medium", "Specs / Key Ingredients", "Type / Mechanism", "Main Uses / Target Organism", "Indicator / Colony Color"),
            tableRows = listOf(
                ComparisonTableRow(listOf("Autoclave (Moist Heat)", "121°C, 15 psi, 15 min", "Protein coagulation", "Culture media, linen, rubber, BMW", "G. stearothermophilus")),
                ComparisonTableRow(listOf("Hot Air Oven (Dry Heat)", "160°C for 2 hr (180°C 30 min)", "Denaturation & oxidation", "Glassware, forceps, oils, powders", "Bacillus atrophaeus")),
                ComparisonTableRow(listOf("Inspissation", "80–85°C, 30 min × 3 days", "Egg/serum coagulation", "LJ medium, Loeffler serum slope", "Temperature control")),
                ComparisonTableRow(listOf("Tyndallization", "100°C, 20 min × 3 days", "Intermittent steaming", "Sugar media, gelatin", "Sterility incubation")),
                ComparisonTableRow(listOf("Membrane Filtration", "0.22 µm pore size", "Mechanical sieving", "Serum, antibiotics, urea, vaccines", "Brevundimonas diminuta")),
                ComparisonTableRow(listOf("Gamma Radiation (Co-60)", "25 kGy (Cold sterilization)", "DNA double-strand breaks", "Disposable syringes, catheters, gloves", "Bacillus pumilus")),
                ComparisonTableRow(listOf("Ethylene Oxide (EtO)", "37–55°C, 40–80% RH", "DNA/protein alkylation", "Heart-lung machines, implants, plastics", "Bacillus atrophaeus")),
                ComparisonTableRow(listOf("H2O2 Plasma (STERRAD)", "45–50°C, 45–75 min", "Free-radical oxidation", "Heat-sensitive surgical/endoscopic tools", "G. stearothermophilus")),
                ComparisonTableRow(listOf("2% Glutaraldehyde", "20 min HLD / 10 hr Sterile", "Protein cross-linking", "Flexible endoscopes, cystoscopes", "2% test strip")),
                ComparisonTableRow(listOf("Spaulding: Critical", "Enters sterile tissue/blood", "Highest infection risk", "Surgical tools, needles, implants", "Sterilization (Autoclave/EtO)")),
                ComparisonTableRow(listOf("Spaulding: Semi-Critical", "Mucous membranes", "Moderate-high risk", "Endoscopes, ET tubes, laryngoscopes", "HLD (2% Glutaraldehyde/OPA)")),
                ComparisonTableRow(listOf("Spaulding: Non-Critical", "Intact skin only", "Low risk", "BP cuff, stethoscope, ECG leads", "70% Alcohol / Hypochlorite")),
                ComparisonTableRow(listOf("Blood Agar", "Nutrient agar + 5% sheep blood", "Enriched + Differential", "Streptococci, Staphylococci, fastidious", "α Green | β Clear | γ None")),
                ComparisonTableRow(listOf("Chocolate Agar", "Heated Blood (75–80°C) X & V", "Enriched (Solid)", "H. influenzae, Neisseria species", "Translucent / Satellitism")),
                ComparisonTableRow(listOf("MacConkey Agar", "Lactose + Bile salts + CV", "Selective + Differential", "Enterobacteriaceae (Gram- rods)", "Neutral Red: Pink LF / Pale NLF")),
                ComparisonTableRow(listOf("CLED Agar", "Cystine + Lactose, No NaCl", "Differential (Urine)", "Routine Urine Culture (stops Proteus)", "Bromothymol Blue: Yellow LF / Blue NLF")),
                ComparisonTableRow(listOf("Selenite-F / APW", "Na selenite / Peptone pH 8.6", "Enrichment (LIQUID)", "Salmonella/Shigella (SF) | Vibrio (APW)", "Subculture to solid plate")),
                ComparisonTableRow(listOf("TCBS Agar", "Thiosulfate-Citrate-Bile-Sucrose", "Selective (pH 8.6)", "Vibrio cholerae & V. parahaemolyticus", "Yellow (V. cholerae) / Green (V. para)")),
                ComparisonTableRow(listOf("Lowenstein-Jensen (LJ)", "Egg + Glycerol + Malachite green", "Selective (Inspissated)", "Mycobacterium tuberculosis (2–6 wks)", "Rough, tough, buff colonies")),
                ComparisonTableRow(listOf("Mannitol Salt (MSA)", "7.5% NaCl + Mannitol", "Selective + Differential", "Staphylococcus aureus", "Phenol Red: Yellow (S. aureus)")),
                ComparisonTableRow(listOf("Thayer-Martin Agar", "Chocolate + VCN antibiotics", "Selective (Solid)", "Neisseria gonorrhoeae & meningitidis", "Gray translucent oxidase+")),
                ComparisonTableRow(listOf("Wilson-Blair / K-Tellurite", "Bismuth sulfite / Tellurite", "Selective (Solid)", "S. Typhi / C. diphtheriae", "Jet-black sheen / Gray-black")),
                ComparisonTableRow(listOf("RCM Anaerobic Broth", "Cooked heart meat + paraffin", "Anaerobic (Liquid)", "Clostridium perfringens & C. tetani", "Pink (Saccharolytic) / Black (Proteolytic)")),
                ComparisonTableRow(listOf("Transport Media", "Cary-Blair, VR, Amies, BGS, VTM", "Non-nutritive buffer", "Vibrio, Neisseria, Salmonella, Viruses", "Preserves viability without overgrowth")),
                ComparisonTableRow(listOf("SDA & Mueller-Hinton", "SDA pH 5.6 | MHA 4 mm depth", "Selective Fungi | AST", "Candida/Dermatophytes | Kirby-Bauer", "Creamy/mold | Zone diameter (mm)"))
            ),
            flowchartSteps = listOf(
                "Identify Item Risk (Spaulding: Critical / Semi-Critical / Non-Critical)",
                "Heat-Stable Moisture-Tolerant -> Autoclave (121°C, 15 psi, 15 min)",
                "Heat-Stable Anhydrous/Glass/Oils -> Hot Air Oven (160°C, 2 hr)",
                "Heat-Sensitive Liquids -> 0.22 µm Membrane Filtration",
                "Heat-Sensitive Endoscopes / Disposables -> 2% Glutaraldehyde (Cidex) / EtO / Gamma Co-60",
                "Verify Efficacy -> Physical + Chemical (Bowie-Dick) + Biological Indicator (Spores)"
            ),
            highYieldPointsEn = listOf(
                "Resistance Order (Highest -> Lowest): Prions > Bacterial Spores > Coccidia > Mycobacteria > Non-enveloped viruses > Fungi > Vegetative bacteria > Enveloped viruses (HIV/HBV).",
                "Biological indicators are the MOST reliable sterility check: Autoclave & Plasma = Geobacillus stearothermophilus; Hot Air Oven & EtO = Bacillus atrophaeus; Gamma = Bacillus pumilus.",
                "Bowie-Dick test checks air removal / vacuum efficiency in pre-vacuum autoclaves (does NOT directly prove sterility).",
                "70% alcohol is more effective than 100% alcohol because water is essential for protein denaturation (100% dehydrates outer wall).",
                "Cold Sterilization = Ionizing Gamma radiation (Cobalt-60, 25 kGy) — best for pre-packed disposable plastic syringes, catheters & gloves.",
                "Flexible endoscopes (Semi-critical) are best processed with 2% Glutaraldehyde (Cidex: 20 min HLD / 10 hr sterile), 0.55% OPA, or Peracetic acid.",
                "Freshly prepared 1% Sodium Hypochlorite is the disinfectant of choice for HIV/HBV blood spills (contact time 10–20 min).",
                "Prion decontamination requires 134°C autoclaving for 18 minutes or 1N NaOH for 1 hour followed by autoclaving.",
                "Enrichment Media are ALWAYS LIQUID (Selenite-F, Tetrathionate, APW pH 8.6), whereas Enriched Media are SOLID (Blood, Chocolate, Loeffler).",
                "Agar-Agar (from Gelidium red algae) is nutritionally inert: 1.5–2% solid, 0.2–0.5% semi-solid, 6% anti-swarming; melts at 98°C and solidifies at 42°C.",
                "CLED Agar (Bromothymol Blue) is the best urine culture medium because electrolyte deficiency stops Proteus swarming (LF = Yellow, NLF = Blue).",
                "Vibrio cholerae triad: Cary-Blair/VR (Transport) -> Alkaline Peptone Water pH 8.6 (Enrichment) -> TCBS Agar (Yellow colonies).",
                "Robertson's Cooked Meat (RCM) Broth: Pink meat = Saccharolytic (C. perfringens); Black foul-smelling meat = Proteolytic (C. tetani).",
                "Mueller-Hinton Agar (4 mm depth, 0.5 McFarland) is used for Kirby-Bauer AST; SDA (pH 5.6) for Fungi; Thayer-Martin (VCN) for Neisseria.",
                "M. leprae and Treponema pallidum CANNOT be grown on artificial cell-free culture media. ZN decolorizer: 20% H2SO4 for M. tb, 5% for M. leprae."
            ),
            highYieldPointsHi = listOf(
                "प्रतिरोध क्रम: प्रायन > जीवाणु स्पोर > कॉक्सिडिया > माइकोबैक्टीरिया > नॉन-एनवेलप्ड वायरस > कवक > वेजिटेटिव जीवाणु > एनवेलप्ड वायरस (HIV/HBV)।",
                "बायोलॉजिकल इंडिकेटर: ऑटोक्लेव व प्लाज्मा = जियोबैसिलस स्टीयरोथर्मोफिलस; हॉट एयर ओवन व EtO = बैसिलस एट्रोफियस; गामा विकिरण = बैसिलस प्यूमिलस।",
                "बोवी-डिक टेस्ट प्री-वैक्यूम ऑटोक्लेव में हवा निकासी (वैक्यूम दक्षता) की जांच करता है।",
                "70% अल्कोहल 100% अल्कोहल से बेहतर है क्योंकि प्रोटीन विकृतीकरण के लिए जल आवश्यक है।",
                "कोल्ड स्टेरिलाइजेशन (गामा किरणें Co-60) डिस्पोजेबल प्लास्टिक सिरिंज व कैथेटर के लिए सर्वोत्तम है।",
                "रक्त रिसाव (HIV/HBV) हेतु ताजा 1% सोडियम हाइपोक्लोराइट और एंडोस्कोप हेतु 2% ग्लूटारैल्डिहाइड (साइडेक्स) उपयोग होता है।",
                "एनरिचमेंट मीडिया सदैव तरल (सेलेनाइट-F, APW) तथा एनरिच्ड मीडिया ठोस (ब्लड/चॉकलेट अगर) होते हैं।",
                "अगर-अगर लाल शैवाल (Gelidium) से प्राप्त निष्क्रिय पदार्थ है — 1.5–2% ठोस, 0.2–0.5% अर्ध-ठोस, 98°C पर पिघलता व 42°C पर जमता है।",
                "CLED अगर मूत्र कल्चर का गोल्ड स्टैंडर्ड है (प्रोटियस स्वार्मिंग रोकता है); TCBS में V. cholerae पीली कॉलोनी देता है।",
                "RCM ब्रॉथ में गुलाबी = सैकेरोलिटिक (C. perfringens) और काला = प्रोटियोलिटिक (C. tetani); M. leprae व T. pallidum कृत्रिम मीडिया पर नहीं उगते।"
            ),
            revisionNotesEn = listOf(
                "Autoclave = 121°C, 15 psi, 15 min (G. stearothermophilus) | Hot Air Oven = 160°C, 2 hr (B. atrophaeus).",
                "Inspissation = 80–85°C × 3 days (LJ medium, Loeffler) | Tyndallization = 100°C × 20 min × 3 days (Sugar/Gelatin).",
                "Membrane filter = 0.22 µm (B. diminuta) | HEPA = 0.3 µm (99.97%) | Pasteurization: 63°C/30 min or 72°C/15–20 sec.",
                "Agar-Agar (Gelidium): 1.5–2% solid, 0.2–0.5% semi-solid, melts 98°C, solidifies 42°C.",
                "Enrichment = Liquid (Selenite-F, APW pH 8.6) | Enriched = Solid (Blood α/β/γ, Chocolate X & V + Satellitism).",
                "MacConkey (Neutral Red: Pink LF / Pale NLF) | CLED (Bromothymol Blue: Yellow LF / Blue NLF, prevents Proteus swarming).",
                "TCBS (Yellow V. cholerae) | MSA 7.5% NaCl (Yellow S. aureus) | Thayer-Martin (VCN -> Neisseria) | SDA pH 5.6 (Fungi).",
                "RCM Anaerobic: Pink = C. perfringens, Black = C. tetani | MHA = 4 mm depth, 0.5 McFarland (AST) | TSI = 10:10:1."
            ),
            revisionNotesHi = listOf(
                "ऑटोक्लेव = 121°C, 15 psi, 15 मिनट | हॉट एयर ओवन = 160°C, 2 घंटे | इंस्पिसेशन = LJ मीडिया।",
                "अगर-अगर (Gelidium): 1.5–2% ठोस, 0.2–0.5% अर्ध-ठोस, 98°C पर पिघलना, 42°C पर जमना।",
                "एनरिचमेंट = तरल (सेलेनाइट-F, APW) | एनरिच्ड = ठोस (ब्लड/चॉकलेट अगर X व V फैक्टर)।",
                "मैककॉन्की (गुलाबी LF / फीका NLF) | CLED (पीला LF / नीला NLF — प्रोटियस स्वार्मिंग रोकता है)।",
                "TCBS = पीला V. cholerae | MSA 7.5% NaCl = पीला S. aureus | SDA pH 5.6 = कवक | RCM = गुलाबी (C. perf) / काला (C. tetani)।"
            ),
            chapterMcqs = listOf(
                chapterMcq(
                    id = "mcq_ster_bio_autoclave",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    qEn = "Which organism's spores are used as the biological indicator for Autoclave (steam sterilization) and H2O2 Gas Plasma?",
                    qHi = "ऑटोक्लेव (भाप विसंक्रमण) और H2O2 गैस प्लाज्मा के बायोलॉजिकल इंडिकेटर के रूप में किस जीवाणु के स्पोर उपयोग किए जाते हैं?",
                    optsEn = listOf("Geobacillus stearothermophilus", "Bacillus atrophaeus", "Bacillus pumilus", "Brevundimonas diminuta"),
                    optsHi = listOf("जियोबैसिलस स्टीयरोथर्मोफिलस", "बैसिलस एट्रोफियस", "बैसिलस प्यूमिलस", "ब्रेवुंडीमोनास डिमिनुटा"),
                    correctIndex = 0,
                    expEn = "Geobacillus stearothermophilus spores (incubated at 56°C) are the gold-standard biological indicator for moist heat Autoclave and H2O2 Plasma (STERRAD). B. atrophaeus is for Hot Air Oven & EtO; B. pumilus is for Gamma radiation.",
                    expHi = "जियोबैसिलस स्टीयरोथर्मोफिलस के स्पोर ऑटोक्लेव व H2O2 प्लाज्मा के लिए उपयोग होते हैं। B. एट्रोफियस हॉट एयर ओवन/EtO और B. प्यूमिलस गामा विकिरण के लिए होता है।"
                ),
                chapterMcq(
                    id = "mcq_ster_cold_gamma",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    qEn = "Pre-packed disposable plastic syringes and IV sets are commercially sterilized by which 'Cold Sterilization' method?",
                    qHi = "प्री-पैक्ड डिस्पोजेबल प्लास्टिक सिरिंज और IV सेट को किस 'कोल्ड स्टेरिलाइजेशन' विधि से विसंक्रमित किया जाता है?",
                    optsEn = listOf("Hot Air Oven at 160°C", "Ionizing Gamma Radiation (Cobalt-60)", "Tyndallization at 100°C", "UV Radiation at 254 nm"),
                    optsHi = listOf("हॉट एयर ओवन (160°C)", "आयनीकरण गामा विकिरण (कोबाल्ट-60)", "टिंडलाइजेशन (100°C)", "UV विकिरण (254 nm)"),
                    correctIndex = 1,
                    expEn = "Ionizing Gamma radiation from Cobalt-60 (25 kGy) penetrates sealed packaging without heating plastics and is known as Cold Sterilization. Biological indicator: Bacillus pumilus.",
                    expHi = "कोबाल्ट-60 से प्राप्त गामा विकिरण (25 kGy) को कोल्ड स्टेरिलाइजेशन कहते हैं, जो प्लास्टिक सिरिंज व कैथेटर के लिए सर्वोत्तम है।"
                ),
                chapterMcq(
                    id = "mcq_ster_bowie_dick",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    qEn = "What is the specific purpose of performing the Bowie-Dick test in a pre-vacuum Autoclave?",
                    qHi = "प्री-वैक्यूम ऑटोक्लेव में बोवी-डिक टेस्ट करने का विशिष्ट उद्देश्य क्या है?",
                    optsEn = listOf("To confirm absolute destruction of all bacterial spores", "To test efficiency of air removal / vacuum & steam penetration", "To test alkaline phosphatase in milk", "To measure phenol coefficient of a disinfectant"),
                    optsHi = listOf("सभी जीवाणु स्पोर के पूर्ण विनाश की पुष्टि करना", "हवा निकासी (वैक्यूम) व भाप प्रवेश की दक्षता जांचना", "दूध में फॉस्फेटेज जांचना", "रोगाणुनाशक का फिनोल गुणांक मापना"),
                    correctIndex = 1,
                    expEn = "The Bowie-Dick test is a chemical indicator test performed daily in pre-vacuum autoclaves to detect air leaks and verify complete air removal/steam penetration; it does NOT prove sterility on its own.",
                    expHi = "बोवी-डिक टेस्ट प्री-वैक्यूम ऑटोक्लेव में हवा निकासी और भाप प्रवेश की दक्षता जांचने का रासायनिक परीक्षण है।"
                ),
                chapterMcq(
                    id = "mcq_ster_alcohol_70",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    qEn = "Why is 70% ethyl alcohol a more effective antiseptic/disinfectant than 100% absolute alcohol?",
                    qHi = "70% एथिल अल्कोहल, 100% शुद्ध अल्कोहल की तुलना में अधिक प्रभावी क्यों होता है?",
                    optsEn = listOf("70% alcohol destroys bacterial spores rapidly", "Water in 70% alcohol enables penetration and complete protein denaturation", "100% alcohol cannot evaporate from skin", "70% alcohol acts by DNA double-strand breakage"),
                    optsHi = listOf("70% अल्कोहल स्पोर को तुरंत मारता है", "70% में उपस्थित जल कोशिका में प्रवेश व पूर्ण प्रोटीन विकृतीकरण में सहायक है", "100% अल्कोहल त्वचा से उड़ता नहीं", "70% अल्कोहल DNA को तोड़ता है"),
                    correctIndex = 1,
                    expEn = "Absolute (100%) alcohol rapidly dehydrates and coagulates the outer cell wall, preventing deeper entry. Water in 70% alcohol allows penetration and effective protein denaturation (note: alcohol is NOT sporicidal).",
                    expHi = "100% अल्कोहल बाहरी भित्ति को तुरंत सुखाकर अंदर प्रवेश रोक देता है, जबकि 70% अल्कोहल में जल प्रोटीन के पूर्ण विकृतीकरण में मदद करता है।"
                ),
                chapterMcq(
                    id = "mcq_ster_spaulding_endoscope",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    qEn = "Under Spaulding's classification, flexible fiber-optic endoscopes are categorized as Semi-Critical items. Which agent is most commonly used for their processing?",
                    qHi = "स्पाउल्डिंग वर्गीकरण में फ्लेक्सिबल एंडोस्कोप सेमी-क्रिटिकल श्रेणी में आते हैं। इनके लिए सर्वाधिक उपयोगी रासायनिक एजेंट कौन सा है?",
                    optsEn = listOf("Hot Air Oven at 160°C for 2 hr", "2% Glutaraldehyde (Cidex) — 20 min HLD / 10 hr Sterilization", "Boiling water for 10 minutes", "70% Isopropyl alcohol wipe only"),
                    optsHi = listOf("हॉट एयर ओवन (160°C, 2 घंटे)", "2% ग्लूटारैल्डिहाइड (साइडेक्स) — 20 मिनट HLD / 10 घंटे स्टेरिलाइजेशन", "10 मिनट उबलता पानी", "केवल 70% अल्कोहल वाइप"),
                    correctIndex = 1,
                    expEn = "Flexible endoscopes are heat-sensitive Semi-Critical items requiring High-Level Disinfection (2% Glutaraldehyde for 20 min, 0.55% OPA, or Peracetic acid); 10 hr immersion in 2% Glutaraldehyde achieves chemical sterilization.",
                    expHi = "फ्लेक्सिबल एंडोस्कोप ऊष्मा-संवेदनशील सेमी-क्रिटिकल उपकरण हैं जिन्हें 2% ग्लूटारैल्डिहाइड (साइडेक्स) से 20 मिनट में HLD या 10 घंटे में स्टेरिलाइज किया जाता है।"
                ),
                chapterMcq(
                    id = "mcq_ster_resistance_order",
                    subjectId = "medical_microbiology",
                    chapterId = "micro_sterilization_staining_media",
                    qEn = "Which infectious agent has the HIGHEST resistance to standard sterilization and disinfection methods?",
                    qHi = "मानक स्टेरिलाइजेशन और डिसइन्फेक्शन विधियों के प्रति सर्वाधिक प्रतिरोधी संक्रामक कारक कौन सा है?",
                    optsEn = listOf("Enveloped viruses (HIV, HBV)", "Mycobacterium tuberculosis", "Bacterial endospores", "Prions"),
                    optsHi = listOf("एनवेलप्ड वायरस (HIV, HBV)", "माइकोबैक्टीरियम ट्यूबरकुलोसिस", "जीवाणु एंडोस्पोर", "प्रायन (Prions)"),
                    correctIndex = 3,
                    expEn = "Order of resistance (highest to lowest): Prions > Bacterial Spores > Coccidia > Mycobacteria > Non-enveloped viruses > Fungi > Vegetative bacteria > Enveloped viruses. Prions require 134°C autoclaving for 18 min or 1N NaOH + autoclaving.",
                    expHi = "प्रायन सर्वाधिक प्रतिरोधी होते हैं (प्रायन > जीवाणु स्पोर > कॉक्सिडिया > माइकोबैक्टीरिया > नॉन-एनवेलप्ड वायरस > कवक > वेजिटेटिव जीवाणु > एनवेलप्ड वायरस)।"
                )
            )
        ),
        quickChapter(
            id = "micro_biochem_ast",
            subjectId = "medical_microbiology",
            unitName = "Unit 1: General Microbiology",
            order = 3,
            titleEn = "Biochemical Identification Tests & Antibiotic Sensitivity (AST)",
            titleHi = "बायोकेमिकल पहचान परीक्षण एवं एंटीबायोटिक संवेदनशीलता (AST)",
            summaryEn = "Catalase, Coagulase, Oxidase, IMViC (Indole, Methyl Red, Voges-Proskauer, Citrate), Urease, TSI (Triple Sugar Iron), Bile Solubility, Optochin/Bacitracin, and Kirby-Bauer Disc Diffusion on Mueller-Hinton Agar (0.5 McFarland).",
            summaryHi = "कैटालेज, कोगुलेज, ऑक्सीडेज, IMViC, यूरिएज, TSI तथा म्यूलर-हिंटन अगर पर कर्बी-बॉयर डिस्क डिफ्यूजन (0.5 मैकफारलैंड)।",
            principleEn = "Kirby-Bauer AST measures zone of inhibition on Mueller-Hinton Agar (depth 4 mm, pH 7.2-7.4) standardized with 0.5 McFarland turbidity (1.5 x 10^8 CFU/mL).",
            principleHi = "कर्बी-बॉयर टेस्ट में 0.5 मैकफारलैंड मानक के साथ म्यूलर-हिंटन अगर (4 mm मोटाई) पर अवरोध क्षेत्र (Zone of Inhibition) मापा जाता है।",
            procedureEn = "Perform Catalase (3% H2O2), Oxidase (1% TMPD), IMViC battery, and inoculate MHA lawn culture with antibiotic discs; incubate 16-18 hr at 35-37 C and measure zone diameter in mm (CLSI).",
            procedureHi = "कैटालेज, ऑक्सीडेज व IMViC करें। MHA पर लॉन कल्चर बना डिस्क रखकर 16-18 घंटे बाद mm में जोन मापें।",
            topicPairs = listOf(
                Triple("Core Biochemical Tests & IMViC", "प्रमुख बायोकेमिकल परीक्षण एवं IMViC", listOf("Catalase (+ Staph vs - Strep); Oxidase (+ Pseudomonas/Vibrio)" to "कैटालेज (+ स्टैफ बनाम - स्ट्रेप); ऑक्सीडेज", "E. coli IMViC (++--); Klebsiella (--++)" to "E. coli IMViC (++--); क्लेबसिएला (--++)")),
                Triple("Kirby-Bauer AST & MIC (E-Test)", "कर्बी-बॉयर AST एवं MIC (E-टेस्ट)", listOf("Mueller-Hinton Agar: 4 mm depth, 0.5 McFarland" to "म्यूलर-हिंटन अगर: 4 mm मोटाई, 0.5 मैकफारलैंड", "MRSA Detection: Cefoxitin 30 ug disc" to "MRSA पहचान: सेफोक्सिटिन 30 ug डिस्क"))
            ),
            headers = listOf("Organism", "Indole", "MR / VP / Citrate"),
            rows = listOf(
                ComparisonTableRow("E. coli", "Positive (Red ring)", "MR+ / VP- / Citrate-"),
                ComparisonTableRow("Klebsiella pneumoniae", "Negative", "MR- / VP+ / Citrate+"),
                ComparisonTableRow("Pseudomonas", "Oxidase Positive", "Non-fermenter, Blue-green Pyocyanin")
            ),
            hyEn = listOf("0.5 McFarland standard = 1.5 x 10^8 CFU/mL (BaCl2 + H2SO4).", "Cefoxitin 30 ug disc is the gold standard surrogate marker for MRSA (mecA gene).", "Kovac's reagent detects Indole (cherry-red ring)."),
            hyHi = listOf("0.5 मैकफारलैंड मानक 1.5 x 10^8 CFU/mL के बराबर होता है।", "MRSA की जांच के लिए सेफोक्सिटिन (30 ug) डिस्क उपयोग होती है।"),
            revEn = listOf("TSI: A/A + Gas = E. coli/Klebsiella; K/A + H2S = Salmonella/Proteus; K/K = Pseudomonas.", "Urease positive rapid: Proteus, Klebsiella, H. pylori."),
            revHi = listOf("तेज यूरिएज पॉजिटिव: प्रोटियस और H. पाइलोरी।")
        ),
        quickChapter(
            id = "micro_gram_pos_cocci",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 4,
            titleEn = "Gram-Positive Cocci (Staphylococcus, Streptococcus & Enterococcus)",
            titleHi = "ग्राम-पॉजिटिव कोकाई (स्टैफिलोकोकस, स्ट्रेप्टोकोकस एवं एंटरोकोकस)",
            summaryEn = "Staphylococcus aureus (grape-like clusters, Golden-yellow pigment, Catalase+, Coagulase+, Mannitol Salt Agar), S. epidermidis/saprophyticus (Novobiocin), S. pyogenes (Beta-hemolytic, Bacitracin sensitive, ASO), S. agalactiae (CAMP+), and S. pneumoniae (Alpha-hemolytic, Optochin sensitive, Bile soluble).",
            summaryHi = "स्टैफिलोकोकस ऑरियस (कैटालेज+, कोगुलेज+), स्ट्रेप्टोकोकस पायोजेन्स (बेसिट्रासिन संवेदनशील, ASO) एवं न्यूमोकोकस (ऑप्टोचिन संवेदनशील, बाइल सॉल्यूबल)।",
            principleEn = "Slide coagulase detects bound coagulase (clumping factor); Tube coagulase detects free coagulase using human/rabbit plasma (4 hr at 37 C).",
            principleHi = "स्लाइड कोगुलेज बाउंड कोगुलेज और ट्यूब कोगुलेज फ्री कोगुलेज का पता लगाता है।",
            procedureEn = "Differentiate Staph vs Strep with Catalase. Test Staph with Coagulase & Novobiocin; classify Strep by Blood Agar hemolysis, Bacitracin, CAMP, Optochin, and Bile solubility.",
            procedureHi = "कैटालेज से स्टैफ व स्ट्रेप अलग करें; कोगुलेज, हीमोलिसिस, बेसिट्रासिन व ऑप्टोचिन से उप-प्रजाति पहचानें।",
            topicPairs = listOf(
                Triple("Staphylococci & Coagulase", "स्टैफिलोकोकाई एवं कोगुलेज", listOf("S. aureus: Coagulase+, MSA yellow, Protein A" to "S. ऑरियस: कोगुलेज+, MSA पीला, प्रोटीन A", "S. saprophyticus: Novobiocin resistant (UTI)" to "S. सैप्रोफाइटिकस: नोवोबायोसिन प्रतिरोधी")),
                Triple("Streptococci & Pneumococcus", "स्ट्रेप्टोकोकाई एवं न्यूमोकोकस", listOf("S. pyogenes (Group A): Bacitracin S, PYR+" to "S. पायोजेन्स: बेसिट्रासिन संवेदनशील", "S. pneumoniae: Draughtsman colony, Optochin S, Quellung+" to "न्यूमोकोकस: ऑप्टोचिन संवेदनशील, बाइल सॉल्यूबल"))
            ),
            hyEn = listOf("S. aureus is Catalase+ and Coagulase+; S. pyogenes is Catalase- and Bacitracin sensitive.", "S. pneumoniae is Optochin sensitive and Bile soluble; Viridans Streptococci are Optochin resistant.", "Enterococcus grows in 6.5% NaCl and is Bile Esculin positive."),
            hyHi = listOf("स्टैफिलोकोकस ऑरियस कैटालेज व कोगुलेज पॉजिटिव होता है।", "न्यूमोकोकस ऑप्टोचिन संवेदनशील व बाइल सॉल्यूबल होता है।"),
            revEn = listOf("CAMP test positive = Group B Streptococcus (S. agalactiae).", "S. aureus food poisoning: Heat-stable enterotoxin (1-6 hr incubation)."),
            revHi = listOf("CAMP टेस्ट ग्रुप B स्ट्रेप्टोकोकस में पॉजिटिव होता है।")
        ),
        quickChapter(
            id = "micro_gram_neg_cocci_bacilli",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 5,
            titleEn = "Gram-Negative Cocci (Neisseria) & Enterobacteriaceae",
            titleHi = "ग्राम-निगेटिव कोकाई (नीसेरिया) एवं एंटरोबैक्टीरिएसी",
            summaryEn = "Neisseria gonorrhoeae (kidney-shaped diplococci, Glucose+ only, Thayer-Martin medium) vs N. meningitidis (Glucose+ & Maltose+), plus Enterobacteriaceae: E. coli, Klebsiella, Proteus (swarming, Weil-Felix), Shigella (non-motile), and Salmonella (Widal, Wilson-Blair).",
            summaryHi = "नीसेरिया गोनोरी व मेनिन्जाइटिडिस तथा एंटरोबैक्टीरिएसी परिवार: E. coli, क्लेबसिएला, प्रोटियस, शिगेला व साल्मोनेला।",
            principleEn = "Enterobacteriaceae are Gram-negative bacilli, Catalase+, Oxidase-, Glucose fermenters, Nitrate reducers. Lactose fermentation on MacConkey separates LF (E. coli/Klebsiella) from NLF (Salmonella/Shigella/Proteus).",
            principleHi = "एंटरोबैक्टीरिएसी ग्राम-निगेटिव, ऑक्सीडेज-निगेटिव व ग्लूकोज किण्वक होते हैं। मैककॉन्की पर लैक्टोज किण्वन से इन्हें अलग करते हैं।",
            procedureEn = "Culture Neisseria on Chocolate/Thayer-Martin agar in 5-10% CO2 (candle jar). Diagnose Typhoid using BASU timeline: Blood (Week 1), Agglutinins/Widal (Week 2), Stool (Week 3), Urine (Week 4).",
            procedureHi = "नीसेरिया को 5-10% CO2 में चॉकलेट अगर पर उगाएं। टाइफाइड में BASU नियम (सप्ताह 1: ब्लड कल्चर, सप्ताह 2: विडाल) अपनाएं।",
            topicPairs = listOf(
                Triple("Neisseria gonorrhoeae vs meningitidis", "नीसेरिया गोनोरी बनाम मेनिन्जाइटिडिस", listOf("Oxidase+, Thayer-Martin selective agar" to "ऑक्सीडेज+, थेयर-मार्टिन अगर", "Gonococcus = Glucose only; Meningococcus = Glucose + Maltose" to "गोनोकोकस = केवल ग्लूकोज; मेनिन्गोकोकस = ग्लूकोज + माल्टोज")),
                Triple("Enterobacteriaceae & Enteric Fever", "एंटरोबैक्टीरिएसी एवं एंटेरिक फीवर (टाइफाइड)", listOf("Salmonella Typhi: Motile, H2S+, Widal (TO/TH)" to "साल्मोनेला टाइफी: गतिशील, विडाल टेस्ट", "Shigella: Non-motile, Mannitol/DCA/XLD" to "शिगेला: अगतिशील, DCA/XLD अगर"))
            ),
            hyEn = listOf("Week 1 of Typhoid: Blood culture (Castaneda / BacT/ALERT) is gold standard; Widal turns positive in Week 2.", "Thayer-Martin medium contains Vancomycin, Colistin, Nystatin (VCN).", "Proteus shows swarming on Blood Agar and Dienes phenomenon."),
            hyHi = listOf("टाइफाइड के पहले सप्ताह में ब्लड कल्चर और दूसरे सप्ताह में विडाल टेस्ट उपयोगी है।", "प्रोटियस ब्लड अगर पर स्वार्मिंग गति दर्शाता है।"),
            revEn = listOf("S. Typhi produces jet-black colonies with metallic sheen on Wilson-Blair Bismuth Sulfite agar.", "E. coli is the most common cause of UTI."),
            revHi = listOf("UTI का सबसे सामान्य कारण E. coli है।")
        ),
        quickChapter(
            id = "micro_vibrio_pseudo_spirochetes",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 6,
            titleEn = "Vibrio, Pseudomonas, Haemophilus, Corynebacterium & Spirochetes",
            titleHi = "वाइब्रियो, स्यूडोमोनास, हीमोफिलस, डिप्थीरिया एवं स्पाइरोकीट्स",
            summaryEn = "Vibrio cholerae (comma-shaped, darting motility, Alkaline Peptone Water, TCBS), Pseudomonas aeruginosa (Pyocyanin, Oxidase+), Haemophilus influenzae (X & V factors, Satellitism), Corynebacterium diphtheriae (Albert stain metachromatic granules, Potassium Tellurite, Elek's gel test), Treponema pallidum (Dark ground, VDRL/RPR/TPHA), Leptospira.",
            summaryHi = "वाइब्रियो कॉलरी (TCBS, डार्टिंग मोटिलिटी), स्यूडोमोनास (पायोसायनिन), हीमोफिलस (X व V फैक्टर), डिप्थीरिया (अल्बर्ट स्टेन) एवं सिफलिस (ट्रेपोनिमा पैलिडम)।",
            principleEn = "H. influenzae requires Factor X (Hemin) and Factor V (NAD) — shows Satellitism around S. aureus on Blood Agar. T. pallidum cannot be cultured on artificial media; diagnosed by Dark Ground microscopy and serology.",
            principleHi = "हीमोफिलस इन्फ्लुएंजा को X व V दोनों कारक चाहिए (सैटेलाइटिज्म)। ट्रेपोनिमा पैलिडम की जांच डार्क ग्राउंड माइक्रोस्कोपी व VDRL/TPHA से होती है।",
            procedureEn = "Transport Vibrio in Venkatraman-Ramakrishnan (VR) or Cary-Blair medium, enrich in Alkaline Peptone Water (pH 8.6), plate on TCBS. Perform Albert stain for Corynebacterium Babes-Ernst granules.",
            procedureHi = "वाइब्रियो के लिए एल्कलाइन पेप्टोन वाटर व TCBS और डिप्थीरिया के लिए अल्बर्ट स्टेन व लोफ्लर सीरम स्लोप उपयोग करें।",
            topicPairs = listOf(
                Triple("Vibrio, Pseudomonas & Haemophilus", "वाइब्रियो, स्यूडोमोनास एवं हीमोफिलस", listOf("Vibrio: String test+, Oxidase+, TCBS yellow" to "वाइब्रियो: स्ट्रिंग टेस्ट+, TCBS पीला", "Haemophilus: Satellitism on Blood Agar (X & V)" to "हीमोफिलस: सैटेलाइटिज्म (X व V फैक्टर)")),
                Triple("Corynebacterium & Spirochetes", "कोरिनेबैक्टीरियम एवं स्पाइरोकीट्स", listOf("C. diphtheriae: Chinese letter, Albert stain, Elek's test" to "डिप्थीरिया: अल्बर्ट स्टेन, एलेक टेस्ट", "Treponema pallidum: VDRL/RPR (Non-treponemal) & TPHA/FTA-ABS" to "सिफलिस: VDRL/RPR तथा TPHA/FTA-ABS"))
            ),
            hyEn = listOf("C. diphtheriae shows green bacilli with bluish-black metachromatic (Babes-Ernst) granules on Albert stain.", "Elek's gel precipitation test detects Diphtheria toxin.", "VDRL/RPR are screening tests for Syphilis (monitor treatment); TPHA/FTA-ABS are specific confirmatory tests."),
            hyHi = listOf("अल्बर्ट स्टेन में डिप्थीरिया के हरे बैसिलाई पर नीले-काले मेटाक्रोमेटिक कण दिखते हैं।", "सिफलिस में VDRL स्क्रीनिंग टेस्ट और TPHA कन्फर्मेटरी टेस्ट है।"),
            revEn = listOf("Alkaline Peptone Water (pH 8.6) = Enrichment medium for Vibrio cholerae.", "Pseudomonas grows at 42 C and produces grape-like odor."),
            revHi = listOf("एल्कलाइन पेप्टोन वाटर वाइब्रियो के लिए एनरिचमेंट माध्यम है।")
        ),
        quickChapter(
            id = "micro_mycobacteria_anaerobes",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 7,
            titleEn = "Mycobacteria (TB & Leprosy), Bacillus & Clostridium (Anaerobes)",
            titleHi = "माइकोबैक्टीरिया (टीबी व कुष्ठ), बैसिलस एवं क्लॉस्ट्रिडियम (अवायवीय)",
            summaryEn = "Mycobacterium tuberculosis (ZN stain, Auramine-Rhodamine LED, LJ medium, MGIT 960, CBNAAT/GeneXpert, NTEP grading), M. leprae (Slit skin smear, 5% H2SO4, BI/MI), Bacillus anthracis (Medusa head, McFadyean), Clostridium tetani (drumstick spores), C. perfringens (Nagler reaction, Stormy clot), and Robertson Cooked Meat (RCM) broth.",
            summaryHi = "टीबी (ZN स्टेन, LJ, MGIT, CBNAAT/जीनएक्सपर्ट), कुष्ठ (5% H2SO4), एंथ्रेक्स एवं क्लॉस्ट्रिडियम (टेटनस, गैस गैंग्रीन व RCM ब्रॉथ)।",
            principleEn = "CBNAAT (GeneXpert MTB/RIF) uses real-time PCR to detect M. tuberculosis DNA and Rifampicin resistance (rpoB gene mutation) within 2 hours. Nagler reaction detects C. perfringens alpha-toxin (lecithinase).",
            principleHi = "CBNAAT (जीनएक्सपर्ट) 2 घंटे में टीबी और रिफाम्पिसिन प्रतिरोध (rpoB जीन) का पता लगाता है। नैगलर अभिक्रिया क्लॉस्ट्रिडियम परफ्रिन्जेन्स की पहचान करती है।",
            procedureEn = "Grade sputum ZN smear per NTEP (Scanty, 1+, 2+, 3+). Decontaminate sputum via Petroff's 4% NaOH or NALC-NaOH method before LJ/MGIT culture. Incubate anaerobes in McIntosh-Fildes jar or GasPak.",
            procedureHi = "NTEP के अनुसार बलगम ZN स्मीयर की ग्रेडिंग (1+, 2+, 3+) करें। अवायवीय कल्चर के लिए RCM ब्रॉथ व गैसपैक जार उपयोग करें।",
            topicPairs = listOf(
                Triple("M. tuberculosis & NTEP Diagnostics", "माइकोबैक्टीरियम ट्यूबरकुलोसिस एवं NTEP निदान", listOf("ZN Stain (20% H2SO4) & Auramine-O Fluorescence" to "ZN स्टेन (20% H2SO4) व ऑरामीन-O", "CBNAAT / Truenat (rpoB Rifampicin resistance), MGIT 960" to "CBNAAT / ट्रूनेट एवं MGIT 960 लिक्विड कल्चर")),
                Triple("Bacillus & Anaerobes (Clostridium)", "बैसिलस एवं क्लॉस्ट्रिडियम (अवायवीय)", listOf("B. anthracis: Bamboo stick, Medusa head, String of pearls" to "एंथ्रेक्स: बैम्बू स्टिक व मेडुसा हेड कॉलोनी", "C. tetani (Drumstick); C. perfringens (Nagler+, RCM pink)" to "C. टिटैनी (ड्रमस्टिक); C. परफ्रिन्जेन्स (नैगलर+)"))
            ),
            headers = listOf("NTEP ZN Grade", "AFB Count Observed", "Fields Examined"),
            rows = listOf(
                ComparisonTableRow("Scanty", "1 - 9 AFB per 100 oil immersion fields", "100 OIF"),
                ComparisonTableRow("1+", "10 - 99 AFB per 100 oil immersion fields", "100 OIF"),
                ComparisonTableRow("2+", "1 - 10 AFB per field", "50 OIF"),
                ComparisonTableRow("3+", "> 10 AFB per field", "20 OIF")
            ),
            hyEn = listOf("CBNAAT / GeneXpert detects M. tuberculosis + rpoB Rifampicin resistance in ~2 hours.", "M. leprae is stained with 5% H2SO4 and cannot be grown on artificial culture media (grows in Nine-banded armadillo / mouse footpad).", "RCM broth turns pink with saccharolytic C. perfringens and black with proteolytic C. tetani."),
            hyHi = listOf("CBNAAT 2 घंटे में टीबी व रिफाम्पिसिन प्रतिरोध जांचता है।", "कुष्ठ जीवाणु कृत्रिम माध्यम में नहीं उगता (आर्माडिलो में उगता है)।"),
            revEn = listOf("C. tetani = Terminal spherical 'Drumstick' spores.", "M. tuberculosis LJ colonies = Rough, Tough & Buff (eugonic)."),
            revHi = listOf("LJ माध्यम पर TB कॉलोनी रफ, टफ व बफ होती हैं।")
        ),
        quickChapter(
            id = "micro_virology_general",
            subjectId = "medical_microbiology",
            unitName = "Unit 3: Virology",
            order = 8,
            titleEn = "General Virology, Cultivation & Diagnostic Methods",
            titleHi = "सामान्य विषाणु विज्ञान, संवर्धन एवं निदान विधियां",
            summaryEn = "Viral structure (capsid, envelope, DNA vs RNA viruses), replication cycle, inclusion bodies (Negri, Guarnieri, Owl's eye, Cowdry A), cultivation (embryonated eggs, cell lines), cytopathic effects (CPE), and molecular diagnostics (RT-PCR, ELISA).",
            summaryHi = "विषाणु संरचना (DNA बनाम RNA), प्रतिकृति, इन्क्लूजन बॉडीज (नेग्री, आउल्स आई), अंडे व सेल लाइन कल्चर एवं RT-PCR/ELISA निदान।",
            principleEn = "Viruses are obligate intracellular parasites containing either DNA or RNA (never both). Enveloped viruses are ether-sensitive; non-enveloped viruses (Picornavirus, Parvovirus, Adenovirus) are ether-resistant.",
            principleHi = "विषाणु अनिवार्य अंतःकोशिकीय परजीवी हैं जिनमें केवल DNA या केवल RNA होता है।",
            procedureEn = "Collect respiratory swabs in Viral Transport Medium (VTM) at 2-8 C. Identify viruses via Antigen/Antibody ELISA, Real-Time RT-PCR, Hemadsorption, or specific Inclusion Bodies.",
            procedureHi = "स्वैब को वायरल ट्रांसपोर्ट मीडियम (VTM) में 2-8 C पर भेजें तथा RT-PCR या ELISA से जांच करें।",
            topicPairs = listOf(
                Triple("DNA vs RNA Viruses & Inclusion Bodies", "DNA बनाम RNA विषाणु एवं इन्क्लूजन बॉडीज", listOf("All DNA viruses are dsDNA except Parvovirus (ssDNA)" to "पार्वोवायरस को छोड़कर सभी DNA वायरस dsDNA हैं", "Negri = Rabies; Owl's Eye = CMV; Guarnieri = Smallpox" to "नेग्री = रेबीज; आउल्स आई = CMV")),
                Triple("Viral Transport & Lab Diagnosis", "वायरल ट्रांसपोर्ट एवं प्रयोगशाला निदान", listOf("VTM (2-8 C), Primary/Diploid/Continuous Cell Lines" to "VTM (2-8 C) एवं सेल लाइन कल्चर", "ELISA, Rapid ICT, Real-Time RT-PCR" to "ELISA, रैपिड ICT एवं रियल-टाइम RT-PCR"))
            ),
            hyEn = listOf("All RNA viruses are ssRNA except Reovirus/Rotavirus (dsRNA).", "Negri bodies (intracytoplasmic) in hippocampus/Purkinje cells are diagnostic of Rabies.", "Owl's eye intranuclear inclusion body is characteristic of Cytomegalovirus (CMV)."),
            hyHi = listOf("रोटावायरस (Reovirus) को छोड़कर सभी RNA वायरस सिंगल-स्ट्रैंडेड होते हैं।", "नेग्री बॉडीज रेबीज और आउल्स आई इन्क्लूजन CMV की पहचान हैं।"),
            revEn = listOf("Largest virus = Poxvirus; Smallest virus = Parvovirus.", "VTM contains Hank's balanced salt solution, BSA, antibiotics & antifungals."),
            revHi = listOf("सबसे बड़ा वायरस पॉक्सवायरस और सबसे छोटा पार्वोवायरस है।")
        ),
        quickChapter(
            id = "micro_hiv_hepatitis",
            subjectId = "medical_microbiology",
            unitName = "Unit 3: Virology",
            order = 9,
            titleEn = "HIV, Hepatitis Viruses (HAV-HEV) & Viral Hemorrhagic Fevers",
            titleHi = "एचआईवी (HIV), हेपेटाइटिस विषाणु (A-E) एवं डेंगू/चिकनगुनिया",
            summaryEn = "HIV structure (gp120, gp41, p24, Reverse Transcriptase), NACO 3-test HIV screening strategy (Strategy III), CD4 count, Viral Load, Hepatitis B markers (HBsAg, Anti-HBs, HBeAg, Anti-HBc IgM/IgG), HCV, Dengue (NS1 Day 1-5, IgM >Day 5), and SARS-CoV-2 RT-PCR.",
            summaryHi = "HIV (gp120, p24, NACO 3-टेस्ट रणनीति, CD4), हेपेटाइटिस B मार्कर (HBsAg, HBeAg, Anti-HBc), HCV तथा डेंगू (NS1 व IgM)।",
            principleEn = "HIV is an enveloped ssRNA retrovirus infecting CD4+ T-helper cells via gp120. NACO Strategy III confirms asymptomatic HIV using 3 different assays with distinct antigens/principles. Dengue NS1 is positive Days 1-5; IgM appears from Day 5.",
            principleHi = "HIV रेट्रोवायरस gp120 द्वारा CD4+ कोशिकाओं को संक्रमित करता है। NACO रणनीति III में 3 भिन्न किटों से पुष्टि होती है। डेंगू NS1 पहले 1-5 दिन में पॉजिटिव आता है।",
            procedureEn = "Screen blood donors for HIV (1&2), HBsAg, Anti-HCV (plus Syphilis & Malaria). Interpret HBV panel carefully: HBsAg+ & Anti-HBc IgM+ = Acute HBV; Isolated Anti-HBs+ = Vaccinated.",
            procedureHi = "रक्तदाता की HIV, HBsAg व HCV जांच अनिवार्य है। हेपेटाइटिस B मार्कर पैनल से तीव्र, क्रॉनिक या टीकाकरण स्थिति समझें।",
            topicPairs = listOf(
                Triple("HIV Structure & NACO Testing Strategy", "HIV संरचना एवं NACO जांच रणनीति", listOf("Window Period: p24 antigen & RNA PCR detect earliest" to "विंडो पीरियड: p24 व RNA PCR सबसे पहले पकड़ते हैं", "NACO Strategy III (3 different principle/antigen kits)" to "NACO रणनीति III (3 अलग सिद्धांत की किट)")),
                Triple("Hepatitis B Serology & Dengue", "हेपेटाइटिस B सीरोलॉजी एवं डेंगू", listOf("HBV is the ONLY DNA Hepatitis virus (Hepadnaviridae)" to "HBV एकमात्र DNA हेपेटाइटिस वायरस है", "Dengue: NS1 (Day 1-5) -> IgM (Day 5+) -> IgG" to "डेंगू: NS1 (दिन 1-5) -> IgM (दिन 5+)"))
            ),
            headers = listOf("HBV Marker", "Clinical Interpretation", "Significance"),
            rows = listOf(
                ComparisonTableRow("HBsAg", "First marker to appear (>6 mo = Chronic)", "Active HBV infection"),
                ComparisonTableRow("HBeAg", "Active viral replication", "High infectivity"),
                ComparisonTableRow("Anti-HBc IgM", "Acute infection / Window period marker", "Best marker in core window"),
                ComparisonTableRow("Anti-HBs alone", "Immunity after Hepatitis B Vaccine", "Protective antibody")
            ),
            hyEn = listOf("Hepatitis B (HBV) is the ONLY DNA hepatitis virus; HAV, HCV, HDV, HEV are RNA viruses.", "Anti-HBc IgM is the ONLY positive marker during the HBV 'Window Period'.", "Dengue NS1 antigen is tested in Days 1-5 of fever; IgM MAC-ELISA after Day 5."),
            hyHi = listOf("हेपेटाइटिस B एकमात्र DNA हेपेटाइटिस विषाणु है।", "डेंगू में बुखार के पहले 5 दिन NS1 एंटीजन और 5 दिन बाद IgM जांचते हैं।"),
            revEn = listOf("HAV & HEV = Feco-oral transmission (HEV severe in pregnancy).", "HIV confirmatory gold standard = Western Blot / HIV RNA PCR; NACO uses 3 rapid/ELISA kits."),
            revHi = listOf("HAV और HEV दूषित जल/भोजन से फैलते हैं।")
        ),
        quickChapter(
            id = "micro_mycology",
            subjectId = "medical_microbiology",
            unitName = "Unit 4: Medical Mycology",
            order = 10,
            titleEn = "Medical Mycology (KOH Mount, SDA, Yeasts & Molds)",
            titleHi = "मेडिकल माइकोलॉजी (KOH माउंट, SDA, यीस्ट एवं फफूंद)",
            summaryEn = "Fungal classification (Yeasts, Molds, Dimorphic fungi), 10% KOH mount (skin/hair) vs 20-40% KOH (nails), Lactophenol Cotton Blue (LPCB), Sabouraud Dextrose Agar (SDA, pH 5.6), Candida albicans (Germ Tube test / Reynold-Braude), Cryptococcus neoformans (India Ink capsule), Aspergillus (acute 45 deg branching), and Mucor (broad aseptate 90 deg).",
            summaryHi = "कवक वर्गीकरण, KOH माउंट (10% व 20-40%), LPCB, SDA (pH 5.6), कैंडिडा (जर्म ट्यूब टेस्ट), क्रिप्टोकोकस (इंडिया इंक), एस्परजिलस एवं म्यूकर।",
            principleEn = "KOH dissolves keratin in skin/nail scrapings while chitin-rich fungal walls remain intact. SDA uses high sugar (4% dextrose) and acidic pH (5.6) to inhibit bacteria and grow fungi.",
            principleHi = "KOH त्वचा/नाखून के केराटिन को घोल देता है जबकि कवक की काइटिन भित्ति सुरक्षित रहती है। SDA का अम्लीय pH (5.6) जीवाणुओं को रोकता है।",
            procedureEn = "Prepare 10% KOH wet mount for skin/hair, LPCB tease mount for molds, India Ink for CSF Cryptococcus, and Germ Tube test (human serum at 37 C for 2 hr) for Candida albicans.",
            procedureHi = "त्वचा हेतु 10% KOH, फफूंद हेतु LPCB, CSF क्रिप्टोकोकस हेतु इंडिया इंक व कैंडिडा हेतु जर्म ट्यूब टेस्ट करें।",
            topicPairs = listOf(
                Triple("Lab Methods: KOH, LPCB, SDA & Special Stains", "प्रयोगशाला विधियां: KOH, LPCB एवं SDA", listOf("SDA pH 5.6 (4% Dextrose, 1% Peptone, 2% Agar)" to "SDA pH 5.6 (डेक्सट्रोज, पेप्टोन, अगर)", "Special stains: GMS (black), PAS (magenta), Calcofluor white" to "विशेष स्टेन: GMS, PAS, कैल्कोफ्लोर व्हाइट")),
                Triple("Clinically Important Fungi", "प्रमुख रोगजनक कवक", listOf("Candida albicans: Germ Tube+, Chlamydospores on Cornmeal" to "कैंडिडा एल्बिकैन्स: जर्म ट्यूब पॉजिटिव", "Aspergillus (Septate 45 deg) vs Mucor (Aseptate 90 deg)" to "एस्परजिलस (45 डिग्री सेप्टेट) बनाम म्यूकर (90 डिग्री एसेप्टेट)"))
            ),
            hyEn = listOf("Germ Tube test (Reynolds-Braude phenomenon) identifies Candida albicans within 2 hours.", "Cryptococcus neoformans shows refractile halo capsule in CSF on India Ink / Nigrosin mount.", "Dimorphic fungi (Histoplasma, Sporothrix, Blastomyces): Mold at 25 C (Cold), Yeast at 37 C (Body)."),
            hyHi = listOf("जर्म ट्यूब टेस्ट से कैंडिडा एल्बिकैन्स की पहचान होती है।", "डाइमॉर्फिक कवक 25 C पर मोल्ड और 37 C पर यीस्ट रूप में उगते हैं।"),
            revEn = listOf("SDA pH = 5.6; Cycloheximide inhibits saprophytic molds.", "Dermatophytes: Trichophyton, Microsporum, Epidermophyton."),
            revHi = listOf("SDA का pH 5.6 होता है।")
        ),
        quickChapter(
            id = "micro_protozoa_malaria",
            subjectId = "medical_microbiology",
            unitName = "Unit 5: Medical Parasitology",
            order = 11,
            titleEn = "Blood & Intestinal Protozoa (Malaria, Leishmania, Entamoeba, Giardia)",
            titleHi = "रक्त एवं आंत के प्रोटोजोआ (मलेरिया, कालाजार, अमीबा, जियार्डिया)",
            summaryEn = "Plasmodium vivax, P. falciparum (banana/crescent gametocytes, Maurers clefts, multiple rings), P. malariae, P. ovale; Thick (detection) & Thin (species) smears, JSB/Giemsa stain, Rapid Malaria Antigen (HRP-2, pLDH), Leishmania donovani (LD bodies, rK39), Entamoeba histolytica (RBC-ingesting trophozoite, 4-nucleated cyst), Giardia lamblia (falling leaf motility, pear-shaped).",
            summaryHi = "मलेरिया परजीवी (P. वाइवैक्स, P. फाल्सीपेरम के केले जैसे गैमेटोसाइट), मोटी/पतली स्मीयर, HRP-2/pLDH कार्ड, कालाजार (LD बॉडीज), अमीबा व जियार्डिया।",
            principleEn = "Thick blood smear concentrates blood 20-30x for parasite detection (dehemoglobinized); Thin smear fixes RBCs in methanol for species identification. HRP-2 is specific to P. falciparum; pLDH detects all species.",
            principleHi = "मोटी स्मीयर परजीवी खोजने और पतली स्मीयर प्रजाति पहचानने के काम आती है। HRP-2 केवल P. फाल्सीपेरम के लिए विशिष्ट है।",
            procedureEn = "Prepare paired thick & thin smears at peak fever, stain with Giemsa/JSB/Leishman. Examine fresh warm stool in saline & iodine wet mounts for trophozoites and cysts.",
            procedureHi = "तेज बुखार पर मोटी व पतली रक्त स्मीयर बनाकर गिम्सा/JSB स्टेन करें। ताजे मल की सलाइन व आयोडीन माउंट से जांच करें।",
            topicPairs = listOf(
                Triple("Malaria Parasites & Lab Diagnosis", "मलेरिया परजीवी एवं प्रयोगशाला निदान", listOf("P. vivax: Schuffner's dots, enlarged RBC, amoeboid ring" to "P. वाइवैक्स: शुफनर डॉट्स, बड़ा RBC", "P. falciparum: Accole/Multiple rings, Banana gametocyte, HRP-2" to "P. फाल्सीपेरम: बनाना गैमेटोसाइट, HRP-2 कार्ड")),
                Triple("Leishmania, Entamoeba & Giardia", "लीशमैनिया, एंटअमीबा एवं जियार्डिया", listOf("Leishmania donovani: Amastigote (LD bodies), Sandfly vector" to "कालाजार: LD बॉडीज, सैंडफ्लाई वाहक", "Giardia: Falling leaf motility; E. histolytica: 4-nucleated cyst" to "जियार्डिया: फॉलिंग लीफ मोटिलिटी; अमीबा: 4-केंद्रकीय सिस्ट"))
            ),
            headers = listOf("Feature", "Plasmodium vivax", "Plasmodium falciparum"),
            rows = listOf(
                ComparisonTableRow("Infected RBC Size", "Enlarged, pale", "Normal size"),
                ComparisonTableRow("Stippling / Dots", "Schuffner's dots", "Maurer's clefts"),
                ComparisonTableRow("Gametocyte Shape", "Spherical / Round", "Crescent / Banana shaped"),
                ComparisonTableRow("Rapid Antigen", "Pan-pLDH / Pv-pLDH", "Pf-HRP-2 + Pan-pLDH")
            ),
            hyEn = listOf("Banana/Crescent-shaped gametocytes are pathognomonic of Plasmodium falciparum.", "Infective stage of Malaria to humans = Sporozoite (via Female Anopheles mosquito).", "Infective stage of Entamoeba histolytica = Quadrinucleated (4-nuclei) mature cyst."),
            hyHi = listOf("केले के आकार के गैमेटोसाइट P. फाल्सीपेरम की पहचान हैं।", "मलेरिया की संक्रामक अवस्था स्पोरोजोइट (मादा एनोफिलीज द्वारा) है।"),
            revEn = listOf("Kala-azar vector = Sandfly (Phlebotomus argentipes); Rapid test = rK39.", "Trichomonas vaginalis shows jerky/twitching motility in wet mount."),
            revHi = listOf("कालाजार का वाहक सैंडफ्लाई और रैपिड टेस्ट rK39 है।")
        ),
        quickChapter(
            id = "micro_helminths",
            subjectId = "medical_microbiology",
            unitName = "Unit 5: Medical Parasitology",
            order = 12,
            titleEn = "Helminthology (Cestodes, Trematodes, Nematodes & Microfilaria)",
            titleHi = "कृमि विज्ञान (सेस्टोड्स, ट्रेमाटोड्स, निमेटोड्स एवं माइक्रोफाइलेरिया)",
            summaryEn = "Taenia solium/saginata, Echinococcus granulosus (Hydatid cyst), Hymenolepis nana (smallest tapeworm), Ascaris lumbricoides (bile-stained mammillated egg), Ancylostoma duodenale (hookworm, non-bile stained), Enterobius vermicularis (pinworm, NIH swab, plano-convex egg), Trichuris trichiura (barrel-shaped), and Wuchereria bancrofti (sheathed microfilaria, nocturnal periodicity).",
            summaryHi = "टीनिया, हाइडैटिड सिस्ट, एस्केरिस, हुकवर्म, पिनवर्म (NIH स्वैब), ट्राइक्यूरिस (बैरल अंडा) तथा फाइलेरिया (वुचेरेरिया बैनक्रॉफ्टी)।",
            principleEn = "Bile-stained eggs (brown in saline) remember 'T-A-T': Trichuris, Ascaris, Taenia. Non-bile stained eggs (colorless) remember 'N-E-H-A': Necator, Enterobius, H. nana, Ancylostoma.",
            principleHi = "बाइल-स्टेड अंडे (T-A-T): ट्राइक्यूरिस, एस्केरिस, टीनिया। नॉन-बाइल स्टेंड (N-E-H-A): हुकवर्म, पिनवर्म, H. नाना।",
            procedureEn = "Perform Formol-Ether sedimentation or Saturated Salt flotation for stool ova. Collect nocturnal peripheral blood (10 PM - 2 AM) or perform DEC provocation test for Wuchereria bancrofti microfilaria.",
            procedureHi = "मल अंडों हेतु फॉर्मोल-ईथर या सॉल्ट फ्लोटेशन करें। फाइलेरिया हेतु रात 10 से 2 बजे के बीच रक्त स्मीयर बनाएं।",
            topicPairs = listOf(
                Triple("Diagnostic Stool Eggs & Concentration", "मल में कृमि अंडे एवं कंसंट्रेशन विधियां", listOf("Ascaris (Mammillated), Trichuris (Barrel with mucus plugs)" to "एस्केरिस व ट्राइक्यूरिस (बैरल आकार)", "Enterobius: Plano-convex egg on Scotch tape / NIH swab" to "पिनवर्म: NIH स्वैब पर प्लानो-कॉन्वेक्स अंडा")),
                Triple("Tissue Helminths & Filariasis", "ऊतक कृमि एवं फाइलेरियासिस", listOf("Wuchereria bancrofti: Sheathed, tail tip free of nuclei" to "वुचेरेरिया: शीथ युक्त, पूंछ के सिरे पर केंद्रक नहीं", "Brugia malayi: Two terminal nuclei at tail tip" to "ब्रुगिया मलाई: पूंछ पर दो अलग केंद्रक"))
            ),
            hyEn = listOf("Wuchereria bancrofti microfilaria has a hyaline sheath and tail tip FREE of nuclei; vector is Culex mosquito.", "Enterobius vermicularis (Pinworm) is diagnosed by cellophane tape / NIH perianal swab in early morning.", "Bile-stained stool eggs mnemonic: T-A-T (Trichuris, Ascaris, Taenia)."),
            hyHi = listOf("वुचेरेरिया बैनक्रॉफ्टी की पूंछ का सिरा केंद्रक-रहित होता है (वाहक: क्यूलेक्स मच्छर)।", "पिनवर्म की जांच सुबह NIH पेरीएनल स्वैब से होती है।"),
            revEn = listOf("Hookworm eggs float in saturated salt solution; Taenia & unfertilized Ascaris eggs do NOT float.", "Hymenolepis nana is the smallest tapeworm infecting humans."),
            revHi = listOf("H. नाना मानव को संक्रमित करने वाला सबसे छोटा फीताकृमि है।")
        ),
        quickChapter(
            id = "micro_hai_clinical_specimens",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 13,
            titleEn = "Clinical Specimen Processing (Blood, Urine, Sputum, CSF) & HAI",
            titleHi = "नैदानिक नमूना प्रोसेसिंग (रक्त, मूत्र, बलगम, CSF) एवं HAI",
            summaryEn = "Standard microbiological processing of Blood culture (1:5 to 1:10 blood-to-broth ratio, SPS anticoagulant), Urine culture (Kass criteria >= 10^5 CFU/mL, calibrated 0.001 mL loop), Sputum (Bartlett score), CSF (Meningitis panel), and Hospital-Acquired Infections (CAUTI, CLABSI, VAP, SSI) with Hand Hygiene (WHO 5 Moments).",
            summaryHi = "ब्लड कल्चर (SPS, 1:5-1:10 अनुपात), मूत्र कल्चर (कैस मानदंड >= 10^5 CFU/mL), बलगम, CSF तथा अस्पताल जनित संक्रमण (HAI) व WHO हाथ स्वच्छता।",
            principleEn = "Significant Bacteriuria (Kass Criteria) = >= 10^5 CFU/mL in clean-catch midstream urine using a calibrated 1 uL (0.001 mL) loop (100 colonies = 10^5 CFU/mL).",
            principleHi = "कैस मानदंड के अनुसार 1 uL लूप से >= 100 कॉलोनी (>= 10^5 CFU/mL) सार्थक बैक्टीरियूरिया दर्शाती है।",
            procedureEn = "Aseptically collect 10 mL adult blood into 50-100 mL BHI/TSB with 0.025% SPS before antibiotics. Never refrigerate CSF (kills Neisseria meningitidis & H. influenzae).",
            procedureHi = "एंटीबायोटिक से पहले 10 mL रक्त SPS युक्त ब्रॉथ में लें। CSF को कभी फ्रिज में न रखें।",
            topicPairs = listOf(
                Triple("Specimen Collection & Kass Criteria", "नमूना संग्रहण एवं कैस मानदंड", listOf("Blood culture anticoagulant = SPS (Sodium Polyanethole Sulfonate)" to "ब्लड कल्चर एंटीकोगुलेंट = SPS", "Urine Kass criteria: >= 10^5 CFU/mL on CLED/MacConkey" to "मूत्र कैस मानदंड: >= 10^5 CFU/mL")),
                Triple("HAI Surveillance & Infection Control", "अस्पताल जनित संक्रमण (HAI) एवं नियंत्रण", listOf("HAI occurs >= 48 hours after hospital admission" to "भर्ती के 48 घंटे बाद होने वाला संक्रमण = HAI", "WHO 5 Moments of Hand Hygiene (Alcohol rub 20-30 sec)" to "WHO हाथ स्वच्छता के 5 क्षण"))
            ),
            hyEn = listOf("SPS (Sodium Polyanethole Sulfonate) is the anticoagulant of choice in Blood Culture bottles.", "NEVER refrigerate CSF specimens because N. meningitidis and H. influenzae are cold-sensitive.", "Hospital-Acquired Infection (HAI) develops >= 48 hours after hospital admission."),
            hyHi = listOf("ब्लड कल्चर में SPS एंटीकोगुलेंट उपयोग होता है।", "CSF को फ्रिज में नहीं रखना चाहिए क्योंकि मेनिन्गोकोकस ठंड में नष्ट हो जाता है।"),
            revEn = listOf("1 uL loop x 100 colonies = 10^5 CFU/mL.", "Most common HAI globally = CAUTI (Catheter-associated UTI)."),
            revHi = listOf("सबसे सामान्य अस्पताल जनित संक्रमण CAUTI है।")
        ),
        quickChapter(
            id = "micro_automation_molecular",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 14,
            titleEn = "Automated Microbiology (BacT/ALERT, VITEK 2, MALDI-TOF & PCR)",
            titleHi = "स्वचालित माइक्रोबायोलॉजी (BacT/ALERT, VITEK 2, MALDI-TOF एवं PCR)",
            summaryEn = "Continuous-monitoring automated blood culture (BACTEC fluorescence vs BacT/ALERT colorimetric CO2 sensor), VITEK 2 automated ID & MIC, MALDI-TOF MS ribosomal protein profiling, and Syndromic Multiplex PCR (BioFire/Truenat).",
            summaryHi = "स्वचालित ब्लड कल्चर (BACTEC, BacT/ALERT), VITEK 2, MALDI-TOF मास स्पेक्ट्रोमेट्री तथा मल्टीप्लेक्स PCR।",
            principleEn = "BacT/ALERT detects microbial CO2 production via a colorimetric pH sensor at the bottle base (green -> yellow). MALDI-TOF identifies bacteria/fungi in minutes by ionizing ribosomal proteins and measuring flight time.",
            principleHi = "BacT/ALERT बोतल के तले में CO2 से रंग परिवर्तन (हरा से पीला) मापता है। MALDI-TOF राइबोसोमल प्रोटीन के द्रव्यमान से मिनटों में पहचान करता है।",
            procedureEn = "Load inoculated blood culture bottles within 2 hours; incubate up to 5 days. On positive flag, perform immediate Gram stain, critical value alert, and subculture/VITEK 2 ID-AST.",
            procedureHi = "बोतल को 2 घंटे में मशीन में लोड करें। पॉजिटिव सिग्नल मिलते ही ग्राम स्टेन व सबकल्चर करें।",
            topicPairs = listOf(
                Triple("Automated Blood Culture & ID-AST", "स्वचालित ब्लड कल्चर एवं ID-AST", listOf("BacT/ALERT (Colorimetric) vs BACTEC (Fluorescent)" to "BacT/ALERT (कलरीमेट्रिक) बनाम BACTEC (फ्लोरोसेंट)", "VITEK 2 provides rapid ID + quantitative MIC" to "VITEK 2 तेज पहचान व MIC देता है")),
                Triple("MALDI-TOF MS & Molecular Microbiology", "MALDI-TOF एवं मॉलिक्यूलर माइक्रोबायोलॉजी", listOf("MALDI-TOF: Matrix-Assisted Laser Desorption Ionization" to "MALDI-TOF: लेजर आधारित प्रोटीन पहचान", "Truenat / CBNAAT / Real-time Multiplex PCR" to "ट्रूनेट / CBNAAT एवं रियल-टाइम PCR"))
            ),
            hyEn = listOf("BacT/ALERT uses a colorimetric CO2 sensor; BACTEC uses a fluorescent CO2 sensor.", "MALDI-TOF MS identifies bacteria in <5 minutes from a single colony using ribosomal protein spectra."),
            hyHi = listOf("BacT/ALERT में कलरीमेट्रिक और BACTEC में फ्लोरोसेंट CO2 सेंसर होता है।"),
            revEn = listOf("Standard automated blood culture incubation = 5 days.", "Automated MIC testing gives exact Minimum Inhibitory Concentration in ug/mL."),
            revHi = listOf("स्वचालित ब्लड कल्चर सामान्यतः 5 दिन तक इनक्यूबेट होता है।")
        ),
        quickChapter(
            id = "micro_water_milk_air",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 15,
            titleEn = "Bacteriology of Water, Milk & Air (OT Surveillance)",
            titleHi = "जल, दूध एवं वायु (OT निगरानी) का जीवाणु परीक्षण",
            summaryEn = "Presumptive Coliform Count (MPN — Most Probable Number using MacConkey broth), Eijkman test (44 C thermotolerant E. coli), Membrane Filtration, Milk Pasteurization (Holder vs Flash) & Phosphatase/Methylene Blue Reductase test (MBRT), and OT Air sampling (Settle Plate 1/1/1 rule & Slit Sampler).",
            summaryHi = "जल का MPN (प्रिजम्प्टिव कॉलीफॉर्म काउंट), आइकमैन टेस्ट (44 C), दूध का पाश्चुरीकरण (फॉस्फेटेज व MBRT टेस्ट) एवं OT वायु जांच (सेटल प्लेट 1/1/1 नियम)।",
            principleEn = "E. coli is the primary indicator of recent fecal pollution of water. Phosphatase enzyme is destroyed by adequate milk pasteurization (negative phosphatase = safe milk).",
            principleHi = "जल में हाल के मल प्रदूषण का सर्वोत्तम सूचक E. coli है। दूध के सही पाश्चुरीकरण की जांच फॉस्फेटेज टेस्ट (निगेटिव) से होती है।",
            procedureEn = "Collect chlorinated water in bottles containing Sodium Thiosulfate (neutralizes chlorine). Perform Settle Plate OT surveillance using 1/1/1 rule (1 meter from floor, 1 meter from wall, 1 hour exposure).",
            procedureHi = "क्लोरीनयुक्त जल हेतु सोडियम थायोसल्फेट युक्त बोतल उपयोग करें। OT में 1/1/1 नियम से सेटल प्लेट रखें।",
            topicPairs = listOf(
                Triple("Water & Milk Microbiology", "जल एवं दूध का सूक्ष्मजीव परीक्षण", listOf("Water: MPN test, Eijkman test (44 C), Sodium thiosulfate" to "जल: MPN, आइकमैन टेस्ट, सोडियम थायोसल्फेट", "Milk: Holder (63 C 30m), Flash (72 C 15s), Phosphatase test" to "दूध: होल्डर/फ्लैश पाश्चुरीकरण एवं फॉस्फेटेज टेस्ट")),
                Triple("OT Air Surveillance", "ऑपरेशन थिएटर वायु निगरानी", listOf("Settle Plate (Passive): 1/1/1 rule on Blood Agar" to "सेटल प्लेट: 1/1/1 नियम", "Slit Air Sampler (Active): CFU per cubic meter" to "स्लिट एयर सैंपलर (सक्रिय जांच)"))
            ),
            hyEn = listOf("Sodium Thiosulfate is added to water sample bottles to neutralize residual chlorine.", "Phosphatase test checks efficiency of milk pasteurization (Negative = properly pasteurized).", "Eijkman test at 44 C confirms fecal E. coli in water."),
            hyHi = listOf("जल नमूने में क्लोरीन निष्क्रिय करने हेतु सोडियम थायोसल्फेट मिलाते हैं।", "दूध पाश्चुरीकरण की पुष्टि फॉस्फेटेज टेस्ट से होती है।"),
            revEn = listOf("Flash pasteurization = 72 C for 15 seconds; Holder = 63 C for 30 minutes.", "Potable water should have 0 E. coli / 100 mL."),
            revHi = listOf("पीने योग्य जल में 0 E. coli प्रति 100 mL होना चाहिए।")
        ),
        quickChapter(
            id = "micro_vaccines_biosafety",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 16,
            titleEn = "Microbiology Biosafety Cabinets (BSC) & Antimicrobial Stewardship",
            titleHi = "बायोसेफ्टी कैबिनेट (BSC) एवं एंटीमाइक्रोबियल स्टूअर्डशिप",
            summaryEn = "Biosafety Levels (BSL-1 to BSL-4), Biosafety Cabinets (Class I, Class II A2/B2 with HEPA filters 0.3 um 99.97%, Class III glovebox), HEPA filtration, and mechanisms of antimicrobial resistance (ESBL, Carbapenemase/NDM-1, MRSA, VRE).",
            summaryHi = "बायोसेफ्टी लेवल (BSL-1 से BSL-4), बायोसेफ्टी कैबिनेट (क्लास I, II, III), HEPA फिल्टर (0.3 माइक्रोन) एवं एंटीबायोटिक प्रतिरोध (ESBL, MRSA, VRE)।",
            principleEn = "HEPA filters trap 99.97% of airborne particles >= 0.3 um. Class II BSC provides triple protection: personnel, environment, and product (sample) using laminar airflow.",
            principleHi = "HEPA फिल्टर 0.3 माइक्रोन के 99.97% कण रोकता है। क्लास II BSC कर्मियों, पर्यावरण और नमूने तीनों की सुरक्षा करता है।",
            procedureEn = "Process TB sputum & fungal cultures inside Class II BSC (never open bunsen burner inside BSC; keep sash at marked level; wipe with 70% ethanol before/after).",
            procedureHi = "टीबी व कवक नमूनों की जांच क्लास II BSC में करें (अंदर खुली लौ का उपयोग न करें)।",
            topicPairs = listOf(
                Triple("BSL Levels & Biosafety Cabinets", "BSL स्तर एवं बायोसेफ्टी कैबिनेट", listOf("Class II BSC: Personnel + Product + Environment protection" to "क्लास II BSC: कर्मी + नमूना + पर्यावरण सुरक्षा", "BSL-3 = M. tuberculosis; BSL-4 = Ebola/Marburg" to "BSL-3 = टीबी; BSL-4 = इबोला")),
                Triple("Antimicrobial Resistance Phenotypes", "एंटीबायोटिक प्रतिरोध प्रकार", listOf("MRSA (mecA), ESBL (Double Disc Synergy), MBL/NDM-1" to "MRSA, ESBL एवं कार्बापेनेमेज (NDM-1)", "VRE (Vancomycin-Resistant Enterococci)" to "VRE (वैंकोमाइसिन प्रतिरोधी एंटरोकोकाई)"))
            ),
            hyEn = listOf("HEPA filter efficiency = 99.97% for particles of 0.3 micrometer diameter.", "M. tuberculosis culture is handled in BSL-3 / Class II Biosafety Cabinet.", "Class I BSC protects personnel & environment only (NOT the sample)."),
            hyHi = listOf("HEPA फिल्टर 0.3 माइक्रोन के 99.97% कण छानता है।", "क्लास II BSC कर्मी, नमूने और पर्यावरण तीनों की सुरक्षा करता है।"),
            revEn = listOf("Never use open flame inside a Class II BSC (disrupts laminar flow & damages HEPA).", "Double disc synergy test detects ESBL."),
            revHi = listOf("क्लास II BSC के अंदर खुली लौ उपयोग नहीं करनी चाहिए।")
        )
    )
}
