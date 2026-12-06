package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDao {

    // Ajouter un auteur
    public void add(Author author) throws SQLException {
        String sql = "INSERT INTO author (first_name, last_name, biography) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, author.getFirstName());
            statement.setString(2, author.getLastName());
            statement.setString(3, author.getBiography());

            statement.executeUpdate();
        }
    }

    // Récupérer tous les auteurs
    public List<Author> findAll() throws SQLException {
        List<Author> authors = new ArrayList<>();

        String sql = "SELECT * FROM author";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Author author = new Author(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("biography")
                );

                authors.add(author);
            }
        }

        return authors;
    }
    // Rechercher un auteur par son ID
    public Author findById(int id) throws SQLException {
        String sql = "SELECT * FROM author WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Author(
                            resultSet.getInt("id"),
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getString("biography")
                    );
                }
            }
        }

        return null;
    }

    // Modifier un auteur
    public void update(Author author) throws SQLException {
        String sql = "UPDATE author SET first_name = ?, last_name = ?, biography = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, author.getFirstName());
            statement.setString(2, author.getLastName());
            statement.setString(3, author.getBiography());
            statement.setInt(4, author.getId());

            statement.executeUpdate();
        }
    }

    // Supprimer un auteur
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM author WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
