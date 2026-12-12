-- Schemat bazy danych: System obslugi biblioteki i wypozyczalni ksiazek
-- Dziala w H2 i MySQL 8.0.16+

CREATE TABLE users (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50)  NOT NULL,
    last_name  VARCHAR(50)  NOT NULL,
    email      VARCHAR(100) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,               -- haslo zapisane jako hash
    role       VARCHAR(20)  NOT NULL DEFAULT 'USER' -- USER / LIBRARIAN
);

CREATE TABLE books (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(200) NOT NULL,
    author           VARCHAR(100) NOT NULL,
    category         VARCHAR(50),
    total_copies     INT NOT NULL DEFAULT 1,
    available_copies INT NOT NULL DEFAULT 1,
    CHECK (total_copies >= 1),
    CHECK (available_copies >= 0 AND available_copies <= total_copies)
);

CREATE TABLE loans (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT      NOT NULL,
    book_id     BIGINT      NOT NULL,
    status      VARCHAR(20) NOT NULL,  -- RESERVED / BORROWED / RETURNED / CANCELLED
    reserved_at TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
    borrowed_at TIMESTAMP   NULL,
    due_date    DATE        NULL,
    returned_at TIMESTAMP   NULL,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (book_id) REFERENCES books(id)
);

CREATE INDEX idx_books_title    ON books(title);
CREATE INDEX idx_books_author   ON books(author);
CREATE INDEX idx_books_category ON books(category);
CREATE INDEX idx_loans_user     ON loans(user_id);
CREATE INDEX idx_loans_book     ON loans(book_id);
CREATE INDEX idx_loans_status   ON loans(status);
