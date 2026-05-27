package com.paysphere.employee.controller;

import com.paysphere.employee.model.Employee;
import com.paysphere.employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Optional;

/**
 * REST Controller for Employee endpoints
 */
@RestController
@RequestMapping("/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    /**
     * Get employee by ID
     * @param id Employee ID
     * @return ResponseEntity with employee details or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        return employee.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    /**
     * Get all employees
     * @return ResponseEntity with list of all employees
     */
    @GetMapping
    public ResponseEntity<Collection<Employee>> getAllEmployees() {
        Collection<Employee> employees = employeeRepository.findAll().values();
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Create a new employee
     * @param employee Employee to create
     * @return ResponseEntity with created employee
     */
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        if (employee.getId() == null) {
            // Generate ID based on current max ID
            Long maxId = employeeRepository.findAll().keySet().stream()
                    .max(Long::compare)
                    .orElse(0L);
            employee.setId(maxId + 1);
        }
        Employee savedEmployee = employeeRepository.save(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }
    
    /**
     * Update employee details
     * @param id Employee ID
     * @param employee Updated employee data
     * @return ResponseEntity with updated employee or 404 if not found
     */
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        Optional<Employee> existingEmployee = employeeRepository.findById(id);
        if (existingEmployee.isPresent()) {
            employee.setId(id);
            Employee updatedEmployee = employeeRepository.save(employee);
            return ResponseEntity.ok(updatedEmployee);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Delete employee by ID
     * @param id Employee ID
     * @return ResponseEntity with no content or 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        if (employeeRepository.deleteById(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
