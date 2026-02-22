package Abstraction;

//We have to override abstract methods of Abstract Class, nut it's not mandatory to override non abstract methods

public class LoginPage extends Page{
	
	public LoginPage() {
		System.out.println("LoginPage Constructor Default");
	}
	
	public LoginPage(int a) {
		System.out.println("LoginPage Constructor Default "+ a);
	}

	@Override
	public void title() {
		System.out.println("Login Page Title");
	}

	@Override
	public void url() {
		System.out.println("Login Page URL");
	}
	
	@Override
	public void loading() {
		System.out.println("Page Loading in 5 Seconds");
	}
	
	//Individual Method
	public void doLogin() {
		System.out.println("Logging to App");
	}

}
