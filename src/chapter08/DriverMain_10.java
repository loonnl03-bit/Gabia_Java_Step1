package chapter08;

public class DriverMain_10 {

	public static void main(String[] args) {

		Driver driver = new Driver();
		
		Bus bus = new Bus();
		driver.drive(bus);
		//driver.drive(new Bus());
		
		driver.drive(new Taxi());
		
		bus.run();
	}

}
