package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Worker;

public interface WorkerService {
	public List<Worker> getAllWorker();
	public Worker addWorker(Worker worker);
	public Worker updateWorker(Long workerId, Worker worker);
	public void deleteWorker(Long workerId); 

}
