package demo;

public class Static_Method {
	public static void abc() {		//this is static method
		System.out.println("This is abc method");

	}

	public static void xyz() {		//this is static method
		System.out.println("This is xyz method");
	}

	public static void main(String[] args) {
		abc();		//initializing static method in main method, static method don't require object
		xyz();		  
		

	}

}
