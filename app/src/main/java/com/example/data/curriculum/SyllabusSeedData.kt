package com.example.data.curriculum

import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope
import com.example.data.model.SyllabusVerificationStatus

/**
 * Master Curriculum Registry for EXAMprep:
 * Aggregates all 17 Indian Government Medical Laboratory Technician subjects
 * and 190+ comprehensive bilingual chapters with nested Topics -> Subtopics -> Notes,
 * Reference Ranges, Comparison Tables, Flowcharts, High-Yield Points, and Revision Notes.
 */
object SyllabusSeedData {

    private const val CORE_MLT_SOURCE = "Standard Indian DMLT / BMLT Core Curriculum (Not Officially Notification-Verified)"
    private const val NON_TECH_SOURCE = "Standard Indian Govt Paramedical Aptitude Pattern (Not Officially Notification-Verified)"

    val allSubjects: List<SubjectInfo> = listOf(
        SubjectInfo(
            id = "clinical_biochemistry",
            nameEn = "Clinical Biochemistry",
            nameHi = "क्लिनिकल बायोकेमिस्ट्री",
            category = "Core MLT",
            weightageHint = "High Weightage (14-18%)",
            iconName = "science",
            orderIndex = 1,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "hematology",
            nameEn = "Hematology",
            nameHi = "हीमेटोलॉजी",
            category = "Core MLT",
            weightageHint = "High Weightage (14-18%)",
            iconName = "bloodtype",
            orderIndex = 2,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "clinical_pathology",
            nameEn = "Clinical Pathology",
            nameHi = "क्लिनिकल पैथोलॉजी",
            category = "Core MLT",
            weightageHint = "High Weightage (10-12%)",
            iconName = "biotech",
            orderIndex = 3,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "medical_microbiology",
            nameEn = "Medical Microbiology",
            nameHi = "मेडिकल माइक्रोबायोलॉजी",
            category = "Core MLT",
            weightageHint = "High Weightage (12-15%)",
            iconName = "coronavirus",
            orderIndex = 4,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "histopathology_cytology",
            nameEn = "Histopathology & Cytology",
            nameHi = "हिस्टोपैथोलॉजी एवं साइटोलॉजी",
            category = "Core MLT",
            weightageHint = "Medium-High (8-10%)",
            iconName = "layers",
            orderIndex = 5,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "immunology_serology",
            nameEn = "Immunology & Serology",
            nameHi = "इम्यूनोलॉजी एवं सीरोलॉजी",
            category = "Core MLT",
            weightageHint = "Medium-High (7-10%)",
            iconName = "shield",
            orderIndex = 6,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "blood_banking",
            nameEn = "Blood Banking & Transfusion Medicine",
            nameHi = "ब्लड बैंकिंग एवं ट्रांसफ्यूजन मेडिसिन",
            category = "Core MLT",
            weightageHint = "High Weightage (8-12%)",
            iconName = "volunteer_activism",
            orderIndex = 7,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "anatomy_physiology",
            nameEn = "Human Anatomy & Physiology",
            nameHi = "मानव शरीर रचना एवं क्रिया विज्ञान",
            category = "Core MLT",
            weightageHint = "Medium (6-8%)",
            iconName = "accessibility_new",
            orderIndex = 8,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "medical_genetics",
            nameEn = "Medical Genetics",
            nameHi = "मेडिकल जेनेटिक्स",
            category = "Core MLT",
            weightageHint = "Moderate (3-5%)",
            iconName = "hub",
            orderIndex = 9,
            examCodes = listOf("AIIMS_CRE", "RRB_LAB_TECH", "ESIC_MLT", "MP_GROUP_5", "NHM_STATE"),
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "lab_instruments",
            nameEn = "Laboratory Instruments",
            nameHi = "प्रयोगशाला उपकरण",
            category = "Core MLT",
            weightageHint = "High Yield (6-8%)",
            iconName = "precision_manufacturing",
            orderIndex = 10,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "lab_qc_qa",
            nameEn = "Lab Quality Control & QA",
            nameHi = "लैब गुणवत्ता नियंत्रण (QC/QA)",
            category = "Core MLT",
            weightageHint = "High Yield (4-6%)",
            iconName = "verified",
            orderIndex = 11,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "lab_safety_bmw",
            nameEn = "Lab Safety & Biomedical Waste",
            nameHi = "लैब सुरक्षा एवं बायोमेडिकल कचरा प्रबंधन",
            category = "Core MLT",
            weightageHint = "Guaranteed 3-5 Qs",
            iconName = "health_and_safety",
            orderIndex = 12,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.COMMON_MLT,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = CORE_MLT_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "computer_knowledge",
            nameEn = "Computer Knowledge",
            nameHi = "कंप्यूटर ज्ञान",
            category = "Non-Technical",
            weightageHint = "MP Group 5 / AIIMS / RRB",
            iconName = "computer",
            orderIndex = 13,
            examCodes = listOf("MP_GROUP_5", "AIIMS_CRE", "RRB_LAB_TECH", "ESIC_MLT", "NHM_STATE"),
            syllabusScope = SyllabusScope.GENERAL_APTITUDE,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = NON_TECH_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "general_science",
            nameEn = "General Science",
            nameHi = "सामान्य विज्ञान",
            category = "Non-Technical",
            weightageHint = "RRB / MP Group 5 / ESIC",
            iconName = "psychology",
            orderIndex = 14,
            examCodes = listOf("MP_GROUP_5", "RRB_LAB_TECH", "ESIC_MLT", "NHM_STATE", "AIIMS_CRE"),
            syllabusScope = SyllabusScope.GENERAL_APTITUDE,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = NON_TECH_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "general_knowledge",
            nameEn = "General Knowledge",
            nameHi = "सामान्य ज्ञान (GK)",
            category = "Non-Technical",
            weightageHint = "India / MP / Health GK",
            iconName = "public",
            orderIndex = 15,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.GENERAL_APTITUDE,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = NON_TECH_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "reasoning_math",
            nameEn = "Reasoning & Mathematics",
            nameHi = "तर्कशक्ति एवं गणित",
            category = "Non-Technical",
            weightageHint = "Quantitative & Logic",
            iconName = "calculate",
            orderIndex = 16,
            examCodes = ALL_MLT_EXAM_CODES,
            syllabusScope = SyllabusScope.GENERAL_APTITUDE,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = NON_TECH_SOURCE,
            examYear = 2025
        ),
        SubjectInfo(
            id = "english_hindi",
            nameEn = "English & Hindi",
            nameHi = "अंग्रेजी एवं हिंदी व्याकरण",
            category = "Non-Technical",
            weightageHint = "MP Group 5 / AIIMS / State",
            iconName = "translate",
            orderIndex = 17,
            examCodes = listOf("MP_GROUP_5", "AIIMS_CRE", "NHM_STATE", "ESIC_MLT"),
            syllabusScope = SyllabusScope.GENERAL_APTITUDE,
            verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
            sourceName = NON_TECH_SOURCE,
            examYear = 2025
        )
    )

    val chapters: List<SyllabusChapter> by lazy {
        buildList {
            addAll(SyllabusBiochemAndHemeData.clinicalBiochemistryChapters)
            addAll(HematologyMasterData.chapters)
            addAll(SyllabusClinicalPathologyData.chapters)
            addAll(SyllabusMicrobiologyData.chapters)
            addAll(SyllabusHistopathologyData.chapters)
            addAll(SyllabusImmunologyData.chapters)
            addAll(SyllabusBloodBankingData.chapters)
            addAll(SyllabusAnatomyData.chapters)
            addAll(SyllabusGeneticsData.chapters)
            addAll(SyllabusInstrumentsData.chapters)
            addAll(SyllabusQcSafetyData.chapters)
            addAll(SyllabusCompScienceGkData.chapters)
            addAll(SyllabusMathLanguageData.chapters)
        }
    }

    fun subjectById(id: String): SubjectInfo =
        allSubjects.firstOrNull { it.id == id } ?: allSubjects.first()
}
