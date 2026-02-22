package BuilderPattern;

public class AppTest {

	public static void main(String[] args) {

		Application app = new Application();
		
		//Workflow Chain Scenario: Builder Pattern
		
		app.login("naveen@gmail.com","naveen@123")
		        .search("macbook pro")
		              .addToCart("macbook pro 16 inches")
		                     .doPayment("234564343211", 123)
		                            .generateOrder()
		                                  .logout();
		
		app.login("naveen@gmail.com","naveen@123")
		    .logout();
		
		app.login("naveen@gmail.com","naveen@123")
             .search("macbook pro")
                 .addToCart("macbook pro 16 inches")
                       .logout();
		
	}
	//Builder Pattern can be achieved by using this keyword where every
	//method of the class is returning object of that class
	//return this from a function : builder pattern

}
