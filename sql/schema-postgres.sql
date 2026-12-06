CREATE TABLE category (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          description TEXT
);
CREATE TABLE author (
                        id SERIAL PRIMARY KEY,
                        first_name VARCHAR(100) NOT NULL,
                        last_name VARCHAR(100) NOT NULL,
                        biography TEXT
);
CREATE TABLE book (
                      id SERIAL PRIMARY KEY,
                      title VARCHAR(200) NOT NULL,
                      isbn VARCHAR(20) UNIQUE,
                      publication_year INT,
                      quantity INT NOT NULL DEFAULT 0,
                      author_id INT NOT NULL,
                      category_id INT NOT NULL,

                      CONSTRAINT fk_book_author
                          FOREIGN KEY (author_id) REFERENCES author(id),

                      CONSTRAINT fk_book_category
                          FOREIGN KEY (category_id) REFERENCES category(id)
);
CREATE TABLE student (
                         id SERIAL PRIMARY KEY,
                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,
                         email VARCHAR(150) UNIQUE NOT NULL,
                         phone VARCHAR(20)
);
CREATE TABLE loan (
                      id SERIAL PRIMARY KEY,
                      book_id INT NOT NULL,
                      student_id INT NOT NULL,
                      loan_date DATE NOT NULL,
                      return_date DATE,
                      status VARCHAR(30) NOT NULL DEFAULT 'BORROWED',

                      CONSTRAINT fk_loan_book
                          FOREIGN KEY (book_id) REFERENCES book(id),

                      CONSTRAINT fk_loan_student
                          FOREIGN KEY (student_id) REFERENCES student(id)
);