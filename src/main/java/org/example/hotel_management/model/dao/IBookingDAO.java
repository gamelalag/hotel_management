package org.example.hotel_management.model.dao;

import org.example.hotel_management.model.entity.Booking;

import java.util.List;

public interface IBookingDAO {
    List<Booking> findAll();
    List<Booking> findByCustomer(int customer_id);
    void addBooking(Booking booking);
    double calculateRevenue();
}
