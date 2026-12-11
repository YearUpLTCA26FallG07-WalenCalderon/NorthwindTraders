package com.pluralsight.UI;

import com.pluralsight.Models.Product;
import com.pluralsight.Data.ProductDAO;

import java.util.List;

public class UserInterface {

    public void HomeScreen() {
        System.out.println("""
                What do you want to do?
                1) Display all products
                2) Display all customers
                0) Exit
                """);
        char choice = Console.promptForChar("Enter your choice", "120");
        switch (choice) {
            case '1' -> start();
            case '2' -> displayCustomer();

        }
    }



    public  void start() {

        ProductDAO productDAO = new ProductDAO();

        try{

            List<Product> myFilms = productDAO.getProducts();
            displayProducts(myFilms);
        }
        catch (Exception e){
            System.out.println("There was an error: " + e.getMessage());
        }



    }


    public void displayProducts(List<Product>products){
        System.out.printf("%-4s %-15s %7s %5s%n",
                "Id", "Name", "Price", "Stock");

        System.out.println("---- --------------- ------- -----");

        for (Product product : products) {
            System.out.printf("%-4d %-15s %7.2f %5d%n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getUnitPrice(),
                    product.getUnitsInStock());
        }
    }

}