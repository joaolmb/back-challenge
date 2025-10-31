// src/main/java/br/com/fiap/dto/CreateCampaignDto.java
package br.com.fiap.dto;

public class CreateCampaignDto {

    private String name;
    private String description;
    // Usar String para datas em DTOs simplifica a conversão JSON
    private String startDate;
    private String endDate;

    // Getters e Setters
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
    public String getStartDate() {
        return startDate;
    }
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }
    public String getEndDate() {
        return endDate;
    }
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}