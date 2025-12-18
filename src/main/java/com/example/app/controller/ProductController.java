package com.example.app.controller;

import com.example.app.model.Product;

import org.springframework.stereotype.Component;

import org.springframework.web.context.annotation.SessionScope;

 

import javax.annotation.PostConstruct;

import javax.faces.view.ViewScoped;

import javax.inject.Named;

import java.io.Serializable;

import java.util.ArrayList;

import java.util.List;

import java.util.stream.Collectors;

 

@Named // CDI/JSF Managed Bean

@SessionScope // Spring Scope for Session

@Component // Spring Component for discovery

public class ProductController implements Serializable {

    private static final long serialVersionUID = 1L;

 

    private List<Product> allProducts;

    private List<Product> filteredProducts;

 

    // Search/Filter properties

    private String currentSearchField = "Name"; // Default dropdown selection

    private String currentSearchText;

    private final List<String> searchFields = List.of("Name", "Category");

 

    @PostConstruct

    public void init() {

        // Mock Data Initialization

        allProducts = new ArrayList<>();

        allProducts.add(new Product("Laptop Pro", "Electronics", 1299.99));

        allProducts.add(new Product("Ergonomic Keyboard", "Peripherals", 89.50));

        allProducts.add(new Product("4K Monitor", "Electronics", 450.00));

        allProducts.add(new Product("Office Chair", "Furniture", 350.75));

       

        filteredProducts = new ArrayList<>(allProducts);

    }

 

    /**

     * Executes the search based on the current search field and text.

     */

    public void executeSearch() {

        if (currentSearchText == null || currentSearchText.trim().isEmpty()) {

            filteredProducts = new ArrayList<>(allProducts);

            return;

        }

 

        final String searchLower = currentSearchText.toLowerCase();

 

        filteredProducts = allProducts.stream()

                .filter(p -> {

                    if ("Name".equals(currentSearchField)) {

                        return p.getName().toLowerCase().contains(searchLower);

                    } else if ("Category".equals(currentSearchField)) {

                        return p.getCategory().toLowerCase().contains(searchLower);

                    }

                    return false;

                })

                .collect(Collectors.toList());

    }

 

    // Getters and Setters for the View

    public List<Product> getFilteredProducts() { return filteredProducts; }

    public void setFilteredProducts(List<Product> filteredProducts) { this.filteredProducts = filteredProducts; }

 

    public String getCurrentSearchField() { return currentSearchField; }

    public void setCurrentSearchField(String currentSearchField) { this.currentSearchField = currentSearchField; }

 

    public String getCurrentSearchText() { return currentSearchText; }

    public void setCurrentSearchText(String currentSearchText) { this.currentSearchText = currentSearchText; }

 

    public List<String> getSearchFields() { return searchFields; }

}