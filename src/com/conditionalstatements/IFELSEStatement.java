package com.conditionalstatements;
import java.util.Scanner;
public class IFELSEStatement {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Number");
		int num=sc.nextInt();
		if(num%2==0) {
			System.out.println("Even Number");
		}
		else {
			System.out.println("ODD Number");
		}
		
		System.out.println("Enter Username");
		String username=sc.next();
		System.out.println("Enter Password");
		String password=sc.next();
		if(username.equals("Santoshi") && password.equals("7999")) {
			System.out.println("Login Success...");
		}
		else{
			System.out .println("Login Failed");
		}
		
		double balance=45000.00;
		System.out.println("ENter Withdrawal Amount");
		double amount=sc.nextDouble();
		if(amount<=balance) {
			balance -= amount;
			System.out.println("Withdrawal Successful...");
			System.out.println("Remaining Balance After Withdrawal : "+balance);
		}
		else {
			System.out.println("Insufficent Fund");
		}
		
	}
}
