CREATE DATABASE IF NOT EXISTS bank_loan_dsa;
USE bank_loan_dsa;

CREATE TABLE IF NOT EXISTS customers (
  customer_id INT PRIMARY KEY AUTO_INCREMENT,
  full_name VARCHAR(120) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  mobile VARCHAR(20) NOT NULL,
  address VARCHAR(255) NOT NULL,
  monthly_income DOUBLE NOT NULL
);
CREATE TABLE IF NOT EXISTS agents (
  agent_id INT PRIMARY KEY AUTO_INCREMENT,
  agent_name VARCHAR(120) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  mobile VARCHAR(20) NOT NULL,
  branch_name VARCHAR(120) NOT NULL
);
CREATE TABLE IF NOT EXISTS loan_applications (
  application_id INT PRIMARY KEY AUTO_INCREMENT,
  customer_id INT NOT NULL,
  agent_id INT NULL,
  loan_type VARCHAR(40) NOT NULL,
  loan_amount DOUBLE NOT NULL,
  tenure_months INT NOT NULL,
  interest_rate DOUBLE NOT NULL,
  status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
  application_date DATE NOT NULL,
  CONSTRAINT fk_loan_customer FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
  CONSTRAINT fk_loan_agent FOREIGN KEY (agent_id) REFERENCES agents(agent_id)
);

INSERT INTO customers (full_name,email,mobile,address,monthly_income) VALUES
('Aarav Patil','aarav.patil@example.com','9876501001','Pune, Maharashtra',45000),
('Neha Sharma','neha.sharma@example.com','9876501002','Mumbai, Maharashtra',62000),
('Rohan Deshmukh','rohan.deshmukh@example.com','9876501003','Kolhapur, Maharashtra',38000),
('Priya Kulkarni','priya.kulkarni@example.com','9876501004','Nashik, Maharashtra',55000);

INSERT INTO agents (agent_name,email,mobile,branch_name) VALUES
('Amit Jadhav','amit.jadhav@dsaloan.example','9822001001','Pune - Shivajinagar'),
('Sneha More','sneha.more@dsaloan.example','9822001002','Mumbai - Andheri'),
('Kunal Shah','kunal.shah@dsaloan.example','9822001003','Kolhapur Main Branch');

INSERT INTO loan_applications (customer_id,agent_id,loan_type,loan_amount,tenure_months,interest_rate,status,application_date) VALUES
(1,1,'PERSONAL',300000,36,12.5,'PENDING','2026-11-20'),
(2,2,'HOME',2500000,240,8.5,'UNDER_REVIEW','2026-11-22'),
(3,3,'CAR',650000,60,9.2,'APPROVED','2026-11-25'),
(4,1,'EDUCATION',500000,84,9.5,'REJECTED','2026-11-28');
