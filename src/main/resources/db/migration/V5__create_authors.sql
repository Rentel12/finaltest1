CREATE TABLE authors (
                         id BIGSERIAL PRIMARY KEY,
                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,
                         birth_date DATE,
                         biography TEXT
);

INSERT INTO authors (first_name, last_name, birth_date, biography) VALUES
                                                                       ('Джоан', 'Роулинг', '1965-07-31', 'Британская писательница, автор Гарри Поттера'),
                                                                       ('Артур', 'Дойл', '1859-05-22', 'Шотландский писатель, создатель Шерлока Холмса'),
                                                                       ('Джордж', 'Оруэлл', '1903-06-25', 'Английский писатель, автор 1984'),
                                                                       ('Джейн', 'Остин', '1775-12-16', 'Английская писательница, автор Гордости и предубеждения');