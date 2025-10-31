package br.com.fiap.model;
import java.time.OffsetDateTime;

public class User {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String userType; // "lojista" | "industria"
    private String city;
    private OffsetDateTime createdAt;

    public User() {}
    public User(Long id, String name, String email, String password, String userType, String city, OffsetDateTime createdAt) {
        this.id = id; this.name = name; this.email = email; this.password = password;
        this.userType = userType; this.city = city; this.createdAt = createdAt;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
