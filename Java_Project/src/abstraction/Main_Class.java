package abstraction;

public class Main_Class {

	public static void main(String[] args) {
		
		Car cr=new Car();
		cr.start();
		cr.stop();
		cr.accelerate();
		cr.brake();
		System.out.println("-------");
		
		Scooter sc=new Scooter();
		sc.start();
		sc.stop();
		sc.accelerate();
		sc.brake();
		System.out.println("-------");
		
		Bike bk=new Bike();
		bk.start();
		bk.stop();
		bk.accelerate();
		bk.brake();

	}

}
