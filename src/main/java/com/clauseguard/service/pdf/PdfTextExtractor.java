package com.clauseguard.service.pdf;

public interface PdfTextExtractor {
    String extractText(byte[] pdfBytes);
}
