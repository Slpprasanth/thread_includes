package com.example.demo.entity;
import jakarta.validation.constraints.*;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="project_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Project {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long projectId;
	
//	@NotBlank(message="this should not be empty")
	@Column(name="project_name")
	private String projectName;
	
	@ManyToMany(mappedBy="projects", cascade=CascadeType.ALL)
	@JsonIgnore
	private Set<Worker> workers;
}
