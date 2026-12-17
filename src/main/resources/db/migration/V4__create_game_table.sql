CREATE TABLE IF NOT EXISTS game (
    id UUID PRIMARY KEY,
    created_date TIMESTAMP,
    name VARCHAR(255),
    release_year INTEGER,
    comment VARCHAR(255),
    studio VARCHAR(255)
    );