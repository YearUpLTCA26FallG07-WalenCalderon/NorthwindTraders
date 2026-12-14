package com.pluralsight;

import com.pluralsight.Data.CategoryDAO;
import com.pluralsight.Data.CustomerDAO;
import com.pluralsight.Data.DataManager;
import com.pluralsight.Data.ProductDAO;
import com.pluralsight.UI.UserInterface;

public class Main {
    public static void main(String[] args) {

        DataManager dataManager = new DataManager();
        ProductDAO productDAO = new ProductDAO(dataManager);
        CustomerDAO customerDAO = new CustomerDAO(dataManager);
        CategoryDAO categoryDAO = new CategoryDAO(dataManager);

        UserInterface ui = new UserInterface(productDAO, customerDAO, categoryDAO);
        ui.HomeScreen();
    }

}
