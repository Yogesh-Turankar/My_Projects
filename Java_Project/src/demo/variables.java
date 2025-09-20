package demo;

public class variables {
	int a=10;			//instance variable
	static int b=20;	//static variable
	
	public static void main(String[] args) {
		variables ob=new variables();
		System.out.println(ob.a);		//instance variable called using object 'ob'.
		System.out.println(b);			//static variable called directly but can also call using object 'ob.b'.		
		ob.a=1000;						//new values assigned to variable 'a'.
		ob.b=2000;						//new values assigned to variable 'b', value changed to 2000.
		System.out.println(ob.a);
		System.out.println(ob.b);
		variables ob2=new variables();	//new object 'ob2' created.
		System.out.println(ob2.a);		//value of 'a' will be printed as 10 bcoz instance variable allocates new memory for every object.
		System.out.println(ob2.b);		//but value of 'b' will be 2000 only bcoz it is static & we have allocated 2000 value in 1st object.value of static variable will be initialized only once.

	}

}
