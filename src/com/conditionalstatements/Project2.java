package com.conditionalstatements;
import java.util.Scanner;
public class Project2
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Welcome to Swiggy Food Delivery Application");
		
		System.out.println("1.Puri Bhaaji -250Rs");
		System.out.println("2.Pav Bhaji -200Rs");
		System.out.println("3.Puneri Misal -190Rs");
		System.out.println("4.Vadapav -18Rs");
		System.out.println("5.Chaha -10Rs");
		
		System.out.println("Which Food You Want To Order Today.....");
		
		String orderName="";
		int qty=0;
		double orderPrice=0;
		double discount=0;
		double totalPrice=0;
		double serviceCharge=0;
		double finalPrice=0;
		double gst=0;
		double deliveryCharges=0;
		boolean isPaymentSuccess=false;
		
		int choice=sc.nextInt();
		
		if(choice==1) 
		{
			orderName="Puri Bhaji";
			orderPrice=250;
			System.out.println("How Many Quantity You Want");
			qty=sc.nextInt();
			totalPrice=orderPrice*qty;
			
			if(totalPrice>1000)
			{
				discount=totalPrice*0.05;
				totalPrice =totalPrice- discount;
				System.out.println("You Got Free Delivery");
				gst=30;
				serviceCharge=20;
				finalPrice=totalPrice+gst+serviceCharge;
				
				System.out.println("How you want to Pay Bill...");
				System.out.println("1.Phone Pay");
				System.out.println("2.Paytm");
				
				int c=sc.nextInt();
				if(c==1)
				{
					System.out.println("Enter Your Phone Pay Number....");
					String phonePayNumber=sc.next();
					if(phonePayNumber.length()==10)
					{
						System.out.println("Payment Processing.....");
						System.out.println("Payment Successful...");
						isPaymentSuccess=true;
						
					}
					else
					{
						System.out.println("PhonePay Number is not valid...");
						
					}
				}
				else if(c==2)
				{
					System.out.println("Enter Your Paytm Number....");
					String paytmNumber=sc.next();
					if(paytmNumber.length()==10)
					{
						System.out.println("Payment Processing.....");
						System.out.println("Payment Successful...");
						isPaymentSuccess=true;
						
					}
					else 
					{
						System.out.println("Paytm Number is not valid...");
						
					}
				}
					
				else {
					System.out.println("Invalid Choice");
					
				}
			}
				else 
				{
					System.out.println("No Discount....");
					System.out.println("Delivery charges Appplied..");
					serviceCharge=20;
					gst=30;
					deliveryCharges=20;
					finalPrice=totalPrice+gst+serviceCharge+deliveryCharges;
					System.out.println("How you want to Pay Bill...");
					System.out.println("1.Phone Pay");
					System.out.println("2.Paytm");
					
					int c=sc.nextInt();
					if(c==1)
					{
						System.out.println("Enter Your Phone Pay Number....");
						String phonePayNumber=sc.next();
						if(phonePayNumber.length()==10) 
						{
							System.out.println("Payment Processing.....");
							System.out.println("Payment Successful...");
							isPaymentSuccess=true;
							
						}
						else 
						{
							System.out.println("PhonePay Number is not valid...");
							
						}
					}
					else if(c==2)
					{
						System.out.println("Enter Your Paytm Number....");
						String paytmNumber=sc.next();
						if(paytmNumber.length()==10) 
						{
							System.out.println("Payment Processing.....");
							System.out.println("Payment Successful...");
							isPaymentSuccess=true;
							
						}
						else {
							System.out.println("Paytm Number is not valid...");
							
						}
					}
					else
					{
						System.out.println("Invalid Choice");
					}
				}
		}
			if(isPaymentSuccess==true)
			{
				System.out.println("======Your Reciept========");
				System.out.println("Order Name 			: "+orderName);
				System.out.println("QTY					: "+qty);
				System.out.println("Total Price			: "+totalPrice);
				System.out.println("Discount			: "+discount);
				System.out.println("GST					: "+gst);
				System.out.println("Service Charges		: "+serviceCharge);
				System.out.println("Delivery Charge		: "+deliveryCharges);
				System.out.println("Bill Paid			: "+finalPrice);
				System.out.println("Your Order on the way");
				
			}
			else {
				System.out.println("Please Pay Your Bill");
			}
		}	
			
		}
	

			
		
	

