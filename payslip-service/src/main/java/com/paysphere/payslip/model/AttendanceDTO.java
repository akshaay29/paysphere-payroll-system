package com.paysphere.payslip.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * DTO for Attendance data from Attendance Service
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceDTO {
    private String employeeId;
    private String month;
    private Integer daysAttended;

    public AttendanceDTO() {
    }

    public AttendanceDTO(String employeeId, String month, Integer daysAttended) {
        this.employeeId = employeeId;
        this.month = month;
        this.daysAttended = daysAttended;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Integer getDaysAttended() {
        return daysAttended;
    }

    public void setDaysAttended(Integer daysAttended) {
        this.daysAttended = daysAttended;
    }
}
