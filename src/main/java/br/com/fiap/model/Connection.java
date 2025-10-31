package br.com.fiap.model;
public class Connection {
    private Long id;
    private Long lojistaId;
    private Long industriaId;
    private Boolean authorized;
    public Connection(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getLojistaId() {
        return lojistaId;
    }

    public void setLojistaId(Long lojistaId) {
        this.lojistaId = lojistaId;
    }

    public Long getIndustriaId() {
        return industriaId;
    }

    public void setIndustriaId(Long industriaId) {
        this.industriaId = industriaId;
    }

    public Boolean getAuthorized() {
        return authorized;
    }

    public void setAuthorized(Boolean authorized) {
        this.authorized = authorized;
    }

}
