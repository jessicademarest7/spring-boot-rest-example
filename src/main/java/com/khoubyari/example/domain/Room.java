package com.khoubyari.example.domain;

import javax.persistence.*;
import javax.xml.bind.annotation.*;

/*
 * a simple domain entity doubling as a DTO
 */
@Entity
@Table(name = "room")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Room {

    @Id
    @GeneratedValue()
    private long id;

    @Column(nullable = false)
    private String roomNumber;

    @Column()
    private String roomType;

    @Column()
    private double price;

    @Column()
    private boolean available;

    @Column()
    private Long hotelId;

    public Room() {
    }

    public Room(String roomNumber, String roomType, double price, boolean available, Long hotelId) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = available;
        this.hotelId = hotelId;
    }

    public long getId() {
        return this.id;
    }

    // for tests ONLY
    public void setId(long id) {
        this.id = id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    @Override
    public String toString() {
        return "Room {" +
                "id=" + id +
                ", roomNumber='" + roomNumber + '\'' +
                ", roomType='" + roomType + '\'' +
                ", price=" + price +
                ", available=" + available +
                ", hotelId=" + hotelId +
                '}';
    }
}
