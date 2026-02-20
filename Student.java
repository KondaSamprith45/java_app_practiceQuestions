package com.codegnan.practice;

public class Student {
	private String name;
	private int RollNo;
	private double Marks;
	// String name;
	 //int RollNo;
	 //double Marks;*/
	
	public Student(String name,int RollNo,double Marks) {
		this.name=name;
		this.RollNo=RollNo;
		this.Marks=Marks;
	}

	public String getName() {
		return name;
	}

	public int getRollNo() {
		return RollNo;
	}

	public double getMarks() {
		return Marks;
	}

	 public void setMarks(double Marks) {
		 this.Marks=Marks;
		 
	 }
	 
	 public void Display() {
		 System.out.println("name is "+name);
		 System.out.println("roll no is "+RollNo);
		 System.out.println("Marks are "+Marks);
		 
	 }
	

}
