package com.codegnan.practice;

public class CAR {
	String name;
	String model;
	int carNo;
	
	public CAR(String name,String model,int carNo) {
		this.name=name;
		this.model=model;
		this.carNo=carNo;
		
	}
	
	public void Display() {
		System.out.println("name "+name);
		System.out.println("model "+model);
		System.out.println("carNo "+carNo);
		
	}

}
