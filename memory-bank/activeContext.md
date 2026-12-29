# Active Context

## Current Focus
Completed **`PdfTextExtractor` service + unit test**. Moving on to **`DocumentResponse` DTO record + `DocumentService`**.

## Immediate Next Steps
1. Create `DocumentResponse` DTO record.
2. Implement `DocumentService` interface and `DocumentServiceImpl` in the `service.document` sub-package following SOLID principles and handling document upload, listing, and retrieval.
3. Write unit tests for `DocumentService`.

## Notes / Rules for Cline
- Always start in **Plan Mode** when introducing new modules or features.
- Use `com.mysql:mysql-connector-j` and Flyway migrations.
- All JPA entities must extend `BaseAuditableEntity` and use `java.time.Instant` for timestamps.
- Never hardcode database passwords or API keys.
