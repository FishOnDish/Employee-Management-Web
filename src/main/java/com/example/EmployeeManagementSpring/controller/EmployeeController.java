package com.example.EmployeeManagementSpring.controller;

import com.example.EmployeeManagementSpring.dto.EmployeeRequest;
import com.example.EmployeeManagementSpring.dto.EmployeeResponse;
import com.example.EmployeeManagementSpring.dto.PageResponse;
import com.example.EmployeeManagementSpring.exception.InvalidEmployeeException;
import com.example.EmployeeManagementSpring.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping("/")
    public String home(){
        return "Welcome to the Employee management API!";
    }

    @GetMapping("/findbyid/{id}")
    public EmployeeResponse findEmployeeById(@PathVariable int id) throws InvalidEmployeeException {
        return EmployeeResponse.employeeResponse(employeeService.findEmployeeByID(id));
    }

    @GetMapping({"/findall", "/search"})
    public PageResponse<EmployeeResponse> search(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(required = false) Integer departmentId,
            @PageableDefault(size = 10, sort = "id") Pageable pageable
            ){
        return PageResponse.of(
                employeeService.search(keyword, departmentId, pageable).map(EmployeeResponse::employeeResponse)
        );
    }

    @PostMapping("/create")
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(EmployeeResponse.employeeResponse(employeeService.createEmployee(request)));
    }

    @PutMapping("/update/{id}")
    public EmployeeResponse update(@PathVariable int id,
                                   @Valid @RequestBody EmployeeRequest request ) throws InvalidEmployeeException{
        return EmployeeResponse.employeeResponse(employeeService.updateEmployee(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws InvalidEmployeeException{
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

//    @DeleteMapping("/delete")
//    public String deleteAllEmployees(){
//        employeeService.deleteAllEmployee();
//        return "All employee have been deleted!";
//    }
}
