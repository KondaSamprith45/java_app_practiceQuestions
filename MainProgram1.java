package com.codegnan.practice;

public class MainProgram1 {
	public static void main(String[] args) {
	Student S1=new Student("sam",101,85.5);
   	Student S2=new Student("sa",102,85.7);
	Student S3=new Student("am",103,85.8);
		//Student S1= new Student("sam",101,85.5);
		//Student S2= new Student();
		//Student S3= new Student();
		
		S1.Display();
		System.out.println();
		S2.Display();
		System.out.println();
		S3.Display();
		
		//S2.setMarks(99.3);
	//	System.out.println("updated marks "+S2.getMarks());
		
	}

}
