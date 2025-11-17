package com.example.demo.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Worker;
import com.example.demo.repository.WorkerRepo;
import com.example.demo.service.WorkerService;

@Service
public class WorkerServiceImpl implements WorkerService{
	
	@Autowired
	private WorkerRepo workerRepo;

	@Override
	public List<Worker> getAllWorker() {
		// TODO Auto-generated method stub
		return workerRepo.findAll();
	}

	@Override
	public Worker addWorker(Worker worker) {
		// TODO Auto-generated method stub
		return workerRepo.save(worker);
	}

	@Override
	public Worker updateWorker(Long workerId, Worker worker) {
		// TODO Auto-generated method stub
		return workerRepo.findById(workerId).map(existing->{
			existing.setWorkerName(existing.getWorkerName());
			return workerRepo.save(existing);
		}).orElseThrow(()->new RuntimeException("worker not matched"));
	}

	@Override
	public void deleteWorker(Long workerId) {
		// TODO Auto-generated method stub
		workerRepo.findById(workerId).orElseThrow(()->new RuntimeException("worker not matched"));
		workerRepo.deleteById(workerId);
		
	}

}
