package InterfaceConcept;

public interface USMedical extends WHO{
	
	int MIN_FEE = 10;
	//Interface variables are by default static and final in nature
	
	//only method declaration : no method body
	//only method prototype
	//abstract methods are only allowed in interfaces
	//cannot create the object of the interface : initiation is not allowed
	//cannot create constructor of an interface
	//Can i have method with body inside interface ? - YES
	//After JDK 1.8 :
	//We can have method with body but it could be a static method only
	public static void billing() {
		System.out.println("US Medical --- Billing");
	}
	
	//Can have a non static method with method body but it should written with default keyword
	//Can we override a default method of interface - YES
	default void medicalInsurance() {
		System.out.println("US --- Medical Insurance");
	}
	
	public void physioServices();
	
	public void oncologyServices();
	
	public void dentalServices();
	
	public void emergencyServices();
	
	//private non static method : abstract : not allowed
	//private void freeMedical();
	
	//final method with abstract nature : not allowed
	//public final void medicalResults();
	
	//Class - Class = extends
	//Interface - Interface = extends
	//Class - Interface = implements
	
	//We can overload interface methods

}
