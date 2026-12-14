package com.pluralsight.Data;

import com.pluralsight.Models.Product;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    private DataManager dataManager;
    public ProductDAO(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public List<Product> getProducts(){


        String sqlAllProducts = """
                SELECT
                ProductID,
                ProductName,
                CategoryID,
                UnitPrice,
                UnitsInStock
                FROM northwind.products;
                """;

        DataManager dataManager = new DataManager();
        List<Product> products = null;
        try     (
                Connection connection  = dataManager.getConnection();
                PreparedStatement statement =  connection.prepareStatement(sqlAllProducts);
                ResultSet resultset = statement.executeQuery();
                ){
                products = new ArrayList<>();
                while(resultset.next()){
                    int ProductId = resultset.getInt(1);
                    String ProductName = resultset.getString(2);
                    int CategoryId = resultset.getInt(3);
                     BigDecimal UnitPrice =  resultset.getBigDecimal(4);
                     int UnitsInStock =  resultset.getInt(5);
                    Product product = new Product(ProductId,ProductName, CategoryId,UnitPrice,UnitsInStock);
                    products.add(product);


                }
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }



        return products;
    }
}
