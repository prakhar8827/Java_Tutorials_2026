package javasessions;

public class B {

	public static void main(String[] args) {
		System.out.println("B - main");
		A.main(args);
	}
// It will give stack overflow error
//Stack follows the concept of LIFO
}
