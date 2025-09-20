package polymorphism;

public class OverridingDemo2 {
	
	public void show() {
		System.out.println("2");
	}

	public static void main(String[] args) {
		
		OverridingDemo1 demo1=new OverridingDemo1();
		demo1.show();
		
		OverridingDemo2 demo2=new OverridingDemo2();
		demo2.show();
		

	}

}
