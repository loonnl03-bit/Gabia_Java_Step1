package chapter05;

public class Example02 {

	public static int sum(int a, int b) {		
		return a+b;
		
	
	}
	public static void total(int a, int b) {
		System.out.println("void 메소드 출력 : "+(a+b));
	}
	
	public static void main(String[] args) {
		int num1 = 10;
		int num2 = 20;
		
		
		//변환값이 있는 메서드
		int result=sum(num1, num2);
		System.out.println("반환값 출력: " + result);
		
		//반환값이 없는 메서드
		total(num1, num2);
	}//main

}//class
