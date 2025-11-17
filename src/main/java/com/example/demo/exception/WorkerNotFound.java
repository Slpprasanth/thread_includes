package com.example.demo.exception;


public class WorkerNotFound extends RuntimeException{
	public WorkerNotFound(String msg) {
		super(msg);
	}

}
