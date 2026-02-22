package InterfaceConcept;

public class TestHospital {

	public static void main(String[] args) {
		
		FortisHospital fh = new FortisHospital();
		fh.cardioServices();
		fh.dentalServices();
		fh.dermaServices();
		fh.entServices();
		fh.medicalTraining();
		fh.neuroServices();
		fh.oncologyServices();
		fh.orthoServices();
		fh.pathalogyServices();
		fh.pediaServices();
		fh.physioServices();
		fh.emergencyServices();
		
		fh.medicalNews();
		fh.medicalRD();
		
		USMedical.billing();//static method
		FortisHospital.billing();//static method
		
		System.out.println(USMedical.MIN_FEE);//10
		System.out.println(FortisHospital.MIN_FEE);//50
		
		fh.covidVacination();
		
		//top casting
		//Child Class object can be referred by parent interface reference variable
		//reference type check will be failed for methods created inside UK & Indian Medical
		//reference type check will also be failed for individual methods created inside Fortis Hospital
		//I can only access USMedical methods
		USMedical us = new FortisHospital();
		us.oncologyServices();
		us.physioServices();
		us.dentalServices();
		us.emergencyServices();

		//down casting is not allowed
	}

}
