package com.paysphere.attendance.model;

/**
 * Attendance entity model
 */
public class Attendance {
    private String employeeId;
    private String month;
    private int daysAttended;

    public Attendance() {
    }

    public Attendance(String employeeId, String month, int daysAttended) {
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

    public int getDaysAttended() {
        return daysAttended;
    }

    public void setDaysAttended(int daysAttended) {
        this.daysAttended = daysAttended;
    }
}
