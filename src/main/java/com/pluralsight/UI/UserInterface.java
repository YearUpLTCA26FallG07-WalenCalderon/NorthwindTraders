package com.pluralsight.UI;

import com.pluralsight.Data.CategoryDAO;
import com.pluralsight.Data.CustomerDAO;
import com.pluralsight.Models.Category;
import com.pluralsight.Models.Customer;
import com.pluralsight.Models.Product;
import com.pluralsight.Data.ProductDAO;

import java.util.List;

public class UserInterface {

    private  ProductDAO productDAO;
    private  CustomerDAO customerDAO;
    private  CategoryDAO categoryDAO;

    public UserInterface(ProductDAO productDAO, CustomerDAO customerDAO, CategoryDAO categoryDAO) {
        this.productDAO =  productDAO;
        this.customerDAO = customerDAO;
        this.categoryDAO =  categoryDAO;
    }


    public void HomeScreen() {
            System.out.println("""
                    What do you want to do?
                    1) Display all products
                    2) Display all customers
                    3) Display all categories
                    0) Exit
                    """);
            int choice = Console.promptForMenuNumber("Enter your choice: ", Integer.parseInt("1230"));

        switch (choice) {
            case 1 -> displayProducts();
            case 2 -> displayCustomer();
            case 3 -> displayCategories();

        }
    }

    public void displayProducts(){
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

    private void displayCategories() {
        List<Category> categories;
        try {
            categories = categoryDAO.getCategories();
        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
            return;
        }

        System.out.printf("%-11s %s%n", "Category ID", "Category Name");
        System.out.println("----------- -------------");

        for (Category category : categories) {
            System.out.printf("%-11d %s%n", category.getCategoryId(), category.getCategoryName());
        }
        int choice = Console.promptForInt("Please enter a valid category ID (0 to exit)");

        if(choice == 0){
            return;
        }

        System.out.printf("%-4s | %-40s | %10s | %8s%n",
                "ID", "Product Name", "Unit Price", "In Stock");
        System.out.println("-----+------------------------------------------+------------+---------");

        for (Product product : productDAO.getProducts()) {
            if(choice == product.getCategoryId()){


                System.out.printf("%-4d | %-40.40s | %10.2f | %8d%n",
                        product.getProductId(),
                        product.getProductName(),
                        product.getUnitPrice(),
                        product.getUnitsInStock());
            }
        }


    }
}
