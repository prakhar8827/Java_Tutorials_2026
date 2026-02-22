package ExceptionHandling;

public class Employee {
	
	String name;
	
	public static void main(String[] args) {
		
		System.out.println("A");
		System.out.println("A");
		System.out.println("A");
		
		try {
			Employee e = new Employee();
			//e.name = null;
			e.name = "naveen";//NPE
			
			int i = 9/0;//AE
			System.out.println("Hello");
			
		}
		//catch(Exception e) {
		//	System.out.println("Some Exception is coming....");
		//	e.printStackTrace();
		//}
		catch(ArithmeticException e) {
			System.out.println("AE is coming....");
			e.printStackTrace();
		}catch(NullPointerException e) {
			System.out.println("NPE is coming....");
			e.printStackTrace();
		}
		
		System.out.println("Bye");
	}
	//Super class of Exception Class is Throwable
	//Object is the super class of all the classes in java
	//Exception can't be handled by creating the reference of Object class - it's not allowed
	//If there are multiple catch block with individual exceptions in a class 
	//then catch block containing reference of Exception class should be written at the last
	//sequence should be Child Class then Parent and then Grand Parent

}
