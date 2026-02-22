package SuperKeyword;

public class Browser {
	
	String name;
	double version;
	
	public void addBrowser(String name, double version) {
		System.out.println(" Initializing Values ......");
		this.name = name;
		this.version = version;
	}

	public static void main(String[] args) {
		Browser br = new Browser();
		br.addBrowser("chrome", 124.55);

	}
	
	//this keyword can't be used inside static methods.
	//When a constructor is calling an other constructor, it's called constructor chaining.
	//this and super keyword can be used for constructor chaining.

}
