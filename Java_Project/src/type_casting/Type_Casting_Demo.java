package type_casting;

public class Type_Casting_Demo {		//Data type conversion

	public static void main(String[] args) {
		
		int a=10;
		byte b=20;
		System.out.println(a+b);	//30
		int c=a+b;
		System.out.println(c); 		//30
		byte d=(byte)(a+b);			//Data conversion from int to byte.
		System.out.println(d);		//30

		
		//byte to integer
		byte a1=10;
		int b1=a1;					//byte stored in int. smaller data type stored in bigger, so no conversion needed.
		System.out.println(b1);		//10
		
		//int to byte
		int a2=10;
		byte b2=(byte)a;			//int converted to byte, i.e bigger data type stored in smaller.
		System.out.println(b2);		//10
		
		//long to long
		long a3=1000000;
		long b3=a3;
		System.out.println(b3); 	//1000000
		
		//string to int
		String a4="10";
		String b4="20";
		System.out.println(a4+b4);	//1020
		int num1=Integer.parseInt(a4);
		int num2=Integer.parseInt(b4);
		System.out.println(num1+num2); 		//30
		
		//we can convert only number from string to integer, but we can't convert alphabet to integer.
		//String a5="abcd";
		//int num3=Integer.parseInt(a5);	//error
		//System.out.println(num3); 		//compile time error
		
		//String to double
		String a6="10.234";
		double num4=Double.parseDouble(a6);
		System.out.println(num4); 		//10.234
		
		//Integer to double
		int a7=10;
		double b7=a7;
		System.out.println(b7);
		
		//double to integer
		double a8=17.34;
		int b8=(int)a8;
		System.out.println(b8);
	}

}
