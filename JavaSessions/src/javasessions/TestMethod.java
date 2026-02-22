package javasessions;
//Java_14_StaticMethods_Overloading_MainMethodOverloading_CallByValue_vs_CallByReference

public class TestMethod {
	
	public void getMail() {
		System.out.println("get mail");
	}
	
	public static void sendMail() {
		System.out.println("send mail");
	}
	
	//static methods can be overloaded, also it can be overloaded without mentioning static keyword
	
	public static void sendMail(int a) {
		System.out.println("send mail");
	}
	
	public static void sendMail(int a, int b) {
		System.out.println("send mail");
	}
	
	public static void sendMail(String a) {
		System.out.println("send mail");
	}

	public static void main(String[] args) {
		
		//how to call static methods:
		//1. Using class name
		TestMethod.sendMail();
		//2. Within the same class, use it directly
		sendMail();
		
		//How to call non static methods : We need to create object
		TestMethod obj = new TestMethod();
		obj.getMail();
		
		obj.sendMail();//warning - not recommended

	}

}
