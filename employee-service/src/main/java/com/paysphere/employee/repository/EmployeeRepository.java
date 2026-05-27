package com.paysphere.employee.repository;

import com.paysphere.employee.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory repository for Employee entities
 */
@Repository
public class EmployeeRepository {
    
    private final Map<Long, Employee> database = new HashMap<>();
    
    public EmployeeRepository() {
        // Initialize with sample data
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        database.put(1L, new Employee(1L, "Akshay", "akshay@example.com", "Engineering", 75000.0));
        database.put(2L, new Employee(2L, "Hardik", "hardik@example.com", "Marketing", 65000.0));
        database.put(3L, new Employee(3L, "Tanmay", "tanmay@example.com", "Sales", 70000.0));
        database.put(4L, new Employee(4L, "Alice Williams", "alice.williams@example.com", "HR", 60000.0));
        database.put(5L, new Employee(5L, "Charlie Brown", "charlie.brown@example.com", "Finance", 72000.0));
    }
    
    /**
     * Find employee by ID
     * @param id Employee ID
     * @return Optional containing employee if found
     */
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }
    
    /**
     * Save employee to repository
     * @param employee Employee to save
     * @return Saved employee
     */
    public Employee save(Employee employee) {
        database.put(employee.getId(), employee);
        return employee;
    }
    
    /**
     * Get all employees
     * @return Map of all employees
     */
    public Map<Long, Employee> findAll() {
        return new HashMap<>(database);
    }
    
    /**
     * Delete employee by ID
     * @param id Employee ID
     * @return true if deleted, false if not found
     */
    public boolean deleteById(Long id) {
        return database.remove(id) != null;
    }
}
