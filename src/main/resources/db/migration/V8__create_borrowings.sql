CREATE TABLE user_roles (
                            user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
                            PRIMARY KEY (user_id, role_id)
);

CREATE TABLE borrowings (
                            id BIGSERIAL PRIMARY KEY,
                            user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            book_id BIGINT NOT NULL REFERENCES books(id) ON DELETE CASCADE,
                            borrow_date DATE NOT NULL,
                            due_date DATE,
                            return_date DATE,
                            returned BOOLEAN NOT NULL DEFAULT false
);

INSERT INTO users (email, password, first_name, last_name, enabled) VALUES
                                                                        ('admin@library.com', '$2a$12$your_bcrypt_hashed_admin_password_here', 'Админ', 'Библиотекарь', true),
                                                                        ('librarian@library.com', '$2a$12$your_bcrypt_hashed_librarian_password_here', 'Анна', 'Иванова', true),
                                                                        ('user@library.com', '$2a$12$your_bcrypt_hashed_user_password_here', 'Иван', 'Петров', true);

INSERT INTO user_roles (user_id, role_id) VALUES
                                              (1, 1), (1, 2),
                                              (2, 1), (2, 3),
                                              (3, 1);