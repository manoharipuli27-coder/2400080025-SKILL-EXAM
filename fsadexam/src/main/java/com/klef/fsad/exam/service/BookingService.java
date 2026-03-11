package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;

@Service
public class BookingService 
{
    @Autowired
    private BookingRepository repo;

    public Booking addBooking(Booking b)
    {
        return repo.save(b);
    }

    public String deleteBooking(int id)
    {
        repo.deleteById(id);
        return "Booking Deleted Successfully";
    }

    // GET all bookings
    public List<Booking> getAllBookings()
    {
        return repo.findAll();
    }
}