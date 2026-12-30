package com.clauseguard.service.document;

import com.clauseguard.dto.DocumentResponse;
import com.clauseguard.entity.DocumentEntity;
import com.clauseguard.exception.DocumentNotFoundException;
import com.clauseguard.exception.InvalidDocumentException;
import com.clauseguard.repository.DocumentRepository;
import com.clauseguard.service.pdf.PdfTextExtractor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentServiceImplTest {

    @Mock
    private DocumentRepository documentRepository;

    @Mock
    private PdfTextExtractor pdfTextExtractor;

    @InjectMocks
    private DocumentServiceImpl documentService;

    private DocumentEntity sampleEntity;

    @BeforeEach
    void setUp() {
        sampleEntity = DocumentEntity.builder()
                .fileName("contract.pdf")
                .status("UPLOADED")
                .riskScore(null)
                .rawText("Sample agreement text")
                .build();
        sampleEntity.setId(1L);
        // BaseAuditableEntity createdAt and updatedAt might be null unless set or persisted, but Instant.now() can be assigned or mocked if needed.
    }

    @Test
    void uploadDocument_validInput_extractsTextAndSaves() {
        byte[] pdfBytes = "dummy pdf bytes".getBytes();
        when(pdfTextExtractor.extractText(pdfBytes)).thenReturn("Sample agreement text");
        when(documentRepository.save(any(DocumentEntity.class))).thenAnswer(invocation -> {
            DocumentEntity entity = invocation.getArgument(0);
            entity.setId(1L);
            return entity;
        });

        DocumentResponse response = documentService.uploadDocument("contract.pdf", pdfBytes);

        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.fileName()).isEqualTo("contract.pdf");
        assertThat(response.status()).isEqualTo("UPLOADED");

        verify(pdfTextExtractor).extractText(pdfBytes);
        ArgumentCaptor<DocumentEntity> captor = ArgumentCaptor.forClass(DocumentEntity.class);
        verify(documentRepository).save(captor.capture());
        assertThat(captor.getValue().getRawText()).isEqualTo("Sample agreement text");
    }

    @Test
    void uploadDocument_invalidFileName_throwsException() {
        byte[] pdfBytes = "bytes".getBytes();
        assertThatThrownBy(() -> documentService.uploadDocument("", pdfBytes))
                .isInstanceOf(InvalidDocumentException.class)
                .hasMessageContaining("File name");

        verifyNoInteractions(pdfTextExtractor, documentRepository);
    }

    @Test
    void uploadDocument_nullBytes_throwsException() {
        assertThatThrownBy(() -> documentService.uploadDocument("contract.pdf", null))
                .isInstanceOf(InvalidDocumentException.class)
                .hasMessageContaining("PDF content bytes");

        verifyNoInteractions(pdfTextExtractor, documentRepository);
    }

    @Test
    void getAllDocuments_returnsMappedList() {
        when(documentRepository.findAll()).thenReturn(List.of(sampleEntity));

        List<DocumentResponse> responses = documentService.getAllDocuments();

        assertThat(responses).hasSize(1);
        assertThat(responses.get(0).fileName()).isEqualTo("contract.pdf");
        verify(documentRepository).findAll();
    }

    @Test
    void getDocumentById_found_returnsResponse() {
        when(documentRepository.findById(1L)).thenReturn(Optional.of(sampleEntity));

        DocumentResponse response = documentService.getDocumentById(1L);

        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.fileName()).isEqualTo("contract.pdf");
    }

    @Test
    void getDocumentById_notFound_throwsException() {
        when(documentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> documentService.getDocumentById(99L))
                .isInstanceOf(DocumentNotFoundException.class)
                .hasMessageContaining("Document not found with id: 99");
    }
}
