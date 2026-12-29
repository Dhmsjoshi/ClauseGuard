package com.clauseguard.service.pdf;

import com.clauseguard.exception.PdfExtractionException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PdfBoxTextExtractorTest {

    private PdfTextExtractor pdfTextExtractor;

    @BeforeEach
    void setUp() {
        pdfTextExtractor = new PdfBoxTextExtractor();
    }

    @Test
    void extractText_success() throws IOException {
        byte[] pdfBytes;
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            contentStream.beginText();
            contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 12);
            contentStream.newLineAtOffset(100, 700);
            contentStream.showText("ClauseGuard Test Agreement - Auto Renewal Risk");
            contentStream.endText();
            contentStream.close();

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            pdfBytes = baos.toByteArray();
        }

        String extractedText = pdfTextExtractor.extractText(pdfBytes);
        assertThat(extractedText).isNotNull();
        assertThat(extractedText).contains("ClauseGuard Test Agreement - Auto Renewal Risk");
    }

    @Test
    void extractText_nullOrEmptyBytes_throwsException() {
        assertThatThrownBy(() -> pdfTextExtractor.extractText(null))
                .isInstanceOf(PdfExtractionException.class)
                .hasMessageContaining("null or empty");

        assertThatThrownBy(() -> pdfTextExtractor.extractText(new byte[0]))
                .isInstanceOf(PdfExtractionException.class)
                .hasMessageContaining("null or empty");
    }

    @Test
    void extractText_invalidPdfBytes_throwsException() {
        byte[] invalidBytes = "Not a valid PDF content".getBytes();
        assertThatThrownBy(() -> pdfTextExtractor.extractText(invalidBytes))
                .isInstanceOf(PdfExtractionException.class);
    }
}
