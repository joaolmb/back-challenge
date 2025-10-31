package br.com.fiap.model;
import java.time.OffsetDateTime;
public class Campaign {
    private Long id;
    private String name;
    private String description;
    private String targetProduct;
    private Integer goal;
    private String reward;
    private OffsetDateTime startDate;
    private OffsetDateTime endDate;
    private String status; // active | ended
    private Long createdBy;
    public Campaign() {}

    public Campaign(Long id, String name, String description, String targetProduct, Integer goal, String reward, OffsetDateTime startDate, OffsetDateTime endDate, String status, Long createdBy) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.targetProduct = targetProduct;
        this.goal = goal;
        this.reward = reward;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.createdBy = createdBy;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTargetProduct() {
        return targetProduct;
    }

    public void setTargetProduct(String targetProduct) {
        this.targetProduct = targetProduct;
    }

    public Integer getGoal() {
        return goal;
    }

    public void setGoal(Integer goal) {
        this.goal = goal;
    }

    public String getReward() {
        return reward;
    }

    public void setReward(String reward) {
        this.reward = reward;
    }

    public OffsetDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(OffsetDateTime startDate) {
        this.startDate = startDate;
    }

    public OffsetDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(OffsetDateTime endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

}
