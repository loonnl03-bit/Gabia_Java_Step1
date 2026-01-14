package chapter09;

public class CarMain_05 {

	public static void main(String[] args) {
		car(new AICar());
		car(new ManualCar());
		
		System.out.println();
		
		AICar mycar=new AICar();
		mycar.run();
		
	}
	public static void car(Car run) {
		run.drive();
	}
}
