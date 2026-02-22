package InheritanceConcept;

public class Car extends Vehicle {
	
	int speed = 100;
	int price = 70;
	
	public void start() {
		System.out.println("Car--Start");
	}
	
	public void stop() {
		System.out.println("Car--Stop");
	}
	
	public void refuel() {
		System.out.println("Car--Refuel");
	}
	
	public void applyBreak() {
		System.out.println("Car --- Breaking");
	}
	
	
	//Static method can't be overridden
	public static void billing() {
		System.out.println("Car --- Billing");
	}

	@Override
	public void cruiceControl() {
		System.out.println("Vehicle CruiceControl");
	}
	
}
