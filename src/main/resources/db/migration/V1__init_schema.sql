CREATE TABLE documents
(
    id       BIGSERIAL PRIMARY KEY,
    number   VARCHAR(64)    NOT NULL,
    doc_date DATE           NOT NULL,
    amount   NUMERIC(14, 2) NOT NULL DEFAULT 0,
    note     TEXT
);

CREATE UNIQUE INDEX uq_documents_number ON documents (number);

CREATE TABLE specifications
(
    id          BIGSERIAL PRIMARY KEY,
    document_id BIGINT         NOT NULL REFERENCES documents (id) ON DELETE CASCADE,
    name        TEXT           NOT NULL,
    amount      NUMERIC(14, 2) NOT NULL
);

CREATE UNIQUE INDEX uq_spec_doc_name ON specifications (document_id, name);

CREATE TABLE error_log
(
    id        BIGSERIAL PRIMARY KEY,
    logged_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    message   TEXT        NOT NULL
);