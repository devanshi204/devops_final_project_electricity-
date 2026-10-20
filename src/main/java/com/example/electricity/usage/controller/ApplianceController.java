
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

import com.example.electricity.usage.domain.Appliance;
import com.example.electricity.usage.repository.ApplianceRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/appliances")
public class ApplianceController {

    private final ApplianceRepository repository;

    public ApplianceController(ApplianceRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> list(HttpSession session) {
        Long uid = (Long) session.getAttribute("userId");
        if (uid == null)
            return ResponseEntity.status(401).body("Please log in");
        return ResponseEntity.ok(repository.findAllByUserId(uid));
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Appliance appliance,
                                 HttpSession session) {
        Long uid = (Long) session.getAttribute("userId");
        if (uid == null)
            return ResponseEntity.status(401).build();

        appliance.setId(null);
        appliance.setUserId(uid);
        return ResponseEntity.ok(repository.save(appliance));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody Appliance data,
                                    HttpSession session) {
        Long uid = (Long) session.getAttribute("userId");
        if (uid == null)
            return ResponseEntity.status(401).build();

        return repository.findByIdAndUserId(id, uid)
            .map(a -> {
                a.setApplianceName(data.getApplianceName());
                a.setPowerRating(data.getPowerRating());
                a.setUsageHours(data.getUsageHours());
                return ResponseEntity.ok(repository.save(a));
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id,
                                    HttpSession session) {
        Long uid = (Long) session.getAttribute("userId");
        if (uid == null)
            return ResponseEntity.status(401).build();

        return repository.findByIdAndUserId(id, uid)
            .map(a -> {
                repository.delete(a);
                return ResponseEntity.noContent().build();
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
