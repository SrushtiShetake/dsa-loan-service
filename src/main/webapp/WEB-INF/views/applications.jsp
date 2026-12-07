<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Loan Applications</title>
    <link rel="stylesheet" href="/style.css">
</head>
<body>
<jsp:include page="header.jsp"/>
<main class="container">
    <div class="section-head">
        <div>
            <p class="eyebrow">LOAN OPERATIONS</p>
            <h1>Loan applications</h1>
        </div>
    </div>

    <c:if test="${not empty message}">
        <p class="success">${message}</p>
    </c:if>

    <section class="panel">
        <h2>Create application</h2>
        <form method="post" action="/applications/add" class="form-grid">
            <select name="customerId" required>
                <option value="">Select customer</option>
                <c:forEach items="${customers}" var="c">
                    <option value="${c.customerId}">${c.fullName} (#${c.customerId})</option>
                </c:forEach>
            </select>

            <select name="agentId">
                <option value="">Assign agent (optional)</option>
                <c:forEach items="${agents}" var="a">
                    <option value="${a.agentId}">${a.agentName}</option>
                </c:forEach>
            </select>

            <select name="loanType" required>
                <option value="">Loan type</option>
                <option value="PERSONAL">Personal Loan</option>
                <option value="HOME">Home Loan</option>
                <option value="CAR">Car Loan</option>
                <option value="EDUCATION">Education Loan</option>
                <option value="BUSINESS">Business Loan</option>
            </select>

            <input type="number" min="1" step="0.01" name="loanAmount" placeholder="Loan amount (₹)" required>
            <input type="number" min="1" name="tenureMonths" placeholder="Tenure (months)" required>
            <input type="number" min="0" step="0.01" name="interestRate" placeholder="Annual interest rate (%)" required>
            <button class="btn">Submit application</button>
        </form>
    </section>

    <section class="panel">
        <div class="section-head">
            <h2>Search loan applications</h2>
        </div>

        <form id="loanFilterForm" method="get" action="/applications" class="form-grid">
            <input type="text" name="customerName" value="${customerName}" placeholder="Search by customer full name" aria-label="Customer full name">

            <select name="loanType" aria-label="Loan type" onchange="document.getElementById('loanFilterForm').submit()">
                <option value="" ${empty selectedLoanType ? 'selected' : ''}>All Loans</option>
                <option value="PERSONAL" ${selectedLoanType == 'PERSONAL' ? 'selected' : ''}>Personal Loan</option>
                <option value="HOME" ${selectedLoanType == 'HOME' ? 'selected' : ''}>Home Loan</option>
                <option value="CAR" ${selectedLoanType == 'CAR' ? 'selected' : ''}>Car Loan</option>
                <option value="EDUCATION" ${selectedLoanType == 'EDUCATION' ? 'selected' : ''}>Education Loan</option>
                <option value="BUSINESS" ${selectedLoanType == 'BUSINESS' ? 'selected' : ''}>Business Loan</option>
            </select>

            <select name="status" aria-label="Application status">
                <option value="">All statuses</option>
                <option value="PENDING" ${selectedStatus == 'PENDING' ? 'selected' : ''}>Pending</option>
                <option value="UNDER_REVIEW" ${selectedStatus == 'UNDER_REVIEW' ? 'selected' : ''}>Under review</option>
                <option value="APPROVED" ${selectedStatus == 'APPROVED' ? 'selected' : ''}>Approved</option>
                <option value="REJECTED" ${selectedStatus == 'REJECTED' ? 'selected' : ''}>Rejected</option>
            </select>

            <div>
                <a href="/applications" class="btn secondary">Reset</a>
            </div>
        </form>

        <div class="table-wrap">
            <table>
                <tr>
                    <th>Customer ID</th>
                    <th>Customer Name</th>
                    <th>Email</th>
                    <th>Mobile</th>
                    <th>Loan Type</th>
                    <th>Loan Amount</th>
                    <th>Application Status</th>
                </tr>

                <c:choose>
                    <c:when test="${empty applications}">
                        <tr>
                            <td colspan="7">No customers found for the selected loan type. Please choose All Loans or another loan type.</td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach items="${applications}" var="a">
                            <tr>
                                <td>${a.customer.customerId}</td>
                                <td>${a.customer.fullName}</td>
                                <td>${a.customer.email}</td>
                                <td>${a.customer.mobile}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${a.loanType == 'PERSONAL'}">Personal Loan</c:when>
                                        <c:when test="${a.loanType == 'HOME'}">Home Loan</c:when>
                                        <c:when test="${a.loanType == 'CAR'}">Car Loan</c:when>
                                        <c:when test="${a.loanType == 'EDUCATION'}">Education Loan</c:when>
                                        <c:when test="${a.loanType == 'BUSINESS'}">Business Loan</c:when>
                                        <c:otherwise>${a.loanType}</c:otherwise>
                                    </c:choose>
                                </td>
                                <td>₹${a.loanAmount}</td>
                                <td>
                                    <form method="post" action="/applications/${a.applicationId}/status" class="inline-form">
                                        <select name="status">
                                            <option value="PENDING" ${a.status == 'PENDING' ? 'selected' : ''}>Pending</option>
                                            <option value="UNDER_REVIEW" ${a.status == 'UNDER_REVIEW' ? 'selected' : ''}>Under review</option>
                                            <option value="APPROVED" ${a.status == 'APPROVED' ? 'selected' : ''}>Approved</option>
                                            <option value="REJECTED" ${a.status == 'REJECTED' ? 'selected' : ''}>Rejected</option>
                                        </select>
                                        <button type="submit" class="btn small">Update</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </table>
        </div>
    </section>
</main>
</body>
</html>