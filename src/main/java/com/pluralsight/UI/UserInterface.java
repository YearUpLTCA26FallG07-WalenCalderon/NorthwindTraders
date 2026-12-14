package com.pluralsight.UI;

import com.pluralsight.Data.CustomerDAO;
import com.pluralsight.Models.Customer;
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
            char choice = Console.promptForChar("Enter your choice: ", "120");

        switch (choice) {
            case '1' -> displayProducts();
            case '2' -> displayCustomer();

        }
    }

    public void displayProducts(){
        ProductDAO productDAO = new ProductDAO();
        List<Product>  products;
        try{
          products = productDAO.getProducts();
        }catch (Exception e){
            System.out.println("There was an error: " + e.getMessage());
            return;
        }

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

    private void displayCustomer() {
        CustomerDAO customerDAO = new CustomerDAO();
        List<Customer> customers;
        try {
            customers = customerDAO.getCustomers();
        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
            return;
        }

        System.out.printf("%-25s %-40s %-20s %-15s %-20s%n",
                "Contact Name", "Company Name", "City", "Country", "Phone");

        System.out.printf("%-25s %-40s %-20s %-15s %-20s%n",
                "-".repeat(25),
                "-".repeat(40),
                "-".repeat(20),
                "-".repeat(15),
                "-".repeat(20));  //could have done this before is easier.


        //customerDAO.getCustomers().forEach(System.out::println); (Right now not using this but probably should.)

        for (Customer customer : customers) {
            System.out.printf("%-25s %-40s %-20s %-15s %-20s%n",
                    customer.getContactName(),
                    customer.getCompanyName(),
                    customer.getCity(),
                    customer.getCountry(),
                    customer.getPhone());
        }
    }

}