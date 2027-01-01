package com.example.EmployeeManagementSpring.dto;

import com.example.EmployeeManagementSpring.model.EmployeeGender;
import com.example.EmployeeManagementSpring.model.EmployeePosition;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @Size(max = 20) String employeeFirstName,
        @NotBlank @Size(max = 25) String employeeLastName,
        @NotBlank @Size(max = 25) String employeeEmail, //not use @email because email column contain non-email format
        @Size @Pattern(regexp = "[0-9+.]*", message = "Invalid phone number") String employeePhone,
        @NotNull (message = "Hire date is required") @PastOrPresent LocalDate employeeHireDate,
        @NotBlank @Size(max = 10) String employeeJobId,
        @NotNull @Positive @Digits(integer = 6, fraction = 2) BigDecimal employeeSalary,
        @DecimalMin("0.00") @Digits(integer = 6, fraction = 2) BigDecimal employeeCommissionPct,
        @Positive Integer employeeManagerId,
        @Positive Integer employeeDepartmentId
) {}
