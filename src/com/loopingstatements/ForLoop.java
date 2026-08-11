package com.loopingstatements;
import java.util.Scanner;
public class ForLoop {

	public static void main(String[] args) {
		//for(int i=0;i<=10;i++) {
		//	System.out.println("Hello World "+i);
		//}
		
		/*for(int i=100;i>=1;i--) {
			System.out.println(i);
		}*/
		
		//1.way Infinite Loop
		/*for(int i=1;i<=10;) {
			System.out.println(i);
		}*/
		/*for(int i=1;i<=10;i++) {
			System.out.println(i);
			if(i==5)
			{
				i=8;
			}
		}*/
		/*for(int i=2;i<=10;i+=2) {
			System.out.println(i);
		}*/
		
		/*for(int i=1;i<=10;i++) {
			double salary=40000.00;
			if(i==3) {
				System.out.println("First Check Point");
				System.out.println(salary+i);
			}
			int age=18;
			if(i==8) {
				System.out.println("Second Check point");
				System.out.println(age+i);
			}
		}*/
		/*for(char c=65;c<=75;c++) {
			System.out.println(c);
		}*/
		//Even Number
		/*for(int i=1;i<=50;i++) {
			if(i%2==0)
			{
				System.out.println("Even No : "+i);
			}
		}*/
		
		//Addition of Numbers
		/*int sum=0;
		for(int i=1;i<=10;i++) {
			sum=sum+i;
		}
		System.out.println("Sum : "+sum);*/
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Number");
		int num=sc.nextInt();
		for(int i=1;i<=10;i++) {
			System.out.println(num+"*"+i+"="+num*i);
		}
	}
}
