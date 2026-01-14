package chapter06;

public class CarMain {

	public static void main(String[] args) {

		Car_04 MyCar = new Car_04();
		
		System.out.println("제작회사> "+MyCar.company);
		System.out.println("모델명> "+MyCar.model);
		System.out.println("색상> "+MyCar.color);
		System.out.println("최고속도> "+MyCar.maxSpeed);
		System.out.println("현재속도> "+MyCar.speed);

		MyCar.speed = 60;
		System.out.println("현재속도> "+MyCar.speed);
	}

}
