package abstraction;

public class Car extends Vehicle {

	@Override
	void start() {
		System.out.println("Start with key");
		
		
	}

	@Override
	void stop() {
		System.out.println("Stop with brake");
		
		
	}

	@Override
	void accelerate() {
		System.out.println("Accelerate with Accelerator");
		
		
	}

	@Override
	void brake() {
		System.out.println("Stop with brake");
		
	}

	
	

}
