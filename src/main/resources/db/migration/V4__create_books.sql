CREATE TABLE books (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       isbn VARCHAR(20),
                       publication_year INTEGER,
                       available_copies INTEGER NOT NULL DEFAULT 1,
                       total_copies INTEGER NOT NULL DEFAULT 1
);