package com.example.project_services.service;

import com.example.project_services.model.Project;
import com.example.project_services.repo.ProjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProjectService {
    @Autowired
    ProjectRepo projectRepo;

    public void addProject(Project project)
    {
        projectRepo.save(project);
    }

    public Project getProject(Long id)
    {
        return projectRepo.findById(id).orElse(null);
    }





}













