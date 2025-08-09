package com.example.employee_services.service;

import com.example.employee_services.dto.EmployeeDTO;
import com.example.employee_services.dto.ProjectDTO;
import com.example.employee_services.feignService.ProjectInterface;
import com.example.employee_services.model.Employee;
import com.example.employee_services.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;

    @Autowired
    ProjectInterface projectInterface;


    public ResponseEntity<String> addEmployee(Employee employeeData) {
//        whether project id in employee data exists or not
        ProjectDTO projectdto = projectInterface.getProject(employeeData.getAssignedProjectId()).getBody();

        if(projectdto == null)
            return new ResponseEntity<>("Unable to find project", HttpStatus.NOT_FOUND);

        employeeRepo.save(employeeData);

        return new ResponseEntity<>("Employee added successfully",HttpStatus.CREATED);

    }

    public EmployeeDTO getEmployee(Long empId) {

//        get the employee data from employeeService
        Employee employee = employeeRepo.findById(empId).orElse(null);
        if(employee == null) return null;
//         get the project data from microservice
        ProjectDTO projectDTO = projectInterface.getProject(employee.getAssignedProjectId()).getBody();

        EmployeeDTO employeeDTO = new EmployeeDTO();

        employeeDTO.setId(employee.getId());
        employeeDTO.setName(employee.getName());
        employeeDTO.setEmail(employee.getEmail());
        employeeDTO.setLocation(employee.getLocation());

        if(projectDTO != null)
        {
            employeeDTO.setProjectName(projectDTO.getName());
            employeeDTO.setAssignedProjectId(projectDTO.getId());
        }


        return employeeDTO;
    }
}
