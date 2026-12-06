
package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Loan;
import sn.isi.biblio.model.Book;
import sn.isi.biblio.model.Student;
import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDao {

    // Requête commune pour récupérer un emprunt avec toutes ses informations
    private static final String SELECT_WITH_DETAILS = """
            SELECT
                l.id AS loan_id,
                l.loan_date,
                l.return_date,
                l.status,

                b.id AS book_id,
                b.title,
                b.isbn,
                b.publication_year,
                b.quantity,

                a.id AS author_id,
                a.first_name AS author_first_name,
                a.last_name AS author_last_name,
                a.biography,

                c.id AS category_id,
                c.name AS category_name,
                c.description,

                s.id AS student_id,
                s.first_name AS student_first_name,
                s.last_name AS student_last_name,
                s.email,
                s.phone

            FROM loan l
            JOIN book b ON l.book_id = b.id
            JOIN author a ON b.author_id = a.id
            JOIN category c ON b.category_id = c.id
            JOIN student s ON l.student_id = s.id
            """;

    // Convertir une ligne SQL en objet Loan
    private Loan mapRow(ResultSet resultSet) throws SQLException {

        Author author = new Author(
                resultSet.getInt("author_id"),
                resultSet.getString("author_first_name"),
                resultSet.getString("author_last_name"),
                resultSet.getString("biography")
        );

        Category category = new Category(
                resultSet.getInt("category_id"),
                resultSet.getString("category_name"),
                resultSet.getString("description")
        );

        Book book = new Book(
                resultSet.getInt("book_id"),
                resultSet.getString("title"),
                resultSet.getString("isbn"),
                resultSet.getInt("publication_year"),
                resultSet.getInt("quantity"),
                author,
                category
        );

        Student student = new Student(
                resultSet.getInt("student_id"),
                resultSet.getString("student_first_name"),
                resultSet.getString("student_last_name"),
                resultSet.getString("email"),
                resultSet.getString("phone")
        );

        Date returnDate = resultSet.getDate("return_date");

        return new Loan(
                resultSet.getInt("loan_id"),
                book,
                student,
                resultSet.getDate("loan_date").toString(),
                returnDate == null ? null : returnDate.toString(),
                resultSet.getString("status")
        );
    }

    // Ajouter un emprunt
    public void add(Loan loan) throws SQLException {

        String sql = """
                INSERT INTO loan
                (book_id, student_id, loan_date, return_date, status)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, loan.getBook().getId());
            statement.setInt(2, loan.getStudent().getId());
            statement.setDate(3, Date.valueOf(loan.getLoanDate()));

            if (loan.getReturnDate() == null) {
                statement.setNull(4, Types.DATE);
            } else {
                statement.setDate(4, Date.valueOf(loan.getReturnDate()));
            }

            statement.setString(5, loan.getStatus());

            statement.executeUpdate();
        }
    }

    // Récupérer tous les emprunts
    public List<Loan> findAll() throws SQLException {

        List<Loan> loans = new ArrayList<>();

        String sql = SELECT_WITH_DETAILS;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                loans.add(mapRow(resultSet));
            }
        }

        return loans;
    }

    // Rechercher un emprunt par son ID
    public Loan findById(int id) throws SQLException {

        String sql = SELECT_WITH_DETAILS + " WHERE l.id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }
        }

        return null;
    }

    // Modifier un emprunt
    public void update(Loan loan) throws SQLException {

        String sql = """
                UPDATE loan
                SET book_id = ?,
                    student_id = ?,
                    loan_date = ?,
                    return_date = ?,
                    status = ?
                WHERE id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, loan.getBook().getId());
            statement.setInt(2, loan.getStudent().getId());
            statement.setDate(3, Date.valueOf(loan.getLoanDate()));

            if (loan.getReturnDate() == null) {
                statement.setNull(4, Types.DATE);
            } else {
                statement.setDate(4, Date.valueOf(loan.getReturnDate()));
            }

            statement.setString(5, loan.getStatus());
            statement.setInt(6, loan.getId());

            statement.executeUpdate();
        }
    }

    // Supprimer un emprunt
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM loan WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            statement.executeUpdate();
        }
    }
}
