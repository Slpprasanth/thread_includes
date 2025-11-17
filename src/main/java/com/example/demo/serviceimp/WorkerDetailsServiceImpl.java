package com.example.demo.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.WorkerDetails;
import com.example.demo.repository.WorkerDetailsRepo;
import com.example.demo.service.WorkerDetailsService;

@Service
public class WorkerDetailsServiceImpl implements WorkerDetailsService{
	
	@Autowired
	private WorkerDetailsRepo wDetRepo;

	@Override
	public List<WorkerDetails> getAllWorkerDetails() {
		// TODO Auto-generated method stub
		return wDetRepo.findAll();
	}

	@Override
	public WorkerDetails addWorkerDetails(WorkerDetails workerDetails) {
		// TODO Auto-generated method stub
		return wDetRepo.save(workerDetails);
	}

	@Override
	public WorkerDetails updateWorkerDetails(Long workerDetailsId, WorkerDetails workerDetails) {
		// TODO Auto-generated method stub
		return wDetRepo.findById(workerDetailsId).map(existing->{
			existing.setWorkerData(workerDetails.getWorkerData());
			return wDetRepo.save(existing);
		
		}).orElseThrow(()->new RuntimeException("Details nt matched"));
	}

	@Override
	public void deleteWorkerDetails(Long workerDetailsId) {
		// TODO Auto-generated method stub
		
		wDetRepo.findById(workerDetailsId).orElseThrow(()->new RuntimeException("Details nt matched"));
		
		wDetRepo.deleteById(workerDetailsId);
	}

}
