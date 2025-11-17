package com.example.demo.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Project;
import com.example.demo.repository.ProjectRepo;
import com.example.demo.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService{
	
	@Autowired
	private ProjectRepo projectRepo;

	@Override
	public List<Project> getAllProjects() {
		// TODO Auto-generated method stub
		return projectRepo.findAll();
	}

	@Override
	public Project addProject(Project project) {
		// TODO Auto-generated method stub
		return projectRepo.save(project);
	}

	@Override
	public Project updateProject(Long projectId, Project project) {
		// TODO Auto-generated method stub
		return projectRepo.findById(projectId).map(existing->{
				existing.setProjectName(project.getProjectName());
				return projectRepo.save(existing);
				
		}).orElseThrow(()->new RuntimeException("Project is not Identified"));
	}

	@Override
	public void deleteProject(Long projectId) {
		// TODO Auto-generated method stub
		projectRepo.findById(projectId)
			.orElseThrow(()->new RuntimeException("Project is not Identified"));
		projectRepo.deleteById(projectId);
	}

}
