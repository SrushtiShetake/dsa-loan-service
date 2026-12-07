package com.dsa.bankloan.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.dsa.bankloan.model.Customer;
import com.dsa.bankloan.model.LoanApplication;
import com.dsa.bankloan.repository.AgentRepository;
import com.dsa.bankloan.repository.CustomerRepository;
import com.dsa.bankloan.repository.LoanApplicationRepository;
import com.dsa.bankloan.service.LoanApplicationService;

@Controller
public class LoanApplicationController {
    private final CustomerRepository customers;
    private final AgentRepository agents;
    private final LoanApplicationRepository applications;
    private final LoanApplicationService applicationService;

    public LoanApplicationController(CustomerRepository customers,
                                      AgentRepository agents,
                                      LoanApplicationRepository applications,
                                      LoanApplicationService applicationService) {
        this.customers = customers;
        this.agents = agents;
        this.applications = applications;
        this.applicationService = applicationService;
    }

    @GetMapping("/applications")
    public String applicationPage(Model model,
                                  @RequestParam(required = false) String customerName,
                                  @RequestParam(required = false) String loanType,
                                  @RequestParam(required = false) String status) {
        boolean hasCustomerName = customerName != null && !customerName.trim().isEmpty();
        boolean hasStatus = status != null && !status.trim().isEmpty();

        List<LoanApplication> list;
        if (!hasCustomerName && !hasStatus) {
            list = applicationService.filterApplicationsByLoanType(loanType);
        } else if (!hasStatus) {
            list = applicationService.searchApplications(customerName, loanType);
        } else {
            list = applicationService.searchApplications(customerName, loanType, status);
        }

        model.addAttribute("applications", list);
        model.addAttribute("customers", customers.findAll());
        model.addAttribute("agents", agents.findAll());
        model.addAttribute("customerName", customerName == null ? "" : customerName);
        model.addAttribute("selectedLoanType", loanType == null ? "" : loanType);
        model.addAttribute("selectedStatus", status);
        return "applications";
    }

    @PostMapping("/applications/add")
    public String addApplication(@RequestParam Integer customerId,
                                 @RequestParam(required = false) Integer agentId,
                                 @RequestParam String loanType,
                                 @RequestParam Double loanAmount,
                                 @RequestParam Integer tenureMonths,
                                 @RequestParam Double interestRate,
                                 RedirectAttributes redirect) {
        Customer customer = customers.findById(customerId).orElseThrow();

        LoanApplication application = new LoanApplication();
        application.setCustomer(customer);
        application.setLoanType(loanType);
        application.setLoanAmount(loanAmount);
        application.setTenureMonths(tenureMonths);
        application.setInterestRate(interestRate);
        if (agentId != null) {
            agents.findById(agentId).ifPresent(application::setAgent);
        }

        applications.save(application);
        redirect.addFlashAttribute("message", "Loan application submitted.");
        return "redirect:/applications";
    }

    @PostMapping("/applications/{id}/status")
    public String updateStatus(@PathVariable Integer id,
                               @RequestParam String status,
                               RedirectAttributes redirect) {
        LoanApplication application = applications.findById(id).orElseThrow();
        if (!List.of("PENDING", "APPROVED", "REJECTED", "UNDER_REVIEW").contains(status)) {
            throw new IllegalArgumentException("Invalid application status");
        }

        application.setStatus(status);
        applications.save(application);
        redirect.addFlashAttribute("message", "Application status updated.");
        return "redirect:/applications";
    }
}