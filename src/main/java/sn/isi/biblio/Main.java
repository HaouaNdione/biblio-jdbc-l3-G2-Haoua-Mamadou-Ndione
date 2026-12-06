
package sn.isi.biblio;

import sn.isi.biblio.dao.CategoryDao;
import sn.isi.biblio.model.Category;

import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        CategoryDao categoryDao = new CategoryDao();

        try {
            List<Category> categories = categoryDao.findAll();

            System.out.println("=== LISTE DES CATEGORIES ===");

            for (Category category : categories) {
                System.out.println(category);
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
