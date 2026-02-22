package EncapsulationConcept;

public class Browser {
	
	public void launchBrowser() {
		System.out.println("launchBrowser");
		checkRAMSize();
		checkBrowserUpdates();
		verifyStorage();
		checkBrowserPolicy();
	}
	
	private void checkRAMSize() {
		System.out.println("checkRAMSize");
	}
	
	private void checkBrowserUpdates() {
		System.out.println("checkBrowserUpdates");
	}
	
	private void verifyStorage() {
		System.out.println("verifyStorage");
	}
	
	private void checkBrowserPolicy() {
		System.out.println("checkBrowserPolicy");
	}

}
