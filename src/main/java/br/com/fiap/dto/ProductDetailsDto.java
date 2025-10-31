// src/main/java/br/com/fiap/dto/ProductDetailsDto.java
package br.com.fiap.dto;

// Este DTO conteria mais detalhes, seguindo o padrão
public class ProductDetailsDto {

    private Long id;
    private String name;
    private String description;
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
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}