package com.lenin.springcloud.msvc.client.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Entity
@Table(name = "clients")
public class Client extends Person {

    @Column(name = "client_id", nullable = false, unique = true, length = 20)
    private String clientId;

    @Column(nullable = false, length = 120)
    private String password;

    @Column(nullable = false)
    private Boolean status;


    public Client() {
        super();
    }

    public Client(String name, String gender, Integer age, String identification,
                  String address, String phone,
                  String clientId, String password, Boolean status) {
        super(name, gender, age, identification, address, phone);
        this.clientId = clientId;
        this.password = password;
        this.status = status;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    


}
