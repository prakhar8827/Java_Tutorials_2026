package InheritanceConcept;

public class TestCar {

	public static void main(String[] args) {
		
		BMW b = new BMW();
		b.start();//Overridden // Here preference will always be given to child class method
		b.stop();// Inherited
		b.autoParking();//Individual
		b.refuel();//Inherited
		System.out.println(b.speed);
		b.engine();
		b.bmwLoading();
		System.out.println(b.price);
		b.cruiceControl();
		
		System.out.println("----------");
		
		Car c = new Car();
		c.start();
		c.stop();
		c.refuel();
		System.out.println(c.speed);

		System.out.println("----------");
		
		Vehicle vh = new Vehicle();
		vh.engine();
		
		System.out.println("----------");
		
		//Child class object can be referred by Parent Class reference variable : top casting/up casting
		//Can access all the overridden and inherited methods only
		//but cannot access individual method - reference type check will be failed
		
		Car c1 = new BMW(); //Is a relationship
		c1.start();
		c1.stop();
		c1.refuel();
		//c1.autoparking(); - BMW method this can't be accessed as reference type check is mismatched here
		
		//Down Casting
		//Parent Class object can be referred by child class reference variable
		//BMW b1 = new Car(); // not allowed in java
		//BMW b1 = (BMW) new Car(); // ClassCastException
		
		System.out.println("----------");
		
		//Child class object can be referred by grand parent class reference variable - IS A relationship
		Vehicle v2 = new BMW();
		v2.engine();
	}

}
