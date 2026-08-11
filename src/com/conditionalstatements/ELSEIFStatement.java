package com.conditionalstatements;
import java.util.Scanner;
public class ELSEIFStatement {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		double bankBalance=45000.00;
		
		System.out.println("==========Banking Application==========");
		
		int dbPin=79999;
		
		System.out.println("Enter your Pin");
		int pin=sc.nextInt();
		
		if(dbPin==pin) {
		
		System.out.println("1.Check balance");
		System.out.println("2.Deposit");
		System.out.println("3.withdraw");
		System.out.println("4.Exit");
		
		System.out.println("Enter Your Choice  (1-4)");
		int choice=sc.nextInt();
		
		
		if(choice==1) {
			System.out. println("Your Current Balance is : "+bankBalance);
		}
			
		else if(choice==2) {
			
			System.out.println("Enter Amount to deposit");
			double amount=sc.nextDouble();
			
			if(amount>0) {
			bankBalance += amount;
			System.out.println("Bank Blance After deposit Amount : "+bankBalance);
			
		}
		else {
			System.out.println("Invalid Amountt");
		}
		}
		
		
		
		else if(choice==3) {
			System.out.println("Enter Amount to Withdraw");
			double amount=sc.nextDouble();
			if(amount>0) {
				
			if(amount<=bankBalance) {
				bankBalance -= amount;
				System.out.println("Withdarwal Success...");
				System.out.println("Remaining Amount After Withdrawal : "+bankBalance);
			}
			else {
				System.out.println("Insufficient Balance...");
				
			}
			}
			else {
				System.out.println("Inavalid Amount...");
			}
		}
		
		if(choice==4) {
			System.out.println("Thank You for Using Application");
		}
		}
		else {
			System.out.println("Incorrect Pin");
		}
		
	

		
		/*System.out.println("==========Shopping Application==========");
		System.out.println("1.Laptop - 30000Rs");
		System.out.println("2.Iphone - 120000Rs");
		System.out.println("3.Tshirt - 1800Rs");
		System.out.println("4.TV     - 12000Rs");
		System.out.println("Enter Your Choice to Buy Any Product (1-4)");
		int choice=sc.nextInt();
		
		String product="";
		double price=0;
		double discount=0;
		double finalPrice=0;
		int qty=0;
		double totalPrice=0;
		
		if(choice==1) {
			System.out.println("You Selected Laptop....💻");
			product="Laptop";
			price=30000.00;
			System.out.println("How many quantity you want");
			qty=sc.nextInt();
			totalPrice=price*qty;
			if(totalPrice>50000) {
				System.out.println("Eligible for 5% Discount");
				discount=5;
				double x=totalPrice*0.05;
				finalPrice=totalPrice-x;
			}
			else {
				System.out.println("No Discount");
				discount=0;
				finalPrice=50000;
			}
		}
		
		if(choice==2) {
			System.out.println("You Selected Iphone....📱");
			product="Iphone";
			price=120000.00;
			System.out.println("How many quantity you want");
			qty=sc.nextInt();
			totalPrice=price*qty;
			if(totalPrice>100000) {
				System.out.println("Eligible for 5% Discount");
				discount=5;
				double x=totalPrice*0.05;
				finalPrice=totalPrice-x;
			}
			else {
				System.out.println("No Discount");
				discount=0;
				finalPrice=50000;
			}
		}
		else {
			System.out.println("Wrong choice");
			return;
		}
		System.out.println("=======Receipt======");
		System.out.println("Product name : "+product);
		System.out.println("QTY : "+qty);
		System.out.println("Discount : "+discount+"%");
		System.out.println("Total Price : "+totalPrice);
		System.out.println("FInal Price : "+finalPrice);
		System.out.println("Your Product booked succcessfully");*/
	}
}
	

