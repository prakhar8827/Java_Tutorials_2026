package WebDriverArch;

public class FirefoxDriver implements WebDriver{

	public FirefoxDriver() {
		System.out.println("Launch Firefox Browser");
	}

	@Override
	public void get(String url) {
		System.out.println("Entering Url :"+url);
	}

	@Override
	public String getTitle() {
		return "Google";
	}

	@Override
	public void click(String element) {
		System.out.println("Clicking on Element "+element);
	}

	@Override
	public void sendKeys(String element, String value) {
		System.out.println("Entering Values :"+value+" info field :"+element);
	}

	@Override
	public void close() {
		System.out.println("Closing Browser");
	}
	
}
