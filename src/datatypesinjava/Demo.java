package datatypesinjava;

public class Demo {

	public static void main(String[] args) {
		byte id=127;	//127 to -128 =>range of byte data type
		
		short price=14000;	//32767 to -32768 =>range of short
		
		int pincode=411043;	
		
		long l=43023580853l;
		
		long accountNumber=36854038405l;
		
		long PRNNumber=9003457070350l;
		
		float f=332949.32184584f;
		
		double d=67584.653829933;
		
		char c=65;	//Automatic convert into ASCII value
		//ASCII= American Standard Code For Information Interchange
		//65=A 66=B     97=a 98=b
		
		boolean x=true;
		
		System.out.println(id);
		System.out.println(price);
		System.out.println(pincode);
		System.out.println(l);
		System.out.println(c);
		
		String name="Santoshi";
		//8 characters * 2 = 16 byte
		
		String customerId="908347597273775077604760046";
		System.out.println(customerId);
		
		double salary=236485.340;
		
		double bonus=232.54;
		
		char gender='F';
		
		boolean isPlaced=true;
		
		boolean isLogin=false;
		
		//when to use which variable
		//Ecommerce Application
		
		double productPrice=450.00;
		
		//give 10% discount
		
		double discount=productPrice*0.10;	//10% discount   for 5% discount=0.5
		System.out.println("Discount = "+discount);
		
		double finalPrice=productPrice-discount;
		System.out.println("FinalPrice = "+finalPrice);	//450-45 = 405
		
			
			
			
			
			
			
			
			
			
			
			
			
		}
}
