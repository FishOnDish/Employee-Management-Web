package com.example.EmployeeManagementSpring.repository;

import com.example.EmployeeManagementSpring.exception.InvalidEmployeeException;
import com.example.EmployeeManagementSpring.model.Employee;
import com.example.EmployeeManagementSpring.model.EmployeeGender;
import com.example.EmployeeManagementSpring.model.EmployeePosition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    @Query("""
            select e from Employee e
            where (lower(e.lastName) like lower(concat('%', :keyword, '%'))
            or lower(e.firstName) like lower(concat('%', :keyword, '%')))
            and (:departmentId is null or e.departmentId = :departmentId)
""")
    Page<Employee> search(
            @Param("keyword") String keyword,
            @Param("departmentId") Integer departmentId,
            Pageable pageable
    );
}
