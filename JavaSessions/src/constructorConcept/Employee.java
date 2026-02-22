package constructorConcept;

//Constructor Concept

public class Employee {
	
	String name;
	int age;
	double salary;
	char gender;
	String dob;
	boolean isPerm;
	
	//Constructor
	//Name will be same as class name
	//It looks like a function but it is not a function
	//Constructor can't return anything, can not be void also -- there is no return type / function may or may not	
	//Avoid business logic in constructor
	//Constructor is used to initialize the Class / instance variables with the help of local variable using this keyword
	//Constructor can be overloaded
	//Constructor will be called automatically when we create the object of the class
	//Function will be called by object or class name
	//Constructor will help to restrict the object creation
	//there is no static constructor
	//Constructor will goto class loader
	
	public Employee() {//0 parameter constructor or default constructor
		System.out.println("Default Constructor...");
		
	}
	
	public Employee(int a) {// 1 parameter constructor
		System.out.println("1 parameter constructor.."+a);
	}

	public Employee(double a) {// 1 parameter constructor
		System.out.println("1 parameter constructor.."+a);
	}
	
	public Employee(String name, int age) {
		
		//this.global = local
		this.name = name;
		this.age = age;
	}
	
    public Employee(String name, int age, double salary, char gender) {
		
		//this.global = local
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.gender = gender;
	}
    
   public Employee(String name, int age, double salary, char gender, String dob, boolean isPerm) {
		
		//this.global = local
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.gender = gender;
		this.dob = dob;
		this.isPerm = isPerm;
	}
	
	public static void main(String[] args) {
		
		Employee e1 = new Employee("Priya", 30);
		System.out.println(e1.name+" "+e1.age+" "+e1.salary+" "+e1.dob+" "+e1.isPerm);
		e1.salary = 23.44;
		System.out.println(e1.name+" "+e1.age+" "+e1.salary+" "+e1.dob+" "+e1.isPerm);
		
		Employee e2 = new Employee("Devesh", 25, 30.66, 'm');
		System.out.println(e2.name+" "+e2.age+" "+e2.salary+" "+e2.dob+" "+e2.isPerm+" "+e2.gender);
		
		Employee e3 = new Employee("naveen", 25, 12.33, 'm', "01-01-2000", true);
		System.out.println(e3.name+" "+e3.age+" "+e3.salary+" "+e3.dob+" "+e3.isPerm+" "+e3.gender);
		

	}

}
