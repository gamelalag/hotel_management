package org.example.hotel_management.model.dao.impl;

import org.example.hotel_management.model.dao.ICustomerDAO;
import org.example.hotel_management.model.entity.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements ICustomerDAO {
    private static List<Customer> customerList = new ArrayList<>();

    public List<Customer> findAll() {
        return customerList;
    }

    public Customer findById(int id) {
        return null;
    }

    public void save(Customer customer) {
        customerList.add(customer);
        System.out.println("DAO: Đã lưu khách hàng " + customer.getFull_name() + " vào bộ nhớ.");
    }

    public void update(Customer customer) {

    }

    public void delete(int id) {

    }
}
