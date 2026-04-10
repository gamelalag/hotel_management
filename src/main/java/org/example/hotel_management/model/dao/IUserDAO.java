package org.example.hotel_management.model.dao;

import org.example.hotel_management.model.entity.User;

import java.util.List;

public interface IUserDAO {
    User login(String email, String password);
    boolean register(User user);
    boolean checkUserExist(String username);
    List<User> getAllUsers();
    boolean updateUser(User user);
    boolean deleteUser(int userId);
}
