package javasessions;
//Call by Reference Concept

public class CallByRef {
	
	String name;
	int age;
	
	public void m1(int a) {
		System.out.println(a);
	}
	
	public static void t1(CallByRef p1) {
		p1.m1(20);
	}

	public static void main(String[] args) {
		
		CallByRef obj = new CallByRef();
		obj.m1(20); // call by value/argument
		CallByRef.t1(obj); // call by reference

	}
	
	//main advantage of call by reference is avoid unnecessary obj creation
	//it would be used in POM

}
