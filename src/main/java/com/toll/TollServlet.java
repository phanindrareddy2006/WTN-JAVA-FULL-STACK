package com.toll;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * TollServlet - Handles toll fare computation based on vehicle class,
 * journey type, exemptions, and cash payment.
 * 
 * Business Rules:
 * - Car: ₹100, LCV: ₹150, Bus/Truck: ₹250, Multi-Axle: ₹400
 * - Return Trip: baseFare × 2 × 0.90 (10% discount on two-way)
 * - Monthly Pass: baseFare × 20
 * - Emergency / Government vehicles: Fare = ₹0
 * - No discount stacking allowed
 */
public class TollServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Returns the base fare for a given vehicle class using switch statement.
     * @param vehicleClass the selected vehicle class
     * @return base fare amount, or -1 if invalid
     */
    private double getBaseFare(String vehicleClass) {
        double baseFare;
        switch (vehicleClass) {
            case "Car":
                baseFare = 100.0;
                break;
            case "LCV":
                baseFare = 150.0;
                break;
            case "Bus/Truck":
                baseFare = 250.0;
                break;
            case "Multi-Axle":
                baseFare = 400.0;
                break;
            default:
                baseFare = -1; // Invalid vehicle class
                break;
        }
        return baseFare;
    }

    /**
     * Computes the final fare based on journey type.
     * No discount stacking is allowed.
     * @param baseFare     the base fare for the vehicle class
     * @param journeyType  the selected journey type
     * @return computed fare based on journey rules
     */
    private double computeJourneyFare(double baseFare, String journeyType) {
        double fare;
        if ("Return Trip".equals(journeyType)) {
            // Two-way fare with 10% discount
            fare = baseFare * 2 * 0.90;
        } else if ("Monthly Pass".equals(journeyType)) {
            // Monthly pass = baseFare × 20, no discount stacking
            fare = baseFare * 20;
        } else {
            // One Way = normal fare
            fare = baseFare;
        }
        return fare;
    }

    /**
     * Checks if the vehicle is exempt from toll charges.
     * @param isEmergency    true if emergency vehicle
     * @param isGovernment   true if official government vehicle
     * @return true if vehicle is exempt
     */
    private boolean isExempt(boolean isEmergency, boolean isGovernment) {
        return isEmergency || isGovernment;
    }

    /**
     * Computes the discount percentage string applied.
     * @param journeyType the journey type
     * @param isExempt    whether vehicle is exempt
     * @return discount description string
     */
    private String getDiscountApplied(String journeyType, boolean isExempt) {
        if (isExempt) {
            return "100% (Exempted)";
        }
        switch (journeyType) {
            case "Return Trip":
                return "10% on Return Trip";
            case "Monthly Pass":
                return "Bulk Rate (20× Base)";
            default:
                return "None";
        }
    }

    /**
     * Gets the exemption status description.
     * @param isEmergency  true if emergency vehicle
     * @param isGovernment true if official government vehicle
     * @return exemption status description
     */
    private String getExemptionStatus(boolean isEmergency, boolean isGovernment) {
        if (isEmergency && isGovernment) {
            return "Emergency & Government Vehicle";
        } else if (isEmergency) {
            return "Emergency Vehicle";
        } else if (isGovernment) {
            return "Official Government Vehicle";
        } else {
            return "Not Exempt";
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read form values
        String vehicleClass = request.getParameter("vehicleClass");
        String journeyType = request.getParameter("journeyType");

        boolean isEmergency = request.getParameter("emergency") != null;
        boolean isGovernment = request.getParameter("government") != null;

        // Validate vehicle
        if (vehicleClass == null || vehicleClass.trim().isEmpty()) {
            request.setAttribute("error", "Please select a vehicle class.");
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        // Validate journey
        if (journeyType == null || journeyType.trim().isEmpty()) {
            request.setAttribute("error", "Please select a journey type.");
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        // Base fare
        double baseFare = getBaseFare(vehicleClass);

        if (baseFare < 0) {
            request.setAttribute("error", "Invalid vehicle class selected.");
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        // Journey fare
        double fare = computeJourneyFare(baseFare, journeyType);

        // Exemption
        boolean exempt = isExempt(isEmergency, isGovernment);

        double finalFare;

        if (exempt) {
            finalFare = 0.0;
        } else {
            finalFare = fare;
        }

        // Extra information
        String discountApplied = getDiscountApplied(journeyType, exempt);
        String exemptionStatus = getExemptionStatus(isEmergency, isGovernment);

        // Send to JSP
        request.setAttribute("vehicleClass", vehicleClass);
        request.setAttribute("journeyType", journeyType);
        request.setAttribute("baseFare", String.format("%.2f", baseFare));
        request.setAttribute("discountApplied", discountApplied);
        request.setAttribute("exemptionStatus", exemptionStatus);
        request.setAttribute("finalFare", String.format("%.2f", finalFare));

        request.getRequestDispatcher("result.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET requests to the home page
        response.sendRedirect("index.html");
    }
}
