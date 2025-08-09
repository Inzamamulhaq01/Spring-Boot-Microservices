package com.example.employee_services.feignService;

import com.example.employee_services.dto.EmployeeDTO;
import com.example.employee_services.dto.ProjectDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "project-services")
public interface ProjectInterface {


    @PostMapping("/project")
    public ResponseEntity<String> addProject(@RequestBody ProjectDTO project);


    @GetMapping("/project/{id}")
    public ResponseEntity<ProjectDTO> getProject(@PathVariable Long id);

}
