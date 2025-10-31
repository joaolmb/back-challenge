// src/main/java/br/com/fiap/dto/CreateSaleDto.java
package br.com.fiap.dto;

public class CreateSaleDto {

    private Long userId;
    private Long productId;
    private Integer quantity;

    // Getters e Setters
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}