package com.nandan.car;

public class DeiselEngine implements IEngine {
	
	@Override
	public int Start() {
		System.out.println("Car Started from Deisel Engine...!");
		return 1;
	}

}
