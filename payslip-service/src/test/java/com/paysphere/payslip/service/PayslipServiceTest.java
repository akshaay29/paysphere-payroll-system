package com.paysphere.payslip.service;

import com.paysphere.payslip.client.AttendanceServiceClient;
import com.paysphere.payslip.client.EmployeeServiceClient;
import com.paysphere.payslip.model.AttendanceDTO;
import com.paysphere.payslip.model.EmployeeDTO;
import com.paysphere.payslip.model.Payslip;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for PayslipService using JUnit 5 and Mockito
 * Tests the orchestration logic for payslip generation
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PayslipService Unit Tests")
class PayslipServiceTest {
    
    @Mock
    private EmployeeServiceClient employeeServiceClient;
    
    @Mock
    private AttendanceServiceClient attendanceServiceClient;
    
    @InjectMocks
    private PayslipService payslipService;
    
    private EmployeeDTO mockEmployee;
    private AttendanceDTO mockAttendance;
    
    @BeforeEach
    void setUp() {
        // Initialize mock employee with baseSalary 30000 and name "Akshay"
        mockEmployee = new EmployeeDTO();
        mockEmployee.setId(1L);
        mockEmployee.setName("Akshay");
        mockEmployee.setEmail("akshay@example.com");
        mockEmployee.setDepartment("Engineering");
        mockEmployee.setBaseSalary(30000.0);
        
        // Initialize mock attendance with 20 days attended for May
        mockAttendance = new AttendanceDTO();
        mockAttendance.setEmployeeId("EMP001");
        mockAttendance.setMonth("May");
        mockAttendance.setDaysAttended(20);
    }
    
    @Test
    @DisplayName("Should generate payslip with correct calculated salary")
    void testGeneratePayslipSuccessfully() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        
        // Mock the Employee Service client to return mock employee
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        
        // Mock the Attendance Service client to return mock attendance
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenReturn(mockAttendance);
        
        // Act
        Payslip payslip = payslipService.generatePayslip(employeeId, month);
        
        // Assert - Check payslip contains correct values
        assertNotNull(payslip, "Payslip should not be null");
        assertEquals("Akshay", payslip.getEmployeeName(), "Employee name should be Akshay");
        assertEquals(20, payslip.getDaysAttended(), "Days attended should be 20");
        assertEquals(20000.0, payslip.getCalculatedSalary(), 
                "Calculated salary should be exactly 20000.0 ((30000 / 30) * 20)");
        assertEquals("EMP001", payslip.getEmployeeId(), "Employee ID should match");
        assertEquals("May", payslip.getMonth(), "Month should be May");
        assertEquals(30000.0, payslip.getBaseSalary(), "Base salary should be 30000");
    }
    
    @Test
    @DisplayName("Should call Employee client exactly once with correct parameters")
    void testEmployeeClientCalledOnceWithCorrectParameters() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenReturn(mockAttendance);
        
        // Act
        payslipService.generatePayslip(employeeId, month);
        
        // Assert - Verify Employee client was called exactly once with correct parameter
        verify(employeeServiceClient, times(1)).getEmployeeById(employeeId);
        verifyNoMoreInteractions(employeeServiceClient);
    }
    
    @Test
    @DisplayName("Should call Attendance client exactly once with correct parameters")
    void testAttendanceClientCalledOnceWithCorrectParameters() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenReturn(mockAttendance);
        
        // Act
        payslipService.generatePayslip(employeeId, month);
        
        // Assert - Verify Attendance client was called exactly once with correct parameters
        verify(attendanceServiceClient, times(1))
                .getAttendanceByEmployeeIdAndMonth(employeeId, month);
        verifyNoMoreInteractions(attendanceServiceClient);
    }
    
    @Test
    @DisplayName("Should verify both clients were called exactly once each")
    void testBothClientsCalledExactlyOnce() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenReturn(mockAttendance);
        
        // Act
        payslipService.generatePayslip(employeeId, month);
        
        // Assert - Verify both clients called exactly once
        verify(employeeServiceClient, times(1)).getEmployeeById(employeeId);
        verify(attendanceServiceClient, times(1))
                .getAttendanceByEmployeeIdAndMonth(employeeId, month);
    }
    
    @Test
    @DisplayName("Should calculate salary correctly with formula (baseSalary / 30) * daysAttended")
    void testSalaryCalculationFormula() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        double baseSalary = 30000.0;
        int daysAttended = 20;
        double expectedSalary = (baseSalary / 30.0) * daysAttended;  // 1000 * 20 = 20000
        
        mockEmployee.setBaseSalary(baseSalary);
        mockAttendance.setDaysAttended(daysAttended);
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenReturn(mockAttendance);
        
        // Act
        Payslip payslip = payslipService.generatePayslip(employeeId, month);
        
        // Assert
        assertEquals(expectedSalary, payslip.getCalculatedSalary(), 0.01,
                "Calculated salary should match the formula: (baseSalary / 30) * daysAttended");
    }
    
    @Test
    @DisplayName("Should handle decimal salary calculations correctly")
    void testSalaryCalculationWithDecimals() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        double baseSalary = 35000.0;
        int daysAttended = 23;
        // (35000 / 30) * 23 = 1166.666... * 23 = 26833.33
        double expectedSalary = 26833.33;
        
        mockEmployee.setBaseSalary(baseSalary);
        mockAttendance.setDaysAttended(daysAttended);
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenReturn(mockAttendance);
        
        // Act
        Payslip payslip = payslipService.generatePayslip(employeeId, month);
        
        // Assert
        assertEquals(expectedSalary, payslip.getCalculatedSalary(), 0.01,
                "Calculated salary should be rounded to 2 decimal places");
    }
    
    @Test
    @DisplayName("Should throw exception when employee is not found")
    void testGeneratePayslipThrowsExceptionWhenEmployeeNotFound() {
        // Arrange
        String employeeId = "EMP999";
        String month = "May";
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenThrow(new RuntimeException("Employee not found"));
        
        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            payslipService.generatePayslip(employeeId, month);
        }, "Should throw exception when employee is not found");
        
        // Verify that Employee client was called
        verify(employeeServiceClient, times(1)).getEmployeeById(employeeId);
        // Verify that Attendance client was NOT called (since employee fetch failed first)
        verify(attendanceServiceClient, never()).getAttendanceByEmployeeIdAndMonth(anyString(), anyString());
    }
    
    @Test
    @DisplayName("Should throw exception when attendance record is not found")
    void testGeneratePayslipThrowsExceptionWhenAttendanceNotFound() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenThrow(new RuntimeException("Attendance record not found"));
        
        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            payslipService.generatePayslip(employeeId, month);
        }, "Should throw exception when attendance record is not found");
        
        // Verify both clients were called
        verify(employeeServiceClient, times(1)).getEmployeeById(employeeId);
        verify(attendanceServiceClient, times(1))
                .getAttendanceByEmployeeIdAndMonth(employeeId, month);
    }
    
    @Test
    @DisplayName("Should return payslip with all required fields populated")
    void testPayslipHasAllRequiredFields() {
        // Arrange
        String employeeId = "EMP001";
        String month = "May";
        
        when(employeeServiceClient.getEmployeeById(employeeId))
                .thenReturn(mockEmployee);
        when(attendanceServiceClient.getAttendanceByEmployeeIdAndMonth(employeeId, month))
                .thenReturn(mockAttendance);
        
        // Act
        Payslip payslip = payslipService.generatePayslip(employeeId, month);
        
        // Assert - All fields should be populated
        assertNotNull(payslip.getEmployeeId(), "Employee ID should not be null");
        assertNotNull(payslip.getEmployeeName(), "Employee name should not be null");
        assertNotNull(payslip.getBaseSalary(), "Base salary should not be null");
        assertNotNull(payslip.getMonth(), "Month should not be null");
        assertNotNull(payslip.getDaysAttended(), "Days attended should not be null");
        assertNotNull(payslip.getCalculatedSalary(), "Calculated salary should not be null");
    }

    @Test
    @DisplayName("Should save manual payslip and return it for matching employee and month")
    void testSaveManualPayslipReturnsSavedRecord() {
        // Arrange
        Payslip manualPayslip = new Payslip("7", "New Employee", 45000.0, "July", 15, null);

        // Act
        Payslip savedPayslip = payslipService.saveManualPayslip(manualPayslip);
        Payslip fetchedPayslip = payslipService.generatePayslip("7", "July");

        // Assert
        assertEquals(savedPayslip, fetchedPayslip, "Generated lookup should return the saved manual payslip");
        assertEquals(22500.0, fetchedPayslip.getCalculatedSalary(), 0.01,
                "Manual payslip salary should be calculated when omitted");
        verifyNoInteractions(employeeServiceClient, attendanceServiceClient);
    }
}
