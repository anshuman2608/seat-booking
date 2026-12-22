package com.anshuman.seat_booking;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SeatBookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(SeatBookingApplication.class, args);
		System.out.println("seat booking application started");
	}

}
