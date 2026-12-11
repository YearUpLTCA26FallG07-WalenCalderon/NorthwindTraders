package com.pluralsight;

import com.pluralsight.Models.Product;


import java.util.List;

public class UserInterface {

    public void start() {

        ProductDAO productDAO = new ProductDAO();

        try{

            List<Product> myFilms = productDAO.getProducts();
            myFilms.forEach(System.out::println);
        }
        catch (Exception e){
            System.out.println("There was an error: " + e.getMessage());
        }

        //this would be after the catch!


    }
}