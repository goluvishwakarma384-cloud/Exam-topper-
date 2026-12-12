package com.example

import com.example.data.curriculum.SyllabusSeedData
import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.SyllabusVerificationStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MasterSyllabusTest {

    @Test
    fun allSeventeenSubjectsExistWithSubstantialChapters() {
        val subjects = SyllabusSeedData.allSubjects
        val chapters = SyllabusSeedData.chapters

        assertEquals("Expected all 17 MLT exam subjects", 17, subjects.size)
        assertTrue(
            "Expected comprehensive expanded syllabus (>= 180 chapters), got ${chapters.size}",
            chapters.size >= 180
        )

        val subjectIds = subjects.map { it.id }.toSet()
        assertEquals("Duplicate subject IDs found", 17, subjectIds.size)

        subjects.forEach { subj ->
            val subjChapters = chapters.filter { it.subjectId == subj.id }
            assertTrue(
                "Subject ${subj.id} must have >= 8 chapters, found ${subjChapters.size}",
                subjChapters.size >= 8
            )
        }
    }

    @Test
    fun clinicalBiochemistryHasAllTwentyEightRequiredChapters() {
        val biochemChapters = SyllabusSeedData.chapters.filter { it.subjectId == "clinical_biochemistry" }
        assertEquals(
            "Clinical Biochemistry must contain all 28 expanded chapters",
            28,
            biochemChapters.size
        )

        val combinedTitles = biochemChapters.joinToString(" | ") { it.titleEn.lowercase() }
        val requiredTopics = listOf(
            "introduction",
            "organization",
            "specimen",
            "carbohydrate",
            "glycolysis",
            "glycogenesis",
            "gluconeogenesis",
            "tca",
            "lipid",
            "protein",
            "amino acid",
            "urea",
            "enzymes",
            "vitamins",
            "liver",
            "kidney",
            "thyroid",
            "cardiac",
            "pancreatic",
            "electrolytes",
            "glucose",
            "ogtt",
            "bilirubin",
            "colorimetry",
            "spectrophotometry",
            "electrophoresis",
            "chromatography",
            "quality control"
        )
        requiredTopics.forEach { keyword ->
            assertTrue(
                "Clinical Biochemistry missing chapter keyword '$keyword'",
                combinedTitles.contains(keyword)
            )
        }
    }

    @Test
    fun chapterIdsAreUniqueAndPreserveLegacyQuestionBankIds() {
        val chapters = SyllabusSeedData.chapters
        val ids = chapters.map { it.id }
        val uniqueIds = ids.toSet()
        assertEquals(
            "Duplicate chapter IDs detected: ${ids.groupingBy { it }.eachCount().filter { it.value > 1 }}",
            ids.size,
            uniqueIds.size
        )

        val legacyIds = listOf(
            "heme_cbc_anticoagulants",
            "heme_anemias_coagulation",
            "biochem_glucose_lft_kft",
            "biochem_enzymes_lipids_electrolytes",
            "clinpath_urine_bodyfluids",
            "micro_sterilization_staining_media",
            "histo_tissue_processing_stains",
            "immuno_ab_elisa_serology",
            "bb_abo_rh_crossmatch",
            "inst_microscope_photometry_centrifuge",
            "qc_westgard_lj_nabl",
            "safety_bmw_rules_2016",
            "anat_systems_overview",
            "genetics_dna_pcr_chromosomes",
            "comp_basics_lis_ms_office",
            "math_ratio_percent_logic",
            "gk_india_mp_health"
        )
        legacyIds.forEach { legacyId ->
            assertTrue(
                "Legacy chapter ID '$legacyId' must remain present for bookmarks and PYQ links",
                legacyId in uniqueIds
            )
        }
    }

    @Test
    fun everyChapterHasBilingualContentTopicsHighYieldAndHonestVerification() {
        SyllabusSeedData.chapters.forEach { ch ->
            assertTrue("Blank titleEn in ${ch.id}", ch.titleEn.isNotBlank())
            assertTrue("Blank titleHi in ${ch.id}", ch.titleHi.isNotBlank())
            assertTrue("Blank summaryEn in ${ch.id}", ch.summaryEn.isNotBlank())
            assertTrue("Blank summaryHi in ${ch.id}", ch.summaryHi.isNotBlank())
            assertTrue("Chapter ${ch.id} must have >= 1 nested topic", ch.topics.isNotEmpty())
            assertTrue("Chapter ${ch.id} must have high-yield points", ch.highYieldPointsEn.isNotEmpty())
            assertTrue("Chapter ${ch.id} must have exam codes", ch.examCodes.isNotEmpty())
            assertEquals(
                "Bundled seed chapter ${ch.id} must NOT claim official notification verification without official source",
                SyllabusVerificationStatus.UNVERIFIED_STANDARD,
                ch.verificationStatus
            )
        }
    }

    @Test
    fun examFiltersAndDeepSearchWorkAcrossTopicsAndSubtopics() {
        val chapters = SyllabusSeedData.chapters

        ALL_MLT_EXAM_CODES.forEach { examCode ->
            val count = chapters.count { it.matchesExam(examCode) }
            assertTrue("Expected chapters for $examCode, found $count", count >= 150)
        }

        // MP Group 5 specific GK chapter should match MP_GROUP_5 but not RRB_LAB_TECH
        val mpSpecial = chapters.first { it.id == "gk_mp_special" }
        assertTrue(mpSpecial.matchesExam("MP_GROUP_5"))
        assertFalse(mpSpecial.matchesExam("RRB_LAB_TECH"))
        assertTrue(mpSpecial.matchesExam("ALL"))

        // Deep search matches nested subtopic/topic terms
        val westgardMatches = chapters.filter { it.matchesSearch("Westgard") }
        assertTrue("Expected deep search for 'Westgard' to match QC chapters", westgardMatches.isNotEmpty())

        val beerLambertMatches = chapters.filter { it.matchesSearch("Beer-Lambert") }
        assertTrue("Expected deep search for 'Beer-Lambert' to match photometry chapters", beerLambertMatches.isNotEmpty())

        val smearMatches = chapters.filter { it.matchesSearch("schistocytes") }
        assertTrue("Expected deep search to match peripheral smear findings", smearMatches.isNotEmpty())
    }

    @Test
    fun hematologyHasAllThirtyChaptersWithSixHundredBilingualMcqs() {
        val hemeChapters = SyllabusSeedData.chapters
            .filter { it.subjectId == "hematology" }
            .sortedBy { it.orderIndex }

        assertEquals("Hematology must contain exactly 30 expanded chapters", 30, hemeChapters.size)
        assertEquals("Hematology chapters must be ordered 1..30", (1..30).toList(), hemeChapters.map { it.orderIndex })

        val expectedTitleKeywords = listOf(
            "introduction to hematology",
            "composition and functions of blood",
            "hematopoiesis",
            "bone marrow",
            "rbc morphology",
            "hemoglobin",
            "anemia",
            "iron metabolism",
            "megaloblastic",
            "hemolytic",
            "thalassemia",
            "wbc morphology",
            "leukocytosis",
            "leukemia",
            "lymphoma",
            "platelets",
            "thrombocytopenia",
            "hemostasis",
            "coagulation pathways",
            "pt, inr, aptt",
            "esr and crp",
            "reticulocyte",
            "absolute eosinophil",
            "peripheral blood smear",
            "complete blood count",
            "rbc indices",
            "instruments",
            "automated hematology analyzers",
            "quality control",
            "special hematological investigations"
        )
        expectedTitleKeywords.forEachIndexed { idx, keyword ->
            val actualTitle = hemeChapters[idx].titleEn.lowercase()
            assertTrue(
                "Hematology chapter ${idx + 1} expected keyword '$keyword', got '${hemeChapters[idx].titleEn}'",
                actualTitle.contains(keyword)
            )
        }

        val allMcqIds = mutableSetOf<String>()
        hemeChapters.forEach { ch ->
            assertTrue("Blank principleEn in ${ch.id}", ch.principleEn.isNotBlank())
            assertTrue("Blank procedureEn in ${ch.id}", ch.procedureEn.isNotBlank())
            assertTrue("Blank peripheralSmearEn in ${ch.id}", ch.peripheralSmearEn.isNotBlank())
            assertTrue("Blank peripheralSmearHi in ${ch.id}", ch.peripheralSmearHi.isNotBlank())
            assertTrue("Missing normalRanges in ${ch.id}", ch.normalRanges.isNotEmpty())
            assertTrue("Missing tableHeaders in ${ch.id}", ch.tableHeaders.size >= 3)
            assertTrue("Missing tableRows in ${ch.id}", ch.tableRows.isNotEmpty())
            assertTrue("Missing flowchartSteps in ${ch.id}", ch.flowchartSteps.isNotEmpty())
            assertTrue("Missing revisionNotesEn in ${ch.id}", ch.revisionNotesEn.isNotEmpty())
            assertTrue("Missing revisionNotesHi in ${ch.id}", ch.revisionNotesHi.isNotEmpty())
            assertTrue("Chapter ${ch.id} must have >= 3 topics", ch.topics.size >= 3)
            ch.topics.forEach { t ->
                assertTrue("Topic ${t.id} in ${ch.id} must have subtopics", t.subtopics.isNotEmpty())
            }
            assertEquals("Chapter ${ch.id} must have exactly 20 practice MCQs", 20, ch.chapterMcqs.size)
            ch.chapterMcqs.forEach { q ->
                assertTrue("Duplicate Hematology MCQ ID: ${q.id}", allMcqIds.add(q.id))
                assertEquals("MCQ ${q.id} subjectId mismatch", "hematology", q.subjectId)
                assertEquals("MCQ ${q.id} chapterId mismatch", ch.id, q.chapterId)
                assertTrue("MCQ ${q.id} must have 4 complete options", q.hasCompleteOptions())
                assertTrue("MCQ ${q.id} optionsHi must have 4 non-blank entries", q.optionsHi.size == 4 && q.optionsHi.all { it.isNotBlank() })
                assertTrue("MCQ ${q.id} correctIndex out of range", q.correctIndex in 0..3)
                assertTrue("MCQ ${q.id} blank explanationEn", q.explanationEn.isNotBlank())
                assertTrue("MCQ ${q.id} blank explanationHi", q.explanationHi.isNotBlank())
            }
        }
        assertEquals("Total Hematology chapter MCQs must be 600", 600, allMcqIds.size)
    }
}
