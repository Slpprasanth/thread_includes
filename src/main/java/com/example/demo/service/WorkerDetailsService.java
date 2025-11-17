package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.WorkerDetails;

public interface WorkerDetailsService {
	public List<WorkerDetails> getAllWorkerDetails();
	public WorkerDetails addWorkerDetails(WorkerDetails workerDetails);
	public WorkerDetails updateWorkerDetails(Long workerDetailsId,WorkerDetails workerDetails);
	public void deleteWorkerDetails(Long workerDetailsId);

}
