
package com.codegnan.practice;

public class MainProgram3 {
	public static void main(String[] args) {
		Bank acc1=new Bank("sam","saving",1221,2000.33);
		
		/*acc1.display();
		acc1.Deposit(5000);
		acc1.display();
		acc1.withdraw(2000);
		acc1.display();*/
		
		acc1.display();
		acc1.Deposit(2000);
		acc1.display();
		acc1.withdraw(300);
		acc1.display();
		
		System.out.println("account balance is "+acc1.getBalance());
		
		
	}

}
