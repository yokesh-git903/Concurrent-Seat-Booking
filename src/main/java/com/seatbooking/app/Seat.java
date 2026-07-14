package com.seatbooking.app;

public class Seat {
    private final int id;
    private volatile boolean booked;
    private volatile String bookedBy;

    public Seat(int id) {
        this.id = id;
        this.booked = false;
    }

    public int getId() {
        return id;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public String getBookedBy() {
        return bookedBy;
    }

    public void setBookedBy(String bookedBy) {
        this.bookedBy = bookedBy;
    }
}
