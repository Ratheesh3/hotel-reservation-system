package com.hotel.reservation.service;

import com.hotel.reservation.model.Room;
import java.util.List;


public interface RoomService {
    List<Room> getAvailableRooms();
    Room getRoomById(Integer roomId);
}
