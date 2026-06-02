package com.khoubyari.example.service;

import com.khoubyari.example.domain.Room;
import com.khoubyari.example.dao.jpa.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.metrics.CounterService;
import org.springframework.boot.actuate.metrics.GaugeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

/*
 * Sample service to demonstrate what the API would use to get things done
 */
@Service
public class RoomService {

    private static final Logger log = LoggerFactory.getLogger(RoomService.class);

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    CounterService counterService;

    @Autowired
    GaugeService gaugeService;

    public RoomService() {
    }

    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room getRoom(long id) {
        return roomRepository.findOne(id);
    }

    public void updateRoom(Room room) {
        roomRepository.save(room);
    }

    public void deleteRoom(Long id) {
        roomRepository.delete(id);
    }

    //http://goo.gl/7fxvVf
    public Page<Room> getAllRooms(Integer page, Integer size) {
        Page pageOfRooms = roomRepository.findAll(new PageRequest(page, size));
        // example of adding to the /metrics
        if (size > 50) {
            counterService.increment("Khoubyari.RoomService.getAll.largePayload");
        }
        return pageOfRooms;
    }
}
