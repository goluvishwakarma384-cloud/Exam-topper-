package com.example.core

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.example.data.model.LanguageMode
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import java.io.File
import java.io.FileOutputStream

object PdfNotesExporter {

    private const val PAGE_WIDTH = 595 // A4 at 72 dpi
    private const val PAGE_HEIGHT = 842
    private const val MARGIN = 36f
    private const val CONTENT_WIDTH = (PAGE_WIDTH - 72)

    fun exportChapterPdf(
        context: Context,
        subject: SubjectInfo,
        chapter: SyllabusChapter,
        languageMode: LanguageMode,
        onePageRevision: Boolean = false
    ): Result<File> {
        return try {
            val pdfDir = File(context.cacheDir, "pdf_notes").apply { mkdirs() }
            val safeName = chapter.id.replace(Regex("[^a-zA-Z0-9_-]"), "_")
            val suffix = if (onePageRevision) "chart" else languageMode.name.lowercase()
            val outFile = File(pdfDir, "EXAMprep_${safeName}_$suffix.pdf")

            val document = PdfDocument()
            var pageNumber = 1
            var page = document.startPage(
                PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
            )
            var canvas = page.canvas
            var y = 0f

            val headerBgPaint = Paint().apply {
                color = Color.parseColor("#0B57A4")
                style = Paint.Style.FILL
            }
            val accentStripePaint = Paint().apply {
                color = Color.parseColor("#00838F")
                style = Paint.Style.FILL
            }
            val tableHeaderPaint = Paint().apply {
                color = Color.parseColor("#D6E7FF")
                style = Paint.Style.FILL
            }
            val tableAltPaint = Paint().apply {
                color = Color.parseColor("#F4F8FC")
                style = Paint.Style.FILL
            }
            val highlightBoxPaint = Paint().apply {
                color = Color.parseColor("#FFF8E1")
                style = Paint.Style.FILL
            }
            val borderPaint = Paint().apply {
                color = Color.parseColor("#B0C4D8")
                style = Paint.Style.STROKE
                strokeWidth = 0.8f
            }

            val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                textSize = 18f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val subHeaderPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#D6F4F9")
                textSize = 10.5f
            }
            val sectionPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#0B57A4")
                textSize = 13f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#142638")
                textSize = if (onePageRevision) 9.5f else 10.5f
            }
            val boldBodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#0F1E2E")
                textSize = if (onePageRevision) 9.5f else 10.5f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val footerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#607388")
                textSize = 8.5f
            }

            fun drawFooter() {
                canvas.drawLine(MARGIN, PAGE_HEIGHT - 30f, PAGE_WIDTH - MARGIN, PAGE_HEIGHT - 30f, borderPaint)
                canvas.drawText(
                    "EXAMprep • Learn Smart | Practice Hard | Crack Your Exam",
                    MARGIN,
                    PAGE_HEIGHT - 16f,
                    footerPaint
                )
                canvas.drawText(
                    "Page $pageNumber",
                    PAGE_WIDTH - MARGIN - 42f,
                    PAGE_HEIGHT - 16f,
                    footerPaint
                )
            }

            fun ensureSpace(neededHeight: Float) {
                if (!onePageRevision && y + neededHeight > PAGE_HEIGHT - 48f) {
                    drawFooter()
                    document.finishPage(page)
                    pageNumber += 1
                    page = document.startPage(
                        PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
                    )
                    canvas = page.canvas
                    y = MARGIN
                }
            }

            fun drawWrappedText(text: String, paint: TextPaint, x: Float = MARGIN, width: Int = CONTENT_WIDTH) {
                if (text.isBlank()) return
                val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, width)
                    .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                    .setLineSpacing(2.5f, 1f)
                    .build()
                ensureSpace(layout.height.toFloat() + 6f)
                canvas.save()
                canvas.translate(x, y)
                layout.draw(canvas)
                canvas.restore()
                y += layout.height + 6f
            }

            fun pickText(en: String, hi: String): String = when (languageMode) {
                LanguageMode.ENGLISH -> en
                LanguageMode.HINDI -> hi.ifBlank { en }
                LanguageMode.BILINGUAL -> if (hi.isBlank() || hi == en) en else "$en\n$hi"
            }

            // Header Banner
            canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), 84f, headerBgPaint)
            canvas.drawRect(0f, 84f, PAGE_WIDTH.toFloat(), 90f, accentStripePaint)
            val modeLabel = if (onePageRevision) "ONE-PAGE REVISION CHART" else "EXAM-ORIENTED NOTES"
            canvas.drawText("EXAMprep  |  $modeLabel  |  ${subject.nameEn.uppercase()}", MARGIN, 24f, subHeaderPaint)
            val heading = when (languageMode) {
                LanguageMode.ENGLISH -> chapter.titleEn
                LanguageMode.HINDI -> chapter.titleHi
                LanguageMode.BILINGUAL -> "${chapter.titleEn} / ${chapter.titleHi}"
            }
            val headLayout = StaticLayout.Builder.obtain(heading, 0, heading.length, titlePaint, CONTENT_WIDTH)
                .setMaxLines(2)
                .build()
            canvas.save()
            canvas.translate(MARGIN, 34f)
            headLayout.draw(canvas)
            canvas.restore()
            y = 104f

            // Overview & Definition
            drawWrappedText("1. Overview & Key Definitions", sectionPaint)
            drawWrappedText(pickText(chapter.summaryEn, chapter.summaryHi), bodyPaint)

            // Principle & Procedure (skip verbose procedure in 1-page chart if tight)
            if (chapter.principleEn.isNotBlank()) {
                drawWrappedText("2. Clinical Principle", sectionPaint)
                drawWrappedText(pickText(chapter.principleEn, chapter.principleHi), bodyPaint)
            }
            if (!onePageRevision && chapter.procedureEn.isNotBlank()) {
                drawWrappedText("3. Standard Laboratory Procedure", sectionPaint)
                drawWrappedText(pickText(chapter.procedureEn, chapter.procedureHi), bodyPaint)
            }
            if (chapter.peripheralSmearEn.isNotBlank()) {
                drawWrappedText("Peripheral Blood Smear Findings", sectionPaint)
                drawWrappedText(pickText(chapter.peripheralSmearEn, chapter.peripheralSmearHi), bodyPaint)
            }

            // Normal Reference Ranges Table
            if (chapter.normalRanges.isNotEmpty()) {
                drawWrappedText("Normal Reference Ranges (High-Yield Table)", sectionPaint)
                val rowHeight = 20f
                ensureSpace(rowHeight * 2)
                canvas.drawRect(MARGIN, y, PAGE_WIDTH - MARGIN, y + rowHeight, tableHeaderPaint)
                canvas.drawRect(MARGIN, y, PAGE_WIDTH - MARGIN, y + rowHeight, borderPaint)
                canvas.drawText("Parameter", MARGIN + 6f, y + 14f, boldBodyPaint)
                canvas.drawText("Normal Range", MARGIN + 185f, y + 14f, boldBodyPaint)
                canvas.drawText("Clinical Note", MARGIN + 335f, y + 14f, boldBodyPaint)
                y += rowHeight

                chapter.normalRanges.take(if (onePageRevision) 6 else 25).forEachIndexed { idx, row ->
                    ensureSpace(rowHeight + 4f)
                    if (idx % 2 == 1) {
                        canvas.drawRect(MARGIN, y, PAGE_WIDTH - MARGIN, y + rowHeight, tableAltPaint)
                    }
                    canvas.drawRect(MARGIN, y, PAGE_WIDTH - MARGIN, y + rowHeight, borderPaint)
                    canvas.drawText(row.parameter.take(28), MARGIN + 6f, y + 14f, bodyPaint)
                    canvas.drawText(row.normalRange.take(22), MARGIN + 185f, y + 14f, boldBodyPaint)
                    canvas.drawText(row.significance.take(30), MARGIN + 335f, y + 14f, bodyPaint)
                    y += rowHeight
                }
                y += 10f
            }

            // High-Yield Examiner Points
            val points = when (languageMode) {
                LanguageMode.ENGLISH -> chapter.highYieldPointsEn
                LanguageMode.HINDI -> chapter.highYieldPointsHi.ifEmpty { chapter.highYieldPointsEn }
                LanguageMode.BILINGUAL -> chapter.highYieldPointsEn.mapIndexed { i, en ->
                    val hi = chapter.highYieldPointsHi.getOrNull(i).orEmpty()
                    if (hi.isNotBlank()) "$en ($hi)" else en
                }
            }
            if (points.isNotEmpty()) {
                ensureSpace(64f)
                drawWrappedText("High-Yield Examiner Points (Must Memorize)", sectionPaint)
                val startBoxY = y
                val combined = points.joinToString("\n") { "• $it" }
                val layout = StaticLayout.Builder.obtain(
                    combined,
                    0,
                    combined.length,
                    bodyPaint,
                    CONTENT_WIDTH - 16
                ).setLineSpacing(2.5f, 1f).build()
                ensureSpace(layout.height + 16f)
                canvas.drawRect(MARGIN, y, PAGE_WIDTH - MARGIN, y + layout.height + 14f, highlightBoxPaint)
                canvas.drawRect(MARGIN, y, PAGE_WIDTH - MARGIN, y + layout.height + 14f, borderPaint)
                canvas.save()
                canvas.translate(MARGIN + 8f, y + 7f)
                layout.draw(canvas)
                canvas.restore()
                y = maxOf(startBoxY, y) + layout.height + 20f
            }

            // One-Page Revision Notes
            val revNotes = when (languageMode) {
                LanguageMode.ENGLISH -> chapter.revisionNotesEn
                LanguageMode.HINDI -> chapter.revisionNotesHi.ifEmpty { chapter.revisionNotesEn }
                LanguageMode.BILINGUAL -> chapter.revisionNotesEn.mapIndexed { i, en ->
                    val hi = chapter.revisionNotesHi.getOrNull(i).orEmpty()
                    if (hi.isNotBlank()) "$en ($hi)" else en
                }
            }
            if (revNotes.isNotEmpty()) {
                ensureSpace(48f)
                drawWrappedText("Quick Revision Summary", sectionPaint)
                val revText = revNotes.take(if (onePageRevision) 5 else 25).joinToString("\n") { "✓ $it" }
                drawWrappedText(revText, bodyPaint)
            }

            drawFooter()
            document.finishPage(page)

            FileOutputStream(outFile).use { fos ->
                document.writeTo(fos)
            }
            document.close()
            Result.success(outFile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun shareOrOpenPdf(context: Context, file: File) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, file.nameWithoutExtension)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val chooser = Intent.createChooser(shareIntent, "Open or Share PDF Notes").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
    }
}
