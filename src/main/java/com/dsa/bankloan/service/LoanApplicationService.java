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

    public List<LoanApplication> searchApplications(String customerName, String loanType, String status) {
        String normalizedName = normalize(customerName);
        String normalizedLoanType = normalize(loanType);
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
}
