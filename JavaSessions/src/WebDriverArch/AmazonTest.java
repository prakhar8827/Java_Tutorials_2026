package WebDriverArch;

public class AmazonTest {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		//ChromeDriver driver = new ChromeDriver();
		
		//cross browser logic : top casting
		String browserName = "firefox";
		//WebDriver driver = null;
		
		switch(browserName.trim().toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
			
		default:
			System.out.println("Please pass the right browser "+browserName);
			break;
		}
		
		driver.get("https://www.google.com");
		
		String title = driver.getTitle();
		System.out.println(title);
		
		driver.sendKeys("searchfield", "Automation");
		driver.click("searchIcon");
		
		driver.close();
		
		//WebDriver is an Interface why it can't be an abstract class ?
		//For Interface all methods are by default abstract in nature but for abstract class it can have 
		//both abstract and non-abstract methods so id WebDriver is made as an abstract class it have liberty to
		//make some business logic in non abstract method.
		
		//Multiple inheritance is not allowed in class and since Interface 
		//can have multiple inheritance since methods are defined in multiple interfaces
	}

}
