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

import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {
	
	@Autowired
	private DepartmentService depService;
	
	@GetMapping
	public List<Department> getDep(){
		return depService.getAllDepartments();
	}
	
	@PostMapping
	public Department addDep(@RequestBody Department dep) {
		return depService.addDepartment(dep);
	}
	
	@PutMapping("/update/{id}")
	public Department update(@PathVariable Long id,@RequestBody Department dep) {
		return depService.updateDepartment(id, dep);
	}
	
	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable Long id) {
		depService.deleteDepartment(id);
	}

}
