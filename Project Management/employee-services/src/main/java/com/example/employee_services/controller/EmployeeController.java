package com.example.employee_services.controller;

import com.example.employee_services.dto.EmployeeDTO;
import com.example.employee_services.model.Employee;
import com.example.employee_services.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;

    @PostMapping("/employee")
    public ResponseEntity<String> addEmployee(@RequestBody Employee employeeObj)
    {
        employeeService.addEmployee(employeeObj);
        return new ResponseEntity<>("Employee Added Successfully", HttpStatus.CREATED);
    }
    @GetMapping("/employee/{id}")
    public ResponseEntity<?> getEmployee(@PathVariable Long id)
    {
        EmployeeDTO assign_employee = employeeService.getEmployee(id);
        if(assign_employee == null)
            return new ResponseEntity<>("Employee Not Found",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(assign_employee,HttpStatus.ACCEPTED);
    }

}




























