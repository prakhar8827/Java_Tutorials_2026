package EncapsulationConcept;

public class LoginPage {
	
	private String username;
	private String password;
	
	
	public LoginPage(String username, String password) {
		this.username = username;
		this.password = password;
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	//For feature we create method
	public void doLogin() {
	   System.out.println("Enter Username :"+getUsername());
	   System.out.println("Enter Password :"+getPassword());
	   System.out.println("Click on Login Button");
	   System.out.println("User is Logged In");
	}
	

}
