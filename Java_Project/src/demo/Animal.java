package demo;

public class Animal {
	public void eat() {
		System.out.println("I am eating");
	}

	public static void main(String[] args) {
		Animal Pluto = new Animal();
		Animal Pluto1 = new Animal();
		Pluto.eat();
		Pluto1.run();
		Birds Sparrow = new Birds();
		Sparrow.fly();
	}

	public void run() {
		System.out.println("I am running");
	}
}

class Birds {
	void fly() {
		System.out.println("I am flying");
	}

}
