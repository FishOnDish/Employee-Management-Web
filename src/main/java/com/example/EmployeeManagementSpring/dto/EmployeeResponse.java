package com.example.EmployeeManagementSpring.dto;

import com.example.EmployeeManagementSpring.model.Employee;
import com.example.EmployeeManagementSpring.model.EmployeeGender;
import com.example.EmployeeManagementSpring.model.EmployeePosition;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

//@Entity
//@Table(name = "employees")
public record EmployeeResponse (
        Integer id,
        String firstName,
        String lastName,
        String employeeEmail,
        String employeePhone,
        LocalDate employeeHireDate,
        String jobId,
        //BigDecimal employeeSalary,
        //BigDecimal commissionPct,
        Integer managerId,
        Integer departmentId

        //Intentional leave out this attribute to perform DTO
){
    public static EmployeeResponse employeeResponse(Employee employee){
        return new EmployeeResponse(
                employee.getId(),
                employee.getEmployeeFirstName(),
                employee.getEmployeeLastName(),
                employee.getEmployeeEmail(),
                employee.getEmployeePhone(),
                employee.getEmployeeHireDate(),
                employee.getEmployeeJobId(),
                //employee.getEmployeeSalary(),
                //employee.getEmployeeCommissionPct(),
                employee.getEmployeeManagerId(),
                employee.getEmployeeDepartmentId()
        );
    }
}
