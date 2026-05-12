package com.example.hms.controller;

import com.example.hms.entity.Doctor;
import com.example.hms.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin("http://localhost:3000")
public class DoctorController {

    @Autowired
    private DoctorRepository repository;

    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return repository.save(doctor);
    }

    @GetMapping
    public List<Doctor> getDoctors() {
        return repository.findAll();
    }
}