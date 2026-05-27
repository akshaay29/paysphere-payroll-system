package com.paysphere.payslip.controller;

import com.paysphere.payslip.model.Payslip;
import com.paysphere.payslip.service.PayslipService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;

/**
 * REST Controller for Payslip endpoints
 */
@RestController
@RequestMapping("/payslip")
public class PayslipController {

    private static final Logger log = LoggerFactory.getLogger(PayslipController.class);

    @Autowired
    private PayslipService payslipService;
    
    /**
     * Generate payslip by orchestrating Employee and Attendance services
     * @param employeeId Employee ID (query parameter)
     * @param month Month name (query parameter)
     * @return ResponseEntity with Payslip object or 404 if employee or attendance not found
     */
    @GetMapping
    public ResponseEntity<Payslip> getPayslip(
            @RequestParam(required = false) String employeeId,
            @RequestParam(required = false) String month) {
        
        // Validate query parameters
        if (employeeId == null || employeeId.trim().isEmpty()) {
            log.warn("Missing employeeId parameter");
            return ResponseEntity.badRequest().build();
        }
        
        if (month == null || month.trim().isEmpty()) {
            log.warn("Missing month parameter");
            return ResponseEntity.badRequest().build();
        }
        
        try {
            // Generate payslip
            Payslip payslip = payslipService.generatePayslip(employeeId, month);
            return ResponseEntity.ok(payslip);
            
        } catch (RestClientException e) {
            log.error("Error generating payslip: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Unexpected error generating payslip: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Add a manually entered payslip record
     * @param payslip Payslip details submitted from the frontend
     * @return ResponseEntity with saved Payslip object
     */
    @PostMapping
    public ResponseEntity<Payslip> addPayslip(@RequestBody Payslip payslip) {
        String validationError = validatePayslip(payslip);
        if (validationError != null) {
            log.warn("Invalid payslip request: {}", validationError);
            return ResponseEntity.badRequest().build();
        }

        Payslip savedPayslip = payslipService.saveManualPayslip(payslip);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPayslip);
    }

    private String validatePayslip(Payslip payslip) {
        if (payslip == null) {
            return "Payslip body is required";
        }
        if (payslip.getEmployeeId() == null || payslip.getEmployeeId().trim().isEmpty()) {
            return "Employee ID is required";
        }
        if (payslip.getEmployeeName() == null || payslip.getEmployeeName().trim().isEmpty()) {
            return "Employee name is required";
        }
        if (payslip.getMonth() == null || payslip.getMonth().trim().isEmpty()) {
            return "Month is required";
        }
        if (payslip.getBaseSalary() == null || payslip.getBaseSalary() < 0) {
            return "Base salary must be zero or greater";
        }
        if (payslip.getDaysAttended() == null || payslip.getDaysAttended() < 0 || payslip.getDaysAttended() > 31) {
            return "Days attended must be between 0 and 31";
        }
        if (payslip.getCalculatedSalary() != null && payslip.getCalculatedSalary() < 0) {
            return "Calculated salary must be zero or greater";
        }
        return null;
    }
}
