package com.pluralsight.Data;

import com.pluralsight.Models.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    private DataManager dataManager;

    public CategoryDAO(DataManager dataManager) {
        this.dataManager = dataManager;
    }


    public List<Category> getCategories() {
        String sqlAllCategories = """
                SELECT CategoryID, CategoryName
                FROM northwind.categories
                ORDER BY CategoryID;
                """;

        List<Category> categories = new ArrayList<>();
        try (
                Connection connection = dataManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlAllCategories);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                int categoryId = resultSet.getInt(1);
                String categoryName = resultSet.getString(2);
                Category category = new Category(categoryId, categoryName);
                categories.add(category);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return categories;
    }
}
