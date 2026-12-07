package com.dsa.bankloan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dsa.bankloan.model.LoanApplication;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Integer> {
    List<LoanApplication> findByStatusIgnoreCase(String status);

    @Query("""
            SELECT application FROM LoanApplication application
            JOIN FETCH application.customer customer
            WHERE :loanType IS NULL
               OR LOWER(application.loanType) = LOWER(:loanType)
            ORDER BY application.applicationDate DESC, application.applicationId DESC
            """)
    List<LoanApplication> findApplicationsByLoanType(@Param("loanType") String loanType);

    @Query("""
            SELECT application FROM LoanApplication application
            JOIN application.customer customer
            WHERE (:customerName IS NULL
                   OR LOWER(customer.fullName) LIKE LOWER(CONCAT('%', :customerName, '%')))
              AND (:loanType IS NULL
                   OR LOWER(application.loanType) = LOWER(:loanType))
            ORDER BY application.applicationDate DESC, application.applicationId DESC
            """)
    List<LoanApplication> searchApplications(@Param("customerName") String customerName,
                                             @Param("loanType") String loanType);

    @Query("""
            SELECT application FROM LoanApplication application
            JOIN application.customer customer
            WHERE (:customerName IS NULL
                   OR LOWER(customer.fullName) LIKE LOWER(CONCAT('%', :customerName, '%')))
              AND (:loanType IS NULL
                   OR LOWER(application.loanType) = LOWER(:loanType))
              AND (:status IS NULL
                   OR LOWER(application.status) = LOWER(:status))
            ORDER BY application.applicationDate DESC, application.applicationId DESC
            """)
    List<LoanApplication> searchApplications(@Param("customerName") String customerName,
                                             @Param("loanType") String loanType,
                                             @Param("status") String status);
}