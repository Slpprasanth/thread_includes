package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Department;

public interface DepartmentService {
	
	public List<Department> getAllDepartments();
	public Department addDepartment(Department dep);
	public Department updateDepartment(Long depId, Department department);
	public void deleteDepartment(Long depId);

}
