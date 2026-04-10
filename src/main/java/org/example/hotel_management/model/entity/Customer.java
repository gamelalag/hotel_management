package org.example.hotel_management.model.entity;

public class Customer {
    private int id;
    private String full_name;
    private String email;
    private String phone;

    public Customer(int id, String full_name, String email, String phone) {
        this.id = id;
        this.full_name = full_name;
        this.email = email;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
