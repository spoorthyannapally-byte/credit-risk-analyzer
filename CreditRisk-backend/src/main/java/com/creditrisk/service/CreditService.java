package com.creditrisk.service;

import org.springframework.stereotype.Service;

@Service
public class CreditService {

    public String calculateRisk(Double income, Double loanAmount, Double debts) {

        double ratio = (loanAmount + debts) / income;

        if (ratio < 0.3) return "LOW";
        else if (ratio < 0.6) return "MEDIUM";
        else return "HIGH";
    }

    public int calculateScore(String risk) {

        if (risk.equals("LOW")) return 750;
        else if (risk.equals("MEDIUM")) return 600;
        else return 400;
    }
}