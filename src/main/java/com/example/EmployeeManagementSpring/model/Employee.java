package com.example.EmployeeManagementSpring.model;

import com.example.EmployeeManagementSpring.exception.InvalidEmployeeException;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@DynamicUpdate
@Table(name = "EMPLOYEES")
public class Employee {
    @Id
    @Column(name = "EMPLOYEE_ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "javaEmployeeSequence")
    @SequenceGenerator(name = "javaEmployeeSequence", sequenceName = "EMPLOYEES_SEQ", allocationSize = 1)
    private Integer id; //Integer for a JPA entity's generated ID
    // Because before an employee is saved, hibernate may use null to represent ID that has not been generated

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "EMAIL")
    private String employeeEmail;

    @Column(name = "PHONE_NUMBER")
    private String employeePhone;

    @Column(name = "HIRE_DATE")
    private LocalDate employeeHireDate;

    @Column(name = "JOB_ID")
    private String jobId;

    @Column(name = "SALARY")
    private BigDecimal employeeSalary;

    @Column(name = "COMMISSION_PCT")
    private BigDecimal commissionPct;

    @Column(name = "MANAGER_ID")
    private Integer managerId;

    @Column(name = "DEPARTMENT_ID")
    private Integer departmentId;

//    public Employee(
//            Integer id,
//            String firstName,
//            String lastName,
//            String employeeEmail,
//            String employeePhone,
//            LocalDate employeeHireDate,
//            String jobId,
//            BigDecimal employeeSalary,
//            BigDecimal commissionPct,
//            Integer managerId,
//            Integer departmentId
//    ) {
//        this.id = id;
//        this.firstName = firstName;
//        this.lastName = lastName;
//        this.employeeEmail = employeeEmail;
//        this.employeePhone = employeePhone;
//        this.employeeHireDate = employeeHireDate;
//        this.jobId = jobId;
//        this.employeeSalary = employeeSalary;
//        this.commissionPct = commissionPct;
//        this.managerId = managerId;
//        this.departmentId = departmentId;
//    }


//Getter

    public Integer getId() {
        return id;
    }

    public String getEmployeeFirstName() {
        return firstName;
    }

    public String getEmployeeLastName() {
        return lastName;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public String getEmployeePhone() {
        return employeePhone;
    }

    public LocalDate getEmployeeHireDate() {
        return employeeHireDate;
    }

    public String getEmployeeJobId() {
        return jobId;
    }

    public BigDecimal getEmployeeSalary() {
        return employeeSalary;
    }

    public BigDecimal getEmployeeCommissionPct() {
        return commissionPct;
    }

    public Integer getEmployeeManagerId() {
        return managerId;
    }

    public Integer getEmployeeDepartmentId() {
        return departmentId;
    }

//Setter
    //ID doesn't need setter

    public void setEmployeeFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setEmployeeLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmployeeEmail(String employeeEmail) {
        this.employeeEmail = employeeEmail;
    }

    public void setEmployeePhone(String employeePhone) {
        this.employeePhone = employeePhone;
    }

    public void setEmployeeHireDate(LocalDate employeeHireDate) {
        this.employeeHireDate = employeeHireDate;
    }

    public void setEmployeeJobId(String jobId) {
        this.jobId = jobId;
    }

    public void setEmployeeSalary(BigDecimal employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public void setEmployeeCommissionPct(BigDecimal commissionPct) {
        this.commissionPct = commissionPct;
    }

    public void setEmployeeManagerId(Integer managerId) {
        this.managerId = managerId;
    }

    public void setEmployeeDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }
}
