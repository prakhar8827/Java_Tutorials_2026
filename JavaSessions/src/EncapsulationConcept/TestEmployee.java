package EncapsulationConcept;

public class TestEmployee {

	public static void main(String[] args) {
		
		/*
		 * Employee obj = new Employee(); obj.setName("Tom"); String n = obj.getName();
		 * System.out.println(n);
		 */
		
		//Constructor will help to initialize the value only during object creation
		//setter can be used to update the value as well
		
		//Create - post
		Employee obj = new Employee("pooja", 25, 20.54, true);
		
		//Retrieve - get
		System.out.println(obj.getName()+" "+obj.getAge()+" "+obj.getSalary()+" "+obj.isPerm());

		//Update - put
		obj.setAge(30);
		obj.setSalary(30.45);
		
		//Retrieve - get
		System.out.println(obj.getName()+" "+obj.getAge()+" "+obj.getSalary()+" "+obj.isPerm());
		
		//browser
		Browser br = new Browser();
		br.launchBrowser();
		
		//Login
		LoginPage lp1 = new LoginPage("naveen@gmail.com", "naveen@123");
		lp1.doLogin();
		
		System.out.println(lp1.getUsername()+" "+lp1.getPassword());
		lp1.setPassword("naveen@321");
		
		System.out.println(lp1.getUsername()+" "+lp1.getPassword());
		LoginPage lp2 = new LoginPage("piyush@gmail.com", "piyush@123");
		lp2.doLogin();
		
		

	}


}
