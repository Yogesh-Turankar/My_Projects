package abstraction;

public class Bike extends Vehicle {

	@Override
	void start() {
		System.out.println("Start with self start button");
		
	}

	@Override
	void stop() {
		System.out.println("Stop with lever brake");
		
	}

	@Override
	void accelerate() {
		System.out.println("Accelerate with throttle");
		
	}

	@Override
	void brake() {
		System.out.println("Stop with brake lever");
		
	}
	
	public static void main(String[]args) {
		Bike bk=new Bike();
	}


}
