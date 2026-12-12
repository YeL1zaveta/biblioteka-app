-- Przykladowe dane testowe (ksiazki)
-- Uzytkownikow tworzy sie przez rejestracje w aplikacji (haslo jest haszowane).
-- Konto bibliotekarza: zarejestruj uzytkownika, a potem wykonaj:
--   UPDATE users SET role = 'LIBRARIAN' WHERE email = 'twoj@email.pl';

INSERT INTO books (title, author, category, total_copies, available_copies) VALUES
('Pan Tadeusz',            'Adam Mickiewicz',     'Klasyka',    3, 3),
('Lalka',                  'Boleslaw Prus',       'Klasyka',    2, 2),
('Wiedzmin: Ostatnie zyczenie', 'Andrzej Sapkowski', 'Fantastyka', 4, 4),
('Solaris',                'Stanislaw Lem',       'Fantastyka', 2, 2),
('Zbrodnia i kara',        'Fiodor Dostojewski',  'Klasyka',    1, 1),
('Czysty kod',             'Robert C. Martin',    'Informatyka', 2, 2),
('Effective Java',         'Joshua Bloch',        'Informatyka', 1, 1);
