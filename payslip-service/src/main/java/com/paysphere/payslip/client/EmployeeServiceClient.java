package com.paysphere.payslip.client;

import com.paysphere.payslip.model.EmployeeDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

/**
 * HTTP client for Employee Service
 * Fetches employee details from Employee Service running on port 8081
 */
@Component
public class EmployeeServiceClient {

    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceClient.class);

    private static final String EMPLOYEE_SERVICE_URL = "http://localhost:8081";
    
    @Autowired
    private RestTemplate restTemplate;
    
    /**
     * Fetch employee details by ID
     * @param employeeId Employee ID
     * @return EmployeeDTO if found
     * @throws RestClientException if employee not found or service unavailable
     */
    public EmployeeDTO getEmployeeById(String employeeId) {
        try {
            String url = EMPLOYEE_SERVICE_URL + "/employees/" + employeeId;
            log.info("Fetching employee from URL: {}", url);
            EmployeeDTO employee = restTemplate.getForObject(url, EmployeeDTO.class);
            log.info("Successfully fetched employee: {}", employee);
            return employee;
        } catch (RestClientException e) {
            log.error("Error fetching employee with ID {}: {}", employeeId, e.getMessage());
            throw e;
        }
    }
    
    /**
     * Check if employee exists
     * @param employeeId Employee ID
     * @return true if employee exists, false otherwise
     */
    public boolean employeeExists(String employeeId) {
        try {
            getEmployeeById(employeeId);
            return true;
        } catch (RestClientException e) {
            return false;
        }
    }
}
