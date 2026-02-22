package javasessions;

public class MethodChaining {
	
	public void m1() {
		System.out.println("m1 method");
		m2();
		t1();
	}
	
	public void m2() {
		System.out.println("m2 method");
		m3();
	}
	
	public void m3() {
		System.out.println("m3 method");
		
	}
	
	public void m4() {
		System.out.println("m4 method");
		
	}
	
	public static void t1() {
		System.out.println("t1 method");
		MethodChaining.t2();
	}
	
	public static void t2() {
		System.out.println("t2 method");
		t3();
	}
	
	public static void t3() {
		System.out.println("t3 method");
		MethodChaining obj1 = new MethodChaining();
		obj1.m4();
		//the problem here is that we need to create an object every time i call non static method inside an static method
		//to solve this problem, we have to use the concept of call by reference
	}
	
	//NS -> NS : direct calling
	//S -> S : direct/class name
	//NS -> S : direct/class name
	//S -> NS : Create the object then call it.

	public static void main(String[] args) {
		
		MethodChaining obj = new MethodChaining();
		obj.m1();
		
		MethodChaining.t1();
	}

}
