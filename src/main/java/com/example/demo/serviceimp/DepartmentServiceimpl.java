package com.example.demo.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepo;
import com.example.demo.service.DepartmentService;

@Service
public class DepartmentServiceimpl implements DepartmentService{
	
	@Autowired
	private DepartmentRepo depRepo;

	@Override
	public List<Department> getAllDepartments() {
		// TODO Auto-generated method stub
		return depRepo.findAll();
	}

	@Override
	public Department addDepartment(Department dep) {
		// TODO Auto-generated method stub
		return depRepo.save(dep);
	}

	@Override
	public Department updateDepartment(Long depId, Department department) {
		// TODO Auto-generated method stub
		return depRepo.findById(depId).map(existing->{
			existing.setDepartmentName(department.getDepartmentName());
			return depRepo.save(existing);
		}).orElseThrow(()->new RuntimeException("Department not found with Id: "+depId));
	}

	@Override
	public void deleteDepartment(Long depId) {
		// TODO Auto-generated method stub
		depRepo.findById(depId)
			.orElseThrow(()->new RuntimeException("Department not found with Id: "+depId));
		depRepo.deleteById(depId);
		
	}

}
