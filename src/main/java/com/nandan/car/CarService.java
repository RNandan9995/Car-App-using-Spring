package com.nandan.car;

public class CarService {
	
	private IEngine engine;
	
	public CarService(IEngine engine) {
		System.out.println("Param::Constructor");
		this.engine=engine;
	}
	
	public CarService() {
		System.out.println("0-Param::Constructor");
	}
	
	public void setEngine(IEngine engine) {
		this.engine=engine;
	}
	
	
	public void drive() {
		int status = engine.Start();
		if(status == 1) {
			System.out.println("Journey Started...!");
		}
		else {
			System.out.println("Engine failed");
		}
	}

}
