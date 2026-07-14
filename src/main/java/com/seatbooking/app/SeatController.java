package com.seatbooking.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @GetMapping
    public List<Seat> getAllSeats() {
        return seatService.getAllSeats();
    }

    @PostMapping("/{seatId}/book")
    public ResponseEntity<?> bookSeat(@PathVariable int seatId, @RequestBody Map<String, String> body) {
        String userName = body.getOrDefault("userName", "Anonymous");
        SeatService.BookingResult result = seatService.bookSeat(seatId, userName);

        if (result.success()) {
            return ResponseEntity.ok(Map.of("success", true, "message", result.message()));
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("success", false, "message", result.message()));
        }
    }

    @PostMapping("/reset")
    public ResponseEntity<?> resetSeats() {
        seatService.resetAllSeats();
        return ResponseEntity.ok(Map.of("success", true, "message", "All seats reset."));
    }
}
