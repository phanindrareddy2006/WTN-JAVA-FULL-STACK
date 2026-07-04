<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String error           = (String) request.getAttribute("error");
    String vehicleClass    = (String) request.getAttribute("vehicleClass");
    String journeyType     = (String) request.getAttribute("journeyType");
    String baseFare        = (String) request.getAttribute("baseFare");
    String discountApplied = (String) request.getAttribute("discountApplied");
    String exemptionStatus = (String) request.getAttribute("exemptionStatus");
    String finalFare       = (String) request.getAttribute("finalFare");
    Boolean isExempt       = (Boolean) request.getAttribute("isExempt");

    String vehicleIcon = "🚗";

    if(vehicleClass != null){
        switch(vehicleClass){
            case "Car":
                vehicleIcon = "🚗";
                break;
            case "LCV":
                vehicleIcon = "🚐";
                break;
            case "Bus/Truck":
                vehicleIcon = "🚌";
                break;
            case "Multi-Axle":
                vehicleIcon = "🚛";
                break;
        }
    }

    String journeyIcon = "➡️";

    if(journeyType != null){
        switch(journeyType){
            case "One Way":
                journeyIcon = "➡️";
                break;
            case "Return Trip":
                journeyIcon = "🔄";
                break;
            case "Monthly Pass":
                journeyIcon = "📅";
                break;
        }
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Toll Fare Receipt</title>

<link rel="stylesheet" href="css/style.css">
</head>

<body>

<header class="header">
    <div class="header-content">
        <div class="header-badge">
            🧾 Toll Fare Receipt
        </div>

        <h1>Fare <span>Computed</span></h1>

        <p>Your toll fare has been calculated successfully.</p>
    </div>
</header>

<div class="highway-bar">
    <div class="highway-road"></div>
</div>

<main class="result-container">

<% if(error != null){ %>

<div class="error-card">
    <div class="error-icon">⚠️</div>

    <h3>Error</h3>

    <p><%= error %></p>

    <a href="index.html" class="btn-back">
        ← Back
    </a>
</div>

<% } else { %>

<div class="receipt-card">

    <div class="receipt-header">
        <h2>🛣️ Highway Toll Receipt</h2>
        <p>National Highway Toll Plaza</p>
    </div>

    <div class="receipt-body">

        <div class="receipt-row">
            <span class="receipt-label">
                <span class="row-icon"><%= vehicleIcon %></span>
                Vehicle Class
            </span>

            <span class="receipt-value">
                <%= vehicleClass %>
            </span>
        </div>

        <div class="receipt-row">
            <span class="receipt-label">
                <span class="row-icon"><%= journeyIcon %></span>
                Journey Type
            </span>

            <span class="receipt-value">
                <%= journeyType %>
            </span>
        </div>

        <div class="receipt-row">
            <span class="receipt-label">
                <span class="row-icon">💵</span>
                Base Fare
            </span>

            <span class="receipt-value">
                ₹<%= baseFare %>
            </span>
        </div>

        <div class="receipt-row">
            <span class="receipt-label">
                <span class="row-icon">🏷️</span>
                Discount Applied
            </span>

            <span class="receipt-value">
                <%= discountApplied %>
            </span>
        </div>

        <div class="receipt-row">
            <span class="receipt-label">
                <span class="row-icon">🛡️</span>
                Exemption Status
            </span>

            <span class="receipt-value">

            <% if(isExempt != null && isExempt){ %>

                <span class="exemption-badge exempt">
                    ✔ <%= exemptionStatus %>
                </span>

            <% } else { %>

                <span class="exemption-badge not-exempt">
                    <%= exemptionStatus %>
                </span>

            <% } %>

            </span>
        </div>

        <div class="receipt-row highlight">

            <span class="receipt-label">
                <span class="row-icon">🧾</span>
                Final Fare
            </span>

            <span class="receipt-value">
                ₹<%= finalFare %>
            </span>

        </div>

    </div>

    <div class="receipt-footer">

        <a href="index.html" class="btn-back">
            🧮 Calculate Another Fare
        </a>

    </div>

</div>

<% } %>

</main>

<footer class="footer">

<div class="footer-content">

<div class="footer-logo">
🛣️ Highway <span>TollCompute</span>
</div>

<p>PS-08 — Highway Toll Fare Computation by Vehicle Class</p>

<p>Logistics & Supply Chain • Transport & Infrastructure</p>

</div>

</footer>

</body>
</html>