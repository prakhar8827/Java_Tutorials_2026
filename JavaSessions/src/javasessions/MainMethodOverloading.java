package javasessions;

//main method can also be overloaded
//there could be n number of method but JVM will check for -- PSVM(String [])
//why main is static and void
//void because there is no need to return any thing
//static because there is no need to / (JVM will not) create class object to call it
//will created in CMA

public class MainMethodOverloading {

	public static void main(String[] args) {
		
		System.out.println("hello");
		MainMethodOverloading.main(10);
	}
	
	public static void main(int a) {
		System.out.println("hii"+a);
		MainMethodOverloading.main(a,30);
	}
	
	public static void main(int a, int b) {
		System.out.println("bye"+ (a+b));
	}

}
