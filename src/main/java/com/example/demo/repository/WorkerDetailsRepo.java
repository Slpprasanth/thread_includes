package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.WorkerDetails;

public interface WorkerDetailsRepo extends JpaRepository<WorkerDetails, Long>{

}
