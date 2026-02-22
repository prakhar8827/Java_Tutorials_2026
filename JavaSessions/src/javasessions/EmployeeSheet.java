package javasessions;

//method overloading concept polymorphism also called as compile time polymorphism or static polymorphism

public class EmployeeSheet {
	
	//method overloading
	//Within the same class if we have multiple methods
	//with different number of parameters
	//with different sequence of parameters (if number of params are same)
	//return type doesn't matter here
	//will be used for same functionality login, search, payment
	
	public int test() {
		System.out.println("test 1 method...");
		return 100;
	}
	
	public double test(int a) {//1 param
		return 12.33;
	}
	
	public void test(String x) {//1 param
		
	}
	
	public void test(String x, String y) {//2 param
		
	}
	
    public void test(String a, int y) {//2 param
		
	}
    
    public int test(int a, String b) {//2 param
    	return 100;
    }
    
    //use cases
    //login
    public void login() {
    	
    }
    
    public void login(String un, String pwd) {
    	
    }
    
    public void login(String un, String pwd, String otp) {
    	
    }
    
    //search
    public void search() {
    	
    }
    
    public void search(String name) {
    	
    }

    public void search(String name, String color) {
    	
    }
    
    public void search(String name, String color, int price) {
    	System.out.println("search with :"+name+" "+color+" "+price);
    }
    
    //payment
    public void doPayment(String upi) {
    	
    }
    
    public void doPayment(String cc, int cvv) {
    	
    }
    
    public void doPayment(String cc, int cvv, int otp) {
    	
    }
    
    //car booking
    public void carBooking(String stpoint, String endpoint) {
    	
    }
    
    public void carBooking(String carType, String stpoint, String endpoint) {
    	
    }
    
    //calculate tax
    public double calculateTax(int totalIncome, int bonus, int stocksProfit) {
    	System.out.println("Calculating Tax...");
    	double totalTax = (totalIncome*30)/100 + (bonus*5)/100 + (stocksProfit*2)/100;
    	return totalTax;
    }
    
    public double calculateTax(int totalIncome, int bonus) {
    	System.out.println("Calculating Tax...");
    	double totalTax = (totalIncome*30)/100 + (bonus*5)/100;
    	return totalTax;
    }
    
    //void with blank return
    public void click(String element) {
    	System.out.println("Clicking on element "+element);
    	return;
    }
    
    public void getNumber(int a) {
    	System.out.println("hi int "+a);
    }
    public void getNumber(byte a) {
    	System.out.println("hi byte "+a);
    }

	public static void main(String[] args) {
		
		EmployeeSheet obj = new EmployeeSheet();
		obj.test();
		obj.getNumber(100);//by default it will call integer

	}

}
