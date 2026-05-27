package com.paysphere.payslip.model;

/**
 * Payslip domain model
 */
public class Payslip {
    private String employeeId;
    private String employeeName;
    private Double baseSalary;
    private String month;
    private Integer daysAttended;
    private Double calculatedSalary;

    public Payslip() {
    }

    public Payslip(String employeeId, String employeeName, Double baseSalary, String month, Integer daysAttended, Double calculatedSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.baseSalary = baseSalary;
        this.month = month;
        this.daysAttended = daysAttended;
        this.calculatedSalary = calculatedSalary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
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

    public Double getCalculatedSalary() {
        return calculatedSalary;
    }

    public void setCalculatedSalary(Double calculatedSalary) {
        this.calculatedSalary = calculatedSalary;
    }
}
