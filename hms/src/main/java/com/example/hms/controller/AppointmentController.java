package com.example.hms.controller;



import com.example.hms.entity.Appointment;
import com.example.hms.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("http://localhost:3000")
public class AppointmentController {

    @Autowired
    private AppointmentRepository repository;

    // BOOK APPOINTMENT
    @PostMapping
    public Appointment bookAppointment(
            @RequestBody Appointment appointment) {

        appointment.setStatus("Booked");

        return repository.save(appointment);
    }

    // GET ALL APPOINTMENTS
    @GetMapping
    public List<Appointment> getAppointments() {
        return repository.findAll();
    }
}