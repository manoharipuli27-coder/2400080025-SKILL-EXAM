package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController 
{
    @Autowired
    private BookingService service;

    // POST - Add Booking
    @PostMapping("/add")
    public Booking addBooking(@RequestBody Booking b)
    {
        return service.addBooking(b);
    }

    // DELETE - Remove Booking
    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id)
    {
        return service.deleteBooking(id);
    }

    // GET - View All Bookings
    @GetMapping("/all")
    public List<Booking> getAllBookings()
    {
        return service.getAllBookings();
    }
}