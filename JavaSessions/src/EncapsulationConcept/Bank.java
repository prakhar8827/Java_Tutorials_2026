package EncapsulationConcept;

public class Bank {

	private String name;
	private int age;//age >= 15
	private String aadharNumber;
	private String phone;
	
	public Bank(String name, int age, String aadharNumber, String phone) {
		this.name = name;
		if(age>=15) {
		this.age = age;
		}
		this.aadharNumber = aadharNumber;
		this.phone = phone;
	}
	
	//the use of getter is to get the value
	//the use of setter is to set or update the value

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if(age>=15) {
		this.age = age;
		}
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	//Bussiness Logic
	public void openAccount() {
		if(this.age>=15) {
			System.out.println("Opening the Account...");
		}else {
			System.out.println("age is less than 15, plz provide the age certificate, age should be greater than 15");
		}
	}
	
	
}
