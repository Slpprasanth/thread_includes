package com.example.demo.entity;

import jakarta.validation.constraints.*;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="department_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class Department {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long departmentId;
	
//	@NotBlank(message="department should not be blank")
	@Column(name="department_name")
	private String departmentName;
	
	@OneToMany(mappedBy="department",cascade=CascadeType.ALL)
	@JsonManagedReference
	private List<Worker> workers;
	

}
