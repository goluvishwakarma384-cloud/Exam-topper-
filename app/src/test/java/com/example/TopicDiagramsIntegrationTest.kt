package com.example

import com.example.data.curriculum.FlashcardsAndDiagramsSeedData
import com.example.data.curriculum.SyllabusSeedData
import com.example.data.curriculum.TopicDiagramsData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies topic-wise diagram integration across EXAMprep:
 * - Zero deleted original diagrams (all 16 preserved) + 7 newly mapped diagrams = 23 total
 * - Zero duplicate diagram IDs or unrelated diagram bleed
 * - Every diagram resolves to an existing Subject -> Chapter -> Topic in SyllabusSeedData
 * - Explicit end-to-end checks for Glycolysis, Hematopoiesis, and ELISA topics
 */
class TopicDiagramsIntegrationTest {

    @Test
    fun allOriginal16AndNew7DiagramsPresentWithoutDuplicates() {
        val diagrams = TopicDiagramsData.diagrams
        assertEquals("Expected all 23 unique diagrams (16 original + 7 new)", 23, diagrams.size)
        assertEquals("Duplicate diagram IDs detected", diagrams.size, diagrams.map { it.id }.toSet().size)
        assertEquals(
            "FlashcardsAndDiagramsSeedData.diagrams must delegate to TopicDiagramsData",
            diagrams.map { it.id },
            FlashcardsAndDiagramsSeedData.diagrams.map { it.id }
        )

        val expectedOriginalIds = setOf(
            "diag_hematopoiesis",
            "diag_rbc_maturation",
            "diag_wbc_maturation",
            "diag_coagulation",
            "diag_glycolysis",
            "diag_krebs",
            "diag_urea_cycle",
            "diag_lft_kft",
            "diag_dna_replication",
            "diag_elisa",
            "diag_pcr",
            "diag_microscope",
            "diag_lab_equipment",
            "diag_staining",
            "diag_bacterial_class",
            "diag_culture_media"
        )
        val expectedNewIds = setOf(
            "diag_lipid_metabolism",
            "diag_lft_flowchart",
            "diag_kft_flowchart",
            "diag_hemoglobin_structure",
            "diag_blood_cell_morphology",
            "diag_zn_staining",
            "diag_ag_ab_reaction"
        )
        val actualIds = diagrams.map { it.id }.toSet()
        assertTrue("Missing original diagrams: ${expectedOriginalIds - actualIds}", actualIds.containsAll(expectedOriginalIds))
        assertTrue("Missing newly requested diagrams: ${expectedNewIds - actualIds}", actualIds.containsAll(expectedNewIds))
    }

    @Test
    fun everyDiagramMapsToExistingSubjectChapterAndTopicWithValidVisualAndMcqs() {
        val subjectsById = SyllabusSeedData.allSubjects.associateBy { it.id }
        val chaptersById = SyllabusSeedData.chapters.associateBy { it.id }

        assertEquals("All 17 subjects must remain intact", 17, subjectsById.size)

        for (diagram in TopicDiagramsData.diagrams) {
            val subject = subjectsById[diagram.subjectId]
            assertNotNull("Diagram ${diagram.id} references unknown subject ${diagram.subjectId}", subject)

            val chapter = chaptersById[diagram.chapterId]
            assertNotNull("Diagram ${diagram.id} references unknown chapter ${diagram.chapterId}", chapter)
            assertEquals(
                "Diagram ${diagram.id} subjectId mismatch with chapter ${diagram.chapterId}",
                chapter!!.subjectId,
                diagram.subjectId
            )

            val topic = chapter.topics.firstOrNull { it.id == diagram.topicId }
            assertNotNull(
                "Diagram ${diagram.id} references unknown topic ${diagram.topicId} inside chapter ${diagram.chapterId}",
                topic
            )

            assertTrue(
                "Diagram ${diagram.id} must have either illustrationRes or visualKey",
                diagram.illustrationRes != null || diagram.visualKey.isNotBlank()
            )
            assertTrue("Diagram ${diagram.id} must have non-blank English caption", diagram.captionEn.isNotBlank())
            assertTrue("Diagram ${diagram.id} must have non-blank Hindi caption", diagram.captionHi.isNotBlank())
            assertTrue("Diagram ${diagram.id} must have non-blank English explanation", diagram.explanationEn.isNotBlank())
            assertTrue("Diagram ${diagram.id} must have non-blank Hindi explanation", diagram.explanationHi.isNotBlank())
            assertTrue("Diagram ${diagram.id} must have numbered labels", diagram.labels.isNotEmpty())
            assertTrue("Diagram ${diagram.id} must have flowchart nodes", diagram.flowNodes.isNotEmpty())
            assertTrue("Diagram ${diagram.id} must include diagram-based MCQs", diagram.diagramMcqs.isNotEmpty())
            diagram.diagramMcqs.forEach { mcq ->
                assertTrue("MCQ ${mcq.id} on diagram ${diagram.id} has incomplete options", mcq.hasCompleteOptions())
            }
        }
    }

    @Test
    fun glycolysisTopicDisplaysExactGlycolysisDiagramOnly() {
        val chapter = SyllabusSeedData.chapters.firstOrNull { it.id == "biochem_glycolysis" }
        assertNotNull("Glycolysis chapter must exist", chapter)
        val topic = chapter!!.topics.firstOrNull { it.id == "biochem_glyc_t1" }
        assertNotNull("Glycolysis topic must exist", topic)

        val linked = TopicDiagramsData.diagramsForTopic(chapter.id, topic!!.id)
        assertEquals("Glycolysis topic must show exactly 1 linked diagram", 1, linked.size)
        val diag = linked.first()
        assertEquals("diag_glycolysis", diag.id)
        assertNotNull("Glycolysis diagram must have bundled high-res illustration", diag.illustrationRes)
        assertTrue(diag.titleEn.contains("Glycolysis", ignoreCase = true))
        assertFalse(diag.captionEn.isBlank())
        assertTrue(diag.diagramMcqs.isNotEmpty())
    }

    @Test
    fun hematopoiesisTopicDisplaysExactHematopoiesisDiagramOnly() {
        val chapter = SyllabusSeedData.chapters.firstOrNull { it.id == "heme_03_hematopoiesis" }
        assertNotNull("Hematopoiesis chapter must exist", chapter)
        val topic = chapter!!.topics.firstOrNull { it.id == "heme_03_t2" }
        assertNotNull("Hematopoiesis lineage topic must exist", topic)

        val linked = TopicDiagramsData.diagramsForTopic(chapter.id, topic!!.id)
        assertEquals("Hematopoiesis topic must show exactly 1 linked diagram", 1, linked.size)
        val diag = linked.first()
        assertEquals("diag_hematopoiesis", diag.id)
        assertNotNull("Hematopoiesis diagram must have bundled high-res illustration", diag.illustrationRes)
        assertTrue(diag.titleEn.contains("Hematopoiesis", ignoreCase = true))
        assertFalse(diag.captionEn.isBlank())
        assertTrue(diag.diagramMcqs.isNotEmpty())
    }

    @Test
    fun elisaTopicDisplaysExactElisaDiagramOnly() {
        val chapter = SyllabusSeedData.chapters.firstOrNull { it.id == "immuno_ab_elisa_serology" }
        assertNotNull("ELISA chapter must exist", chapter)
        val topic = chapter!!.topics.firstOrNull { it.id == "immuno_ab_elisa_serology_t1" }
        assertNotNull("ELISA topic must exist", topic)

        val linked = TopicDiagramsData.diagramsForTopic(chapter.id, topic!!.id)
        assertEquals("ELISA topic must show exactly 1 linked diagram", 1, linked.size)
        val diag = linked.first()
        assertEquals("diag_elisa", diag.id)
        assertNotNull("ELISA diagram must have bundled high-res illustration", diag.illustrationRes)
        assertTrue(diag.titleEn.contains("ELISA", ignoreCase = true))
        assertFalse(diag.captionEn.isBlank())
        assertTrue(diag.diagramMcqs.isNotEmpty())
    }
}
