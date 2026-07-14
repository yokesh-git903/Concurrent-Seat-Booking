package com.seatbooking.app;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Core of the project: demonstrates safe handling of concurrent booking
 * requests using a per-seat lock so that two users can never book the
 * same seat at the same time (no double-booking / race condition).
 */
@Service
public class SeatService {

    private static final int TOTAL_SEATS = 12;

    // Thread-safe map holding all seats
    private final Map<Integer, Seat> seats = new ConcurrentHashMap<>();

    // One lock per seat -> only requests for the SAME seat block each other,
    // requests for different seats can proceed fully in parallel.
    private final Map<Integer, ReentrantLock> seatLocks = new ConcurrentHashMap<>();

    public SeatService() {
        for (int i = 1; i <= TOTAL_SEATS; i++) {
            seats.put(i, new Seat(i));
            seatLocks.put(i, new ReentrantLock());
        }
    }

    public List<Seat> getAllSeats() {
        return new ArrayList<>(seats.values());
    }

    /**
     * Attempts to book a seat for the given user.
     * Uses a ReentrantLock scoped to the specific seat so that concurrent
     * requests for the same seat are serialized, while requests for
     * different seats do not block each other.
     */
    public BookingResult bookSeat(int seatId, String userName) {
        Seat seat = seats.get(seatId);
        if (seat == null) {
            return new BookingResult(false, "Seat does not exist.");
        }

        ReentrantLock lock = seatLocks.get(seatId);
        lock.lock();
        try {
            if (seat.isBooked()) {
                return new BookingResult(false,
                        "Seat " + seatId + " is already booked by " + seat.getBookedBy() + ".");
            }
            // Simulate a tiny bit of processing time to make race conditions
            // easy to reproduce when testing without the lock.
            try {
                Thread.sleep(50);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            seat.setBooked(true);
            seat.setBookedBy(userName);
            return new BookingResult(true, "Seat " + seatId + " successfully booked by " + userName + "!");
        } finally {
            lock.unlock();
        }
    }

    public void resetAllSeats() {
        for (Seat seat : seats.values()) {
            seat.setBooked(false);
            seat.setBookedBy(null);
        }
    }

    public record BookingResult(boolean success, String message) {
    }
}
