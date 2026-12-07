package com.dsa.bankloan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dsa.bankloan.model.LoanApplication;
import com.dsa.bankloan.repository.LoanApplicationRepository;

@Service
public class LoanApplicationService {
    private final LoanApplicationRepository applications;

    public LoanApplicationService(LoanApplicationRepository applications) {
        this.applications = applications;
    }

    public List<LoanApplication> filterApplicationsByLoanType(String loanType) {
        return applications.findApplicationsByLoanType(normalizeLoanType(loanType));
    }

    public List<LoanApplication> searchApplications(String customerName, String loanType) {
        String normalizedName = normalize(customerName);
        String normalizedLoanType = normalizeLoanType(loanType);

        return applications.searchApplications(normalizedName, normalizedLoanType);
    }

    public List<LoanApplication> searchApplications(String customerName, String loanType, String status) {
        String normalizedName = normalize(customerName);
        String normalizedLoanType = normalizeLoanType(loanType);
        String normalizedStatus = normalize(status);

        return applications.searchApplications(normalizedName, normalizedLoanType, normalizedStatus);
    }

    private String normalize(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private String normalizeLoanType(String loanType) {
        String value = normalize(loanType);
        if (value == null) {
            return null;
        }

        return switch (value.toUpperCase()) {
            case "PERSONAL LOAN", "PERSONAL" -> "PERSONAL";
            case "HOME LOAN", "HOME" -> "HOME";
            case "CAR LOAN", "CAR" -> "CAR";
            case "EDUCATION LOAN", "EDUCATION" -> "EDUCATION";
            case "BUSINESS LOAN", "BUSINESS" -> "BUSINESS";
            default -> value;
        };
    }
}