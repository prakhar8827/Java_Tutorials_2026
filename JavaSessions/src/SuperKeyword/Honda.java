package SuperKeyword;

public class Honda extends Car{

	public Honda() {
		this(10);// this is calling same class constructor
		System.out.println("Honda Default Constructor");
	}
	
	public Honda(int a) {
		System.out.println("Honda Parameterized Constructor "+a);
	}
	
	public Honda(int a, int b) {
		System.out.println("Honda Parameterized Constructor "+(a+b));
	}
	
}
