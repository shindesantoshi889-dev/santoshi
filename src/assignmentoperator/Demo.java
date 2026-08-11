package assignmentoperator;

public class Demo {

		public static void main(String[] args) {
			int a=100;
			//a+=20;
			//a-=10;
			//a*=100;
			//a%=15;
			a/=10;
			System.out.println(a);
			
			
			double bankBalance=45000.00;
			double deposit=10000;
			 bankBalance+=deposit;
			 //System.out.println(bankBalance);
			 
			 double withdrawal=5000;
			 bankBalance-=withdrawal;
			 System.out.println("After Withdrawal Bankbalance : "+bankBalance);
			 
			 double price=15000;
			 int qty=3;
			 price*=qty;
			 System.out.println(price);
		}
}
