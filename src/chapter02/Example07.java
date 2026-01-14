package chapter02;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		// 두 개의 숫자를 입력 받아서 첫 번째(num1) 숫자가 두 번째(num2) 숫자보다
		// 큰지 여부를 출력하는 프로그램을 작성하세요.

		Scanner scan = new Scanner(System.in);
		System.out.print("num1: ");
		int num1=scan.nextInt();
		
		System.out.print("num2: ");
		int num2=scan.nextInt();
		
		//관계 연산자
		boolean isGreaterThen = num1>num2;
		System.out.println("num1이 num2보다 큰가요: " + isGreaterThen);

		//삼항 연산자
		String greater=isGreaterThen ? "num1가 더 큽니다" : "num2가 더 큽니다";
		System.out.println(greater);
		
		//유지니가 쓴 거~
		String result = (num1 > num2) ? "num1가 더 큽니다":"num2가 더 큽니다";
		System.out.println(result);
	}

}
