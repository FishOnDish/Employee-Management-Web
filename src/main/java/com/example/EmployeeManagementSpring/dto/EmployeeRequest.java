package com.example.EmployeeManagementSpring.dto;

import com.example.EmployeeManagementSpring.model.EmployeeGender;
import com.example.EmployeeManagementSpring.model.EmployeePosition;
import jakarta.validation.constraints.*;

public record EmployeeRequest(
        @Positive(message = "ID must be a positive number")
        int id,
        @NotBlank(message = "Name cannot be empty")
        @Size(max = 50, message = "Name cannot exceed 50 characters")
        @Pattern(regexp = "[\\p{L}\\p{M} ]*", message = "Name can only contain letters and spaces")
        String employeeName,
        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Email format is invalid, e.g. name@gmail.com")
        //This will also allow part like @gmailcom because there exist a domain without a dot(.)
//        @Pattern(regexp = "^$|.+@.+\\.[A-Za-z]{2,}",
//                message = "Email domain must include an ending such as .com")
        String employeeEmail,
        @NotBlank(message = "Phone number cannot be empty")
        @Pattern(regexp = "0\\d{9}", message = "Phone must be 10 digits and start with 0")
        String employeePhone,
        @NotNull(message = "Gender is required (FEMALE, MALE, OTHER)")
        EmployeeGender employeeGender,
        @NotNull(message = "Position is required (FULL_TIME, PART_TIME, MANAGER)")
        EmployeePosition employeePosition,
        @NotNull(message = "Salary is required")
        @Positive(message = "Salary must be greater than 0")
//        @Max(value = 1_000_000_000, message = "Salary is too large")
        Double employeeSalary
) {}
