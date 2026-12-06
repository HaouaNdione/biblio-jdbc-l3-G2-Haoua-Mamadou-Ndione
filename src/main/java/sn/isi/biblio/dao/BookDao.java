package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Book;
import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {

    // Ajouter un livre
    public void add(Book book) throws SQLException {
        String sql = "INSERT INTO book " +
                "(title, isbn, publication_year, quantity, author_id, category_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getIsbn());
            statement.setInt(3, book.getPublicationYear());
            statement.setInt(4, book.getQuantity());
            statement.setInt(5, book.getAuthor().getId());
            statement.setInt(6, book.getCategory().getId());

            statement.executeUpdate();
        }
    }

    // Récupérer tous les livres avec leurs auteurs et catégories
    public List<Book> findAll() throws SQLException {
        List<Book> books = new ArrayList<>();

        String sql = """
                SELECT b.*, 
                       a.first_name, a.last_name, a.biography,
                       c.name, c.description
                FROM book b
                JOIN author a ON b.author_id = a.id
                JOIN category c ON b.category_id = c.id
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {

                Author author = new Author(
                        resultSet.getInt("author_id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("biography")
                );

                Category category = new Category(
                        resultSet.getInt("category_id"),
                        resultSet.getString("name"),
                        resultSet.getString("description")
                );

                Book book = new Book(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("isbn"),
                        resultSet.getInt("publication_year"),
                        resultSet.getInt("quantity"),
                        author,
                        category
                );

                books.add(book);
            }
        }

        return books;
    }
    // Rechercher un livre par son ID
    public Book findById(int id) throws SQLException {
        String sql = """
            SELECT b.*, a.first_name, a.last_name, a.biography,
                   c.name, c.description
            FROM book b
            JOIN author a ON b.author_id = a.id
            JOIN category c ON b.category_id = c.id
            WHERE b.id = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Author author = new Author(
                            resultSet.getInt("author_id"),
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getString("biography")
                    );

                    Category category = new Category(
                            resultSet.getInt("category_id"),
                            resultSet.getString("name"),
                            resultSet.getString("description")
                    );

                    return new Book(
                            resultSet.getInt("id"),
                            resultSet.getString("title"),
                            resultSet.getString("isbn"),
                            resultSet.getInt("publication_year"),
                            resultSet.getInt("quantity"),
                            author,
                            category
                    );
                }
            }
        }

        return null;
    }

    // Modifier un livre
    public void update(Book book) throws SQLException {
        String sql = """
            UPDATE book
            SET title = ?, isbn = ?, publication_year = ?,
                quantity = ?, author_id = ?, category_id = ?
            WHERE id = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getIsbn());
            statement.setInt(3, book.getPublicationYear());
            statement.setInt(4, book.getQuantity());
            statement.setInt(5, book.getAuthor().getId());
            statement.setInt(6, book.getCategory().getId());
            statement.setInt(7, book.getId());

            statement.executeUpdate();
        }
    }

    // Supprimer un livre
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM book WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}