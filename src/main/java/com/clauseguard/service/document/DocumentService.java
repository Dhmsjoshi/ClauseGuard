package com.clauseguard.service.document;

import com.clauseguard.dto.DocumentResponse;

import java.util.List;

public interface DocumentService {
    DocumentResponse uploadDocument(String fileName, byte[] pdfBytes);
    List<DocumentResponse> getAllDocuments();
    DocumentResponse getDocumentById(Long id);
}
