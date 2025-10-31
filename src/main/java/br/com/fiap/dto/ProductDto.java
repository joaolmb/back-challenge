// src/main/java/br/com/fiap/dto/ProductDto.java
package br.com.fiap.dto;

public class ProductDto {

    private Long id;
    private String name;
    private double price;

    // Getters e Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}