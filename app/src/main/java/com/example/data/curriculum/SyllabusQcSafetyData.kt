package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 11: Lab QC & QA (9 chapters)
 * and Subject 12: Lab Safety & Biomedical Waste Management (8 chapters).
 */
object SyllabusQcSafetyData {

    val chapters: List<SyllabusChapter> = listOf(
        // ================= SUBJECT 11: LAB QC & QA =================
        quickChapter(
            id = "qc_total_testing_process",
            subjectId = "lab_qc_qa",
            unitName = "Unit 1: Quality Management System",
            order = 1,
            titleEn = "Total Testing Process (Pre-Analytical, Analytical & Post-Analytical Phases)",
            titleHi = "टोटल टेस्टिंग प्रोसेस (प्री-एनालिटिकल, एनालिटिकल एवं पोस्ट-एनालिटिकल चरण)",
            summaryEn = "Pre-analytical phase (patient prep, ID, collection, transport — accounts for 60-70% of ALL lab errors), Analytical phase (calibration, IQC, analyzer run — ~10-15%), Post-analytical phase (report validation, critical value call-back, TAT — ~15-25%), and Quality Indicators.",
            summaryHi = "प्री-एनालिटिकल (60-70% त्रुटियाँ — सैंपल संग्रहण व पहचान), एनालिटिकल (~10-15%) एवं पोस्ट-एनालिटिकल चरण (रिपोर्ट सत्यापन, क्रिटिकल वैल्यू, TAT)।",
            principleEn = "Quality Assurance (QA) encompasses all 3 phases end-to-end; Quality Control (QC) monitors the analytical phase specifically. Pre-analytical errors dominate total lab errors.",
            principleHi = "क्वालिटी एश्योरेंस (QA) तीनों चरणों को समाहित करता है; क्वालिटी कंट्रोल (QC) मुख्यतः एनालिटिकल चरण की निगरानी करता है।",
            procedureEn = "Use 2 unique patient identifiers, barcode labels, strict specimen rejection criteria, automated delta checks, and documented critical value read-back to minimize errors across all 3 phases.",
            procedureHi = "दो रोगी पहचान, बारकोड लेबलिंग, सख्त सैंपल रिजेक्शन नियम व क्रिटिकल वैल्यू रीड-बैक अपनाएं।",
            topicPairs = listOf(
                Triple("Error Distribution Across 3 Phases", "तीनों चरणों में त्रुटि का वितरण", listOf("Pre-analytical = 60-70% (Hemolysis, wrong tube, mislabeling)" to "प्री-एनालिटिकल = 60-70% (हीमोलिसिस, गलत ट्यूब/लेबल)", "Analytical = ~10-15%; Post-analytical = ~15-25%" to "एनालिटिकल ~10-15%; पोस्ट-एनालिटिकल ~15-25%")),
                Triple("Turnaround Time (TAT) & Critical Values", "TAT एवं क्रिटिकल (पैनिक) वैल्यू रिपोर्टिंग", listOf("TAT = Time from sample receipt/collection to verified report" to "TAT = नमूना प्राप्ति से सत्यापित रिपोर्ट तक का समय", "Critical Value (e.g. K+ >6.5, Glu <40): Immediate phone call + Read-back" to "क्रिटिकल वैल्यू: तत्काल डॉक्टर को कॉल व रीड-बैक लॉग"))
            ),
            hyEn = listOf("Pre-analytical phase accounts for the MAJORITY (60-70%) of all clinical laboratory errors.", "Hemolysis is the single most common reason for pre-analytical specimen rejection.", "Every Critical (Panic) Value must be communicated immediately to the clinician with documented Read-Back."),
            hyHi = listOf("प्रयोगशाला की सर्वाधिक (60-70%) त्रुटियाँ प्री-एनालिटिकल चरण में होती हैं।", "सैंपल रिजेक्शन का सबसे सामान्य कारण हीमोलिसिस है।"),
            revEn = listOf("QA = Process-oriented (all 3 phases); QC = Product/Result-oriented (analytical phase).", "Delta check compares a patient's current result with their recent previous result to catch mix-ups."),
            revHi = listOf("डेल्टा चेक रोगी की वर्तमान रिपोर्ट की पिछली रिपोर्ट से तुलना कर सैंपल मिक्स-अप पकड़ता है।")
        ),
        quickChapter(
            id = "qc_statistics_accuracy_precision",
            subjectId = "lab_qc_qa",
            unitName = "Unit 1: Quality Management System",
            order = 2,
            titleEn = "QC Statistics: Mean, SD, CV%, Accuracy, Precision, Sensitivity & Specificity",
            titleHi = "QC सांख्यिकी: माध्य (Mean), SD, CV%, सटीकता, परिशुद्धता, संवेदनशीलता एवं विशिष्टता",
            summaryEn = "Gaussian normal distribution (Mean +/- 1SD = 68.2%, +/- 2SD = 95.4%, +/- 3SD = 99.7%), Coefficient of Variation (CV% = SD/Mean x 100), Accuracy (closeness to true value — Systematic Error/Bias) vs Precision (reproducibility — Random Error), and Diagnostic Sensitivity, Specificity, PPV, NPV & ROC curve.",
            summaryHi = "गॉसियन वक्र (1SD 68%, 2SD 95%, 3SD 99.7%), CV%, एक्यूरेसी बनाम प्रिसिजन तथा नैदानिक संवेदनशीलता (Sensitivity) व विशिष्टता (Specificity)।",
            principleEn = "Sensitivity = TP / (TP + FN) — rules OUT disease when negative (SnNout; best for Screening). Specificity = TN / (TN + FP) — rules IN disease when positive (SpPin; best for Confirmatory tests).",
            principleHi = "सेंसिटिविटी = TP/(TP+FN) (स्क्रीनिंग हेतु उच्च); स्पेसिफिसिटी = TN/(TN+FP) (पुष्टि हेतु उच्च)। CV% = (SD/Mean) x 100।",
            procedureEn = "Establish laboratory mean and SD from at least 20 control replicates over 20 days; track CV% (lower CV% = higher precision).",
            procedureHi = "कम से कम 20 दिनों के QC आंकड़ों से Mean व SD निकालें; कम CV% बेहतर प्रिसिजन दर्शाता है।",
            topicPairs = listOf(
                Triple("Mean, SD, CV% & Accuracy vs Precision", "Mean, SD, CV% एवं एक्यूरेसी बनाम प्रिसिजन", listOf("CV% = (SD / Mean) x 100 — measures Imprecision" to "CV% = (SD / Mean) x 100 (कम CV% = बेहतर प्रिसिजन)", "Accuracy = True value (Systematic error); Precision = Repeatability (Random error)" to "एक्यूरेसी = सत्य मान; प्रिसिजन = दोहराव की समानता")),
                Triple("Diagnostic Sensitivity, Specificity, PPV & NPV", "संवेदनशीलता, विशिष्टता, PPV एवं NPV", listOf("Sensitivity = TP/(TP+FN) [Screening]; Specificity = TN/(TN+FP) [Confirmatory]" to "स्क्रीनिंग में उच्च सेंसिटिविटी; कन्फर्मेशन में उच्च स्पेसिफिसिटी", "PPV = TP/(TP+FP) increases with higher disease prevalence" to "रोग व्यापकता बढ़ने पर PPV बढ़ता है"))
            ),
            hyEn = listOf("Gaussian curve: +/- 1SD = 68.2%, +/- 2SD = 95.4%, +/- 3SD = 99.7%.", "CV% = (SD / Mean) x 100 — lower CV% means better Precision.", "High Sensitivity is required for SCREENING tests (e.g., HIV ELISA); High Specificity for CONFIRMATORY tests (e.g., Western Blot)."),
            hyHi = listOf("+/- 2SD में 95.4% और +/- 3SD में 99.7% मान आते हैं।", "स्क्रीनिंग टेस्ट की सेंसिटिविटी और कन्फर्मेटरी टेस्ट की स्पेसिफिसिटी उच्च होनी चाहिए।"),
            revEn = listOf("Systematic error affects Accuracy (Bias); Random error affects Precision (SD/CV).", "True Positive + False Negative = Total Diseased."),
            revHi = listOf("सिस्टमैटिक एरर एक्यूरेसी को और रैंडम एरर प्रिसिजन को प्रभावित करता है।")
        ),
        quickChapter(
            id = "qc_westgard_lj_nabl",
            subjectId = "lab_qc_qa",
            unitName = "Unit 2: IQC, Westgard Rules & EQAS",
            order = 3,
            titleEn = "Levey-Jennings Chart, Westgard Rules, Trend vs Shift & Six Sigma",
            titleHi = "लेवी-जेनिंग्स (LJ) चार्ट, वेस्टगार्ड नियम, ट्रेंड बनाम शिफ्ट एवं सिक्स सिग्मा",
            summaryEn = "Levey-Jennings (LJ) control chart plotting daily IQC values against Mean +/- 1SD, 2SD, 3SD; Westgard Multi-rules (1_2s Warning; 1_3s & R_4s Random Error; 2_2s, 4_1s, 10_x Systematic Error); Shift (abrupt jump — new reagent lot/calibrator) vs Trend (gradual drift — lamp/reagent deterioration); and Six Sigma = (TEa - |Bias|) / CV.",
            summaryHi = "लेवी-जेनिंग्स चार्ट, वेस्टगार्ड नियम (1_2s चेतावनी; 1_3s व R_4s रैंडम एरर; 2_2s, 4_1s, 10_x सिस्टमैटिक एरर), शिफ्ट बनाम ट्रेंड एवं सिक्स सिग्मा।",
            principleEn = "1_2s is ONLY a warning rule that triggers inspection of rejection rules. 1_3s and R_4s detect Random Error (pipetting bubbles, clot, voltage spike); 2_2s, 4_1s, and 10_x detect Systematic Error (calibration/reagent shift).",
            principleHi = "1_2s केवल चेतावनी नियम है। 1_3s व R_4s रैंडम एरर और 2_2s, 4_1s, 10_x सिस्टमैटिक एरर पकड़ते हैं।",
            procedureEn = "Run at least 2 levels of IQC (Normal + Pathological) daily; plot on LJ chart; if any Westgard rejection rule triggers, STOP reporting patient samples, perform Root Cause Analysis (RCA), recalibrate/fix, and re-run IQC until in control.",
            procedureHi = "प्रतिदिन 2 लेवल IQC चलाकर LJ चार्ट पर प्लॉट करें। वेस्टगार्ड नियम उल्लंघन पर रोगी रिपोर्ट रोकें और सुधार के बाद पुनः IQC चलाएं।",
            topicPairs = listOf(
                Triple("Westgard Rules (Warning, Random & Systematic)", "वेस्टगार्ड नियम (चेतावनी, रैंडम एवं सिस्टमैटिक)", listOf("1_2s = Warning ONLY | 1_3s & R_4s = Random Error Rejection" to "1_2s = चेतावनी | 1_3s व R_4s = रैंडम एरर", "2_2s, 4_1s, 10_x = Systematic Error Rejection" to "2_2s, 4_1s, 10_x = सिस्टमैटिक एरर")),
                Triple("LJ Shift vs Trend & Six Sigma", "LJ शिफ्ट बनाम ट्रेंड एवं सिक्स सिग्मा", listOf("Shift = Sudden abrupt jump (new calibrator/lot); Trend = Gradual drift (aging lamp/reagent)" to "शिफ्ट = अचानक उछाल; ट्रेंड = क्रमिक झुकाव", "Sigma = (TEa - |Bias|) / CV (>= 6 Sigma = World Class)" to "सिक्स सिग्मा = (TEa - |Bias|) / CV"))
            ),
            headers = listOf("Westgard Rule", "Error Type", "Action"),
            rows = listOf(
                ComparisonTableRow("1_2s", "Warning Only", "Inspect other Westgard rules (do not auto-reject)"),
                ComparisonTableRow("1_3s", "Random Error", "REJECT run (exceeds +/- 3SD)"),
                ComparisonTableRow("R_4s", "Random Error", "REJECT run (range between 2 controls > 4SD)"),
                ComparisonTableRow("2_2s / 4_1s / 10_x", "Systematic Error", "REJECT run -> Recalibrate / check reagent")
            ),
            hyEn = listOf("Westgard 1_2s is a WARNING rule only; 1_3s and R_4s detect RANDOM errors; 2_2s, 4_1s, and 10_x detect SYSTEMATIC errors.", "A sudden abrupt change on an LJ chart is a SHIFT (calibration/lot change); a gradual progressive drift is a TREND (reagent/lamp aging).", "Six Sigma metric formula: Sigma = (TEa% - |Bias%|) / CV%."),
            hyHi = listOf("1_2s केवल चेतावनी नियम है; 1_3s व R_4s रैंडम एरर और 2_2s, 4_1s, 10_x सिस्टमैटिक एरर दर्शाते हैं।", "LJ चार्ट पर अचानक बदलाव 'शिफ्ट' और धीरे-धीरे झुकाव 'ट्रेंड' कहलाता है।"),
            revEn = listOf("Never repeat QC blindly hoping it passes without checking reagent/bubble/calibration.", "Use third-party independent IQC controls (not the same manufacturer as calibrator)."),
            revHi = listOf("IQC विफल होने पर कारण जांचे बिना बार-बार रिपीट न करें।")
        ),
        quickChapter(
            id = "qc_eqas_pt_ilc",
            subjectId = "lab_qc_qa",
            unitName = "Unit 2: IQC, Westgard Rules & EQAS",
            order = 4,
            titleEn = "EQAS / Proficiency Testing (PT), SDI, Z-Score & Inter-Lab Comparison",
            titleHi = "EQAS / प्रोफिशिएंसी टेस्टिंग (PT), SDI, Z-स्कोर एवं ILC",
            summaryEn = "External Quality Assessment Scheme (EQAS / PT — CMC Vellore, AIIMS, Bio-Rad, CAP), Standard Deviation Index (SDI / Z-score = (Lab Result - Peer Group Mean) / Peer SD), Acceptable SDI (|Z| <= 2.0), Inter-Laboratory Comparison (ILC) when PT unavailable, and Root Cause Analysis for outliers.",
            summaryHi = "बाह्य गुणवत्ता मूल्यांकन (EQAS / PT — CMC वेल्लोर, AIIMS, CAP), Z-स्कोर / SDI (<= 2.0 स्वीकार्य), ILC एवं विचलन पर रूट कॉज विश्लेषण।",
            principleEn = "IQC monitors day-to-day PRECISION; EQAS/PT evaluates long-term ACCURACY (Bias) against peer laboratories using identical methods. Z-score = (Your Value - Peer Mean) / Peer SD.",
            principleHi = "IQC दैनिक प्रिसिजन जांचता है, जबकि EQAS/PT अन्य प्रयोगशालाओं के समकक्ष एक्यूरेसी (बायस) का मूल्यांकन करता है।",
            procedureEn = "Treat EQAS blinded samples EXACTLY like routine patient specimens (never test in special duplicate or share with other labs!), submit results before deadline, and perform documented RCA + CAPA if |SDI| > 2.0.",
            procedureHi = "EQAS नमूने को सामान्य रोगी नमूने की तरह चलाएं; |Z-स्कोर| > 2.0 आने पर RCA व CAPA दर्ज करें।",
            topicPairs = listOf(
                Triple("EQAS / PT & Z-Score Interpretation", "EQAS / PT एवं Z-स्कोर व्याख्या", listOf("|Z-score| <= 2.0 = Satisfactory; 2.0-3.0 = Warning; > 3.0 = Unsatisfactory" to "|Z| <= 2.0 संतोषजनक; 2-3 चेतावनी; > 3 असंतोषजनक", "Major Indian EQAS providers: CMC Vellore (Biochem), AIIMS (Heme/Micro)" to "प्रमुख भारतीय EQAS: CMC वेल्लोर, AIIMS, RML")),
                Triple("Inter-Laboratory Comparison (ILC)", "इंटर-लैबोरेटरी तुलना (ILC)", listOf("Split patient samples tested across accredited peer labs when PT absent" to "जहाँ PT उपलब्ध न हो वहाँ स्प्लिट सैंपल से ILC करें", "Collusion/discussing PT answers with another lab is a serious violation" to "अन्य लैब से PT उत्तर साझा करना गंभीर उल्लंघन है"))
            ),
            hyEn = listOf("IQC primarily assesses PRECISION; EQAS/PT assesses ACCURACY against peer group means.", "Acceptable EQAS Z-score / SDI is within -2.0 to +2.0 (|Z| > 3.0 is unsatisfactory).", "EQAS samples MUST be processed exactly like routine patient samples (no special treatment)."),
            hyHi = listOf("IQC प्रिसिजन और EQAS/PT एक्यूरेसी (सटीकता) का मूल्यांकन करता है।", "EQAS में स्वीकार्य Z-स्कोर / SDI सीमा -2.0 से +2.0 है।"),
            revEn = listOf("SDI = (Lab Result - Peer Mean) / Peer Group SD.", "Document RCA & CAPA for every unsatisfactory EQAS score."),
            revHi = listOf("असंतोषजनक EQAS स्कोर पर RCA व CAPA दस्तावेज अनिवार्य है।")
        ),
        quickChapter(
            id = "qc_iso_15189_nabl",
            subjectId = "lab_qc_qa",
            unitName = "Unit 3: Accreditation & Documentation",
            order = 5,
            titleEn = "ISO 15189:2022 Standard, NABL Accreditation & Laboratory Audits",
            titleHi = "ISO 15189:2022 मानक, NABL मान्यता एवं लैब ऑडिट",
            summaryEn = "ISO 15189:2022 (Requirements for Quality & Competence of Medical Laboratories — risk-based approach replacing 2012 edition), NABL (National Accreditation Board for Testing and Calibration Laboratories, QCI India), 4-level Document Hierarchy (Quality Manual, Procedures, SOPs, Records), Internal Audit, Management Review, and Non-Conformity (NC) / CAPA.",
            summaryHi = "ISO 15189:2022 (मेडिकल लैब हेतु अंतर्राष्ट्रीय मानक), NABL (भारत में QCI के अंतर्गत), दस्तावेज पदानुक्रम (SOP, रिकॉर्ड), आंतरिक ऑडिट एवं CAPA।",
            principleEn = "ISO 15189 is the global standard specifically for Medical Laboratories (ISO 17025 is for general testing/calibration labs; ISO 9001 is generic quality management). NABL grants accreditation in India.",
            principleHi = "ISO 15189 विशेष रूप से मेडिकल लैब का मानक है (ISO 17025 सामान्य टेस्टिंग लैब के लिए)। भारत में NABL मान्यता प्रदान करता है।",
            procedureEn = "Maintain controlled SOPs (with Version number, Effective date, Author & Approver signatures), conduct annual Internal Audits, close Non-Conformities via Root Cause Analysis (5 Whys/Fishbone) and CAPA.",
            procedureHi = "नियंत्रित SOP (संस्करण व तिथि सहित), वार्षिक आंतरिक ऑडिट तथा नॉन-कन्फॉर्मिटी पर RCA व CAPA बनाए रखें।",
            topicPairs = listOf(
                Triple("ISO 15189 & NABL Accreditation", "ISO 15189 एवं NABL मान्यता", listOf("ISO 15189 = Medical Laboratories | ISO 17025 = Calibration/Testing Labs" to "ISO 15189 = मेडिकल लैब | ISO 17025 = कैलिब्रेशन लैब", "NABL operates under Quality Council of India (QCI)" to "NABL, क्वालिटी काउंसिल ऑफ इंडिया (QCI) के अंतर्गत कार्य करता है")),
                Triple("Document Control, Audits & CAPA", "दस्तावेज नियंत्रण, ऑडिट एवं CAPA", listOf("CAPA = Corrective Action & Preventive Action (eliminates root cause)" to "CAPA = सुधारात्मक एवं निवारक कार्यवाही", "Document Hierarchy: Quality Manual -> Procedures -> SOPs -> Forms/Records" to "गुणवत्ता मैनुअल -> प्रक्रियाएं -> SOP -> रिकॉर्ड"))
            ),
            hyEn = listOf("ISO 15189 (latest 2022 edition) is the international accreditation standard for Medical Laboratories.", "NABL (National Accreditation Board for Testing and Calibration Laboratories) is India's accreditation body under QCI.", "CAPA stands for Corrective Action and Preventive Action."),
            hyHi = listOf("मेडिकल प्रयोगशाला मान्यता के लिए अंतर्राष्ट्रीय मानक ISO 15189 है।", "भारत में लैब मान्यता NABL (QCI) द्वारा दी जाती है।"),
            revEn = listOf("Never use obsolete/uncontrolled photocopies of SOPs on lab benches.", "Internal audit is conducted at least once every 12 months."),
            revHi = listOf("बेंच पर केवल अद्यतन (Controlled) SOP ही रखें; पुराने संस्करण हटा दें।")
        ),
        quickChapter(
            id = "qc_method_validation_ranges",
            subjectId = "lab_qc_qa",
            unitName = "Unit 3: Accreditation & Documentation",
            order = 6,
            titleEn = "Method Validation, Reference Intervals, Linearity & Measurement Uncertainty",
            titleHi = "मेथड वैलिडेशन, रेफरेंस रेंज, लीनियरिटी एवं मेजरमेंट अनसर्टेन्टी (MU)",
            summaryEn = "Validation (new/lab-developed method) vs Verification (FDA/CE approved commercial kit — Precision, Accuracy, Linearity/AMR, Reference Range verification with 20 healthy subjects), Reference Interval establishment (120 healthy individuals, central 95% — 2.5th to 97.5th percentile), Limit of Detection (LoD), and Measurement Uncertainty (MU).",
            summaryHi = "मेथड वैलिडेशन बनाम वेरिफिकेशन, रेफरेंस रेंज स्थापना (120 स्वस्थ व्यक्ति, 95% सीमा) व सत्यापन (20 व्यक्ति), लीनियरिटी एवं मेजरमेंट अनसर्टेन्टी।",
            principleEn = "A biological Reference Interval represents the central 95% (2.5th to 97.5th percentile) of >= 120 reference healthy individuals (CLSI EP28). Verifying a manufacturer's range requires only 20 healthy subjects (<= 2 outside range).",
            principleHi = "नई रेफरेंस रेंज बनाने के लिए >= 120 स्वस्थ व्यक्ति (मध्य 95%) और पहले से बनी रेंज के सत्यापन हेतु 20 स्वस्थ व्यक्ति चाहिए।",
            procedureEn = "Before introducing a new kit/analyzer, verify Precision (within-run & between-run), Linearity (AMR), Carryover, and Reference Range (20 subjects) and calculate Measurement Uncertainty (MU) from IQC SD.",
            procedureHi = "नई किट शुरू करने से पहले प्रिसिजन, लीनियरिटी, कैरीओवर और 20 स्वस्थ व्यक्तियों पर रेफरेंस रेंज का सत्यापन करें।",
            topicPairs = listOf(
                Triple("Reference Intervals & CLSI Verification", "रेफरेंस इंटरवल एवं सत्यापन (CLSI)", listOf("Establish new range = >= 120 healthy individuals (central 95%)" to "नई रेंज स्थापना = >= 120 स्वस्थ व्यक्ति (95% सीमा)", "Verify existing manufacturer range = 20 healthy individuals" to "मौजूदा रेंज सत्यापन = 20 स्वस्थ व्यक्ति")),
                Triple("Linearity (AMR) & Measurement Uncertainty", "लीनियरिटी (AMR) एवं मेजरमेंट अनसर्टेन्टी", listOf("AMR = Analytical Measurement Range (dilute if result exceeds upper AMR)" to "AMR से ऊपर आने पर नमूने को तनुकृत (dilute) कर जांचें", "MU quantifies dispersion of quantitative results (ISO 15189 mandatory)" to "ISO 15189 में मेजरमेंट अनसर्टेन्टी (MU) अनिवार्य है"))
            ),
            hyEn = listOf("Establishing a new Biological Reference Interval requires at least 120 healthy reference individuals (central 95%).", "Verifying an existing manufacturer reference interval requires 20 healthy individuals.", "If a patient value exceeds the upper Linearity/AMR limit, dilute with recommended diluent and multiply by dilution factor."),
            hyHi = listOf("नई रेफरेंस रेंज के लिए कम से कम 120 और सत्यापन के लिए 20 स्वस्थ व्यक्ति आवश्यक हैं।", "लीनियरिटी सीमा से अधिक मान आने पर नमूने को डाइल्यूट कर गुणा करें।"),
            revEn = listOf("LoB (Limit of Blank) < LoD (Limit of Detection) <= LoQ (Limit of Quantitation).", "Calibration verification / AMR is performed every 6 months or after major repair."),
            revHi = listOf("LoB < LoD <= LoQ क्रम याद रखें।")
        ),
        quickChapter(
            id = "qc_inventory_reagents",
            subjectId = "lab_qc_qa",
            unitName = "Unit 4: Operations, Inventory & Ethics",
            order = 7,
            titleEn = "Inventory Control (FEFO/FIFO), Reagent Lot Verification & Cold Chain",
            titleHi = "इन्वेंटरी प्रबंधन (FEFO/FIFO), रीएजेंट लॉट सत्यापन एवं कोल्ड चेन",
            summaryEn = "FEFO (First Expired, First Out — preferred for reagents/kits) vs FIFO (First In, First Out), ABC & VED inventory analysis, Buffer/Safety stock, Lot-to-Lot parallel testing (testing old vs new reagent lot with QC & patient samples before switch), and Storage temperature zones (Room 15-25 C, Fridge 2-8 C, Freezer -20/-80 C).",
            summaryHi = "FEFO (पहले एक्सपायर, पहले उपयोग) बनाम FIFO, ABC/VED विश्लेषण, बफर स्टॉक, लॉट-टू-लॉट सत्यापन एवं भंडारण तापमान।",
            principleEn = "FEFO prevents reagent wastage by consuming shortest-expiry kits first. Lot-to-Lot verification confirms new reagent batches show no clinically significant shift compared to the previous lot.",
            principleHi = "FEFO पद्धति से पहले समाप्त होने वाली किट पहले उपयोग होती है। नया लॉट शुरू करने से पहले पुराने लॉट से तुलनात्मक जांच जरूरी है।",
            procedureEn = "Label EVERY reagent bottle upon opening with Date Opened, Expiry Date (or open-vial stability), and Initials; NEVER mix leftover old-lot reagent into a new-lot bottle!",
            procedureHi = "प्रत्येक खुली रीएजेंट बोतल पर खोलने की तिथि, एक्सपायरी व हस्ताक्षर लिखें; पुराने व नए लॉट को कभी आपस में न मिलाएं।",
            topicPairs = listOf(
                Triple("FEFO/FIFO & ABC/VED Analysis", "FEFO/FIFO एवं ABC/VED प्रबंधन", listOf("FEFO (First Expired First Out) is mandatory for diagnostic kits" to "डायग्नोस्टिक किट के लिए FEFO अनिवार्य है", "VED = Vital, Essential, Desirable; ABC = Annual consumption cost" to "VED (महत्व के आधार पर) व ABC (लागत के आधार पर)")),
                Triple("Reagent Acceptance & Lot-to-Lot Check", "रीएजेंट लॉट-टू-लॉट सत्यापन", listOf("Run parallel patient/QC samples before switching to a new reagent lot" to "नए लॉट पर स्विच करने से पहले समानांतर जांच करें", "Never top-up or pool two different reagent lots" to "दो अलग-अलग लॉट के रीएजेंट कभी न मिलाएं"))
            ),
            hyEn = listOf("FEFO (First Expired, First Out) is the preferred inventory method for laboratory reagents and blood bags.", "NEVER mix or pool reagents from two different Lot Numbers.", "VED inventory classification stands for Vital, Essential, and Desirable."),
            hyHi = listOf("लैब रीएजेंट के लिए FEFO (पहले एक्सपायर, पहले उपयोग) सर्वोत्तम प्रणाली है।", "दो अलग-अलग लॉट के रीएजेंट को कभी आपस में नहीं मिलाना चाहिए।"),
            revEn = listOf("Record Date Received, Date Opened, and Open-Vial Expiry on every reagent kit.", "Monitor reagent refrigerator temperatures (2-8 C) twice daily."),
            revHi = listOf("रीएजेंट फ्रिज का तापमान (2-8 C) दिन में दो बार दर्ज करें।")
        ),
        quickChapter(
            id = "qc_specimen_rejection_transport",
            subjectId = "lab_qc_qa",
            unitName = "Unit 4: Operations, Inventory & Ethics",
            order = 8,
            titleEn = "Specimen Rejection Criteria, Triple Packaging & Sample Retention",
            titleHi = "नमूना अस्वीकृति (रिजेक्शन) मानदंड, ट्रिपल पैकेजिंग एवं नमूना संरक्षण",
            summaryEn = "Mandatory specimen rejection criteria (unlabeled/mismatched tube, clotted EDTA/citrate, hemolyzed K+/LDH, insufficient QNS, wrong anticoagulant, >2 hr delay uncentrifuged), UN3373 Triple Packaging System for infectious specimen transport (Primary watertight tube -> Secondary leakproof pouch + absorbent -> Rigid outer box), and NABL specimen retention timelines.",
            summaryHi = "नमूना अस्वीकृति के कारण (बिना लेबल, क्लॉटेड EDTA, हीमोलिसिस, QNS), UN3373 ट्रिपल पैकेजिंग प्रणाली तथा NABL नमूना संरक्षण अवधि।",
            principleEn = "Garbage In = Garbage Out: testing a compromised specimen yields clinically misleading results that harm patients. UN3373 Triple Packaging protects couriers and the public during biological transport.",
            principleHi = "खराब या गलत लेबल वाले नमूने की जांच से गलत रिपोर्ट आती है। UN3373 ट्रिपल पैकेजिंग संक्रामक नमूनों का सुरक्षित परिवहन सुनिश्चित करती है।",
            procedureEn = "Never discard irreplaceable specimens (CSF, tissue biopsy, bone marrow) automatically — contact clinician for documented disclaimer; log all rejected samples in Rejection Register to track pre-analytical quality.",
            procedureHi = "अप्रतिस्थापनीय नमूनों (CSF, बायोप्सी) को सीधे न फेंकें, डॉक्टर से संपर्क करें; सभी अस्वीकृत नमूने रिजेक्शन रजिस्टर में दर्ज करें।",
            topicPairs = listOf(
                Triple("Specimen Rejection Criteria", "नमूना अस्वीकृति के प्रमुख कारण", listOf("Unlabeled / Mismatched ID, Clotted EDTA/Citrate, Gross Hemolysis, QNS" to "बिना लेबल, क्लॉटेड EDTA/सिट्रेट, हीमोलिसिस, कम मात्रा (QNS)", "Irreplaceable samples (CSF, biopsy): Consult clinician before rejecting" to "CSF/बायोप्सी जैसे नमूनों हेतु डॉक्टर से परामर्श करें")),
                Triple("UN3373 Triple Packaging & Retention", "UN3373 ट्रिपल पैकेजिंग एवं संरक्षण अवधि", listOf("1. Leakproof Primary tube -> 2. Secondary + Absorbent -> 3. Rigid Outer Box" to "1. प्राइमरी ट्यूब -> 2. सेकेंडरी + अवशोषक -> 3. मजबूत बाहरी बॉक्स", "Retention: Whole blood 24-48 hr, Serum 48-72 hr (2-8 C), Histo blocks >= 5-10 yr" to "संरक्षण: रक्त 24-48 घंटे, सीरम 48-72 घंटे, हिस्टो ब्लॉक 5-10 वर्ष"))
            ),
            hyEn = listOf("Triple Packaging (WHO / UN3373) consists of: 1. Leakproof primary receptacle, 2. Leakproof secondary container with absorbent material, 3. Rigid outer packaging.", "Clotted EDTA tubes must be rejected for CBC (causes falsely low Platelets & WBC).", "Under-filled Sodium Citrate tubes (<90% fill) prolong PT/aPTT and MUST be rejected."),
            hyHi = listOf("ट्रिपल पैकेजिंग (UN3373) में प्राइमरी ट्यूब, अवशोषक सहित सेकेंडरी पैक और मजबूत बाहरी बॉक्स होता है।", "कम भरी हुई सिट्रेट ट्यूब से PT/aPTT गलत रूप से बढ़ जाता है।"),
            revEn = listOf("Transport cold-chain bio-samples at 2-8 C with gel packs & temperature logger.", "Every rejected sample requires immediate phone intimation to the ward/patient for redraw."),
            revHi = listOf("सैंपल रिजेक्ट होने पर तुरंत वार्ड/रोगी को सूचित कर नया नमूना मंगवाएं।")
        ),
        quickChapter(
            id = "qc_lab_ethics_confidentiality",
            subjectId = "lab_qc_qa",
            unitName = "Unit 4: Operations, Inventory & Ethics",
            order = 9,
            titleEn = "Medical Laboratory Ethics, Patient Confidentiality & Legal Compliance",
            titleHi = "प्रयोगशाला नैतिकता, रोगी गोपनीयता एवं कानूनी अनुपालन",
            summaryEn = "Informed consent (especially HIV testing — NACO opt-in counseling), Strict Patient Confidentiality (HIV Act 2017, never disclose reports to unauthorized third parties), Medico-Legal Cases (MLC — Chain of Custody seal & signature), PCPNDT Act, Clinical Establishments Act, and Professional Integrity (never fabricate QC or patient results).",
            summaryHi = "सूचित सहमति (विशेषतः HIV), रोगी गोपनीयता, मेडिको-लीगल केस (चेन ऑफ कस्टडी), PCPNDT अधिनियम एवं पेशेवर ईमानदारी।",
            principleEn = "Chain of Custody creates an unbroken, signed audit trail (date, time, collector, tamper-evident seal, receiver) required for forensic/medico-legal toxicology, DNA, and alcohol samples.",
            principleHi = "चेन ऑफ कस्टडी मेडिको-लीगल नमूनों के संग्रहण से रिपोर्टिंग तक सीलबंद व हस्ताक्षरित रिकॉर्ड सुनिश्चित करती है।",
            procedureEn = "Release sensitive reports (HIV, genetic, biopsy) only in sealed envelopes to the patient or authorized clinician; never share patient photos or reports on social media/WhatsApp.",
            procedureHi = "HIV/बायोप्सी जैसी संवेदनशील रिपोर्ट केवल सीलबंद लिफाफे में रोगी या अधिकृत डॉक्टर को ही दें।",
            topicPairs = listOf(
                Triple("Confidentiality & Informed Consent", "गोपनीयता एवं सूचित सहमति", listOf("HIV testing requires Informed Consent + Pre/Post-test counseling (HIV Act 2017)" to "HIV जांच हेतु सूचित सहमति व गोपनीयता अनिवार्य", "Never post lab reports or patient details on social media" to "रोगी रिपोर्ट कभी सोशल मीडिया पर साझा न करें")),
                Triple("Chain of Custody & Indian Lab Laws", "चेन ऑफ कस्टडी एवं भारतीय कानून", listOf("MLC samples: Tamper-evident seal + signed transfer log (Chain of Custody)" to "MLC नमूने: सीलबंद व हस्ताक्षरित चेन ऑफ कस्टडी", "Clinical Establishments Act, BMW Rules 2016, PCPNDT Act, Drugs & Cosmetics Act" to "क्लिनिकल एस्टैब्लिशमेंट, BMW 2016 व PCPNDT अधिनियम"))
            ),
            hyEn = listOf("Chain of Custody is mandatory for Medico-Legal (MLC) and forensic laboratory specimens.", "HIV and AIDS (Prevention and Control) Act 2017 legally mandates informed consent and strict confidentiality.", "Fabricating IQC data or signing out untested patient reports is severe professional misconduct."),
            hyHi = listOf("मेडिको-लीगल (MLC) नमूनों में 'चेन ऑफ कस्टडी' अनिवार्य है।", "HIV अधिनियम 2017 के तहत सूचित सहमति व गोपनीयता कानूनी रूप से अनिवार्य है।"),
            revEn = listOf("Only qualified registered pathologists/biochemists/microbiologists/authorized signatories sign clinical diagnostic reports per NABL.", "Always treat every patient with dignity regardless of diagnosis."),
            revHi = listOf("NABL के अनुसार नैदानिक रिपोर्ट पर केवल अधिकृत हस्ताक्षरकर्ता ही हस्ताक्षर कर सकते हैं।")
        ),

        // ================= SUBJECT 12: LAB SAFETY & BMW =================
        quickChapter(
            id = "safety_bmw_rules_2016",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 1: Biomedical Waste Management",
            order = 1,
            titleEn = "Biomedical Waste (BMW) Management Rules 2016 (4-Color Segregation)",
            titleHi = "बायोमेडिकल वेस्ट (BMW) प्रबंधन नियम 2016 (4-रंग वर्गीकरण)",
            summaryEn = "Complete 2016 BMW Rules (amended 2018/2019): 4 mandatory color categories — YELLOW (human anatomical, soiled cotton/gauze, expired medicines, microbiology cultures/blood bags after pre-treatment -> Incineration/Deep burial), RED (contaminated recyclable plastics: syringes without needles, vacutainers, IV sets -> Autoclave + Shredding), WHITE Translucent Puncture-Proof (metal sharps: needles, scalpels, blades), and BLUE Cardboard Box (broken/unbroken glassware, slides, metallic implants).",
            summaryHi = "BMW नियम 2016 के 4 रंग: पीला (संक्रमित रुई, अंग, ब्लड बैग, कल्चर), लाल (सिरिंज बिना सुई, प्लास्टिक ट्यूब), सफेद पंक्चर-प्रूफ (सुई, ब्लेड), नीला (कांच की स्लाइड, शीशियाँ)।",
            principleEn = "Segregation MUST happen at the POINT OF GENERATION using non-chlorinated bags, filled maximum 3/4th full, barcoded, and stored no longer than 48 hours before CBWTF handover.",
            principleHi = "कचरे का पृथक्करण उत्पत्ति स्थल पर ही नॉन-क्लोरिनेटेड बैग (अधिकतम 3/4 भरे) में किया जाना चाहिए और 48 घंटे से अधिक नहीं रखना चाहिए।",
            procedureEn = "Pre-treat microbiology lab cultures, live vaccines, and blood bags on-site via Autoclave/1-2% Sodium Hypochlorite before placing in Yellow bag; discard black/green general non-infectious waste separately.",
            procedureHi = "माइक्रोबायोलॉजी कल्चर व ब्लड बैग को पीले बैग में डालने से पहले ऑटोक्लेव या सोडियम हाइपोक्लोराइट से प्री-ट्रीट करें।",
            topicPairs = listOf(
                Triple("4 BMW Color Categories (2016 Rules)", "BMW 2016 के 4 रंग कोड", listOf("YELLOW = Anatomical, Soiled cotton, Blood bags, Lab cultures -> Incineration" to "पीला = ऊतक, रक्त सनी रुई, ब्लड बैग, कल्चर -> भस्मीकरण", "RED = Recyclable Plastics (IV tubing, Vacutainers, Syringes w/o needle)" to "लाल = प्लास्टिक ट्यूब, वैक्यूटेनर, बिना सुई की सिरिंज")),
                Triple("Sharps (White), Glassware (Blue) & 48-Hr Rule", "शार्प्स (सफेद), कांच (नीला) एवं 48-घंटे नियम", listOf("WHITE Translucent Puncture-Proof = Needles, Scalpels, Lancets" to "सफेद पंक्चर-प्रूफ = सुइयां, ब्लेड, लैंसेट", "BLUE Box = Broken/discarded Glass slides, Ampoules; Max storage = 48 hr" to "नीला बॉक्स = कांच की स्लाइड व शीशियाँ; अधिकतम भंडारण = 48 घंटे"))
            ),
            headers = listOf("Color Code", "Waste Type", "Final Treatment"),
            rows = listOf(
                ComparisonTableRow("Yellow (Non-chlorinated)", "Anatomical, Soiled cotton, Blood bags, Microbiology cultures", "Incineration / Plasma pyrolysis"),
                ComparisonTableRow("Red (Non-chlorinated)", "Contaminated plastic: Vacutainers, syringes w/o needle, gloves", "Autoclave + Shredding -> Recycling"),
                ComparisonTableRow("White (Puncture-Proof)", "Metal sharps: Needles, blades, lancets, fixed-needle syringes", "Autoclave + Shredding / Sharp pit"),
                ComparisonTableRow("Blue (Puncture-Proof Box)", "Glassware: Slides, vials, ampoules, metallic body implants", "Disinfection / Autoclave -> Recycling")
            ),
            hyEn = listOf("BMW Rules 2016 reduced categories from 10 to 4 color-coded categories: Yellow, Red, White, Blue.", "Maximum storage duration of untreated biomedical waste on premises is 48 hours.", "Glass slides, pipettes & ampoules go in BLUE container; Needles & blades in WHITE translucent puncture-proof container; Plastic gloves & syringes (no needle) in RED."),
            hyHi = listOf("BMW नियम 2016 में 4 रंग श्रेणियाँ हैं: पीला, लाल, सफेद और नीला।", "बायोमेडिकल कचरे को 48 घंटे से अधिक संग्रहीत नहीं किया जा सकता।"),
            revEn = listOf("Non-chlorinated plastic bags are mandatory (prevents toxic Dioxins & Furans on incineration).", "General non-infectious waste (paper, food) goes in Black/Green municipal bins."),
            revHi = listOf("भस्मीकरण में डाइऑक्सिन गैस रोकने हेतु नॉन-क्लोरिनेटेड बैग अनिवार्य हैं।")
        ),
        quickChapter(
            id = "safety_standard_precautions_ppe",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 2: Biosafety & Infection Control",
            order = 2,
            titleEn = "Standard (Universal) Precautions, PPE Donning/Doffing & Hand Hygiene",
            titleHi = "स्टैंडर्ड प्रिकॉशन्स, PPE पहनना/उतारना एवं हाथ स्वच्छता",
            summaryEn = "Standard Precautions (treat EVERY patient blood/body fluid as potentially infectious for HIV/HBV/HCV), PPE (Lab coat, Nitrile/Latex gloves, Face shield/Goggles, N95 mask for TB/COVID aerosols), Donning order (Gown -> Mask -> Goggles -> Gloves) vs Doffing order (Gloves -> Goggles -> Gown -> Mask -> Hand Hygiene), and WHO 5 Moments.",
            summaryHi = "स्टैंडर्ड प्रिकॉशन्स (हर नमूने को संक्रामक मानें), PPE पहनने व उतारने का सही क्रम (ग्लव्स सबसे पहले उतारें) एवं WHO हाथ स्वच्छता।",
            principleEn = "During PPE Doffing, GLOVES are the most heavily contaminated item and MUST be removed FIRST, followed by Goggles/Face shield, Gown, and Mask/Respirator LAST, with hand hygiene immediately after.",
            principleHi = "PPE उतारते समय सबसे पहले दस्ताने (ग्लव्स) उतारे जाते हैं और मास्क सबसे अंत में उतारा जाता है, जिसके बाद हाथ धोना अनिवार्य है।",
            procedureEn = "Wash hands with soap & water for 40-60 seconds (mandatory when visibly soiled or C. difficile) or use alcohol-based hand rub (70% ethanol/isopropanol) for 20-30 seconds following WHO 6-step technique.",
            procedureHi = "साबुन-पानी से 40-60 सेकंड या अल्कोहल हैंड-रब से 20-30 सेकंड तक WHO के 6 चरणों में हाथ साफ करें।",
            topicPairs = listOf(
                Triple("PPE Donning vs Doffing Sequence", "PPE पहनने (Donning) बनाम उतारने (Doffing) का क्रम", listOf("Donning (Put ON): Gown -> Mask/N95 -> Goggles -> Gloves" to "पहनना: गाउन -> मास्क -> चश्मा -> ग्लव्स", "Doffing (Take OFF): Gloves -> Goggles -> Gown -> Mask -> Hand Wash" to "उतारना: ग्लव्स -> चश्मा -> गाउन -> मास्क -> हाथ धोना")),
                Triple("Hand Hygiene & Lab Rules", "हाथ स्वच्छता एवं प्रयोगशाला अनुशासन", listOf("Soap & Water = 40-60 sec | Alcohol Hand Rub = 20-30 sec" to "साबुन-पानी = 40-60 सेकंड | हैंड-रब = 20-30 सेकंड", "NO eating, drinking, cosmetics, mouth pipetting, or open-toe shoes in lab" to "लैब में खाना-पीना, मुंह से पिपेटिंग व खुले जूते वर्जित"))
            ),
            hyEn = listOf("PPE Doffing (removal) starts with GLOVES first and ends with MASK/N95 last.", "Alcohol-based hand rub duration = 20-30 seconds; Soap & water handwash = 40-60 seconds.", "N95 respirator filters >= 95% of 0.3 um airborne particles (mandatory for TB sputum/COVID aerosols)."),
            hyHi = listOf("PPE उतारते समय ग्लव्स सबसे पहले और मास्क सबसे अंत में उतारते हैं।", "अल्कोहल हैंड-रब 20-30 सेकंड व साबुन से हाथ 40-60 सेकंड धोते हैं।"),
            revEn = listOf("Never wear lab coats or contaminated gloves outside the laboratory (canteen/washroom).", "Change gloves between every patient phlebotomy."),
            revHi = listOf("लैब कोट या दस्ताने पहनकर कैंटीन या बाहर कभी न जाएं।")
        ),
        quickChapter(
            id = "safety_needle_stick_pep",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 2: Biosafety & Infection Control",
            order = 3,
            titleEn = "Needle Stick Injury (NSI) Protocol, Post-Exposure Prophylaxis (PEP) & HBV Vaccination",
            titleHi = "नीडल स्टिक इंजरी (NSI) प्रोटोकॉल, PEP एवं हेपेटाइटिस B टीकाकरण",
            summaryEn = "Transmission risk after percutaneous NSI (HBV 30% > HCV 3% > HIV 0.3% — Rule of 3s!), Immediate First Aid (wash gently with soap & running water — DO NOT squeeze, suck, or apply bleach!), NACO HIV PEP regimen (TLD / Tenofovir+Lamivudine+Dolutegravir started ideally within 2 hours, max 72 hours, for 28 days), and Hepatitis B vaccination + Anti-HBs titer (> 10 mIU/mL protective).",
            summaryHi = "सुई चुभने पर संक्रमण जोखिम (HBV 30% > HCV 3% > HIV 0.3%), प्राथमिक उपचार (पानी-साबुन से धोएं, निचोड़ें नहीं!), HIV PEP (72 घंटे के अंदर, 28 दिन) एवं हेपेटाइटिस B टीका (Anti-HBs > 10 mIU/mL)।",
            principleEn = "Rule of 3s for occupational NSI seroconversion risk: Hepatitis B = ~30% (highest), Hepatitis C = ~3%, HIV = ~0.3%. NEVER recap used needles with two hands (leading cause of NSI).",
            principleHi = "NSI संक्रमण दर (3 का नियम): HBV 30%, HCV 3%, HIV 0.3%। इस्तेमाल की गई सुई पर कभी दोनों हाथों से कैप न लगाएं।",
            procedureEn = "On NSI: 1. Wash immediately with soap & running water (DO NOT squeeze/bleach) -> 2. Report to Infection Control Officer -> 3. Test source & HCW baseline (HIV/HBsAg/HCV) -> 4. Start HIV PEP within 2 hr (max 72 hr) for 28 days + HBIG/vaccine if unvaccinated.",
            procedureHi = "NSI होने पर: 1. साबुन-पानी से धोएं (दबाएं/ब्लीच न लगाएं) -> 2. रिपोर्ट करें -> 3. सोर्स व स्वयं की जांच -> 4. 2 घंटे (अधिकतम 72 घंटे) के अंदर 28 दिन का HIV PEP शुरू करें।",
            topicPairs = listOf(
                Triple("NSI Risk & First Aid Rules", "NSI जोखिम दर एवं प्राथमिक उपचार", listOf("Risk Rule of 3s: HBV 30% > HCV 3% > HIV 0.3%" to "संक्रमण जोखिम: HBV 30% > HCV 3% > HIV 0.3%", "DO NOT squeeze/milk wound, suck blood, or pour bleach on skin!" to "घाव को कभी निचोड़ें नहीं और न ही ब्लीच/अल्कोहल डालें")),
                Triple("HIV PEP & Hepatitis B Immunity", "HIV PEP एवं हेपेटाइटिस B प्रतिरक्षा", listOf("HIV PEP: Start within 2 hr (max 72 hr), continue for 28 days (TLD)" to "HIV PEP: 2 घंटे (अधिकतम 72 घंटे) में शुरू कर 28 दिन लें", "Protective Anti-HBs antibody titer after Hep B vaccine >= 10 mIU/mL" to "हेपेटाइटिस B सुरक्षात्मक Anti-HBs स्तर >= 10 mIU/mL"))
            ),
            hyEn = listOf("NSI transmission risk (Rule of 3s): Hepatitis B (~30%) > Hepatitis C (~3%) > HIV (~0.3%).", "HIV Post-Exposure Prophylaxis (PEP) must be initiated as early as possible (within 2 hours, latest within 72 hours) for 28 days.", "NEVER squeeze the wound or recap a used needle with two hands; protective Anti-HBs titer is >= 10 mIU/mL."),
            hyHi = listOf("सुई चुभने पर संक्रमण खतरा: HBV 30%, HCV 3%, HIV 0.3%।", "HIV PEP अधिकतम 72 घंटे के भीतर शुरू कर 28 दिनों तक लिया जाता है।"),
            revEn = listOf("If recapping is ever unavoidable, use ONLY the One-Handed Scoop Technique.", "HBV vaccine schedule for lab staff: 0, 1, and 6 months IM in Deltoid."),
            revHi = listOf("लैब कर्मियों हेतु हेपेटाइटिस B टीकाकरण 0, 1 और 6 माह पर लगता है।")
        ),
        quickChapter(
            id = "safety_spill_management",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 2: Biosafety & Infection Control",
            order = 4,
            titleEn = "Biological & Chemical Spill Management (Sodium Hypochlorite Dilutions)",
            titleHi = "बायोलॉजिकल एवं केमिकल स्पिल प्रबंधन (सोडियम हाइपोक्लोराइट तनुकरण)",
            summaryEn = "Spill Kit contents (PPE, absorbent towels, forceps, broom/dustpan, 1% & 10% freshly prepared Sodium Hypochlorite, Yellow BMW bag), Biological Blood Spill protocol (cover with paper towels -> pour 1% NaOCl for small spills / 10% for large blood pools -> 20-30 min contact time -> pick broken glass with forceps -> discard Yellow/Blue), and Mercury/Acid/Formalin spill neutralizers.",
            summaryHi = "स्पिल किट सामग्री, रक्त स्पिल प्रबंधन (1% / 10% ताजा सोडियम हाइपोक्लोराइट, 20-30 मिनट संपर्क समय, चिमटी से कांच उठाना) तथा अम्ल/पारा स्पिल नियंत्रण।",
            principleEn = "Sodium Hypochlorite (Bleach) releases free available chlorine that rapidly inactivates HIV, HBV, and bacteria; working dilutions lose potency within 24 hours and MUST be prepared fresh daily.",
            principleHi = "सोडियम हाइपोक्लोराइट मुक्त क्लोरीन द्वारा HIV व HBV को नष्ट करता है; इसे प्रतिदिन ताजा बनाना आवश्यक है (24 घंटे में प्रभाव घटता है)।",
            procedureEn = "Prepare 1% NaOCl from 4% household bleach (1 part bleach + 3 parts water) or from 5% stock (1 part + 4 parts water). Work OUTSIDE-IN when wiping spills to avoid spreading contamination.",
            procedureHi = "4% ब्लीच से 1% विलयन (1 भाग ब्लीच + 3 भाग पानी) बनाएं। स्पिल को हमेशा बाहर से अंदर की ओर साफ करें।",
            topicPairs = listOf(
                Triple("Blood Spill Protocol & Bleach Dilution", "रक्त स्पिल प्रोटोकॉल एवं हाइपोक्लोराइट तनुकरण", listOf("Small blood spill / Benchtop = 1% NaOCl (10,000 ppm); Large blood spill = 10% NaOCl" to "सामान्य स्पिल = 1% NaOCl; बड़ा रक्त स्पिल = 10% NaOCl", "Contact time = 20-30 minutes; Wipe from OUTSIDE -> INWARD" to "संपर्क समय = 20-30 मिनट; बाहर से अंदर की ओर साफ करें")),
                Triple("Chemical & Mercury Spills", "रासायनिक एवं पारा (मर्करी) स्पिल", listOf("Acid spill -> Neutralize with Sodium Bicarbonate (NaHCO3)" to "अम्ल स्पिल -> सोडियम बाइकार्बोनेट से उदासीन करें", "NEVER pick broken infectious glass with bare/gloved hands — use Forceps" to "टूटा कांच हमेशा चिमटी/ब्रश से उठाएं, हाथ से कभी नहीं"))
            ),
            hyEn = listOf("Freshly prepared 1% Sodium Hypochlorite (10,000 ppm) is standard for blood spills/benches (contact time 20-30 min).", "Formula to dilute stock bleach: Water parts = (% Stock / % Desired) - 1 (e.g., 5% -> 1% = 1 part bleach + 4 parts water).", "ALWAYS wipe spills from the OUTER edge moving INWARD, and use forceps for broken glass."),
            hyHi = listOf("रक्त स्पिल के लिए 1% ताजा सोडियम हाइपोक्लोराइट (20-30 मिनट संपर्क) उपयोग होता है।", "स्पिल को हमेशा बाहरी किनारे से अंदर की ओर पोंछा जाता है।"),
            revEn = listOf("Store Sodium Hypochlorite in opaque dark bottles (light degrades chlorine).", "NEVER mix bleach (NaOCl) with strong acids or ammonia -> releases lethal Chlorine gas!"),
            revHi = listOf("हाइपोक्लोराइट को कभी अम्ल या अमोनिया के साथ न मिलाएं (जहरीली क्लोरीन गैस बनती है)।")
        ),
        quickChapter(
            id = "safety_chemical_hazards_msds",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 3: Chemical, Fire & Radiation Safety",
            order = 5,
            titleEn = "Chemical Safety, SDS/MSDS, NFPA Diamond & Acid Dilution Rule",
            titleHi = "रासायनिक सुरक्षा, SDS/MSDS, NFPA डायमंड एवं अम्ल तनुकरण नियम",
            summaryEn = "GHS Hazard Pictograms, Safety Data Sheet (SDS — 16 standard sections), NFPA 704 Hazard Diamond (Blue = Health, Red = Flammability, Yellow = Reactivity/Instability, White = Special; 0 to 4 scale), Acid Dilution Rule ('Add Acid to Water — AA'), Fume Hood for Xylene/Formalin/Acids, and Eyewash Station (flush >= 15 min).",
            summaryHi = "GHS चेतावनी चिह्न, 16-खंड SDS/MSDS, NFPA डायमंड (नीला-स्वास्थ्य, लाल-ज्वलनशीलता, पीला-प्रतिक्रियाशीलता), अम्ल तनुकरण नियम (पानी में अम्ल डालें) व आईवाश।",
            principleEn = "Always Add Acid to Water (NEVER Water to Acid!) slowly down the container wall — exothermic heat of dilution boils water violently if poured into concentrated H2SO4.",
            principleHi = "हमेशा पानी में धीरे-धीरे अम्ल मिलाएं (अम्ल में पानी कभी न डालें!), अन्यथा ऊष्माक्षेपी अभिक्रिया से छींटे उड़ सकते हैं।",
            procedureEn = "Handle volatile toxic solvents (Xylene, Formaldehyde, Phenol, Concentrated HCl/HNO3) inside a Chemical Fume Hood. On eye splash, flush IMMEDIATELY at Emergency Eyewash Station for >= 15 minutes holding eyelids open.",
            procedureHi = "जाइलीन, फॉर्मेलिन व सांद्र अम्ल का उपयोग फ्यूम हुड में करें। आंख में रसायन पड़ने पर तुरंत कम से कम 15 मिनट आईवाश स्टेशन से धोएं।",
            topicPairs = listOf(
                Triple("NFPA 704 Diamond & SDS (MSDS)", "NFPA डायमंड एवं सेफ्टी डेटा शीट (SDS)", listOf("NFPA Colors: Blue = Health | Red = Fire | Yellow = Reactivity | White = Special" to "नीला = स्वास्थ्य | लाल = आग | पीला = प्रतिक्रियाशीलता | सफेद = विशेष", "Scale 0 (No hazard) to 4 (Extreme/Fatal); SDS has 16 standardized sections" to "0 (सुरक्षित) से 4 (अत्यधिक घातक); SDS में 16 खंड")),
                Triple("Lab Chemical Safety Rules", "प्रयोगशाला रासायनिक सुरक्षा नियम", listOf("AAA Rule: Always Add Acid to Water (Never Water to Acid)" to "हमेशा पानी में अम्ल मिलाएं (अम्ल में पानी नहीं)", "Chemical splash in eye -> Flush continuously >= 15 min at Eyewash Station" to "आंख में रसायन -> तुरंत 15 मिनट पानी से धोएं"))
            ),
            hyEn = listOf("NFPA 704 Diamond: Blue = Health, Red = Flammability, Yellow = Reactivity/Instability, White = Special hazards.", "Always Add Acid to Water slowly — NEVER pour water into concentrated acid.", "Chemical eye splash requires immediate continuous flushing at an Eyewash Station for at least 15 minutes."),
            hyHi = listOf("NFPA डायमंड: नीला = स्वास्थ्य, लाल = ज्वलनशीलता, पीला = प्रतिक्रियाशीलता, सफेद = विशेष खतरा।", "हमेशा पानी में अम्ल डालें; आंख में रसायन पड़ने पर 15 मिनट लगातार धोएं।"),
            revEn = listOf("GHS Safety Data Sheet (SDS) has 16 mandatory sections.", "Store Flammable liquids (Xylene, Ethanol, Methanol) in fire-rated Flammable Storage Cabinets."),
            revHi = listOf("जाइलीन व अल्कोहल को फ्लेमेबल सेफ्टी कैबिनेट में रखें।")
        ),
        quickChapter(
            id = "safety_fire_electrical",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 3: Chemical, Fire & Radiation Safety",
            order = 6,
            titleEn = "Fire Safety (RACE & PASS), Extinguisher Classes & Electrical Safety",
            titleHi = "अग्नि सुरक्षा (RACE व PASS), अग्निशामक वर्ग एवं विद्युत सुरक्षा",
            summaryEn = "Fire Triangle (Fuel + Heat + Oxygen), Fire Classes (Class A ordinary solids, Class B flammable liquids/xylene/alcohol, Class C electrical/gas, Class D metals), Extinguishers (CO2 & ABC Dry Chemical best for labs — NEVER water on electrical/chemical fires!), Emergency acronym RACE (Rescue, Alarm, Confine, Extinguish) & PASS (Pull, Aim, Squeeze, Sweep), and Electrical safety.",
            summaryHi = "अग्नि त्रिभुज, आग के वर्ग (A ठोस, B तरल/जाइलीन, C विद्युत/गैस), CO2 व ABC अग्निशामक, RACE व PASS नियम तथा विद्युत सुरक्षा।",
            principleEn = "CO2 extinguishers suffocate oxygen and leave NO corrosive residue, making them ideal for laboratory electrical analyzers and flammable solvent fires (Class B & Electrical).",
            principleHi = "CO2 अग्निशामक कोई अवशेष नहीं छोड़ता, अतः लैब की विद्युत मशीनों व रासायनिक आग के लिए सर्वोत्तम है। विद्युत आग पर पानी कभी न डालें।",
            procedureEn = "Follow RACE in a fire emergency (Rescue -> Alarm -> Confine/close doors -> Extinguish/Evacuate). Operate extinguisher using PASS (Pull pin -> Aim at BASE of fire -> Squeeze handle -> Sweep side-to-side).",
            procedureHi = "आग लगने पर RACE (बचाव -> अलार्म -> रोकथाम -> बुझाना) तथा अग्निशामक चलाते समय PASS (पिन खींचें -> आधार पर निशाना -> दबाएं -> घुमाएं) अपनाएं।",
            topicPairs = listOf(
                Triple("RACE & PASS Fire Protocols", "RACE एवं PASS अग्नि प्रोटोकॉल", listOf("RACE = Rescue, Alarm, Confine, Extinguish/Evacuate" to "RACE = बचाव, अलार्म, रोकथाम, बुझाना/निकास", "PASS = Pull pin, Aim at base, Squeeze lever, Sweep side-to-side" to "PASS = पिन खींचें, आधार पर निशाना, दबाएं, झाड़ू जैसा घुमाएं")),
                Triple("Fire Classes & Electrical Safety", "आग के वर्ग एवं विद्युत सुरक्षा", listOf("Class A = Paper/Wood; Class B = Alcohol/Xylene; Electrical = CO2/ABC" to "वर्ग A = कागज; वर्ग B = अल्कोहल/जाइलीन; विद्युत = CO2", "NEVER use Water extinguisher on Electrical or Flammable Liquid fires" to "विद्युत या केमिकल आग पर पानी का उपयोग कभी न करें"))
            ),
            hyEn = listOf("PASS stands for: Pull the pin, Aim at the BASE of the fire, Squeeze the handle, Sweep from side to side.", "RACE stands for: Rescue, Alarm, Confine, Extinguish/Evacuate.", "CO2 Fire Extinguisher is best suited for laboratory electrical equipment and flammable solvent fires (no residue)."),
            hyHi = listOf("PASS: पिन खींचें, आग के आधार पर निशाना लगाएं, हैंडल दबाएं और घुमाएं।", "लैब के विद्युत उपकरणों की आग हेतु CO2 अग्निशामक सर्वोत्तम है।"),
            revEn = listOf("Do not overload extension cords or operate analyzers with wet hands.", "Inspect fire extinguisher pressure gauge (green zone) monthly."),
            revHi = listOf("गीले हाथों से कभी विद्युत उपकरण न छुएं।")
        ),
        quickChapter(
            id = "safety_radiation_cryogenic",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 3: Chemical, Fire & Radiation Safety",
            order = 7,
            titleEn = "Radiation Safety (ALARA, TLD Badge), Compressed Gas & Cryogenic Hazards",
            titleHi = "विकिरण सुरक्षा (ALARA, TLD बैज), गैस सिलेंडर एवं क्रायोजेनिक सुरक्षा",
            summaryEn = "Radiation safety in RIA / Nuclear labs (ALARA — As Low As Reasonably Achievable: minimize Time, maximize Distance, use Lead Shielding), Personal Dosimetry (TLD — Thermoluminescent Dosimeter badge, AERB India rules), Compressed Gas Cylinders (CO2/N2 chained upright, never oil O2 valves), and Liquid Nitrogen (-196 C) cryogenic burn & asphyxiation safety.",
            summaryHi = "ALARA सिद्धांत (समय, दूरी, शील्डिंग), TLD बैज, AERB मानक, गैस सिलेंडर सुरक्षा एवं लिक्विड नाइट्रोजन (-196 C) क्रायोजेनिक सावधानियां।",
            principleEn = "ALARA minimizes ionizing radiation dose through 3 cardinal rules: 1. Shortest TIME, 2. Greatest DISTANCE (Inverse Square Law), 3. Appropriate SHIELDING (Lead for gamma/X-ray, Acrylic/Perspex for beta).",
            principleHi = "ALARA के 3 नियम: कम समय, अधिक दूरी और उचित शील्डिंग (गामा हेतु सीसा/लेड)। TLD बैज कर्मी के संचयी विकिरण को मापता है।",
            procedureEn = "Wear TLD badge at chest level under lead apron if applicable, chain all compressed gas cylinders securely to walls with valve caps during transport, and wear cryo-gloves + face shield when handling Liquid Nitrogen.",
            procedureHi = "विकिरण क्षेत्र में TLD बैज पहनें, गैस सिलेंडर को दीवार से चेन में बांधकर रखें तथा लिक्विड नाइट्रोजन हेतु क्रायो-ग्लव्स व फेस शील्ड पहनें।",
            topicPairs = listOf(
                Triple("ALARA & TLD Dosimetry (AERB)", "ALARA सिद्धांत एवं TLD बैज", listOf("ALARA = Time + Distance + Shielding (As Low As Reasonably Achievable)" to "ALARA = कम समय + अधिक दूरी + शील्डिंग", "TLD (Thermoluminescent Dosimeter) monitors occupational radiation (AERB)" to "TLD बैज व्यावसायिक विकिरण मात्रा मापता है")),
                Triple("Compressed Gas & Liquid Nitrogen", "गैस सिलेंडर एवं लिक्विड नाइट्रोजन (-196 C)", listOf("Always chain compressed cylinders upright; O2 valve must be oil/grease-free" to "सिलेंडर हमेशा सीधा चेन से बांधें; O2 वाल्व तेल-रहित रखें", "Liquid Nitrogen (-196 C): Cryogenic frostbite & oxygen displacement hazard" to "लिक्विड नाइट्रोजन (-196 C): फ्रॉस्टबाइट व ऑक्सीजन कमी का खतरा"))
            ),
            hyEn = listOf("ALARA stands for 'As Low As Reasonably Achievable' using Time, Distance, and Shielding.", "TLD (Thermoluminescent Dosimeter) badge measures cumulative occupational radiation exposure (regulated by AERB in India).", "Liquid Nitrogen boils at -196 C and requires insulated cryo-gloves and well-ventilated rooms."),
            hyHi = listOf("ALARA के तीन स्तंभ हैं: कम समय, अधिक दूरी और शील्डिंग।", "भारत में विकिरण सुरक्षा AERB द्वारा विनियमित है और TLD बैज से मापी जाती है।"),
            revEn = listOf("Radiation hazard symbol is the magenta/black Trefoil on yellow background.", "Never transport compressed gas cylinders without safety valve cap and cylinder trolley."),
            revHi = listOf("विकिरण चेतावनी चिह्न पीले बैकग्राउंड पर ट्रिफॉइल (Trefoil) होता है।")
        ),
        quickChapter(
            id = "safety_ergonomics_occupational",
            subjectId = "lab_safety_bmw",
            unitName = "Unit 4: Occupational Health & Ergonomics",
            order = 8,
            titleEn = "Laboratory Ergonomics, Occupational Health & Emergency Preparedness",
            titleHi = "लैब एर्गोनॉमिक्स, व्यावसायिक स्वास्थ्य एवं आपातकालीन तैयारी",
            summaryEn = "Preventing Repetitive Strain Injuries (Carpal Tunnel from manual pipetting, neck/eye strain at microscopes & computers), proper posture & micro-breaks, Lab Staff Immunization (Hep B, Tetanus, Influenza, MMR), Pre-employment & Periodic Medical Checkups, Emergency Exit signage, First-Aid box, and Mock Drills.",
            summaryHi = "दोहराव चोट (पिपेटिंग/माइक्रोस्कोपी) से बचाव, सही मुद्रा, लैब कर्मियों का टीकाकरण (हेपेटाइटिस B, टेटनस), प्राथमिक चिकित्सा बॉक्स एवं आपातकालीन मॉक ड्रिल।",
            principleEn = "Ergonomics fits laboratory workstations (adjustable chair height, microscope eyepieces, ergonomic electronic pipettes) to the technician to prevent musculoskeletal disorders and visual fatigue.",
            principleHi = "एर्गोनॉमिक्स कार्यस्थल (कुर्सी, माइक्रोस्कोप, पिपेट) को कर्मी के शरीर के अनुकूल बनाकर मांसपेशियों व आंखों के तनाव से बचाता है।",
            procedureEn = "Maintain employee immunization & annual health records, inspect Emergency Shower & Eyewash weekly (flush 1 min), keep emergency exits completely unobstructed, and conduct periodic fire/spill mock drills.",
            procedureHi = "कर्मियों का टीकाकरण रिकॉर्ड रखें, इमरजेंसी शावर/आईवाश की साप्ताहिक जांच करें और आपातकालीन निकास मार्ग सदैव खुले रखें।",
            topicPairs = listOf(
                Triple("Ergonomics & Repetitive Strain Prevention", "एर्गोनॉमिक्स एवं तनाव बचाव", listOf("Adjustable chair, neutral wrist during pipetting, 20-20-20 eye rule" to "पिपेटिंग में सीधी कलाई, सही कुर्सी ऊंचाई व आंखों का 20-20-20 नियम", "Alternate repetitive tasks & take short stretch breaks" to "लगातार माइक्रोस्कोपी के बीच छोटे विश्राम लें")),
                Triple("Occupational Immunization & Emergency Readiness", "व्यावसायिक टीकाकरण एवं आपातकालीन तैयारी", listOf("Mandatory staff vaccination: Hepatitis B (3 doses) + Anti-HBs titer check" to "अनिवार्य टीकाकरण: हेपेटाइटिस B (3 खुराक) + Anti-HBs जांच", "Weekly eyewash flush test, unobstructed exits & First-Aid kit audit" to "साप्ताहिक आईवाश जांच व फर्स्ट-एड किट ऑडिट"))
            ),
            hyEn = listOf("All laboratory healthcare workers must receive 3 doses of Hepatitis B vaccine and confirm Anti-HBs >= 10 mIU/mL.", "20-20-20 eye rule: every 20 minutes look at an object 20 feet away for 20 seconds to prevent microscope/screen eye strain.", "Emergency Eyewash stations should be located within 10 seconds (unobstructed path) of chemical hazard zones."),
            hyHi = listOf("हर लैब कर्मी को हेपेटाइटिस B की 3 खुराक व Anti-HBs जांच करानी चाहिए।", "इमरजेंसी आईवाश स्टेशन रासायनिक क्षेत्र से 10 सेकंड की दूरी के भीतर होना चाहिए।"),
            revEn = listOf("Never block fire extinguishers, electrical panels, or emergency exits with reagent cartons.", "Report all laboratory accidents, exposures, and near-misses in the Incident Register."),
            revHi = listOf("अग्निशामक या आपातकालीन द्वार के सामने कभी डिब्बे न रखें।")
        )
    )
}
