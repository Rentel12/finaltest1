CREATE TABLE categories (
                            id BIGSERIAL PRIMARY KEY,
                            name VARCHAR(100) NOT NULL UNIQUE,
                            description TEXT
);

INSERT INTO categories (name, description) VALUES
                                               ('Фантастика', 'Научная фантастика и фэнтези'),
                                               ('Детектив', 'Детективы и триллеры'),
                                               ('Классика', 'Классическая литература'),
                                               ('Роман', 'Любовные романы и драмы'),
                                               ('Научпоп', 'Научно-популярная литература');