# ClauseGuard — Project Brief

## Goal
A Spring Boot backend application that helps everyday users and professionals audit PDF contracts (rental agreements, offer letters, insurance policies, SaaS terms) to spot hidden risks (auto-renewals, penalties, lock-in periods, notice periods) backed by **exact verbatim quotes** from the source PDF.

## Core Rule
- AI only *extracts* candidate clauses into structured JSON.
- Java code deterministically *verifies* that every quote exists in the PDF and *calculates* the final risk score (0-100).

## 3-Level Roadmap
- **Level 1 (Laptop Only):** Spring Boot REST API + PDF upload + PDFBox text extraction + MySQL DB + Global Exception Handling + Unit tests.
- **Level 2 (AI Integration):** `ContractAnalysisClient` (Gemini via `RestClient`) + Verbatim quote checker + `RiskScorer` + simple HTML UI (still on local MySQL).
- **Level 3 (Deploy):** Push to GitHub -> Deploy Spring Boot + MySQL on Railway with environment variables + 90-sec demo video.
