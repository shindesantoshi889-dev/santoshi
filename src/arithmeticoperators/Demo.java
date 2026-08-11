package arithmeticoperators;
import java.util.Scanner;
public class Demo {

	public static void main(String[] args) {
		int num1=10;
		int num2=20;
		int result=num1+num2;
		System.out.println("Result = "+result);
		
		Scanner sc = new Scanner(System.in);
		/*System.out.println("Enter First Number");
		int n1=sc.nextInt();
		System.out.println("Enter Second Number");
		int n2=sc.nextInt();
		
		System.out.println("Addition : "+(n1+n2));
		System.out.println("Substraction : "+(n1-n2));
		System.out.println("Division : "+ n1/n2);
		System.out.println("Multiplication : "+ n1*n2);
		System.out.println("Modulos : "+ n1%n2);*/
		
		double salary=45000.00;
		double bonus=4500.00;
		double finalSalary=salary+bonus;
		System.out.println("Final Salary = "+finalSalary);
		
		double leave=4500.00;
		finalSalary=finalSalary-leave;
		System.out.println("After Leaves Salary = "+finalSalary);
		
		double increment=finalSalary*0.10;	//10% salary increment
		finalSalary=finalSalary+increment;
		System.out.println("After Increment Salary = "+finalSalary);
		
		double price=47000.00;
		int qty=3;
		double totalBill= price*qty;
		double discount=totalBill*0.60;		//60% discount
		totalBill=totalBill-discount;
		System.out.println("Total Bill After Discount = "+totalBill);
		
		
		System.out.println("enter any number");
		int number=sc.nextInt();
		boolean x=number%2==0;
		System.out.println(x);
		
		
		
		
	}
}
