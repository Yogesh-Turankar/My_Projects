package inheritance;

public class Class3 extends Class2 {
	
	public void Test3() {
		System.out.println("Class3");
	}

	public static void main(String[] args) {
		Class3 obj1=new Class3();
		obj1.Test1();
		obj1.Test2();
		obj1.Test3();

	}

}
