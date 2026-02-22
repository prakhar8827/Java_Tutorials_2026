package javasessions;

public class FunctionsInJava {
	
	//functions/methods in java
	
	//no input --> no return
	//no input --> return
	//input -->    no return
	//input -->    return
	
	//functions are independent to each other
	//functions are parallel to each other
	//can not create a function inside another function
	//but i can call a function from other function
	
	
	//class data members:
	  //1. class variables : static and non static
	  //2. class methods/function : static and non static
	
	//1. no input no return
	//void -- no return (function without any return type)
	public void test() {
		System.out.println("test method");
	}
	
	public void calc() {
		System.out.println("calc method");
		int a = 10;
		int b = 20;
		int c = a+b;
		System.out.println(a+b);
	}
	
	//2. no input but return
	public int getNumber() { //0 parameter
		int x = 10;
		int y = 78;
		int totalFee = x+y;
		return totalFee;
	}
	
	public String getTrainerName() {
		System.out.println("get trainer name");
		return "Naveen";
	}
	
	public Boolean isUserActive() {
		System.out.println("Checking user status...");
		return true;
	}
	
	//3. Input but no return
	public void add(int a, int b) { //2 parameter
		System.out.println("adding two numbers...");
		int sum = a + b;
		System.out.println(sum);
	}
	
	//4. Some Input and Some Return
	public int addition(int a, int b) {
		int sum = a + b;
		return sum;
	}

	public static void main(String[] args) {
		
		//create the object
		FunctionsInJava obj = new FunctionsInJava();
		obj.test();
		obj.calc();
		
		System.out.println(obj.getNumber());
		//or
		//prefered way
		int t = obj.getNumber();
		System.out.println(t);
		
		String name  = obj.getTrainerName();
		System.out.println(name);
		
		Boolean flag  = obj.isUserActive();
		System.out.println(flag);
		
		if(flag == true) {
			System.out.println("Login to App");
		}
		
		obj.add(21, 21);//argument
		//click in selenium
		
		int p1 = obj.addition(10, 20);
		System.out.println(p1);

	}

}
