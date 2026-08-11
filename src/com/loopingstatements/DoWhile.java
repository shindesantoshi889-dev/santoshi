package com.loopingstatements;
import java.util.Scanner;
public class DoWhile {

	public static void main(String[] args)
	{
		// Continue using Array
		//Array Syntax = datatype variablename[] = new datatype[size];
		
		//using continue skip wrong emails
		
		/*String emails[]=new String[5];
		
		emails[0]="santoshi@gamil.com";
		emails[1]="ram@gmail";
		emails[2]="sham.com";
		emails[3]="vaishnavi@gmail.com";
		emails[4]="taragmail";
		
		for(int i=0;i<5;i++)
		{
			if(!emails[i].contains("@") || !emails[i].endsWith(".com"))
			{
				continue;
			}
			System.out.println(emails[i]);
		}*/
		
		//skip user from pune location
		/*String locations[]=new String[5];
		
		locations[0]="Mumbai";
		locations[1]="Nashik";
		locations[2]="Nagpur";
		locations[3]="Latur";
		locations[4]="Pune";
		
		for(int i=0;i<5;i++)
		{
			if(locations[i].contains("Pune"))
			{
				continue;
			}
			System.out.println(locations[i]);
		}*/
		
		
	/*	int i=1;  //Initialization
		
		do
		{
			System.out.println("Hello : "+i); 	//code
			i++;					//increment/decrement
		}
		while(i<=10);	//condition*/
		
		//nested do while
		
		Scanner sc=new Scanner(System.in);
		double bankBalance=4000.00;
		int attempt=3;
		int choice=0;
		do
		{
			System.out.println("enter your pin");
			int pin=sc.nextInt();
			boolean x=false;
			if(pin==1212)
			{
				do
				{
				System.out.println("1.Deposit");
				System.out.println("2.Withdraw");
				System.out.println("3.Check Balance");
				System.out.println("4.Exit");
				
				System.out.println("Enter your Choice");
				 choice=sc.nextInt();
				
				if(choice==1)
				{
					System.out.println("enter amount to deposit");
					int amount=sc.nextInt();
					if(amount > 0)
					{
						bankBalance += amount;
						System.out.println("Bank Balance After Deposit : "+bankBalance);
					}
					else
					{
						System.out.println("Invalid Amount");
					}
				}
				else if(choice==2)
				{
					System.out.println("Enter amount to withdraw: ");
					int amount=sc.nextInt();
					if(amount>0)
					{
						if(amount <= bankBalance)
						{
							bankBalance -= amount;
							System.out.println("Bank Balance after Withdraw : "+bankBalance);
						}
						else
						{
							System.out.println("Insufficient Balance");
						}
					}
					else
					{
						System.out.println("Invalid Amount");
					}
				}
				else if(choice==3)
				{
					System.out.println("Current Bank Balance "+bankBalance);
				}
				
				else if(choice==4)
				{
					System.out.println("Thank you visit Again");
					x=true;
				}
					
			}
			while(choice!=4);
			}
			else
			{
				attempt--;
				System.out.println("Incorrect pin....Attempt left...."+attempt);
				if(attempt==0)
				{
				 System.out.println("Account Blocked");	
				}
			}
			if(x==true)
			{
				break;
			}
		}
		while(attempt>0);
		
	}
}
