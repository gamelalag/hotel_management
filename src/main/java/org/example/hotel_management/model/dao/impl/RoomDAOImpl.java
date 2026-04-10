package org.example.hotel_management.model.dao.impl;

import org.example.hotel_management.config.DBContext;
import org.example.hotel_management.model.dao.IRoomDAO;
import org.example.hotel_management.model.entity.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RoomDAOImpl implements IRoomDAO {
    DBContext dbContext = new DBContext();
    private static List<Room> roomList = new ArrayList<>();

    @Override
    public void updateStatus(int room_id, boolean status) {
        for (Room room : roomList) {
            if (room.getId() == room_id) {
                room.setIs_available(status);
                return;
            }
        }

    }

    @Override
    public List<Room> findAvailableRooms() {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : roomList) {
            if (room.isIs_available()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    @Override
    public Room findByRoomNumber(String roomNumber) {
        for (Room room : roomList) {
            if (room.getRoom_number().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }

    @Override
    public List<Room> findAll() {
        List<Room> list = new ArrayList<>();
        String sql = "select*from room";
        try (Connection conn = dbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Room room = new Room();
                room.setId(rs.getInt("id"));
                room.setRoom_type(rs.getString("room_type"));
                room.setRoom_number(rs.getString("room_number"));
                room.setPriceNerNight(rs.getDouble("price"));
                room.setIs_available(rs.getBoolean("is_available"));
                list.add(room);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


}
