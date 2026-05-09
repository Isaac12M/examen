package com.tarea.ms1products.dto;

public class ProductDTO {
    private String name;
    private String email;
    private String description;
    private Double price;
    private Integer stock;

    public ProductDTO() {}

    public ProductDTO(String name, String email, String description, Double price, Integer stock) {
        this.name = name;
        this.email = email;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}