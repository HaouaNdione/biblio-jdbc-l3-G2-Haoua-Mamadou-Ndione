package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    // Ajouter un étudiant
    public void add(Student student) throws SQLException {
        String sql = "INSERT INTO student " +
                "(first_name, last_name, email, phone) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, student.getFirstName());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getPhone());

            statement.executeUpdate();
        }
    }

    // Récupérer tous les étudiants
    public List<Student> findAll() throws SQLException {
        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM student";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone")
                );

                students.add(student);
            }
        }

        return students;
    }
    // Rechercher un étudiant par son ID
    public Student findById(int id) throws SQLException {
        String sql = "SELECT * FROM student WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Student(
                            resultSet.getInt("id"),
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getString("email"),
                            resultSet.getString("phone")
                    );
                }
            }
        }

        return null;
    }

    // Modifier un étudiant
    public void update(Student student) throws SQLException {
        String sql = """
            UPDATE student
            SET first_name = ?, last_name = ?, email = ?, phone = ?
            WHERE id = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, student.getFirstName());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getPhone());
            statement.setInt(5, student.getId());

            statement.executeUpdate();
        }
    }

    // Supprimer un étudiant
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM student WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}