package BuilderPattern;

public class Application {
	
	public Application login() {
		System.out.println("Login to app...");
		return this;
	}
	
	public Application login(String un, String pwd) {
		System.out.println("Login to app with :"+un+" "+pwd);
		return this;
	}
	
	public Application search(String productName) {
		System.out.println("Searching the Product "+productName);
		return this;
	}
	
	public Application search(String productName, int price) {
		System.out.println("Searching the Product "+productName+ " "+" Price "+price);
		return this;
	}
	
	public Application addToCart(String productName) {
		System.out.println(" Adding to Cart "+productName);
		return this;
	}
	
	public Application doPayment(String cc, int cvv) {
		System.out.println("Making Payment using CC :"+cc+" "+cvv);
		return this;
	}
	
	public Application generateOrder() {
		System.out.println("Your Order Id is :"+12345);
		return this;
	}
	
	public Application logout() {
		System.out.println("logout");
		return this;
	}

}
