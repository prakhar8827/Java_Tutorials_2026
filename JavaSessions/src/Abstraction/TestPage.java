package Abstraction;

public class TestPage {

	public static void main(String[] args) {
		
		LoginPage lp1 = new LoginPage();// Parent default cons ---> Child default cons
		LoginPage lp = new LoginPage(10);//Parent default cons ---> Param Child cons
		lp.displayLogo();
		lp.doLogin();
		lp.loading();
		lp.title();
		
		//Cannot create object of abstract class
		//top casting
		//child class object can be referred by abstract parent class reference variable
		Page pg = new LoginPage();
		pg.title();
		pg.displayLogo();
		pg.loading();
		//Overridden method i can access but individual method i can not access
		
		//If parent and child class both are having constructor the preference will be First Parent and Second Child

	}

}
