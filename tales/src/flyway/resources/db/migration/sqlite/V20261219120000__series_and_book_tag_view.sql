-- Upstream ships this view as V20260225161438__tags_view.sql. That version is
-- older than migrations already applied here, so Flyway would refuse it; the
-- statement is carried under a current version instead (ADR-0024).
CREATE VIEW IF NOT EXISTS SERIES_AND_BOOK_TAG AS
SELECT BMAT.TAG, BMAT.SERIES_ID
FROM BOOK_METADATA_AGGREGATION_TAG BMAT
UNION ALL
SELECT SMT.TAG, SMT.SERIES_ID
FROM SERIES_METADATA_TAG SMT;
