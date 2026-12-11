package com.pluralsight.Data;

import com.pluralsight.Models.Product;
import com.pluralsight.UI.UserInterface;
import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public List<Product> getProducts(){


        String sqlAllProducts = """
                SELECT
                ProductID,
                ProductName,
                UnitPrice,
                UnitsInStock
                FROM northwind.products;
                """;

        BasicDataSource basicDataSource = new BasicDataSource();
        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

        List<Product> products = null;
        try     (
                Connection connection  = basicDataSource.getConnection();
                PreparedStatement statement =  connection.prepareStatement(sqlAllProducts);
                ResultSet resultset = statement.executeQuery();
                ){
                products = new ArrayList<>();
                while(resultset.next()){
                    int ProductId = resultset.getInt(1);
                    String ProductName = resultset.getString(2);
                     BigDecimal UnitPrice =  resultset.getBigDecimal(3);
                     int UnitsInStock =  resultset.getInt(4);
                    Product product = new Product(ProductId,ProductName,UnitPrice,UnitsInStock);
                    products.add(product);


                }
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }



        return products;
    }


    public static class Main {

        public static void main(String[] args){
            UserInterface ui = new UserInterface();
            ui.start();
    }

    }
}
