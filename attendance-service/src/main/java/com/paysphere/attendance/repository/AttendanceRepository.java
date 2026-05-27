package com.paysphere.attendance.repository;

import com.paysphere.attendance.model.Attendance;
import org.springframework.stereotype.Repository;

import java.util.*;

/**
 * In-memory repository for Attendance entities
 */
@Repository
public class AttendanceRepository {
    
    private final List<Attendance> database = new ArrayList<>();
    
    public AttendanceRepository() {
        // Initialize with sample data for testing
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        // Employee 1 - May with 25 days attended
        database.add(new Attendance("1", "May", 25));
        
        // Employee 1 - June with 22 days attended
        database.add(new Attendance("1", "June", 22));
        
        // Employee 2 - May with 20 days attended
        database.add(new Attendance("2", "May", 20));
        
        // Employee 2 - June with 23 days attended
        database.add(new Attendance("2", "June", 23));
        
        // Employee 3 - May with 18 days attended
        database.add(new Attendance("3", "May", 18));
        
        // Employee 3 - June with 24 days attended
        database.add(new Attendance("3", "June", 24));
        
        // Employee 4 - May with 22 days attended
        database.add(new Attendance("4", "May", 22));
        
        // Employee 5 - May with 21 days attended
        database.add(new Attendance("5", "May", 21));
    }
    
    /**
     * Find attendance by employeeId and month
     * @param employeeId Employee ID
     * @param month Month name
     * @return Optional containing attendance record if found
     */
    public Optional<Attendance> findByEmployeeIdAndMonth(String employeeId, String month) {
        return database.stream()
                .filter(a -> a.getEmployeeId().equals(employeeId) && a.getMonth().equals(month))
                .findFirst();
    }
    
    /**
     * Find all attendance records for an employee
     * @param employeeId Employee ID
     * @return List of attendance records
     */
    public List<Attendance> findByEmployeeId(String employeeId) {
        return database.stream()
                .filter(a -> a.getEmployeeId().equals(employeeId))
                .toList();
    }
    
    /**
     * Find all attendance records for a month
     * @param month Month name
     * @return List of attendance records
     */
    public List<Attendance> findByMonth(String month) {
        return database.stream()
                .filter(a -> a.getMonth().equals(month))
                .toList();
    }
    
    /**
     * Get all attendance records
     * @return List of all attendance records
     */
    public List<Attendance> findAll() {
        return new ArrayList<>(database);
    }
    
    /**
     * Save attendance record to repository
     * @param attendance Attendance record to save
     * @return Saved attendance record
     */
    public Attendance save(Attendance attendance) {
        // Check if record already exists and update it
        Optional<Attendance> existing = findByEmployeeIdAndMonth(
                attendance.getEmployeeId(), 
                attendance.getMonth()
        );
        
        if (existing.isPresent()) {
            int index = database.indexOf(existing.get());
            database.set(index, attendance);
        } else {
            database.add(attendance);
        }
        
        return attendance;
    }
    
    /**
     * Delete attendance record
     * @param employeeId Employee ID
     * @param month Month name
     * @return true if deleted, false if not found
     */
    public boolean deleteByEmployeeIdAndMonth(String employeeId, String month) {
        Optional<Attendance> attendance = findByEmployeeIdAndMonth(employeeId, month);
        if (attendance.isPresent()) {
            database.remove(attendance.get());
            return true;
        }
        return false;
    }
}
