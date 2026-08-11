package com.conditionalstatements;
import java.util.Scanner;
public class IFStatement {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Number");
		int num=sc.nextInt();
		if(num>0) {
			System.out.println("Positive Number");
		}
		if(num<0) {
			System.out.println("Negative Number");
		}
		
		//Login Functionality
		System.out.println("Enter Username");
		String username=sc.next();
		if(username.length()<5) {
			System.out.println("Invalid Username");
		}
		if(username.length()>=5) {
			System.out.println("Valid Username : "+username);
		}
		System.out.println("Enter Password");
		String password=sc.next();
		if(password.length()<8)
		{
			System.out.println("Inavalid Password");
		}
		if(password.length()>=8) {
			System.out.println("Valid Password : "+password);
		}
		if(username.equals("Santoshi")) {
			System.out.println("Login Success...");
		}
		else {
			System.out.println("Login Failed...");
		}
	}
}
