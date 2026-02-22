package EncapsulationConcept;

public class Testbank {

	public static void main(String[] args) {
	
		Bank b = new Bank("Pooja", 50, "12121212", "2312121");
		System.out.println(b.getAadharNumber());
		System.out.println(b.getAge());
		b.openAccount();
		
		Compny.getRevenue();

	}

}
