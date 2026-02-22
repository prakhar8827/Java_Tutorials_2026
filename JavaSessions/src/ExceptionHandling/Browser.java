package ExceptionHandling;

public class Browser {
	
	//amazon app
	public void search() {
		System.out.println("Search method");
		cart();
	}
	
	//amazon app
	public void cart() {
		System.out.println("cart method");
		try {
			bankPayment();
		}catch(ArithmeticException e) {
			e.printStackTrace();
			System.out.println("Some Exception is coming....");
		}
	}
	
	//HDFC Bank Application 3rd Party System
	public void bankPayment() throws ArithmeticException {
		System.out.println("Bank Payment Method");
		int i = 9/0;
	}

	//Caller Method : User Method : We should never use try catch in main()
	public static void main(String[] args) {
		
		Browser br = new Browser();
		br.search();
		System.out.println("Bye..!");

	}
	//the purpose of throws keyword is to bypass the exception or supply it from one method to another

}
