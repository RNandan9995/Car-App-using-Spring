package com.nandan.car;

public class PetrolEngine implements IEngine{
	
	@Override
	public int Start() {
		System.out.println("Class Started from Petrol Engine...!");
		return 1;
	}

}
