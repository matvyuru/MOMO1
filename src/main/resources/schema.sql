CREATE TABLE authors (
    id          SERIAL PRIMARY KEY,
    first_name  VARCHAR(100) NOT NULL,
    last_name   VARCHAR(100) NOT NULL,
    country     VARCHAR(100)
);

-- Таблица книг
CREATE TABLE books (
    id           SERIAL PRIMARY KEY,
    title        VARCHAR(255) NOT NULL,
    publish_year INTEGER,
    isbn         VARCHAR(20) UNIQUE,
    author_id    INTEGER NOT NULL REFERENCES authors(id) ON DELETE CASCADE
);

-- Заполнение таблицы авторов
INSERT INTO authors (first_name, last_name, country) VALUES
    ('Лев', 'Толстой', 'Россия'),
    ('Фёдор', 'Достоевский', 'Россия'),
    ('Джордж', 'Оруэлл', 'Великобритания');

-- Заполнение таблицы книг
INSERT INTO books (title, publish_year, isbn, author_id) VALUES
    ('Война и мир', 1869, '978-5-17-090465-5', 1),
    ('Анна Каренина', 1878, '978-5-17-090466-2', 1),
    ('Преступление и наказание', 1866, '978-5-17-090467-9', 2),
    ('1984', 1949, '978-0-451-52493-5', 3),
    ('Скотный двор', 1945, '978-0-451-52634-2', 3);
