// src/main/java/br/com/fiap/dto/CreateConnectionDto.java
package br.com.fiap.dto;

public class CreateConnectionDto {

    private Long userIdFrom;
    private Long userIdTo;

    // Getters e Setters
    public Long getUserIdFrom() {
        return userIdFrom;
    }
    public void setUserIdFrom(Long userIdFrom) {
        this.userIdFrom = userIdFrom;
    }
    public Long getUserIdTo() {
        return userIdTo;
    }
    public void setUserIdTo(Long userIdTo) {
        this.userIdTo = userIdTo;
    }
}