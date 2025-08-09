package com.example.project_services.controller;

import com.example.project_services.model.Project;
import com.example.project_services.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class ProjectController {

    @Autowired
    ProjectService projectService;

    @PostMapping("/project")
    public ResponseEntity<String> addProject(@RequestBody Project project)
    {
        projectService.addProject(project);
        return new ResponseEntity<>("Project Added Successfully", HttpStatus.CREATED);

    }

    @GetMapping("/project/{id}")
    public ResponseEntity<Project> getProject(@PathVariable Long id)
    {
        Project project = projectService.getProject(id);
        if(project == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(project,HttpStatus.ACCEPTED);
    }

}
