package org.example.hotel_management.model.dao.impl;

import org.example.hotel_management.model.dao.IBookingDAO;
import org.example.hotel_management.model.entity.Booking;

import java.util.ArrayList;
import java.util.List;

public class BookingDAOImpl implements IBookingDAO {
    private static List<Booking> bookingList = new ArrayList<>();
    @Override
    public List<Booking> findAll() {
        return bookingList;
    }
    @Override
    public List<Booking> findByCustomer(int customer_id) {
        return null;
    }
    @Override
    public void addBooking(Booking booking) {
        bookingList.add(booking);
    }
    @Override
    public double calculateRevenue() {
        double totalRevenue = 0;
        for(Booking booking : bookingList){
            totalRevenue += booking.getTotal_price();
        }
        return totalRevenue;
    }

}
