package com.example.data.curriculum

import com.example.R
import com.example.data.model.DiagramItem
import com.example.data.model.DiagramLabel
import com.example.data.model.DifficultyLevel
import com.example.data.model.FlashcardItem
import com.example.data.model.FlowchartNode
import com.example.data.model.QuestionItem
import com.example.data.model.VerificationStatus

object FlashcardsAndDiagramsSeedData {

    val flashcardCategories = listOf(
        "All", "Normal Values", "Enzymes", "Vitamins", "Culture Media", "Staining", "Instruments", "Definitions"
    )

    val flashcards: List<FlashcardItem> = listOf(
        FlashcardItem("fc_nv_1", "clinical_biochemistry", "Normal Values", "Normal Fasting Blood Glucose & HbA1c?", "सामान्य फास्टिंग ब्लड ग्लूकोज और HbA1c?", "Fasting Glucose: 70-100 mg/dL\nHbA1c: < 5.7% (Diabetes >= 6.5%)", "फास्टिंग ग्लूकोज: 70-100 mg/dL\nHbA1c: < 5.7%", "Collected in Grey-top NaF + K-Oxalate tube."),
        FlashcardItem("fc_nv_2", "hematology", "Normal Values", "Normal MCV, MCH, and MCHC ranges?", "सामान्य MCV, MCH और MCHC मान?", "MCV: 80-100 fL | MCH: 27-32 pg | MCHC: 32-36 g/dL", "MCV: 80-100 fL | MCH: 27-32 pg | MCHC: 32-36%", "MCV < 80 = Microcytic; MCV > 100 = Macrocytic."),
        FlashcardItem("fc_nv_3", "clinical_biochemistry", "Normal Values", "Normal Serum Sodium (Na+) & Potassium (K+)?", "सामान्य सीरम सोडियम (Na+) और पोटैशियम (K+)?", "Na+: 135-145 mEq/L | K+: 3.5-5.0 mEq/L", "Na+: 135-145 mEq/L | K+: 3.5-5.0 mEq/L", "Hemolysis falsely increases K+ (Pseudohyperkalemia)."),
        FlashcardItem("fc_nv_4", "clinical_pathology", "Normal Values", "Normal CSF Glucose & Protein?", "सामान्य CSF ग्लूकोज और प्रोटीन?", "Glucose: 45-80 mg/dL (60-70% blood) | Protein: 15-45 mg/dL", "ग्लूकोज: 45-80 mg/dL | प्रोटीन: 15-45 mg/dL", "Bacterial meningitis: Very low glucose + very high protein + neutrophils."),
        FlashcardItem("fc_enz_1", "clinical_biochemistry", "Enzymes", "Most specific cardiac biomarker for AMI?", "हार्ट अटैक (AMI) का सबसे विशिष्ट बायोमार्कर?", "Cardiac Troponin I (cTnI) & Troponin T (cTnT)", "कार्डियक ट्रोपोनिन-I (cTnI)", "Rises in 3-6 hrs, stays elevated 7-10 days. CK-MB rises in 4-6 hrs."),
        FlashcardItem("fc_enz_2", "clinical_biochemistry", "Enzymes", "Enzyme inhibited by Sodium Fluoride in glucose tube?", "ग्लूकोज ट्यूब में NaF किस एंजाइम को रोकता है?", "Enolase (in Glycolysis)", "एनोलेज एंजाइम", "Prevents RBC glycolysis from lowering glucose by 5-7% per hour."),
        FlashcardItem("fc_enz_3", "clinical_biochemistry", "Enzymes", "More specific enzyme for Acute Pancreatitis: Amylase or Lipase?", "तीव्र अग्नाशयशोथ में अधिक विशिष्ट एंजाइम?", "Serum Lipase (remains elevated longer than Amylase)", "सीरम लाइपेज", "Amylase also rises in salivary gland mumps."),
        FlashcardItem("fc_vit_1", "general_science", "Vitamins", "Fat-soluble vs Water-soluble Vitamins?", "वसा में घुलनशील बनाम जल में घुलनशील विटामिन?", "Fat-soluble: A, D, E, K\nWater-soluble: B-complex & C", "वसा: A, D, E, K | जल: B-कॉम्प्लेक्स और C", "Vitamin K is essential for clotting factors II, VII, IX, X."),
        FlashcardItem("fc_vit_2", "hematology", "Vitamins", "Deficiency of which vitamins causes Megaloblastic Anemia?", "किस विटामिन की कमी से मेगालोब्लास्टिक एनीमिया होता है?", "Vitamin B12 (Cyanocobalamin) and Vitamin B9 (Folic Acid)", "विटामिन B12 और फोलिक एसिड (B9)", "Peripheral smear shows hypersegmented neutrophils (>5 lobes)."),
        FlashcardItem("fc_med_1", "medical_microbiology", "Culture Media", "Selective medium for Mycobacterium tuberculosis?", "M. tuberculosis के लिए सेलेक्टिव मीडिया?", "Lowenstein-Jensen (LJ) Medium (Egg-based + Malachite green)", "लोवेनस्टीन-जेन्सेन (LJ) मीडिया", "Inspissated at 85 C for 45 min; rough, tough, buff colonies."),
        FlashcardItem("fc_med_2", "medical_microbiology", "Culture Media", "Selective medium for Vibrio cholerae & colony color?", "विब्रियो कॉलेरी का सेलेक्टिव मीडिया और कॉलोनी रंग?", "TCBS Agar — Yellow flat colonies (Sucrose fermenter)", "TCBS आगर — पीली कॉलोनी", "Transport medium: Venkatraman-Ramakrishnan (VR) or Cary-Blair."),
        FlashcardItem("fc_med_3", "medical_microbiology", "Culture Media", "What are the selective & indicator agents in MacConkey Agar?", "मैककॉन्की आगर में सेलेक्टिव और इंडिकेटर एजेंट?", "Selective: Bile salts & Crystal violet\nIndicator: Neutral red (LF = Pink)", "बाइल सॉल्ट्स (सेलेक्टिव) एवं न्यूट्रल रेड (इंडिकेटर)", "E. coli & Klebsiella = Pink (LF); Salmonella & Shigella = Pale (NLF)."),
        FlashcardItem("fc_st_1", "medical_microbiology", "Staining", "4 reagents in Gram Staining (in exact sequence)?", "ग्राम स्टेनिंग के 4 रिएजेंट सही क्रम में?", "1. Crystal Violet -> 2. Gram's Iodine (Mordant) -> 3. Acetone/Alcohol -> 4. Safranin", "क्रिस्टल वायलेट -> ग्राम आयोडीन -> एसीटोन -> सैफ्रानिन", "Gram+ = Violet/Purple; Gram- = Pink/Red."),
        FlashcardItem("fc_st_2", "hematology", "Staining", "Which stain is used for Reticulocyte count?", "रेटिकुलोसाइट काउंट के लिए कौन सा स्टेन उपयोग होता है?", "Supravital stain: New Methylene Blue or Brilliant Cresyl Blue", "सुप्रावाइटल स्टेन: न्यू मेथिलीन ब्लू / ब्रिलियंट क्रेसिल ब्लू", "Stains residual RNA network inside living immature RBCs."),
        FlashcardItem("fc_inst_1", "lab_instruments", "Instruments", "Difference between Colorimeter & Spectrophotometer?", "कलरीमीटर और स्पेक्ट्रोफोटोमीटर में मुख्य अंतर?", "Colorimeter uses colored glass filters (Visible only); Spectrophotometer uses Prism/Grating (UV + Visible).", "कलरीमीटर में फिल्टर, स्पेक्ट्रोफोटोमीटर में प्रिज्म/ग्रेटिंग होता है।", "Both obey Beer-Lambert's Law (A = e * c * l)."),
        FlashcardItem("fc_inst_2", "lab_instruments", "Instruments", "Autoclave standard temperature, pressure & biological control?", "ऑटोक्लेव का मानक तापमान, दबाव और बायोलॉजिकल कंट्रोल?", "121 C at 15 psi for 15-20 min; Control: Geobacillus stearothermophilus", "121 C, 15 psi, 15 मिनट; कंट्रोल: G. stearothermophilus", "Sterilizes culture media, surgical linen, and biohazard waste."),
        FlashcardItem("fc_def_1", "lab_qc_qa", "Definitions", "Define Precision vs Accuracy in Laboratory QC.", "लैब QC में प्रिसीजन बनाम एक्यूरेसी की परिभाषा?", "Precision = Closeness of repeated measurements (monitored by IQC/SD).\nAccuracy = Closeness to true value (monitored by EQAS).", "प्रिसीजन = बार-बार समान रीडिंग; एक्यूरेसी = वास्तविक मान के निकटता।", "Westgard 1_3s detects Random error; 2_2s detects Systematic error."),
        FlashcardItem("fc_def_2", "blood_banking", "Definitions", "Define Direct vs Indirect Coombs Test (DAT vs IAT).", "डायरेक्ट बनाम इनडायरेक्ट कूम्ब्स टेस्ट?", "DAT: Detects antibodies already bound to RBCs in vivo (HDN, AIHA).\nIAT: Detects free antibodies in serum in vitro (Crossmatch, Rh antibody screen).", "DAT: RBC पर चिपकी एंटीबॉडी; IAT: सीरम में मुक्त एंटीबॉडी।", "Uses Anti-Human Globulin (AHG / Coombs serum).")
    )

    /** Topic-integrated medical diagrams & flowcharts (23 unique diagrams linked to Subject -> Chapter -> Topic). */
    val diagrams: List<DiagramItem>
        get() = TopicDiagramsData.diagrams
}
