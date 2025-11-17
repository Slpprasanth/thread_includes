package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Project;

public interface ProjectService {
	public List<Project> getAllProjects();
	public Project addProject(Project project);
	public Project updateProject(Long projectId, Project project);
	public void deleteProject(Long projectId);
}
