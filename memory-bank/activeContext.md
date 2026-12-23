# Active Context

## Current Focus
Completed **Level 1**: Custom unchecked exceptions and `GlobalExceptionHandler`. Moving on to **`PdfTextExtractor` service + unit test**.

## Immediate Next Steps
1. Create `PdfTextExtractor` service utilizing Apache PDFBox to parse text from uploaded PDF files safely.
2. Write unit tests for `PdfTextExtractor` using mock PDF files or streams.

## Notes / Rules for Cline
- Always start in **Plan Mode** when introducing new modules or features.
- Use `com.mysql:mysql-connector-j` and Flyway migrations.
- All JPA entities must extend `BaseAuditableEntity` and use `java.time.Instant` for timestamps.
- Never hardcode database passwords or API keys.
