
-- 1. Ajouter les catégories
INSERT INTO category (name, description)
VALUES
    ('Informatique', 'Livres sur la programmation et les technologies'),
    ('Roman', 'Romans et œuvres littéraires'),
    ('Science', 'Livres scientifiques');

-- 2. Ajouter les auteurs
INSERT INTO author (first_name, last_name, biography)
VALUES
    ('Robert', 'Martin', 'Auteur spécialisé en génie logiciel'),
    ('Victor', 'Hugo', 'Écrivain français'),
    ('Paulo', 'Coelho', 'Écrivain brésilien');

-- 3. Ajouter les livres
INSERT INTO book (title, isbn, publication_year, quantity, author_id, category_id)
VALUES
    ('Clean Code', '9780132350884', 2008, 5, 1, 1),
    ('Les Misérables', '9782253096344', 1862, 3, 2, 2),
    ('L Alchimiste', '9780061122415', 1988, 4, 3, 2);

-- 4. Ajouter les étudiants
INSERT INTO student (first_name, last_name, email, phone)
VALUES
    ('HAOUA', 'NDIONE', 'HNdione22@gmail.com', '770000001'),
    ('AMBARA', 'ASSIRI', 'AmbaraASS@gmail.com', '770000002'),
    ('NAJWA', 'SOUGUI', 'Ns11@gmail.com', '770000003');

-- 5. Ajouter les emprunts
INSERT INTO loan (book_id, student_id, loan_date, return_date, status)
VALUES
    (1, 1, '2026-12-01', NULL, 'BORROWED'),
    (2, 2, '2026-12-02', '2026-12-05', 'RETURNED'),
    (3, 3, '2026-12-03', NULL, 'BORROWED');
