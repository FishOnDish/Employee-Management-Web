package com.example.EmployeeManagementSpring.model;

import com.example.EmployeeManagementSpring.exception.InvalidEmployeeException;

public class Employee {
    private int id;
    private String employeeName;
    private String employeeEmail;
    private String employeePhone;
    private EmployeeGender employeeGender;
    private Double employeeSalary;
    private EmployeePosition employeePosition;

    public Employee(int id,
                       String employeeName,
                       String employeeEmail,
                       String employeePhone,
                       EmployeeGender employeeGender,
                       EmployeePosition employeePosition,
                       Double employeeSalary
    ) throws InvalidEmployeeException {
        if (id <= 0){
            throw new InvalidEmployeeException.InvalidInputException("ID must be a positive number!");
        }
        this.id = id;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.employeePhone = employeePhone;
        this.employeeGender = employeeGender;
        this.employeePosition = employeePosition;
        this.employeeSalary = employeeSalary;
    }

    //Getter

    public int getId() {
        return id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public String getEmployeePhone() {
        return employeePhone;
    }

    public EmployeeGender getEmployeeGender() {
        return employeeGender;
    }

    public Double getEmployeeSalary() {
        return employeeSalary;
    }

    public EmployeePosition getEmployeePosition() {
        return employeePosition;
    }


    //Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setEmployeeName(String employeeName) throws InvalidEmployeeException{
        if(employeeName == null || employeeName.trim().isEmpty()){
            throw new InvalidEmployeeException.InvalidInputException("Name cannot be empty!");
        }
        this.employeeName = employeeName;
    }

    public void setEmployeeEmail(String employeeEmail) throws InvalidEmployeeException {
        if(employeeEmail == null || employeeEmail.trim().isEmpty()){
            throw new InvalidEmployeeException.InvalidInputException("Email cannot be empty!");
        }
        this.employeeEmail = employeeEmail;
    }

    public void setEmployeePhone(String employeePhone) throws InvalidEmployeeException {
        this.employeePhone = employeePhone;
    }

    public void setEmployeeGender(EmployeeGender employeeGender) {
        this.employeeGender = employeeGender;
    }

    public void setEmployeeSalary(Double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public void setEmployeePosition(EmployeePosition employeePosition) {
        this.employeePosition = employeePosition;
    }

}
