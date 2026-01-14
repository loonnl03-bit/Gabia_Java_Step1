package chapter06;

public class MyDateMain {

	public static void main(String[] args) {
		
		MyDate_03 date = new MyDate_03(); //객체
		
		date.year=2025;
		date.month=12;
		date.day=30;
		
		System.out.println(date.year+"년 "+date.month+"월 "+date.day+"일");
	}

}
