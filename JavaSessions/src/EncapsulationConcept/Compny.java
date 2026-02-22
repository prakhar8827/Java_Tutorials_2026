package EncapsulationConcept;

public class Compny {
	
	//If a class is having a private constructor, it's object can't be created
	private Compny() {}
	
	//For a class with private constructor, all the methods should be static
	
	public static void getRevenue() {
		System.out.println("get rev");
	}

}
