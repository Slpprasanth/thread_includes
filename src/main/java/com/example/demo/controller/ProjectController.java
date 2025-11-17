package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Project;
import com.example.demo.service.ProjectService;

@RestController
@RequestMapping("/api/project")
public class ProjectController {
	
	@Autowired
	private ProjectService project;
	
	@GetMapping
	public List<Project> getproject(){
		return project.getAllProjects();
	}
	
	@PostMapping
	public Project addingProject(@RequestBody Project projec) {
		return project.addProject(projec);
	}
	
	@PutMapping("/update/{id}")
	public Project updateP(@PathVariable Long id,@RequestBody Project pro) {
		return project.updateProject(id, pro);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteP(@PathVariable Long id) {
		project.deleteProject(id);
	}

}
