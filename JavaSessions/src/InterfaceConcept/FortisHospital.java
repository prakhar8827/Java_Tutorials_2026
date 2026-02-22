package InterfaceConcept;

public class FortisHospital extends Medical implements USMedical, UKMedical, IndianMedical {
	
	static final int MIN_FEE = 50;

	@Override
	public void physioServices() {
		System.out.println("physioServices");
		
	}

	@Override
	public void oncologyServices() {
		System.out.println("oncologyServices");
		
	}

	@Override
	public void dentalServices() {
		System.out.println("dentalServices");
		
	}

	@Override
	public void entServices() {
		System.out.println("entServices");
		
	}

	@Override
	public void pediaServices() {
		System.out.println("pediaServices");
		
	}

	@Override
	public void dermaServices() {
		System.out.println("dermaServices");
		
	}

	@Override
	public void cardioServices() {
		System.out.println("cardioServices");
		
	}

	@Override
	public void orthoServices() {
		System.out.println("orthoServices");
		
	}

	@Override
	public void neuroServices() {
		System.out.println("neuroServices");
		
	}
	
	//Individual
	public void medicalTraining() {
		System.out.println("FH---medicalTraining");
	}
	
	public void pathalogyServices() {
		System.out.println("FH---pathalogyServices");
	}

	//For common method in all 3 interface we need to implement it only single time in class
	@Override
	public void emergencyServices() {
		System.out.println("FH---emergencyServices");
		
	}
	
	//Method Hiding
	public static void billing() {
		System.out.println("FH Medical --- Billing");
	}
	
	//Overriding the default method of USMedical with public
	//Default Method Could only be Written in Interface not in Class
	@Override
	public void medicalInsurance() {
		System.out.println("FH --- Medical Insurance");
	}

	@Override//WHO
	public void covidVacination() {
		System.out.println("FH --- Covid Vaccination");
	}
	
	@Override//Medical
	public void medicalRD() {
		System.out.println("FH --- Medical R&D");
	}

}
