package com.loopingstatements;

public class NestedForLoop {
	public static void main(String[] args) {
		/*for(int i=1;i<=5;i++) {
			System.out.println("Ram");
			for(int j=1;j<=5;j++) {
				System.out.println("Shyam");
			}
		}*/
		
		// i for row and j for column
		/*for(int i=1;i<=3;i++) {
			for(int j=1;j<=3;j++) {
				System.out.print("Ram ");
			}
			System.out.println();
		}*/
		//Pattern Printing Program
		
		/*for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}*/
		
		/*for(int i=1;i<=5;i++) 
		
		{
			for(int j=1;j<=5;j++)
			{
				if(i==3)
				{
					System.out.println("# ");
				}
				else
				{
					System.out.print("* ");
				}
				
			}
			System.out.println();
		}*/
		
		/*for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				if(j % 2 != 0) {
					System.out.print("1 ");
				}
				else {
					System.out.print("2 ");
				}
			}
			System.out.println();
		}*/
		
		/*for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++) 
			{
				if(i==1 || i==5 || j==1 || j==5) 
				{
					System.out.print("* ");
				}
				else 
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}*/
		
		/*for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}*/
		
		/*for(int i=5;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}*/
		
		/*for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++) 
			{
				if(i==1 && j==1 || i==5 && j==1 || i==1 && j==5 || i==5 && j==5 || i==3 && j==3) {
					System.out.print("A ");
				}
				else {
					System.out.print("* ");
				}
				
			}
			System.out.println();
		}*/
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++) 
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
		/*for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++) 
			{
				if(i==1) {
					System.out.print("@ ");
				}
				else if(i==2) {
					System.out.print("2 ");
				}
				else if(i==3) {
					System.out.print("0 ");
				}
				else if(i==4) {
					System.out.print("4 ");
				}
				else {
					System.out.print("x ");
				}
			}
			System.out.println();
		}*/
		
	}
}
