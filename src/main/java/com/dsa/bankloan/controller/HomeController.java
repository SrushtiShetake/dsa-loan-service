package com.dsa.bankloan.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.dsa.bankloan.model.Agent;
import com.dsa.bankloan.model.Customer;
import com.dsa.bankloan.model.LoanApplication;
import com.dsa.bankloan.repository.AgentRepository;
import com.dsa.bankloan.repository.CustomerRepository;
import com.dsa.bankloan.repository.LoanApplicationRepository;
import com.dsa.bankloan.service.EmiService;

@Controller
public class HomeController {
    private final CustomerRepository customers;
    private final AgentRepository agents;
    private final LoanApplicationRepository applications;
    private final EmiService emiService;

    public HomeController(CustomerRepository customers, AgentRepository agents,
                          LoanApplicationRepository applications, EmiService emiService) {
        this.customers = customers;
        this.agents = agents;
        this.applications = applications;
        this.emiService = emiService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("customerCount", customers.count());
        model.addAttribute("agentCount", agents.count());
        model.addAttribute("applicationCount", applications.count());
        model.addAttribute("pendingCount", applications.findByStatusIgnoreCase("PENDING").size());

        List<LoanApplication> recentApplications = applications.findApplicationsByLoanType(null);
        if (recentApplications.size() > 5) {
            recentApplications = recentApplications.subList(0, 5);
        }
        model.addAttribute("recentApplications", recentApplications);
        return "index";
    }

    @GetMapping("/customers")
    public String customerPage(Model model) {
        model.addAttribute("customers", customers.findAll());
        return "customers";
    }

    @PostMapping("/customers/add")
    public String addCustomer(@RequestParam String fullName, @RequestParam String email,
                              @RequestParam String mobile, @RequestParam String address,
                              @RequestParam Double monthlyIncome, RedirectAttributes redirect) {
        Customer c = new Customer();
        c.setFullName(fullName);
        c.setEmail(email);
        c.setMobile(mobile);
        c.setAddress(address);
        c.setMonthlyIncome(monthlyIncome);
        customers.save(c);
        redirect.addFlashAttribute("message", "Customer added successfully.");
        return "redirect:/customers";
    }

    @GetMapping("/agents")
    public String agentPage(Model model) {
        model.addAttribute("agents", agents.findAll());
        return "agents";
    }

    @PostMapping("/agents/add")
    public String addAgent(@RequestParam String agentName, @RequestParam String email,
                           @RequestParam String mobile, @RequestParam String branchName,
                           RedirectAttributes redirect) {
        Agent a = new Agent();
        a.setAgentName(agentName);
        a.setEmail(email);
        a.setMobile(mobile);
        a.setBranchName(branchName);
        agents.save(a);
        redirect.addFlashAttribute("message", "DSA agent added successfully.");
        return "redirect:/agents";
    }

    @GetMapping("/emi")
    public String emiPage() {
        return "emi";
    }

    @PostMapping("/emi/calculate")
    public String calculateEmi(@RequestParam double amount, @RequestParam double rate,
                               @RequestParam int months, Model model) {
        model.addAttribute("emi", emiService.calculateEmi(amount, rate, months));
        model.addAttribute("amount", amount);
        model.addAttribute("rate", rate);
        model.addAttribute("months", months);
        return "emi";
    }
}