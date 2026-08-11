package unaryoperators;

public class Main {

	public static void main(String[] args) {
		//int a=10;
		//a++;
		//a--;
		//System.out.println(a);
		int x=20,y=10;
		//System.out.println(x++ + y++);	//post increment
		//System.out.println("value of x: "+x);
		//System.out.println("value of y: "+y);
		//System.out.println(++x + ++y);	//pre increment
		//System.out.println("value of x: "+x);
		//System.out.println("value of y: "+y);
		
		//System.out.println(--x - --y);	//pre decrement
		//System.out.println("value of x: "+x);
		//System.out.println("value of y: "+y);
		
		System.out.println(x-- - y--);	//post decrement
		System.out.println("value of x: "+x);
		System.out.println("value of y: "+y);
		
	}
}
