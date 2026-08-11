package datatypesinjava;

public class Explicit {

	public static void main(String[] args) {
		
		long mobileNumber=90022L;
		int x=(int)mobileNumber;
		System.out.println(x);
		
		long y=1000l;
		int s=(int)y;	//Explicit conversion
		System.out.println(s);
		
		char c='A';
		int b=c;	//Implicit conversion
		byte i=65;
		char cc=(char)i;	//explicit conversion
		System.out.println(cc);
		System.out.println(b);
		
		/*String s1="Java";
		String s2=new String("Java");
		String s3=s2.intern();
		System.out.println((s1==s2)+" "+(s1==s3));*/
	}
}
