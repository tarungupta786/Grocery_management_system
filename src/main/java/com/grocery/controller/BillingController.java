package com.grocery.controller;

import com.grocery.model.Bill;
import com.grocery.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillingController {

    @Autowired
    private BillingService service;

    // GET /api/bills
    @GetMapping
    public ResponseEntity<List<Bill>> getAll() {
        return ResponseEntity.ok(service.getAllBills());
    }

    // GET /api/bills/1
    @GetMapping("/{id}")
    public ResponseEntity<Bill> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getBillById(id));
    }

    // POST /api/bills
    // Body: { "lines": [ { "itemId": 1, "quantity": 2 }, ... ] }
    @PostMapping
    public ResponseEntity<Bill> createBill(
            @RequestBody BillingService.BillRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.createBill(request));
    }
}
