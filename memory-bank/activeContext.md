# Active Context

## Current Focus
Continuing **Level 1**: Implementing custom unchecked exceptions (`DocumentNotFoundException`, `InvalidDocumentException`, `PdfExtractionException`, `AiAnalysisException`) and `GlobalExceptionHandler` (`@RestControllerAdvice`).

## Immediate Next Steps
1. Create custom exception classes extending `RuntimeException`.
2. Implement `GlobalExceptionHandler` to handle them centrally and return standardized JSON error responses.
3. Verify compilation and test suite.

## Notes / Rules for Cline
- Always start in **Plan Mode** when introducing new modules or features.
- Use `com.mysql:mysql-connector-j` and Flyway migrations.
- All JPA entities must extend `BaseAuditableEntity` and use `java.time.Instant` for timestamps.
- Never hardcode database passwords or API keys.
