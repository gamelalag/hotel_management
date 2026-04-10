package org.example.hotel_management.model.entity;

public class Room {
    private int id;
    private String room_type;
    private String room_number;
    private double priceNerNight;//gia thue dem
    private boolean is_available;

    public Room(int id, String room_type, String room_number, double priceNerNight, boolean is_available) {
        this.id = id;
        this.room_type = room_type;
        this.room_number = room_number;
        this.priceNerNight = priceNerNight;
        this.is_available = is_available;
    }
public Room(){}
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoom_type() {
        return room_type;
    }

    public void setRoom_type(String room_type) {
        this.room_type = room_type;
    }

    public String getRoom_number() {
        return room_number;
    }

    public void setRoom_number(String room_number) {
        this.room_number = room_number;
    }

    public double getPriceNerNight() {
        return priceNerNight;
    }

    public void setPriceNerNight(double priceNerNight) {
        this.priceNerNight = priceNerNight;
    }

    public boolean isIs_available() {
        return is_available;
    }

    public void setIs_available(boolean is_available) {
        this.is_available = is_available;
    }
    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", room_type='" + room_type + '\'' +
                ", room_number='" + room_number + '\'' +
                ", priceNerNight=" + priceNerNight +
                ", is_available=" + is_available +
                '}';
    }
}
