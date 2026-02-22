package javasessions;

public class Student {
	
	String name;
	int age;
	String subject[];

	public static void main(String[] args) {
		
		Student s1 = new Student();
		
		s1.name = "Shivangi";
		s1.age = 28;
		
		s1.subject = new String[4];
		s1.subject[0] = "java";
	}

}
