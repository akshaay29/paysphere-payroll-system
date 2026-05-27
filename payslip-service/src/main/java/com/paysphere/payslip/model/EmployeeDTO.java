package com.paysphere.payslip.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * DTO for Employee data from Employee Service
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EmployeeDTO {
    private Long id;
    private String name;
    private String email;
    private String department;
    private Double baseSalary;

    public EmployeeDTO() {
    }

    public EmployeeDTO(Long id, String name, String email, String department, Double baseSalary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.baseSalary = baseSalary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }
}
