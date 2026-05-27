package com.paysphere.attendance.controller;

import com.paysphere.attendance.model.Attendance;
import com.paysphere.attendance.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Attendance endpoints
 */
@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    
    @Autowired
    private AttendanceRepository attendanceRepository;
    
    /**
     * Get attendance record by employeeId and month
     * @param employeeId Employee ID (query parameter)
     * @param month Month name (query parameter)
     * @return ResponseEntity with attendance details or 404 if not found
     */
    @GetMapping
    public ResponseEntity<Attendance> getAttendance(
            @RequestParam(required = false) String employeeId,
            @RequestParam(required = false) String month) {
        
        // If both parameters are provided, find specific record
        if (employeeId != null && month != null) {
            Optional<Attendance> attendance = attendanceRepository.findByEmployeeIdAndMonth(employeeId, month);
            return attendance.map(ResponseEntity::ok)
                           .orElseGet(() -> ResponseEntity.notFound().build());
        }
        
        // If only employeeId is provided, return all records for that employee
        if (employeeId != null) {
            List<Attendance> attendanceList = attendanceRepository.findByEmployeeId(employeeId);
            if (attendanceList.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(attendanceList.get(0));
        }
        
        // If only month is provided, return first record for that month
        if (month != null) {
            List<Attendance> attendanceList = attendanceRepository.findByMonth(month);
            if (attendanceList.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(attendanceList.get(0));
        }
        
        return ResponseEntity.badRequest().build();
    }
    
    /**
     * Get all attendance records for a specific employee
     * @param employeeId Employee ID (path variable)
     * @return ResponseEntity with list of attendance records
     */
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Attendance>> getAttendanceByEmployee(@PathVariable String employeeId) {
        List<Attendance> attendanceList = attendanceRepository.findByEmployeeId(employeeId);
        if (attendanceList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(attendanceList);
    }
    
    /**
     * Get all attendance records for a specific month
     * @param month Month name (path variable)
     * @return ResponseEntity with list of attendance records
     */
    @GetMapping("/month/{month}")
    public ResponseEntity<List<Attendance>> getAttendanceByMonth(@PathVariable String month) {
        List<Attendance> attendanceList = attendanceRepository.findByMonth(month);
        if (attendanceList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(attendanceList);
    }
    
    /**
     * Get all attendance records
     * @return ResponseEntity with list of all attendance records
     */
    @GetMapping("/all")
    public ResponseEntity<List<Attendance>> getAllAttendance() {
        List<Attendance> attendanceList = attendanceRepository.findAll();
        return ResponseEntity.ok(attendanceList);
    }
    
    /**
     * Create or update attendance record
     * @param attendance Attendance record to save
     * @return ResponseEntity with saved attendance record
     */
    @PostMapping
    public ResponseEntity<Attendance> saveAttendance(@RequestBody Attendance attendance) {
        Attendance savedAttendance = attendanceRepository.save(attendance);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAttendance);
    }
    
    /**
     * Delete attendance record
     * @param employeeId Employee ID (query parameter)
     * @param month Month name (query parameter)
     * @return ResponseEntity with no content or 404 if not found
     */
    @DeleteMapping
    public ResponseEntity<Void> deleteAttendance(
            @RequestParam String employeeId,
            @RequestParam String month) {
        if (attendanceRepository.deleteByEmployeeIdAndMonth(employeeId, month)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
