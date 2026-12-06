package sn.isi.biblio.dao;

import sn.isi.biblio.model.Category;
import sn.isi.biblio.config.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

    public class CategoryDao {

        // Ajouter une catégorie
        public void add(Category category) throws SQLException {
            String sql = "INSERT INTO category (name, description) VALUES (?, ?)";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, category.getName());
                statement.setString(2, category.getDescription());

                statement.executeUpdate();
            }
        }

        // Récupérer toutes les catégories
        public List<Category> findAll() throws SQLException {
            List<Category> categories = new ArrayList<>();

            String sql = "SELECT * FROM category";

            try (Connection connection = DatabaseConnection.getConnection();
                 Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                while (resultSet.next()) {
                    Category category = new Category(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getString("description")
                    );

                    categories.add(category);
                }
            }

            return categories;
        }
        // Rechercher une catégorie par son ID
        public Category findById(int id) throws SQLException {
            String sql = "SELECT * FROM category WHERE id = ?";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, id);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return new Category(
                                resultSet.getInt("id"),
                                resultSet.getString("name"),
                                resultSet.getString("description")
                        );
                    }
                }
            }

            return null;
        }

        // Modifier une catégorie
        public void update(Category category) throws SQLException {
            String sql = "UPDATE category SET name = ?, description = ? WHERE id = ?";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, category.getName());
                statement.setString(2, category.getDescription());
                statement.setInt(3, category.getId());

                statement.executeUpdate();
            }
        }

        // Supprimer une catégorie
        public void delete(int id) throws SQLException {
            String sql = "DELETE FROM category WHERE id = ?";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, id);
                statement.executeUpdate();
            }
        }
    }

