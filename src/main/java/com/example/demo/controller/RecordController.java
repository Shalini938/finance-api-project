package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.demo.model.Record;
import com.example.demo.repository.RecordRepository;

@RestController
@RequestMapping("/records")
public class RecordController {

    @Autowired
    private RecordRepository repo;

    // Add Record
    @PostMapping
    public Record add(@RequestParam("role") String role, @RequestBody Record r)  {

        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new RuntimeException("Access Denied: Only ADMIN can add records");
        }

        return repo.save(r);
    }

    // Get All Records
    @GetMapping
    public List<Record> getAll() {
        return repo.findAll();
    }

    // Delete Record
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        repo.deleteById(id);
    }
    @PutMapping("/{id}")
    public Record update(@PathVariable("id") Long id, @RequestBody Record r) {
        r.setId(id);
        return repo.save(r);
    }
    @GetMapping("/type/{type}")
    public List<Record> getByType(@PathVariable("type") String type) {
        return repo.findAll().stream()
                .filter(r -> r.getType().equalsIgnoreCase(type))
                .toList();
    }
    // 🔥 Dashboard Summary
    @GetMapping("/summary")
    public Map<String, Double> summary() {

        List<Record> list = repo.findAll();

        double income = list.stream()
            .filter(r -> r.getType().equalsIgnoreCase("income"))
            .mapToDouble(Record::getAmount)
            .sum();

        double expense = list.stream()
            .filter(r -> r.getType().equalsIgnoreCase("expense"))
            .mapToDouble(Record::getAmount)
            .sum();

        Map<String, Double> data = new HashMap<>();
        data.put("income", income);
        data.put("expense", expense);
        data.put("balance", income - expense);

        return data;
    }
}
