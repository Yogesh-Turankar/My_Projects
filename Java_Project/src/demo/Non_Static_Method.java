package demo;

public class Non_Static_Method {
	public void abc() {		//this is non static method
		System.out.println("This is abc method");

	}

	public void xyz() {		//this is non static method
		System.out.println("This is xyz method");
	}

	public void main(String[] args) {
		Non_Static_Method h = new Non_Static_Method();		//creating new object
		h.abc();		//initializing method 'abc' with new.method
		h.xyz();		//initializing method 'xyz' with new.method

	}

}
