package com.clauseguard.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();
    private final MockHttpServletRequest request = new MockHttpServletRequest();

    @Test
    void handleDocumentNotFound() {
        DocumentNotFoundException ex = new DocumentNotFoundException("Document not found");
        ResponseEntity<ErrorResponse> response = handler.handleDocumentNotFound(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Document not found");
        assertThat(response.getBody().status()).isEqualTo(404);
    }

    @Test
    void handleInvalidDocument() {
        InvalidDocumentException ex = new InvalidDocumentException("Invalid document format");
        ResponseEntity<ErrorResponse> response = handler.handleInvalidDocument(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Invalid document format");
        assertThat(response.getBody().status()).isEqualTo(400);
    }

    @Test
    void handlePdfExtraction() {
        PdfExtractionException ex = new PdfExtractionException("Failed to extract PDF");
        ResponseEntity<ErrorResponse> response = handler.handlePdfExtraction(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNPROCESSABLE_ENTITY);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Failed to extract PDF");
        assertThat(response.getBody().status()).isEqualTo(422);
    }

    @Test
    void handleAiAnalysis() {
        AiAnalysisException ex = new AiAnalysisException("AI service error");
        ResponseEntity<ErrorResponse> response = handler.handleAiAnalysis(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_GATEWAY);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("AI service error");
        assertThat(response.getBody().status()).isEqualTo(502);
    }

    @Test
    void handleGlobalException() {
        Exception ex = new Exception("Unexpected error");
        ResponseEntity<ErrorResponse> response = handler.handleGlobalException(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Unexpected error");
        assertThat(response.getBody().status()).isEqualTo(500);
    }
}
