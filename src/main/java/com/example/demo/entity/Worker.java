package com.example.demo.entity;

import jakarta.validation.constraints.*;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="worker_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class Worker {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long workerId;
	
	@NotBlank(message="name should not empty")
	@Column(name="worker_name")
	private String workerName;
	
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="worker_details_id")
	@JsonManagedReference
	private WorkerDetails wrokerD;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="department_id")
	@JsonBackReference
	private Department department;
	
	@ManyToMany(cascade=CascadeType.ALL)
	@JoinTable(
		name="worker_project",
		joinColumns=@JoinColumn(name="worker_id"),
		inverseJoinColumns=@JoinColumn(name="project_id")
	)
//	@JsonIgnore
	private Set<Project> projects;
}
