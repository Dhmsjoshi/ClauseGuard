# Active Context

## Current Focus
Completed and tested `DocumentResponse` DTO record and `DocumentService` (with Mockito unit tests). Moving on to `DocumentController`.

## Immediate Next Steps
1. Create `DocumentController` with endpoints:
   - `POST /api/documents/upload` (Multipart upload)
   - `GET /api/documents` (List all documents)
   - `GET /api/documents/{id}` (Get document details)
2. Write unit/integration tests for `DocumentController`.

## Notes / Rules for Cline
- Always start in **Plan Mode** when introducing new modules or features.
- Use `com.mysql:mysql-connector-j` and Flyway migrations.
- All JPA entities must extend `BaseAuditableEntity` and use `java.time.Instant` for timestamps.
- Never hardcode database passwords or API keys.
