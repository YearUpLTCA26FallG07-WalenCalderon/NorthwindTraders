package com.pluralsight.Data;

import com.pluralsight.Models.Customer;
import com.pluralsight.Models.Product;
import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public List<Customer> getCustomers() {
        String sqlAllCustomers = """
                SELECT
                    ContactName,
                    CompanyName,
                    City,
                    Country,
                    Phone
                FROM northwind.customers
                ORDER BY Country;
                """;



        List<Customer> customers = null;

        DataManager dataManager = new DataManager();
        try     (
                Connection connection  = dataManager.getConnection();
                PreparedStatement statement =  connection.prepareStatement(sqlAllCustomers);
                ResultSet resultset = statement.executeQuery();
        ){
            customers = new ArrayList<>();
            while(resultset.next()){
                String ContactName = resultset.getString(1);
                String CompanyName = resultset.getString(2);
                String City = resultset.getString(3);
                String Country =  resultset.getString(4);
                String Phone =  resultset.getString(5);
                Customer customer = new Customer(ContactName, CompanyName, City, Country, Phone);
                customers.add(customer);


            }
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }



        return customers;
    }

}
