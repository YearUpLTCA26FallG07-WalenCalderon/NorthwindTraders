package com.pluralsight.Data;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DataManager {

    private BasicDataSource dataSource;

    public Connection getConnection() {
        try {
            if (dataSource == null || dataSource.isClosed()) {
                dataSource = new BasicDataSource();
                dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
                dataSource.setUsername("root");
                dataSource.setPassword("yearup26");
            }

            return dataSource.getConnection();

        } catch (SQLException e) {
            throw new RuntimeException("Error connecting to database", e);
        }
    }
}
