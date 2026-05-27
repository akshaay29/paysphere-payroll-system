package com.paysphere.payslip.service;

import com.paysphere.payslip.client.AttendanceServiceClient;
import com.paysphere.payslip.client.EmployeeServiceClient;
import com.paysphere.payslip.model.AttendanceDTO;
import com.paysphere.payslip.model.EmployeeDTO;
import com.paysphere.payslip.model.Payslip;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Business logic service for generating payslips
 * Acts as an orchestrator by fetching data from Employee and Attendance services
 */
@Service
public class PayslipService {

    private static final Logger log = LoggerFactory.getLogger(PayslipService.class);
    private final Map<String, Payslip> manualPayslips = new ConcurrentHashMap<>();

    @Autowired
    private EmployeeServiceClient employeeServiceClient;
    
    @Autowired
    private AttendanceServiceClient attendanceServiceClient;

    public Optional<Payslip> getManualPayslip(String employeeId, String month) {
        return Optional.ofNullable(manualPayslips.get(buildPayslipKey(employeeId, month)));
    }

    public Payslip saveManualPayslip(Payslip payslip) {
        if (payslip.getCalculatedSalary() == null) {
            payslip.setCalculatedSalary(calculateSalary(payslip.getBaseSalary(), payslip.getDaysAttended()));
        }

        manualPayslips.put(buildPayslipKey(payslip.getEmployeeId(), payslip.getMonth()), payslip);
        log.info("Manual payslip saved successfully: {}", payslip);
        return payslip;
    }
    
    /**
     * Generate payslip by fetching data from Employee and Attendance services
     * Formula: calculatedSalary = (baseSalary / 30) * daysAttended
     * 
     * @param employeeId Employee ID (as String)
     * @param month Month name
     * @return Payslip object with calculated salary
     * @throws RestClientException if employee or attendance not found
     */
    public Payslip generatePayslip(String employeeId, String month) {
        log.info("Generating payslip for employee: {} and month: {}", employeeId, month);

        Optional<Payslip> manualPayslip = getManualPayslip(employeeId, month);
        if (manualPayslip.isPresent()) {
            log.info("Returning manual payslip for employee: {} and month: {}", employeeId, month);
            return manualPayslip.get();
        }
        
        // Fetch employee details from Employee Service
        EmployeeDTO employee = employeeServiceClient.getEmployeeById(employeeId);
        if (employee == null) {
            log.error("Employee not found with ID: {}", employeeId);
            throw new RestClientException("Employee not found");
        }
        
        // Fetch attendance details from Attendance Service
        AttendanceDTO attendance = attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(
                employeeId, 
                month
        );
        if (attendance == null) {
            log.error("Attendance record not found for employee: {} and month: {}", employeeId, month);
            throw new RestClientException("Attendance record not found");
        }
        
        // Calculate salary using formula: (baseSalary / 30) * daysAttended
        Double calculatedSalary = calculateSalary(employee.getBaseSalary(), attendance.getDaysAttended());
        
        // Build and return Payslip object
        Payslip payslip = new Payslip();
        payslip.setEmployeeId(employeeId);
        payslip.setEmployeeName(employee.getName());
        payslip.setBaseSalary(employee.getBaseSalary());
        payslip.setMonth(month);
        payslip.setDaysAttended(attendance.getDaysAttended());
        payslip.setCalculatedSalary(calculatedSalary);
        
        log.info("Payslip generated successfully: {}", payslip);
        return payslip;
    }
    
    /**
     * Calculate monthly salary based on base salary and days attended
     * Formula: (baseSalary / 30) * daysAttended
     * 
     * @param baseSalary Annual base salary
     * @param daysAttended Days attended in the month
     * @return Calculated salary rounded to 2 decimal places
     */
    private Double calculateSalary(Double baseSalary, Integer daysAttended) {
        if (baseSalary == null || daysAttended == null) {
            return 0.0;
        }
        
        Double dailyRate = baseSalary / 30.0;
        Double monthlySalary = dailyRate * daysAttended;
        
        // Round to 2 decimal places
        return Math.round(monthlySalary * 100.0) / 100.0;
    }

    private String buildPayslipKey(String employeeId, String month) {
        return employeeId.trim().toLowerCase() + "::" + month.trim().toLowerCase();
    }
}
