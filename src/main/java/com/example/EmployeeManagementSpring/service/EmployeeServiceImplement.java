package com.example.EmployeeManagementSpring.service;

import com.example.EmployeeManagementSpring.dto.EmployeeRequest;
import com.example.EmployeeManagementSpring.exception.InvalidEmployeeException;
import com.example.EmployeeManagementSpring.model.Employee;
import com.example.EmployeeManagementSpring.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImplement implements EmployeeService{
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImplement(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    private Employee toEmployee(int id, EmployeeRequest request) throws InvalidEmployeeException{
        return new Employee(
                id,
                request.employeeName(),
                request.employeeEmail(),
                request.employeePhone(),
                request.employeeGender(),
                request.employeePosition(),
                request.employeeSalary()
        );
    }

    @Override
    public List<Employee> findAllEmployees() {
        return employeeRepository.findAllEmployees();
    }

    @Override
    public Employee findEmployeeByID(int id) throws InvalidEmployeeException{
        return employeeRepository.findEmployeeByID(id)
                .orElseThrow(()->new InvalidEmployeeException.EmployeeNotFound(id));
    }

    @Override
    public Employee createEmployee(EmployeeRequest request) throws InvalidEmployeeException {
        if(employeeRepository.findEmployeeByID(request.id()).isPresent()){
            throw  new InvalidEmployeeException.DuplicateEmployeeException(request.id());
        }
        Employee employee = toEmployee(request.id(), request);
        employeeRepository.saveEmployeeInfo(employee);
        return employee;
    }

    @Override
    public Employee updateEmployee(int id, EmployeeRequest request) throws InvalidEmployeeException{
        findEmployeeByID(id); // 404 if missing
        Employee updateEmployee = toEmployee(id, request);
        employeeRepository.deleteById(id);
        employeeRepository.saveEmployeeInfo(updateEmployee);
        return updateEmployee;
    }

    @Override
    public void deleteEmployee(int id) throws InvalidEmployeeException {
        findEmployeeByID(id);
        employeeRepository.deleteById(id);
    }

    @Override
    public void deleteAllEmployee() {
        employeeRepository.deleteAllEmployee();
    }
}
