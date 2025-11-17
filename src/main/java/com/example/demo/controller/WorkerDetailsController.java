package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.WorkerDetails;
import com.example.demo.service.WorkerDetailsService;

@RestController
@RequestMapping("/api/worker_details")
public class WorkerDetailsController {
	
	@Autowired
	private WorkerDetailsService wdService;
	
	@GetMapping
	public List<WorkerDetails> getWD(){
		return wdService.getAllWorkerDetails();
	}
	
	@PostMapping
	public WorkerDetails addWD(@RequestBody WorkerDetails workD) {
		return wdService.addWorkerDetails(workD);
	}
	
	@PutMapping("/update/{id}")
	public WorkerDetails updateWD(@PathVariable Long id,@RequestBody WorkerDetails workD) {
		return wdService.updateWorkerDetails(id, workD);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteWD(@PathVariable Long id) {
		wdService.deleteWorkerDetails(id);
	}

}
