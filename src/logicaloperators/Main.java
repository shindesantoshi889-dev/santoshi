package logicaloperators;

public class Main {

		public static void main(String[] args) {
			
			int x=100,y=200;
			// AND Operator
			System.out.println(x==y && x<y);	//false
			
			System.out.println(x<y && x==y);
			
			System.out.println(x>y && x==y);
			
			System.out.println(x==y && x>y);
			
			System.out.println(x!=y && x==y);
			
			//OR Operator
			System.out.println(x==y || x<y);	
			
			System.out.println(x<y || x==y);
			
			System.out.println(x>y || x==y);
			
			System.out.println(x==y || x>y);
			
			System.out.println(x!=y || x==y);
								//true || false=true
		}
}
