package br.com.fiap.model;
import java.time.OffsetDateTime;
public class Product {
    private Long id;
    private String name;
    private String category;
    private Double suggestedPrice;
    private Integer initialStock;
    private Integer currentStock;
    private OffsetDateTime createdAt;
    public Product() {}
    public Product(Long id, String name, String category, Double suggestedPrice, Integer initialStock, Integer currentStock, OffsetDateTime createdAt) {
        this.id = id; this.name = name; this.category = category; this.suggestedPrice = suggestedPrice;
        this.initialStock = initialStock; this.currentStock = currentStock; this.createdAt = createdAt;
    }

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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getSuggestedPrice() {
        return suggestedPrice;
    }

    public void setSuggestedPrice(Double suggestedPrice) {
        this.suggestedPrice = suggestedPrice;
    }

    public Integer getInitialStock() {
        return initialStock;
    }

    public void setInitialStock(Integer initialStock) {
        this.initialStock = initialStock;
    }

    public Integer getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(Integer currentStock) {
        this.currentStock = currentStock;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
