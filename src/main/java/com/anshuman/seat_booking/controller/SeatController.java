package com.anshuman.seat_booking.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SeatController {

    @RequestMapping("/api/seats")
    public List<String> getSeats(){
        return List.of("A1","A2","A3","A4");
    }
}
