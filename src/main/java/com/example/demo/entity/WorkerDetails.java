package com.example.demo.entity;
import jakarta.validation.constraints.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="worker_details")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class WorkerDetails {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long workerDetailsId;
	
//	@NotBlank(message="this should bu mandate")
	@Column(name="worker_details")
	private String workerData;
	
	@OneToOne(mappedBy="wrokerD",cascade=CascadeType.ALL)
	@JsonBackReference
	private Worker work;

}
