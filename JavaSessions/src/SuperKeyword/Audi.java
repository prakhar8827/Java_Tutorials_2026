package SuperKeyword;

public class Audi extends Car {
	
	public Audi() {
		System.out.println("Audi Default Constructor");
	}
	
	public Audi(int a) {
		super(100);//super keyword should be the first statement in child class constructor
		System.out.println("Audi Parameterized Constructor "+a);
	}
	
	public Audi(int a, int b) {
		super(a,b);
		System.out.println("Audi Parameterized Constructor "+(a+b));
		System.out.println(super.speed);
		super.start();
		Car.testing();
	}
	
	
//constructor call must be the first statement in an constructor
//however, if we are calling a parent class variable or method super keyword could be at any line
//constructor can only be called by an constructor
}
