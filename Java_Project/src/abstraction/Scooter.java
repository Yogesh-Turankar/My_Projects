package abstraction;

public class Scooter extends Vehicle {

	@Override
	void start() {
		System.out.println("Start with kick");
		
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

	


}
