package com.dsa.bankloan.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.dsa.bankloan.model.Agent;
public interface AgentRepository extends JpaRepository<Agent, Integer> { }
