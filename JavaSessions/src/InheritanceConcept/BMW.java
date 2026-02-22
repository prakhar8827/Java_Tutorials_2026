package InheritanceConcept;

public class BMW extends Car{

	//Method Overriding - Polymorphism - runtime or dynamic polymorphism - decision is taken at runtime
	//When we have a method in Parent Class and same method in Child Class:
	//1. with same name
	//2. with same number of parameters
	//3. with the same sequence of parameters
	//4. business logic or number of lines in method - doesn't matter
	//5. with the same return type
	//Static method can't be overridden but can be overloaded
	//Final methods can't be overridden
	//The purpose of Final Keyword is to provide constant values plus prevent method overriding
	//private methods can't be overridden
	//If a class is Final then it can't be a Parent Class - to prevent inheritance
	//Siblings can not inherit each other
	//final, private and static can't be overridden
	
	int speed = 200;
	int price = 500;
	
	@Override
	public void start() {
		System.out.println("BMW --- Start");
	}
	
	public void autoParking() {
		System.out.println("BMW --- auto parking");
	}
	
	@Override
	public void applyBreak() {
		System.out.println("BMW --- Breaking");
	}
	
	@Override
	public void engine() {
		System.out.println("BMW Engine");
	}
	
	public void bmwLoading() {
		Truck tr = new Truck();//BMW class is having truck class object and able to access it's methods : Composition
		tr.heavyLoading();
	}
	
	@Override
	public void cruiceControl() {
		System.out.println("Vehicle CruiceControl");
	}
	
	
	//Method Hiding
	//Parent and Child both are having similar static method
	public static void billing() {
		System.out.println("BMW --- Billing");
	}
}
