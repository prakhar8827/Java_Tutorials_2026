package ExceptionHandling;

public class FinallyBlock {

	public static void main(String[] args) {
		
		System.out.println("A");
		System.out.println("B");
		
		try {
			int i = 9/0;
		}catch(ArithmeticException e) {
			System.out.println("AE is coming....");
		}finally {
			System.out.println("I am in Finally Block");
		}
		System.out.println("Bye");
		
	}
	
	//Either Exception is coming or not, if something is written inside finally block it will always execute
	//For Finally block try block is mandatory
	
	//UseCase
	
	//1. Make the DB Connection : un, pwd, ip:port, try-catch
	//2. Hit the sql query : try-catch
	//3. Result form DB : try-catch
	//4. Display the data on UI : try-catch
	//5. Logout
	
	//finally{
	//Close the connection with DB
	//}
	
	//reading form excel file

}
