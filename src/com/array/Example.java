package com.array;

public class Example {

	public static void main(String[] args)
	{
		
		//Even Numbers From 2D Array and Odd Numbers
		int[][] a= {{2,3},{7,6}};
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				if(a[i][j]%2==0)
				{
					System.out.println("Even number:"+a[i][j]);
				}
				if(a[i][j] %2 !=0)
				{
					System.out.println("odd number:"+a[i][j]);
				}
			}
		}
		
		
		
		
		
		
		
		
		/*int[] a = {12,5,10,6,25,100,65,75};
		
		 int minVal=a[0];
		//int maxVal=a[0];
		
		for(int i=1;i<a.length;i++)
		{
			/*if(a[i]>maxVal)
			{
				maxVal=a[i];
			}*/
	
			/*if(a[i]<minVal)
			{
				minVal=a[i];
			}
		}
		
		//System.out.println("Maximum : "+maxVal);
		System.out.println("Minimum : "+minVal);*/
		
	}
}
