package com.example.EmployeeManagementSpring.repository;

import com.example.EmployeeManagementSpring.exception.InvalidEmployeeException;
import com.example.EmployeeManagementSpring.model.Employee;
import com.example.EmployeeManagementSpring.model.EmployeeGender;
import com.example.EmployeeManagementSpring.model.EmployeePosition;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepository {
    private List<Employee> employees = new ArrayList<>();

    public EmployeeRepository() throws InvalidEmployeeException {
        //Sample data for employees
        employees.add(new Employee(1, "Alice", "Alice123@gmail.com", "0987654321", EmployeeGender.FEMALE, EmployeePosition.MANAGER, 50000.0));
        employees.add(new Employee(2, "Bob", "Bob123@gmail.com", "0987654322", EmployeeGender.MALE, EmployeePosition.FULL_TIME, 30000.0));
        employees.add(new Employee(3, "Ken", "Ken123@gmail.com", "0987654323", EmployeeGender.MALE, EmployeePosition.PART_TIME, 10000.0));
        employees.add(new Employee(3, "Ben", "Ben123@gmail.com", "0987654324", EmployeeGender.OTHER, EmployeePosition.PART_TIME, 10000.0));
    }


    public List<Employee> findAllEmployees() {
        return employees;
    }

    public Optional<Employee> findEmployeeByID(int id) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst();
    }

    public void saveEmployeeInfo(Employee employee){
        employees.add(employee);
    }

    public void deleteById(int id){
        employees.removeIf(employee -> employee.getId() == id);
    }

    public void deleteAllEmployee() {
        employees.clear();
    }
}
