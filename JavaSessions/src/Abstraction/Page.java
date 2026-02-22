package Abstraction;

public abstract class Page {
	
	//We can have both abstract and non-abstract methods
	//It's not mandatory to create abstract method inside abstract class
	//It can have zero abstract method or no abstract method, or it can have both the combination
	//0 abstraction - yes
	//100 percent abstraction - yes
	//Partial abstraction - yes
	//Can we have constructor of abstract class - YES
	//It will be called when we create the object of child class
	
	//If there is a parameterized constructor in Parent class then it's mandatory to define default constructor
	public Page() {
		System.out.println("Page Constructor Default");
	}
	
	public Page(int a) {
		System.out.println("Page Constructor Default "+ a);
	}
	
	//abstract methods
	public abstract void title();
	
	public abstract void url();
	
	//non abstract methods
	public void loading() {
		System.out.println("Page Loading in 20 Seconds");
	}
	
	public final void displayLogo() {
		System.out.println("mylogo.jpg");
	}

}
