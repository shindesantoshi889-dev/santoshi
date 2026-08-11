package turnaryoperators;
import java.util.Scanner;
public class Demo {
	
	public static void main(String[] args) {
		//int x=10,y=20;
		//String result=x>y? "Hello":"Hii";
		//System.out.println(result);
		
		Scanner sc=new Scanner(System.in);
		//System.out.println("enter your age: ");
		//int age=sc.nextInt();
		//String result=age>=18?"Eligible for voting":"Not Eligible for voting";
		//System.out.println(result);
		
		System.out.println("enter your marks : ");
		int marks=sc.nextInt();
		String result=(marks>=90)?"A":(marks>=75)?"B":(marks>=50)?"C":(marks>=35)?"D":"Fail";
		System.out.println(result);
		
		
		//float length=4;
		//float width=20;
		//double result=length*width;
		//System.out.println("Area of rectangle : "+result);
	}

}
