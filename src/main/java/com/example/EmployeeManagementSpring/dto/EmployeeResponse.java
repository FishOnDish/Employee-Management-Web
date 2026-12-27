package com.example.EmployeeManagementSpring.dto;

import com.example.EmployeeManagementSpring.model.Employee;
import com.example.EmployeeManagementSpring.model.EmployeeGender;
import com.example.EmployeeManagementSpring.model.EmployeePosition;

public record EmployeeResponse (
        int id,
        String employeeName,
        String employeeEmail,
        String employeePhone,
        EmployeeGender employeeGender
        //Intentional leave out this 2 attributes to perform DTO
//        EmployeePosition employeePosition,
//        Double employeeSalary
){
    public static EmployeeResponse employeeResponse(Employee employee){
        return new EmployeeResponse(
                employee.getId(),
                employee.getEmployeeName(),
                employee.getEmployeeEmail(),
                employee.getEmployeePhone(),
                employee.getEmployeeGender()
//                employee.getEmployeePosition(),
//                employee.getEmployeeSalary()
        );
    }
}
