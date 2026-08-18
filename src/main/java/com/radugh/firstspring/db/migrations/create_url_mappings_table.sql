CREATE TABLE IF NOT EXISTS url_mappings(
    id BIGSERIAL PRIMARY KEY,
    original_url VARCHAR(2048) NOT NULL,
    short_code VARCHAR(10) UNIQUE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT FULL
);

CREATE INDEX idx_url_mappings_short_code ON url_mappings(short_code);