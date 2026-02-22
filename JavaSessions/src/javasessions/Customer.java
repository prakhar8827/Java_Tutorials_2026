package javasessions;

public class Customer {
	
	//WAF: 0 to 100
	//Create a Function : this will return the customer marks on the basis of given customer name
	//name : getCustomerMarks(String name)
	//return : marks(int)
	
	public int getCustomerMarks(String name) {
		System.out.println("Customer name is : "+name);
		if(name.trim().equalsIgnoreCase("piyush")) {
			return 90;
		}
		else if(name.trim().equalsIgnoreCase("ravi")) {
			return 95;
		}
		else if(name.trim().equalsIgnoreCase("naveen")) {
			return 10;
		}
		else {
			System.out.println("Please pass the right customer name..."+name);
			return -1;
		}
	}
	
	//Second Approach
	public int getnewCustomerMarks(String name) {
		System.out.println("Customer name is : "+name);
		
		int marks = -1;
		
		if(name.trim().equalsIgnoreCase("piyush")) {
			marks = 90;
		}
		else if(name.trim().equalsIgnoreCase("ravi")) {
			marks = 95;
		}
		else if(name.trim().equalsIgnoreCase("naveen")) {
			marks = 10;
		}
		else {
			System.out.println("Please pass the right customer name..."+name);
		}
		return marks;
	}

	public static void main(String[] args) {
		
		Customer c = new Customer();
		int marks = c.getCustomerMarks("Piyush");
		System.out.println(marks);
		
		int marks1 = c.getCustomerMarks("rAvi");
		System.out.println(marks1);
		
		if(marks>=0) {
			System.out.println("print the marksheet");
		}

	}

}
