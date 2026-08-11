package com.loopingstatements;
import java.util.Scanner;
public class WhileLoop {

	public static void main(String[] args) {
		/*int i=1;
		while(i<=10)
		{
			System.out.println(i);
			i++;
		}*/
		Scanner sc=new Scanner(System.in);
		double bankBalance=4000.00;
		int attempt=3;
		
		while(attempt>0) 
		{
			System.out.println("Enter Your Pin :");
			int pin=sc.nextInt();
			
			if(pin==1212) 
			{
				while(true)
				{
					System.out.println("1.Deposit");
					System.out.println("2.Withdraw");
					System.out.println("3.Check Balance");
					System.out.println("4.Exit");
					
					System.out.println("Enter your Choice");
					int choice=sc.nextInt();
					
					if(choice==1)
					{
						System.out.println("Enter Amount to Deposit");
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
						break;
					}
				}
				break;
			}
			else
			{
				attempt--;
				System.out.println("Incorrect pin...Attempt lefts..."+attempt);
				if(attempt==0)
				{
					System.out.println("Account Blocked");
				}
			}
		}
		
	}
}
