package com.dsa.bankloan.service;
import org.springframework.stereotype.Service;
@Service
public class EmiService {
    public double calculateEmi(double principal, double annualRate, int months) {
        if (principal <= 0 || months <= 0 || annualRate < 0) throw new IllegalArgumentException("Enter valid loan details.");
        double monthlyRate = annualRate / 12 / 100;
        if (monthlyRate == 0) return principal / months;
        double factor = Math.pow(1 + monthlyRate, months);
        return principal * monthlyRate * factor / (factor - 1);
    }
}
