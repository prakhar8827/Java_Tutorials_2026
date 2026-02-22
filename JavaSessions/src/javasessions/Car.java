package javasessions;

public class Car {
	
	String name;
	int price;
	String modelNumber;
	static final int wheels = 4; // static values will be allocated Common Memory Allocation / Perm Generation / Metaspace
    //final will make the variable as constant, so it's value can't be changed
	//final can be applied on class and local variable
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		final int days = 7;
		//days = 10;
		int totalSalary = days * 30;
		System.out.println(totalSalary);
		
		Car c1 = new Car();
		c1.name = "BMW";
		c1.price = 60;
		c1.modelNumber = "x3";
		
		Car c2 = new Car();
		c2.name = "Audi";
		c2.price = 65;
		c2.modelNumber = "q3";
		
		Car c3 = new Car();
		c3.name = "Honda";
		c3.price = 25;
		c3.modelNumber = "civic";
		
		//how to access static variables:
		//1. Using Class Name:
		System.out.println(Car.wheels);
		System.out.println(Employee.id);
		
		//2. Using directly
		System.out.println(wheels);
		
		//3. Can i access the static variable using the object reference name?
		System.out.println(c1.wheels);//It will throw warning The static field Car.wheels should be accessed in a static way
		
		//How to access the non static variable: Using the object reference
		System.out.println(c1.name+" "+c1.price+" "+c1.modelNumber+" "+Car.wheels);
		System.out.println(c2.name+" "+c2.price+" "+c2.modelNumber+" "+Car.wheels);
		System.out.println(c3.name+" "+c3.price+" "+c3.modelNumber+" "+Car.wheels);
		
		//Perm Generation is a static memory
		//metaspace is a dynamic memory
		//local variable can't be static

	}

}
