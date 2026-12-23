# Active Context

## Current Focus
Continuing **Level 1**: Implementing `PdfTextExtractor` service + unit test.

## Immediate Next Steps
1. Implement `PdfTextExtractor` service using Apache PDFBox.
2. Write unit tests for `PdfTextExtractor`.
3. Verify compilation and test suite.

## Notes / Rules for Cline
- Always start in **Plan Mode** when introducing new modules or features.
- Use `com.mysql:mysql-connector-j` and Flyway migrations.
- All JPA entities must extend `BaseAuditableEntity` and use `java.time.Instant` for timestamps.
- Never hardcode database passwords or API keys.
