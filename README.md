# Bank Loan Service – Direct Service Agent (DSA) Management System

A beginner-friendly Spring Boot + JSP + MySQL academic project. It manages customer records, DSA agents, loan applications, application status and EMI estimates.

## Technology
- Java 17
- Spring Boot 3.5.7
- Spring MVC, Spring Data JPA, Hibernate
- JSP + JSTL, HTML, CSS
- MySQL 8.x, Maven

## Requirements
- JDK 17 or later
- Eclipse IDE (Enterprise Java/Web edition recommended)
- MySQL Server and MySQL Workbench
- Maven (Eclipse bundled Maven is sufficient)

## Setup
1. Extract the ZIP file.
2. Open MySQL Workbench and run `database/bank_loan_dsa.sql`. This creates the database, tables and sample rows.
3. Open `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD` with your local MySQL root password. Change the username too if required.
4. In Eclipse choose **File → Import → Existing Maven Projects**, select the extracted `BankLoanDSA` folder and finish.
5. Right-click the project → **Maven → Update Project**.
6. Run `BankLoanDsaApplication.java` as **Spring Boot App**.
7. Open `http://localhost:8080/` in your browser.

## Main URLs
- `/` – Dashboard
- `/customers` – Add and view customers
- `/agents` – Add and view DSA agents
- `/applications` – Submit applications, filter and update status
- `/emi` – EMI calculator

## Database configuration
Default database: `bank_loan_dsa`; username: `root`; password: set it in `application.properties`.

## Important notes
- The SQL file includes demo data. Run it once on a fresh database; re-running it will add duplicate sample rows and may fail on unique email constraints.
- The project is an educational prototype. It has no real bank integration, authentication, KYC verification, credit bureau access or actual loan disbursement. Do not enter real customer financial or identity data.
- For a production system, add Spring Security, role-based access, server-side validation, audit logging, secure document storage, encryption and bank/compliance approval workflows.
