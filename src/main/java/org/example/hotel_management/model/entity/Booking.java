package org.example.hotel_management.model.entity;

public class Booking {
    private int id;
    private int customer_id;
    private int room_Number;
    private int check_in;
    private int check_out;
    private int total_price;
    public Booking(int id, int customer_id, int room_Number, int check_in, int check_out, int total_price) {
        this.id = id;
        this.customer_id = customer_id;
        this.room_Number = room_Number;
        this.check_in = check_in;
        this.check_out = check_out;
        this.total_price = total_price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public int getRoom_Number() {
        return room_Number;
    }

    public void setRoom_Number(int room_Number) {
        this.room_Number = room_Number;
    }

    public int getCheck_in() {
        return check_in;
    }

    public void setCheck_in(int check_in) {
        this.check_in = check_in;
    }

    public int getCheck_out() {
        return check_out;
    }

    public void setCheck_out(int check_out) {
        this.check_out = check_out;
    }

    public int getTotal_price() {
        return total_price;
    }

    public void setTotal_price(int total_price) {
        this.total_price = total_price;
    }
}
