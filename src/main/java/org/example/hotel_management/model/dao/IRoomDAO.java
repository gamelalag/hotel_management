package org.example.hotel_management.model.dao;

import org.example.hotel_management.model.entity.Room;

import java.util.List;

public interface IRoomDAO {
    List<Room> findAll();
    List<Room> findAvailableRooms();
    void updateStatus(int room_id, boolean status);
    Room findByRoomNumber(String roomNumber);
}
