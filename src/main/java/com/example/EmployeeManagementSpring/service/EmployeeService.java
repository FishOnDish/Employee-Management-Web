package com.example.EmployeeManagementSpring.service;

import com.example.EmployeeManagementSpring.dto.EmployeeRequest;
import com.example.EmployeeManagementSpring.exception.InvalidEmployeeException;
import com.example.EmployeeManagementSpring.model.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> findAllEmployees();
    Employee findEmployeeByID(int id) throws InvalidEmployeeException;
    Employee createEmployee(EmployeeRequest request) throws InvalidEmployeeException;
    Employee updateEmployee(int id, EmployeeRequest request) throws InvalidEmployeeException;
    void deleteEmployee(int id) throws InvalidEmployeeException;

    void deleteAllEmployee();
}
