package SuperKeyword;

public class BMW extends Car{
	
	int speed = 300;
	
	@Override
	public void start() {
		System.out.println("BMW---Start");
		super.start();//this will call parent class method
		super.refuel();
	}
	
	
	public void autoParking() {
		System.out.println("BMW---autoparking");
	}
	
	public void displaySpeed() {
		System.out.println("BMW Speed is "+speed);
		System.out.println("Parent Speed :"+super.speed);//this will call the immediate parent, 
		//if you don't see in the immediate parent then only it will go to the grand parent
	}

}
