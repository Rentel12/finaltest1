CREATE TABLE book_category (
                               book_id BIGINT NOT NULL REFERENCES books(id) ON DELETE CASCADE,
                               category_id BIGINT NOT NULL REFERENCES categories(id) ON DELETE CASCADE,
                               PRIMARY KEY (book_id, category_id)
);