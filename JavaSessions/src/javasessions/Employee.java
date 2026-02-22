package javasessions;

//Class and Object Concept 1
//Class : Category, template, blueprint
//Object : Physical Entity which contains properties and behavior of a class

public class Employee {
	
	//Class Var : Global Vars/Template Vars
	String name;
	int age;
	double salary;
	boolean isPerm;
	char gender;
	static int id = 1;

	public static void main(String[] args) {
		
		//Create the object using new keyword
		//new Employee(); this is object / instance of class
		//new : is a keyword
		//obj : object reference name
		
		Employee obj = new Employee();
		System.out.println(obj.name);
		System.out.println(obj.isPerm);
		System.out.println(obj.age);
		System.out.println(obj.salary);
		System.out.println(obj.gender);
		
		System.out.println("-----");
		
		obj.name = "Pooja";
		obj.age = 30;
		obj.salary = 90;
		obj.isPerm = true;
		obj.gender = 'f';
		
		System.out.println(obj.name);
		System.out.println(obj.age);
		System.out.println(obj.salary);
		System.out.println(obj.isPerm);
		System.out.println(obj.gender);

		Employee e1 = new Employee();
		e1.name = "Ravi";
		e1.age = 35;
		
		System.out.println(e1.name+" "+e1.age+" "+e1.isPerm+" "+e1.salary+" "+e1.gender);
		e1.salary = 60.22;
		System.out.println(e1.name+" "+e1.age+" "+e1.isPerm+" "+e1.salary+" "+e1.gender);
		
		//no object reference
		new Employee().name = "Tom";// a new object will be created
		new Employee().age = 45;// a new object will be created
		
		System.out.println(new Employee().name);//a new object will be created and it will print null
		
		//null pointer object reference
		Employee t1 = new Employee();
		t1 = null;
		t1.name = "Naveen"; //Null Pointer Exception
		System.out.println(t1.name);
		
		//All the objects are created in heap memory.
		//GC will destroy the objects which are having no reference or null reference
		//GC is designed only for heap memory not stack
		//JVM will instruct the GC, as JVM is monitoring that what is happening with heap memory
		
		//System.gc();//this method is provided by java to call GC but there is no fix gurantee that it will be activated
		
		Employee p1; //local variable - it will be created inside stack memory
		p1 = new Employee();
	}

}
