package javasessions;

public class Browser {
	
	public void click(String element) {
		System.out.println("Click on the element "+element);
	}
	
	public void sendKeys(String element, String value) {
		System.out.println("Entering Values :"+value+" into the element :"+element);
	}
	
	public String getTitle() {
		return "Google";
	}
	
	//WAF : launchBrowser(String browserName)
	//browserName: chrome, firefox, safari, edge
	//return : success message and return boolean(true/false)
	
	public boolean launchBrowser(String browserName) {
		System.out.println("browser name :"+browserName);
		boolean flag = true;
		
		switch(browserName.toLowerCase().trim()) {
		
		case "chrome":
			System.out.println("launch google chrome");
			break;
		case "firefox":
			System.out.println("launch firefox");
			break;	
	    case "safari":
		    System.out.println("launch safari");
		    break;
	    case "edge":
		    System.out.println("launch edge");
		    break;
	    default:
		    System.out.println("please pass the correct browser name");
		    flag = false;
		    break;
		}
		return flag;
	}

	public static void main(String[] args) {
		
		Browser obj = new Browser();
		boolean exec = obj.launchBrowser("ie");
		System.out.println(exec);
		
		if(exec) {
			System.out.println("enter the URL");
		}

	}

}
