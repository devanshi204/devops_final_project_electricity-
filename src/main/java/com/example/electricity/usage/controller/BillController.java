
package com.example.electricity.usage.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.electricity.usage.domain.Bill;
import com.example.electricity.usage.repository.BillRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BillRepository repository;

    public BillController(BillRepository repository) {
        this.repository = repository;
    }

    private Long getUserId(HttpSession session) {
        return (Long) session.getAttribute("userId");
    }

    // View all bills for the logged-in user
    @GetMapping
    public ResponseEntity<?> getBills(HttpSession session) {

        Long uid = getUserId(session);

        if (uid == null) {
            return ResponseEntity.status(401).body("Please log in");
        }

        return ResponseEntity.ok(repository.findAllByUserId(uid));
    }

    // Add a new bill
    @PostMapping
    public ResponseEntity<?> addBill(
            @RequestBody Bill bill,
            HttpSession session) {

        Long uid = getUserId(session);

        if (uid == null) {
            return ResponseEntity.status(401).body("Please log in");
        }

        bill.setId(null);
        bill.setUserId(uid);

        return ResponseEntity.ok(repository.save(bill));
    }

    // Update an existing bill
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBill(
            @PathVariable Long id,
            @RequestBody Bill data,
            HttpSession session) {

        Long uid = getUserId(session);

        if (uid == null) {
            return ResponseEntity.status(401).build();
        }

        Bill bill = repository.findByIdAndUserId(id, uid).orElse(null);

        if (bill == null) {
            return ResponseEntity.notFound().build();
        }

        bill.setMonth(data.getMonth());
        bill.setUnits(data.getUnits());
        bill.setBillAmount(data.getBillAmount());

        return ResponseEntity.ok(repository.save(bill));
    }

    // Delete an existing bill
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBill(
            @PathVariable Long id,
            HttpSession session) {

        Long uid = getUserId(session);

        if (uid == null) {
            return ResponseEntity.status(401).build();
        }

        Bill bill = repository.findByIdAndUserId(id, uid).orElse(null);

        if (bill == null) {
            return ResponseEntity.notFound().build();
        }

        repository.delete(bill);

        return ResponseEntity.noContent().build();
    }
}
