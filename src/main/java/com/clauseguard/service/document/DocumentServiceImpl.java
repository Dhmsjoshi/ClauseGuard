package com.clauseguard.service.document;

import com.clauseguard.dto.DocumentResponse;
import com.clauseguard.entity.DocumentEntity;
import com.clauseguard.exception.DocumentNotFoundException;
import com.clauseguard.exception.InvalidDocumentException;
import com.clauseguard.repository.DocumentRepository;
import com.clauseguard.service.pdf.PdfTextExtractor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final PdfTextExtractor pdfTextExtractor;

    @Override
    @Transactional
    public DocumentResponse uploadDocument(String fileName, byte[] pdfBytes) {
        if (fileName == null || fileName.isBlank()) {
            throw new InvalidDocumentException("File name cannot be null or blank");
        }
        if (pdfBytes == null || pdfBytes.length == 0) {
            throw new InvalidDocumentException("PDF content bytes cannot be null or empty");
        }

        String extractedText = pdfTextExtractor.extractText(pdfBytes);

        DocumentEntity document = DocumentEntity.builder()
                .fileName(fileName)
                .status("UPLOADED")
                .riskScore(null)
                .rawText(extractedText)
                .build();

        DocumentEntity savedDocument = documentRepository.save(document);
        return mapToResponse(savedDocument);
    }

    @Override
    public List<DocumentResponse> getAllDocuments() {
        return documentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DocumentResponse getDocumentById(Long id) {
        DocumentEntity document = documentRepository.findById(id)
                .orElseThrow(() -> new DocumentNotFoundException("Document not found with id: " + id));
        return mapToResponse(document);
    }

    private DocumentResponse mapToResponse(DocumentEntity entity) {
        return new DocumentResponse(
                entity.getId(),
                entity.getFileName(),
                entity.getStatus(),
                entity.getRiskScore(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
