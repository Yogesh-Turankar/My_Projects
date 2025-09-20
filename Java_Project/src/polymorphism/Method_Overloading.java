package polymorphism;

public class Method_Overloading {

	public void show() {
		System.out.println("1");
	}
	
	public void show(int a) {
		System.out.println("2");
	}
	
	public void show(char a) {
		System.out.println("3");
	}
	
	public void show(int a,char b) {
		System.out.println("4");
	}
	
	public static void main(String[] args) {
		Method_Overloading t=new Method_Overloading();
		t.show();
		t.show(5);
		t.show('p');
		t.show(6, 'b');
				
	}

}
