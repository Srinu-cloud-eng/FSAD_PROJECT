package com.example.hms.controller;

import com.example.hms.entity.Bill;
import com.example.hms.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin("http://localhost:3000")
public class BillController {

    @Autowired
    private BillRepository repository;

    @PostMapping
    public Bill addBill(@RequestBody Bill bill) {
        return repository.save(bill);
    }

    @GetMapping
    public List<Bill> getBills() {
        return repository.findAll();
    }
}