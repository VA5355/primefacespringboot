package com.example.app.model;


import java.io.Serializable;


public class Product implements Serializable {

   private static final long serialVersionUID = 1L;



   private String name;

   private String category;

   private double price;



   public Product(String name, String category, double price) {

       this.name = name;

       this.category = category;

       this.price = price;

   }



   // Getters and Setters

   public String getName() { return name; }

   public void setName(String name) { this.name = name; }



   public String getCategory() { return category; }

   public void setCategory(String category) { this.category = category; }



   public double getPrice() { return price; }

   public void setPrice(double price) { this.price = price; }

}