package com.creditrisk.controller;

import com.creditrisk.entity.CreditApplication;
import com.creditrisk.entity.User;
import com.creditrisk.repository.CreditApplicationRepository;
import com.creditrisk.repository.UserRepository;
import com.creditrisk.service.CreditService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/credit")
public class CreditController {

    @Autowired
    private CreditApplicationRepository repo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CreditService service;

    // ✅ Apply for credit (Customer)
    @PostMapping("/apply/{userId}")
    public CreditApplication apply(@PathVariable Long userId,
                                   @RequestBody CreditApplication app) {

        User user = userRepo.findById(userId).orElseThrow();

        String risk = service.calculateRisk(
                app.getIncome(),
                app.getLoanAmount(),
                app.getExistingDebts()
        );

        int score = service.calculateScore(risk);

        app.setUser(user);
        app.setRiskLevel(risk);
        app.setCreditScore(score);
        app.setStatus("PENDING");

        return repo.save(app);
    }

    // ✅ Get all applications (Employee dashboard)
    @GetMapping("/all")
    public List<CreditApplication> getAllApplications() {
        return repo.findAll();
    }

    // ✅ Get applications by user (Customer dashboard)
    @GetMapping("/user/{userId}")
    public List<CreditApplication> getUserApplications(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }

    // ✅ Approve / Reject application (Employee)
    @PutMapping("/update-status/{appId}")
    public CreditApplication updateStatus(@PathVariable Long appId,
                                          @RequestParam String status) {

        CreditApplication app = repo.findById(appId).orElseThrow();

        app.setStatus(status); // APPROVED / REJECTED

        return repo.save(app);
    }
}