package SuperKeyword;

public class Car extends Vehicle {
	
	//int speed = 100;
	
	public Car() {
		System.out.println("Car Default Constructor");
	}
	
	public Car(int a) {
		System.out.println("Car Parameterized Constructor "+a);
	}
	
	public Car(int a, int b) {
		System.out.println("Car Parameterized Constructor "+(a+b));
	}
	
	public void start() {
		System.out.println("Car---Speed");
	}
	
	public void refuel() {
		System.out.println("Car---refuel");
	}
	
	public static void testing() {
		System.out.println("Car---testing");
	}
	
	//super
	//1. It is used to call parent class constructor from child class constructor
	//2. But it should be used as a first statement in child class constructor
	//3. It is used to call parent class variables/methods in the child class
	//4. If child class has overridden method (start) and we want to call parent class (start) method:
	//We have to use super.start
	//5. If immediate parent class has no methods or variables super can be used to call from grand parent.
	//6. super is only applicable for child classes
	
	//this
	//1. this is used to initialize the class variables(global) with local variables
	//2. can be used in method/constructor
	//3. can be used in same class constructor calling
	//4. this() in an constructor should be the first statement
	//5. this() and super() can't be together
	//6. Recursive constructor calling not allowed
	//7. We can return this keyword from a method/function : Builder Pattern

}
