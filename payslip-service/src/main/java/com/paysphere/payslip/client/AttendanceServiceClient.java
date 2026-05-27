package com.paysphere.payslip.client;

import com.paysphere.payslip.model.AttendanceDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * HTTP client for Attendance Service
 * Fetches attendance details from Attendance Service running on port 8082
 */
@Component
public class AttendanceServiceClient {

    private static final Logger log = LoggerFactory.getLogger(AttendanceServiceClient.class);

    private static final String ATTENDANCE_SERVICE_URL = "http://localhost:8082";
    
    @Autowired
    private RestTemplate restTemplate;
    
    /**
     * Fetch attendance record by employeeId and month
     * @param employeeId Employee ID
     * @param month Month name
     * @return AttendanceDTO if found
     * @throws RestClientException if attendance record not found or service unavailable
     */
    public AttendanceDTO getAttendanceByEmployeeIdAndMonth(String employeeId, String month) {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(ATTENDANCE_SERVICE_URL + "/attendance")
                    .queryParam("employeeId", employeeId)
                    .queryParam("month", month)
                    .toUriString();
            
            log.info("Fetching attendance from URL: {}", url);
            AttendanceDTO attendance = restTemplate.getForObject(url, AttendanceDTO.class);
            log.info("Successfully fetched attendance: {}", attendance);
            return attendance;
        } catch (RestClientException e) {
            log.error("Error fetching attendance for employee {} and month {}: {}", 
                    employeeId, month, e.getMessage());
            throw e;
        }
    }
    
    /**
     * Check if attendance record exists
     * @param employeeId Employee ID
     * @param month Month name
     * @return true if attendance record exists, false otherwise
     */
    public boolean attendanceExists(String employeeId, String month) {
        try {
            getAttendanceByEmployeeIdAndMonth(employeeId, month);
            return true;
        } catch (RestClientException e) {
            return false;
        }
    }
}
