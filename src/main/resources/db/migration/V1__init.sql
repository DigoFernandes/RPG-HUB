CREATE TABLE IF NOT EXISTS _flayway_sanity_check (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);