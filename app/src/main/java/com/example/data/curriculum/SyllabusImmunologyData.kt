package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 6: Immunology & Serology (10 chapters).
 */
object SyllabusImmunologyData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "immuno_innate_adaptive",
            subjectId = "immunology_serology",
            unitName = "Unit 1: Basic Immunology",
            order = 1,
            titleEn = "Innate & Adaptive Immunity, Cells & Lymphoid Organs",
            titleHi = "जन्मजात एवं अर्जित प्रतिरक्षा, कोशिकाएं तथा लसीका अंग",
            summaryEn = "Innate (non-specific barriers, phagocytes, NK cells, complement) vs Adaptive immunity (Active vs Passive, Natural vs Artificial), Primary lymphoid organs (Bone marrow, Thymus) vs Secondary (Lymph nodes, Spleen, MALT), and T-cells (CD4 Helper, CD8 Cytotoxic) vs B-cells (Plasma cells).",
            summaryHi = "जन्मजात व अर्जित प्रतिरक्षा (सक्रिय/निष्क्रिय), प्राथमिक लसीका अंग (अस्थि मज्जा, थाइमस) बनाम द्वितीयक (प्लीहा, लिम्फ नोड) तथा T व B लिम्फोसाइट।",
            principleEn = "Active immunity develops after infection or vaccination (slow onset, long-lasting memory); Passive immunity transfers ready-made antibodies (maternal IgG/IgA, anti-rabies serum — immediate, short-lived).",
            principleHi = "सक्रिय प्रतिरक्षा संक्रमण/टीके से बनती है (दीर्घकालिक); निष्क्रिय प्रतिरक्षा तैयार एंटीबॉडी से मिलती है (तत्काल, अल्पकालिक)।",
            procedureEn = "Quantify CD4/CD8 T-lymphocyte subsets by Flow Cytometry using fluorescent monoclonal antibodies (e.g., HIV monitoring).",
            procedureHi = "फ्लो साइटोमेट्री द्वारा CD4/CD8 T-कोशिकाओं की गणना की जाती है (जैसे HIV मॉनिटरिंग)।",
            topicPairs = listOf(
                Triple("Innate vs Adaptive & Active vs Passive", "जन्मजात बनाम अर्जित एवं सक्रिय/निष्क्रिय प्रतिरक्षा", listOf("Active Natural (Infection) / Artificial (Vaccines)" to "सक्रिय: प्राकृतिक (संक्रमण) व कृत्रिम (टीका)", "Passive Natural (Placental IgG, Breast milk IgA) / Artificial (Antiserum)" to "निष्क्रिय: माँ का IgG/IgA व एंटीसीरम")),
                Triple("Lymphoid Organs & Immune Cells", "लसीका अंग एवं प्रतिरक्षा कोशिकाएं", listOf("Primary (Maturation): Bone Marrow (B-cells), Thymus (T-cells)" to "प्राथमिक अंग: बोन मैरो (B) व थाइमस (T)", "APC: Dendritic cells (most potent), Macrophages, B-cells" to "APC: डेंड्रिटिक कोशिका, मैक्रोफेज, B-सेल"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Normal CD4 T-Cell Count", "500 - 1500 cells/uL", "AIDS defining threshold < 200 cells/uL")
            ),
            hyEn = listOf("Primary lymphoid organs are Bone Marrow and Thymus; Spleen and Lymph nodes are Secondary lymphoid organs.", "Dendritic cells are the most potent Antigen Presenting Cells (APCs).", "CD4 = Helper T-cell (MHC-II); CD8 = Cytotoxic T-cell (MHC-I); Rule of 8 (4x2=8, 8x1=8)."),
            hyHi = listOf("अस्थि मज्जा और थाइमस प्राथमिक लसीका अंग हैं।", "CD4 (MHC-II) और CD8 (MHC-I) — 8 का नियम याद रखें।"),
            revEn = listOf("NK cells kill virus-infected/tumor cells without prior sensitization (CD16+, CD56+).", "Plasma cells are terminally differentiated B-cells producing antibodies."),
            revHi = listOf("प्लाज्मा कोशिकाएं एंटीबॉडी का निर्माण करती हैं।")
        ),
        quickChapter(
            id = "immuno_antigens_immunoglobulins",
            subjectId = "immunology_serology",
            unitName = "Unit 1: Basic Immunology",
            order = 2,
            titleEn = "Antigens, Haptens & Immunoglobulins (IgG, IgA, IgM, IgD, IgE)",
            titleHi = "एंटीजन, हैप्टेन एवं इम्यूनोग्लोबुलिन (IgG, IgA, IgM, IgD, IgE)",
            summaryEn = "Complete antigens vs Haptens (antigenic but not immunogenic alone), Epitopes & Paratopes, Ig structure (2 Heavy + 2 Light chains, Fab & Fc fragments, Papain/Pepsin cleavage), and properties of all 5 immunoglobulin classes (GAMDE).",
            summaryHi = "एंटीजन व हैप्टेन, एपिटोप, एंटीबॉडी संरचना (Fab, Fc) तथा सभी 5 इम्यूनोग्लोबुलिन (IgG, IgA, IgM, IgD, IgE) के प्रमुख गुण।",
            principleEn = "Antibodies have 2 identical Heavy chains (gamma, alpha, mu, delta, epsilon) and 2 Light chains (kappa or lambda). Fab binds antigen; Fc mediates complement fixation and placental transfer.",
            principleHi = "एंटीबॉडी में 2 भारी व 2 हल्की श्रृंखलाएं होती हैं। Fab एंटीजन से जुड़ता है और Fc कॉम्प्लीमेंट व प्लेसेंटा पार करने में सहायक है।",
            procedureEn = "Measure serum immunoglobulin levels by Nephelometry, Turbidimetry, or Radial Immunodiffusion (Mancini).",
            procedureHi = "सीरम इम्यूनोग्लोबुलिन की मात्रा नेफेलोमेट्री या रेडियल इम्यूनोडिफ्यूजन से मापी जाती है।",
            topicPairs = listOf(
                Triple("Antigens, Haptens & Antibody Structure", "एंटीजन, हैप्टेन एवं एंटीबॉडी संरचना", listOf("Hapten requires a carrier protein to become immunogenic" to "हैप्टेन को प्रतिरक्षा उत्पन्न करने हेतु कैरियर प्रोटीन चाहिए", "Papain -> 2 Fab + 1 Fc; Pepsin -> 1 F(ab')2" to "पपेन -> 2 Fab + 1 Fc; पेप्सिन -> F(ab')2")),
                Triple("5 Immunoglobulin Classes (GAMDE)", "5 इम्यूनोग्लोबुलिन वर्ग (GAMDE)", listOf("IgG: Highest (75%), crosses placenta; IgM: Pentamer, acute infection" to "IgG: सर्वाधिक, प्लेसेंटा पार; IgM: पेंटामर, तीव्र संक्रमण", "IgA: Secretory dimer (J-chain); IgE: Allergy/Helminths" to "IgA: स्रावी डाइमर; IgE: एलर्जी/परजीवी"))
            ),
            headers = listOf("Class", "Structure & Valency", "Key Exam Fact"),
            rows = listOf(
                ComparisonTableRow("IgG", "Monomer (2)", "Most abundant (75%), ONLY class crossing placenta"),
                ComparisonTableRow("IgM", "Pentamer (10) + J-chain", "Largest (Millionaire), first in primary/fetal response, best agglutinin"),
                ComparisonTableRow("IgA", "Secretory Dimer (4)", "Mucosal immunity (colostrum, tears, saliva)"),
                ComparisonTableRow("IgE", "Monomer (2)", "Lowest serum level, Type I allergy & helminth defense")
            ),
            hyEn = listOf("IgG is the ONLY immunoglobulin that crosses the placenta (except IgG2).", "IgM is a pentamer (valency 10), first antibody formed in acute infection & newborn (TORCH).", "Secretory IgA dimer has J-chain + Secretory piece protecting it from mucosal proteases."),
            hyHi = listOf("केवल IgG प्लेसेंटा पार कर शिशु तक पहुँचता है।", "IgM सबसे बड़ा (पेंटामर) और तीव्र संक्रमण में बनने वाला पहला एंटीबॉडी है।"),
            revEn = listOf("Serum abundance order: G > A > M > D > E.", "IgM fixes complement most strongly (1 molecule suffices)."),
            revHi = listOf("मात्रा क्रम: IgG > IgA > IgM > IgD > IgE।")
        ),
        quickChapter(
            id = "immuno_complement_mhc",
            subjectId = "immunology_serology",
            unitName = "Unit 1: Basic Immunology",
            order = 3,
            titleEn = "Complement System, Cytokines & Major Histocompatibility Complex (MHC)",
            titleHi = "कॉम्प्लीमेंट सिस्टम, साइटोकाइन एवं MHC (HLA)",
            summaryEn = "Complement activation pathways (Classical — Ag-Ab IgM/IgG; Alternative — LPS/C3b; Lectin — MBL), Membrane Attack Complex (C5b-9), Anaphylatoxins (C3a, C5a), Opsonin (C3b), MHC Class I (HLA-A, B, C on all nucleated cells) vs Class II (HLA-DP, DQ, DR on APCs), and Key Cytokines (IL-1, IL-2, TNF-alpha, IFN-gamma).",
            summaryHi = "कॉम्प्लीमेंट पथ (क्लासिकल, अल्टरनेटिव, लेक्टिन), MAC (C5b-9), ओप्सोनिन (C3b), एनाफाइलाटॉक्सिन (C3a/C5a) तथा MHC-I व MHC-II (HLA)।",
            principleEn = "All three complement pathways converge at C3 convertase -> C5 convertase -> Membrane Attack Complex (C5b6789) causing osmotic cell lysis. Heat inactivation of serum at 56 C for 30 min destroys complement.",
            principleHi = "तीनों कॉम्प्लीमेंट पथ C3 पर मिलते हैं और अंत में MAC (C5b-9) बनाकर कोशिका का लाइसिस करते हैं। 56 C पर 30 मिनट गर्म करने से कॉम्प्लीमेंट नष्ट होता है।",
            procedureEn = "Screen classical complement pathway activity via CH50 hemolytic assay; measure C3/C4 by nephelometry; perform HLA tissue typing by PCR-SSP / Luminex.",
            procedureHi = "CH50 द्वारा क्लासिकल पथ, नेफेलोमेट्री से C3/C4 और PCR/ल्यूमिनेक्स से HLA टाइपिंग करते हैं।",
            topicPairs = listOf(
                Triple("Complement Pathways & Functions", "कॉम्प्लीमेंट पथ एवं कार्य", listOf("C3b = Major Opsonin; C5a = Potent Chemotaxin; C5b-9 = MAC" to "C3b = ओप्सोनिन; C5a = कीमोटैक्सिन; C5b-9 = MAC", "Serum heat inactivation = 56 C for 30 minutes" to "सीरम कॉम्प्लीमेंट निष्क्रियण = 56 C पर 30 मिनट")),
                Triple("HLA / MHC & Cytokines", "HLA / MHC एवं साइटोकाइन", listOf("MHC-I (HLA-A,B,C -> CD8); MHC-II (HLA-DP,DQ,DR -> CD4)" to "MHC-I (सभी केंद्रकीय कोशिकाएं) बनाम MHC-II (APC)", "HLA-B27 = Ankylosing Spondylitis; IL-2 = T-cell growth factor" to "HLA-B27 = एंकिलोजिंग स्पॉन्डिलाइटिस"))
            ),
            hyEn = listOf("Complement is heat-labile and inactivated by heating serum at 56 C for 30 minutes.", "C3b is the principal opsonin; C5b-9 is the Membrane Attack Complex (MAC).", "HLA genes are located on the short arm of Chromosome 6 (6p)."),
            hyHi = listOf("कॉम्प्लीमेंट ताप-अस्थिर है और 56 C पर 30 मिनट में नष्ट हो जाता है।", "HLA जीन क्रोमोसोम 6 पर स्थित होते हैं।"),
            revEn = listOf("Deficiency of C5-C9 predisposes to recurrent Neisseria infections.", "Mature RBCs lack MHC Class I (non-nucleated)."),
            revHi = listOf("C5-C9 की कमी में नीसेरिया संक्रमण बार-बार होता है।")
        ),
        quickChapter(
            id = "immuno_ag_ab_reactions",
            subjectId = "immunology_serology",
            unitName = "Unit 2: Antigen-Antibody Reactions",
            order = 4,
            titleEn = "Precipitation, Agglutination, Flocculation & Complement Fixation",
            titleHi = "प्रेसिपिटेशन, एग्लूटिनेशन, फ्लोकुलेशन एवं कॉम्प्लीमेंट फिक्सेशन",
            summaryEn = "Marrack's Lattice Hypothesis, Zone of Equivalence vs Prozone (antibody excess -> false negative) & Postzone (antigen excess), Precipitation (Ring test, VDRL slide flocculation, Mancini Radial Immunodiffusion, Ouchterlony double diffusion, Immunoelectrophoresis), and Agglutination (Slide/Tube Widal, Latex CRP/RF/ASO, Coombs/AHG).",
            summaryHi = "लैटिस परिकल्पना, प्रोजोन व पोस्टजोन प्रभाव, प्रेसिपिटेशन (VDRL, मैन्सिनी, आउक्टरलोनी) तथा एग्लूटिनेशन (विडाल, लेटेक्स, कूम्ब्स)।",
            principleEn = "Precipitation occurs with SOLUBLE antigens; Agglutination occurs with PARTICULATE (insoluble) antigens. Optimal visible reaction requires equal Ag-Ab ratio (Zone of Equivalence); dilute serum to overcome Prozone false negatives.",
            principleHi = "प्रेसिपिटेशन घुलनशील एंटीजन से और एग्लूटिनेशन कणयुक्त एंटीजन से होता है। प्रोजोन (अधिक एंटीबॉडी) से फॉल्स निगेटिव आता है जिसे सीरम डाइल्यूट कर दूर करते हैं।",
            procedureEn = "Perform serial two-fold dilutions in tube agglutination (Widal) to find titer (highest dilution showing visible agglutination) and eliminate Prozone phenomenon.",
            procedureHi = "प्रोजोन से बचने और टाइटर जानने हेतु सीरम का दोहरा क्रमिक तनुकरण (Serial dilution) करें।",
            topicPairs = listOf(
                Triple("Lattice Hypothesis, Prozone & Precipitation", "लैटिस सिद्धांत, प्रोजोन एवं प्रेसिपिटेशन", listOf("Prozone = Antibody excess (False negative -> Dilute serum)" to "प्रोजोन = एंटीबॉडी अधिकता (फॉल्स निगेटिव)", "VDRL/RPR = Slide Flocculation; Elek's = Immunodiffusion" to "VDRL = स्लाइड फ्लोकुलेशन; एलेक = इम्यूनोडिफ्यूजन")),
                Triple("Agglutination & Passive/Latex Tests", "एग्लूटिनेशन एवं लेटेक्स परीक्षण", listOf("Widal (Tube/Slide), Paul-Bunnell, Weil-Felix (Heterophile)" to "विडाल, पॉल-बनेल, वाइल-फेलिक्स", "Passive Latex Agglutination: CRP, RA Factor, ASO" to "लेटेक्स एग्लूटिनेशन: CRP, RF, ASO"))
            ),
            hyEn = listOf("Prozone phenomenon is caused by Antibody Excess and gives a false-negative result (fixed by diluting serum).", "Precipitation involves SOLUBLE antigen; Agglutination involves PARTICULATE antigen.", "VDRL & RPR are Slide Flocculation (precipitation) tests using Cardiolipin antigen."),
            hyHi = listOf("प्रोजोन प्रभाव एंटीबॉडी की अधिकता से होता है और फॉल्स निगेटिव देता है।", "VDRL और RPR कार्डियोलिपिन एंटीजन पर आधारित स्लाइड फ्लोकुलेशन टेस्ट हैं।"),
            revEn = listOf("Agglutination is more sensitive than Precipitation; IgM is the best agglutinating antibody.", "Mancini Radial Immunodiffusion ring diameter^2 is proportional to antigen concentration."),
            revHi = listOf("एग्लूटिनेशन, प्रेसिपिटेशन की तुलना में अधिक संवेदनशील है।")
        ),
        quickChapter(
            id = "immuno_ab_elisa_serology",
            subjectId = "immunology_serology",
            unitName = "Unit 2: Antigen-Antibody Reactions",
            order = 5,
            titleEn = "ELISA, CLIA, RIA, Immunofluorescence & Rapid Lateral Flow (ICT)",
            titleHi = "एलिसा (ELISA), CLIA, RIA, इम्यूनोफ्लोरेसेंस एवं रैपिड कार्ड (ICT)",
            summaryEn = "Enzyme-Linked Immunosorbent Assay (Direct, Indirect, Sandwich, Competitive; HRP + TMB substrate read at 450 nm), Chemiluminescence (CLIA — high sensitivity automation), Radioimmunoassay (RIA — Yalow & Berson), Immunofluorescence (Direct vs Indirect using FITC), Western Blot, and Rapid Immunochromatographic Cards (ICT).",
            summaryHi = "ELISA (डायरेक्ट, इनडायरेक्ट, सैंडविच, कॉम्पिटिटिव; 450 nm), CLIA, RIA, इम्यूनोफ्लोरेसेंस (FITC), वेस्टर्न ब्लॉट एवं रैपिड लेटरल फ्लो कार्ड।",
            principleEn = "In Sandwich ELISA, capture antibody binds target antigen (e.g., HBsAg, Dengue NS1) and HRP-conjugated detector antibody oxidizes TMB substrate (blue -> yellow with H2SO4 stop solution, read at 450 nm). CLIA measures emitted light photons (RLU).",
            principleHi = "सैंडविच ELISA में एंटीजन दो एंटीबॉडी के बीच फंसता है और HRP + TMB से रंग बनता है (450 nm)। CLIA में प्रकाश उत्सर्जन मापा जाता है।",
            procedureEn = "Include Blank, Negative Control, Positive Control & Calibrators on every ELISA plate; wash thoroughly between incubations to remove unbound conjugate; calculate Cut-Off OD and read at 450 nm (ref 620 nm).",
            procedureHi = "हर ELISA प्लेट में ब्लैंक, निगेटिव व पॉजिटिव कंट्रोल चलाएं, अच्छी वाशिंग करें और 450 nm पर OD पढ़ें।",
            topicPairs = listOf(
                Triple("ELISA Types & Wavelength", "ELISA के प्रकार एवं तरंगदैर्घ्य", listOf("Indirect ELISA = Antibody detection (HIV, HCV); Sandwich = Antigen (HBsAg, NS1)" to "इनडायरेक्ट = एंटीबॉडी (HIV); सैंडविच = एंटीजन (HBsAg)", "HRP + TMB + H2SO4 stop -> Yellow measured at 450 nm" to "HRP + TMB -> 450 nm पर मापन")),
                Triple("CLIA, Western Blot & Rapid ICT", "CLIA, वेस्टर्न ब्लॉट एवं रैपिड कार्ड (ICT)", listOf("CLIA: Chemiluminescence (Acridinium/Luminol) — highest automation sensitivity" to "CLIA: प्रकाश आधारित उच्च संवेदनशीलता", "ICT (Lateral Flow): Colloidal gold conjugate, Control line validates test" to "रैपिड ICT कार्ड: कंट्रोल लाइन वैधता जांचती है"))
            ),
            headers = listOf("Assay", "Label / Signal", "Primary Clinical Use"),
            rows = listOf(
                ComparisonTableRow("Indirect ELISA", "HRP / ALP Enzyme + TMB", "Anti-HIV, Anti-HCV, IgM/IgG antibodies"),
                ComparisonTableRow("Sandwich ELISA", "HRP Enzyme + TMB (450 nm)", "HBsAg, Dengue NS1, Hormones"),
                ComparisonTableRow("CLIA / ECLIA", "Light photon emission (RLU)", "Automated Thyroid, HIV, Cardiac, Tumor markers"),
                ComparisonTableRow("Rapid ICT Card", "Colloidal Gold nanoparticles", "Point-of-care Malaria, Dengue, hCG, HIV, HBsAg")
            ),
            hyEn = listOf("TMB + H2SO4 stop solution in ELISA is read at 450 nm.", "Sandwich ELISA is best for detecting ANTIGENS (HBsAg, NS1); Indirect ELISA detects ANTIBODIES (HIV, HCV).", "In Rapid ICT cards, absence of the Control (C) line makes the test INVALID regardless of the Test (T) line."),
            hyHi = listOf("ELISA में TMB + H2SO4 का मापन 450 nm पर किया जाता है।", "रैपिड कार्ड में कंट्रोल (C) लाइन न आने पर टेस्ट अमान्य (Invalid) माना जाता है।"),
            revEn = listOf("RIA was invented by Rosalyn Yalow & Solomon Berson (uses I-125 radioisotope).", "Western Blot separates proteins by SDS-PAGE before antibody probing."),
            revHi = listOf("RIA का आविष्कार यालो और बर्सन ने किया था।")
        ),
        quickChapter(
            id = "immuno_hypersensitivity",
            subjectId = "immunology_serology",
            unitName = "Unit 3: Clinical Immunology",
            order = 6,
            titleEn = "Hypersensitivity Reactions (Type I, II, III & IV)",
            titleHi = "अतिसंवेदनशीलता अभिक्रियाएं (टाइप I, II, III एवं IV)",
            summaryEn = "Gell & Coombs classification: Type I (Immediate IgE / Mast cell — Anaphylaxis, Asthma, Casoni), Type II (Cytotoxic IgG/IgM — Transfusion reaction, HDN, AIHA, Goodpasture), Type III (Immune Complex — Arthus, Serum sickness, SLE, PSGN), and Type IV (Delayed Cell-Mediated T-cell — Mantoux/Tuberculin test, Contact dermatitis).",
            summaryHi = "जेल व कूम्ब्स वर्गीकरण: टाइप I (IgE एलर्जी), टाइप II (साइटोटॉक्सिक — रक्त आधान/HDN), टाइप III (इम्यून कॉम्प्लेक्स — SLE) एवं टाइप IV (विलंबित T-सेल — मैंटू टेस्ट)।",
            principleEn = "Mnemonic 'ACID': Type I = Anaphylactic (IgE), Type II = Cytotoxic (IgG/IgM), Type III = Immune-complex (IgG/IgM), Type IV = Delayed (T-cells — ONLY antibody-independent type).",
            principleHi = "ACID ट्रिक: I = एलर्जी (IgE), II = साइटोटॉक्सिक, III = इम्यून कॉम्प्लेक्स, IV = विलंबित (केवल T-कोशिका आधारित, बिना एंटीबॉडी)।",
            procedureEn = "Mantoux test: Inject 0.1 mL (5 TU PPD) intradermally on forearm; measure transverse INDURATION (not erythema) after 48-72 hours.",
            procedureHi = "मैंटू टेस्ट में 0.1 mL PPD इंट्राडर्मल लगाकर 48-72 घंटे बाद कठोरता (Induration) का व्यास mm में मापें।",
            topicPairs = listOf(
                Triple("Type I, II & III (Antibody-Mediated)", "टाइप I, II एवं III (एंटीबॉडी आधारित)", listOf("Type I: IgE + Mast cell Histamine (Anaphylaxis, Atopy)" to "टाइप I: IgE व हिस्टामाइन (एनाफिलेक्सिस)", "Type II: ABO mismatch, Rh HDN; Type III: SLE, Arthus" to "टाइप II: ABO/Rh रिएक्शन; टाइप III: SLE")),
                Triple("Type IV (Delayed T-Cell Mediated)", "टाइप IV (विलंबित T-सेल आधारित)", listOf("Mantoux (Tuberculin) test — read induration at 48-72 hr" to "मैंटू टेस्ट — 48-72 घंटे पर इंड्यूरेशन मापें", "Contact Dermatitis, Granuloma (TB, Leprosy)" to "कॉन्टैक्ट डर्मेटाइटिस एवं ग्रैनुलोमा"))
            ),
            hyEn = listOf("Type IV Hypersensitivity (Mantoux test) is the ONLY cell-mediated (T-cell) reaction; Types I-III are antibody-mediated.", "In Mantoux test, measure INDURATION (hard swelling), NOT redness, at 48-72 hours.", "ABO transfusion mismatch and Rh HDN are classic Type II Cytotoxic reactions."),
            hyHi = listOf("टाइप IV (मैंटू टेस्ट) एकमात्र T-कोशिका आधारित अतिसंवेदनशीलता है।", "मैंटू टेस्ट में 48-72 घंटे बाद लालिमा नहीं बल्कि कठोरता (Induration) मापी जाती है।"),
            revEn = listOf("Serum total IgE & skin prick test evaluate Type I allergy.", "Type III immune complexes deposit in glomerular & vascular basement membranes."),
            revHi = listOf("सीरम IgE से टाइप I एलर्जी की जांच होती है।")
        ),
        quickChapter(
            id = "immuno_autoimmunity",
            subjectId = "immunology_serology",
            unitName = "Unit 3: Clinical Immunology",
            order = 7,
            titleEn = "Autoimmune Diseases & Autoantibody Serology (ANA, RF, Anti-CCP)",
            titleHi = "ऑटोइम्यून रोग एवं ऑटोएंटीबॉडी सीरोलॉजी (ANA, RF, Anti-CCP)",
            summaryEn = "Mechanisms of self-tolerance & autoimmunity, SLE diagnostic markers (ANA by HEp-2 IIF — most sensitive; Anti-dsDNA & Anti-Smith — most specific), Rheumatoid Arthritis (RF = IgM against Fc of IgG; Anti-CCP — most specific), Hashimoto Thyroiditis (Anti-TPO), Celiac Disease (Anti-tTG IgA), and Vasculitis (c-ANCA, p-ANCA).",
            summaryHi = "SLE (ANA सर्वाधिक संवेदनशील; Anti-dsDNA व Anti-Sm सर्वाधिक विशिष्ट), रुमेटॉयड आर्थराइटिस (RF व Anti-CCP), Anti-TPO, Anti-tTG एवं ANCA।",
            principleEn = "Indirect Immunofluorescence (IIF) on HEp-2 cells is the gold standard for ANA screening, revealing Homogeneous, Speckled, Nucleolar, or Centromere nuclear patterns.",
            principleHi = "HEp-2 कोशिकाओं पर इनडायरेक्ट इम्यूनोफ्लोरेसेंस (IIF) ANA जांच का स्वर्ण मानक है।",
            procedureEn = "Screen SLE with ANA (HEp-2 IIF) and confirm with Anti-dsDNA/ENA panel; screen RA with RF latex/nephelometry and confirm with Anti-CCP ELISA.",
            procedureHi = "SLE के लिए ANA स्क्रीनिंग व Anti-dsDNA/Anti-Sm पुष्टि तथा RA के लिए RF व Anti-CCP परीक्षण करें।",
            topicPairs = listOf(
                Triple("SLE & Rheumatoid Arthritis Markers", "SLE एवं रुमेटॉयड आर्थराइटिस मार्कर", listOf("SLE: ANA (Most sensitive), Anti-Smith & Anti-dsDNA (Most specific)" to "SLE: ANA (संवेदनशील), Anti-Sm व Anti-dsDNA (विशिष्ट)", "RA: Rheumatoid Factor (IgM anti-IgG Fc) & Anti-CCP (Most specific)" to "RA: RF एवं Anti-CCP (सर्वाधिक विशिष्ट)")),
                Triple("Organ-Specific Autoantibodies", "अंग-विशिष्ट ऑटोएंटीबॉडी", listOf("Hashimoto: Anti-TPO; Graves: TSI/TRAB; Celiac: Anti-tTG IgA" to "हाशिमोटो: Anti-TPO; सीलिएक: Anti-tTG IgA", "c-ANCA (GPA/Wegener's) & p-ANCA (MPA)" to "c-ANCA व p-ANCA (वैस्कुलाइटिस)"))
            ),
            hyEn = listOf("ANA on HEp-2 cells is the most sensitive screening test for SLE; Anti-Smith (Anti-Sm) is the most specific.", "Anti-CCP is the most specific serological marker for Rheumatoid Arthritis.", "Rheumatoid Factor (RF) is classically an IgM antibody directed against the Fc portion of IgG."),
            hyHi = listOf("SLE में ANA सबसे संवेदनशील और Anti-Smith व Anti-dsDNA सबसे विशिष्ट हैं।", "रुमेटॉयड आर्थराइटिस का सबसे विशिष्ट मार्कर Anti-CCP है।"),
            revEn = listOf("Anti-dsDNA titers correlate with SLE disease activity & lupus nephritis.", "Anti-tTG (Tissue Transglutaminase) IgA screens for Celiac disease."),
            revHi = listOf("सीलिएक रोग के लिए Anti-tTG IgA जांच होती है।")
        ),
        quickChapter(
            id = "immuno_routine_serology",
            subjectId = "immunology_serology",
            unitName = "Unit 4: Diagnostic Serology",
            order = 8,
            titleEn = "Routine Serology Tests (Widal, VDRL/RPR, CRP, ASO, RA, Weil-Felix)",
            titleHi = "रूटीन सीरोलॉजी परीक्षण (विडाल, VDRL/RPR, CRP, ASO, RA, वाइल-फेलिक्स)",
            summaryEn = "Principle, reagents, cut-off titers, and interpretation of Widal (Salmonella TO/TH/AH/BH), VDRL (heated serum 56 C, 180 rpm 4 min, microscopic) vs RPR (unheated serum, charcoal particles, naked eye), CRP (acute phase protein), ASO (post-streptococcal rheumatic fever >200 IU/mL), and Weil-Felix (Proteus OX19/OX2/OXK for Rickettsia).",
            summaryHi = "विडाल (TO/TH), VDRL (56 C गर्म सीरम) बनाम RPR (चारकोल कण), CRP, ASO (>200 IU/mL) एवं वाइल-फेलिक्स परीक्षण की विधि व व्याख्या।",
            principleEn = "VDRL uses cardiolipin-lecithin-cholesterol antigen reacting with reagin antibodies; RPR adds carbon/charcoal particles so flocculation is visible macroscopically without a microscope.",
            principleHi = "VDRL में कार्डियोलिपिन एंटीजन सूक्ष्मदर्शी से देखा जाता है; RPR में चारकोल कण मिलाने से यह नग्न आंखों से दिखता है।",
            procedureEn = "For VDRL: Inactivate serum at 56 C for 30 min, rotate slide at 180 rpm for 4 min, read at 10x. For Widal tube test: Incubate O (37 C overnight) and H (50 C 2 hr / 37 C) and note 4-fold rise in paired sera.",
            procedureHi = "VDRL में सीरम को 56 C पर 30 मिनट निष्क्रिय कर 180 rpm पर 4 मिनट घुमाकर 10x पर पढ़ें। विडाल में युग्मित सीरम में 4-गुना वृद्धि महत्वपूर्ण है।",
            topicPairs = listOf(
                Triple("Widal & Syphilis (VDRL / RPR / TPHA)", "विडाल एवं सिफलिस (VDRL / RPR / TPHA)", listOf("Widal: O = Somatic (granular), H = Flagellar (floccular)" to "विडाल: O (दैहिक) व H (कशाभिक) एंटीजन", "VDRL (Heated serum, microscope) vs RPR (Unheated, charcoal)" to "VDRL (गर्म सीरम) बनाम RPR (चारकोल कण)")),
                Triple("Acute Phase & Streptococcal Serology", "CRP, ASO एवं वाइल-फेलिक्स", listOf("CRP > 6 mg/L (Latex); hs-CRP assesses cardiovascular risk" to "CRP > 6 mg/L; हृदय जोखिम हेतु hs-CRP", "ASO > 200 IU/mL (Rheumatic fever); Weil-Felix OXK = Scrub Typhus" to "ASO > 200 IU/mL; OXK = स्क्रब टाइफस"))
            ),
            ranges = listOf(
                ReferenceRangeRow("CRP (Qualitative Latex)", "< 6 mg/L (Negative)", "Rapidly rises within 6-12 hr of inflammation"),
                ReferenceRangeRow("ASO Titer", "< 200 IU/mL", "Elevated in Acute Rheumatic Fever")
            ),
            hyEn = listOf("VDRL requires heat inactivation of serum at 56 C for 30 min; RPR uses unheated serum/plasma with charcoal.", "Widal O agglutination is chalky/granular (recent infection); H agglutination is loose/cottony/floccular.", "Weil-Felix OXK positivity indicates Scrub Typhus (Orientia tsutsugamushi)."),
            hyHi = listOf("VDRL में सीरम को 56 C पर गर्म करते हैं जबकि RPR में चारकोल कणों के कारण गर्म नहीं करना पड़ता।", "वाइल-फेलिक्स में OXK पॉजिटिव स्क्रब टाइफस दर्शाता है।"),
            revEn = listOf("Biological False Positive (BFP) VDRL occurs in SLE, Leprosy, Malaria, Pregnancy.", "Single Widal titer is less reliable than a 4-fold rise in paired sera 7-10 days apart."),
            revHi = listOf("SLE, कुष्ठ, मलेरिया व गर्भावस्था में VDRL फॉल्स पॉजिटिव आ सकता है।")
        ),
        quickChapter(
            id = "immuno_vaccines_immunodeficiency",
            subjectId = "immunology_serology",
            unitName = "Unit 4: Diagnostic Serology",
            order = 9,
            titleEn = "Vaccines, Universal Immunization Schedule & Immunodeficiency",
            titleHi = "टीके (वैक्सीन), सार्वभौमिक टीकाकरण एवं इम्यूनोडेफिशिएंसी",
            summaryEn = "Live attenuated vaccines (BCG, OPV, MMR, Rotavirus, Yellow fever) vs Killed/Inactivated (IPV, Rabies, Covaxin) vs Subunit/Recombinant (Hepatitis B, HPV) vs Toxoids (TT, Diphtheria), Cold Chain (2-8 C, Vaccine Vial Monitor — VVM), and Primary vs Secondary Immunodeficiencies (SCID, Bruton's, DiGeorge, HIV/AIDS).",
            summaryHi = "जीवित क्षीण टीके (BCG, OPV, MMR), मृत टीके (IPV, रेबीज), रिकॉम्बिनेंट (हेपेटाइटिस B), कोल्ड चेन (2-8 C, VVM) एवं इम्यूनोडेफिशिएंसी।",
            principleEn = "Live attenuated vaccines replicate weakly to induce strong cellular + humoral immunity (contraindicated in severe immunodeficiency & pregnancy). VVM heat-sensitive label indicates cumulative heat exposure.",
            principleHi = "जीवित टीके मजबूत प्रतिरक्षा देते हैं पर गर्भावस्था/गंभीर इम्यूनोडेफिशिएंसी में वर्जित हैं। VVM टीके पर गर्मी के प्रभाव को दर्शाता है।",
            procedureEn = "Maintain vaccine cold chain at +2 C to +8 C in ILR (Ice-Lined Refrigerator); verify VVM inner square is lighter than outer circle before administration.",
            procedureHi = "ILR में टीकों को +2 से +8 C पर रखें और उपयोग से पहले VVM का भीतरी वर्ग हल्का होना जांचें।",
            topicPairs = listOf(
                Triple("Vaccine Types & Cold Chain", "टीकों के प्रकार एवं कोल्ड चेन", listOf("Live: BCG, OPV, MMR, Rotavirus; Recombinant: Hepatitis B" to "जीवित: BCG, OPV, MMR; रिकॉम्बिनेंट: हेपेटाइटिस B", "Cold Chain: +2 to +8 C (ILR); VVM Stage 1 & 2 usable" to "कोल्ड चेन: +2 से +8 C; VVM स्टेज 1 व 2 उपयोगी")),
                Triple("Immunodeficiency Disorders", "इम्यूनोडेफिशिएंसी विकार", listOf("DiGeorge (T-cell / 22q11), Bruton's (B-cell), SCID (Both)" to "डिजॉर्ज (T-सेल), ब्रूटन (B-सेल), SCID (दोनों)", "HIV/AIDS: Most common secondary immunodeficiency (CD4 depletion)" to "HIV/AIDS: सबसे सामान्य द्वितीयक इम्यूनोडेफिशिएंसी"))
            ),
            hyEn = listOf("Hepatitis B vaccine is a recombinant subunit vaccine (HBsAg produced in yeast); mandatory for all lab technicians (0, 1, 6 months).", "Most heat-sensitive vaccine = OPV; Most freeze-sensitive vaccine = Hepatitis B / DPT / TT.", "Shake test detects accidental freezing of Aluminum-adsorbed vaccines (DPT, TT, Hep B)."),
            hyHi = listOf("हेपेटाइटिस B टीका (0, 1, 6 माह) सभी लैब कर्मियों के लिए अनिवार्य है।", "शेक टेस्ट से पता चलता है कि टीका गलती से जम (freeze) तो नहीं गया।"),
            revEn = listOf("VVM Stage 3 & 4 (inner square matches or darker than outer circle) = DISCARD vaccine.", "BCG is reconstituted with Normal Saline and used within 4 hours."),
            revHi = listOf("VVM स्टेज 3 व 4 होने पर टीका उपयोग न करें।")
        ),
        quickChapter(
            id = "immuno_monoclonal_tumor_markers",
            subjectId = "immunology_serology",
            unitName = "Unit 4: Diagnostic Serology",
            order = 10,
            titleEn = "Monoclonal Antibodies (Hybridoma), Tumor Markers & Transplant Immunology",
            titleHi = "मोनोक्लोनल एंटीबॉडी (हाइब्रिडोमा), ट्यूमर मार्कर एवं ट्रांसप्लांट इम्यूनोलॉजी",
            summaryEn = "Kohler & Milstein Hybridoma technology (Immunized B-cell + Myeloma cell fused via PEG, selected in HAT medium), Serum Tumor Markers (PSA, CA-125, AFP, CEA, CA 19-9, Beta-hCG), and Graft Rejection types (Hyperacute, Acute, Chronic) & HLA Crossmatching.",
            summaryHi = "कोहलर-मिलस्टीन हाइब्रिडोमा तकनीक (HAT माध्यम), प्रमुख ट्यूमर मार्कर (PSA, CA-125, AFP, CEA, CA 19-9) एवं ऑर्गन ट्रांसप्लांट रिजेक्शन।",
            principleEn = "In Hybridoma HAT medium (Hypoxanthine, Aminopterin, Thymidine), Aminopterin blocks de novo DNA synthesis; unfused myeloma cells (HGPRT-) die, unfused B-cells die naturally, leaving ONLY immortal antibody-secreting Hybridomas.",
            principleHi = "HAT माध्यम में केवल हाइब्रिडोमा कोशिकाएं जीवित रहती हैं और एक ही एपिटोप के प्रति शुद्ध मोनोक्लोनल एंटीबॉडी बनाती हैं।",
            procedureEn = "Measure tumor markers serially via CLIA/ELISA on the SAME analyzer platform to monitor treatment response and cancer recurrence (not standalone screening except PSA in select cohorts).",
            procedureHi = "कैंसर उपचार की निगरानी हेतु एक ही एनालाइजर (CLIA/ELISA) पर क्रमिक ट्यूमर मार्कर जांचें।",
            topicPairs = listOf(
                Triple("Hybridoma Technology", "हाइब्रिडोमा तकनीक (मोनोक्लोनल एंटीबॉडी)", listOf("Kohler & Milstein (1975): Spleen B-cell + HGPRT- Myeloma + PEG" to "कोहलर व मिलस्टीन: B-सेल + मायलोमा + PEG फ्यूजन", "HAT Medium selects only Hybridoma clones" to "HAT माध्यम केवल हाइब्रिडोमा का चयन करता है")),
                Triple("Major Clinical Tumor Markers", "प्रमुख नैदानिक ट्यूमर मार्कर", listOf("PSA (Prostate), CA-125 (Ovarian), AFP (Liver/HCC)" to "PSA (प्रोस्टेट), CA-125 (ओवरी), AFP (लिवर)", "CEA (Colorectal), CA 19-9 (Pancreas), Beta-hCG (Choriocarcinoma)" to "CEA (कोलन), CA 19-9 (पैंक्रियाज), Beta-hCG"))
            ),
            headers = listOf("Tumor Marker", "Associated Malignancy", "Normal Cut-off"),
            rows = listOf(
                ComparisonTableRow("PSA (Total)", "Prostate Carcinoma", "< 4.0 ng/mL"),
                ComparisonTableRow("CA-125", "Ovarian Epithelial Cancer", "< 35 U/mL"),
                ComparisonTableRow("AFP", "Hepatocellular Carcinoma & Yolk Sac", "< 10 ng/mL"),
                ComparisonTableRow("CA 19-9", "Pancreatic & Biliary Carcinoma", "< 37 U/mL"),
                ComparisonTableRow("CEA", "Colorectal & GI Carcinoma", "< 3-5 ng/mL")
            ),
            hyEn = listOf("HAT medium (Hypoxanthine, Aminopterin, Thymidine) selects Hybridoma cells producing Monoclonal Antibodies.", "Hyperacute graft rejection occurs within minutes-hours due to preformed ABO or anti-HLA antibodies.", "AFP = Hepatocellular Carcinoma; CA-125 = Ovarian; CA 19-9 = Pancreatic; PSA = Prostate."),
            hyHi = listOf("मोनोक्लोनल एंटीबॉडी निर्माण में हाइब्रिडोमा चयन हेतु HAT माध्यम उपयोग होता है।", "PSA प्रोस्टेट, CA-125 ओवरी, AFP लिवर व CA 19-9 पैंक्रियाज कैंसर के मार्कर हैं।"),
            revEn = listOf("Polyclonal antibodies recognize multiple epitopes; Monoclonal recognize a single epitope.", "Tumor markers are primarily used to monitor therapy & detect relapse."),
            revHi = listOf("मोनोक्लोनल एंटीबॉडी केवल एक विशिष्ट एपिटोप से जुड़ते हैं।")
        )
    )
}
