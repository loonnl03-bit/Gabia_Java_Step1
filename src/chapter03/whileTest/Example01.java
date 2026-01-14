package chapter03.whileTest;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		/* 사용자가 "no"를 입력하기 전까지 
		계속해서 메시지를 입력받고, 출력하는 프로그램을 만들어보세요.
		(do-while사용)*/
		Scanner scan = new Scanner(System.in);
		System.out.println("메세지를 입력하세요 : ");
		System.out.println("종료하려면 NO를 입력하세요");
		
		String inputString;
		
		do {//언제까지 수행하느냐를 적음 -> no가 나오기 전까지
				System.out.println(">");
				inputString=scan.nextLine();
				System.out.println(inputString);
		}while(!inputString.equals("NO"));

		System.out.println();
		System.out.println("프로그램 종료");
		
	}//m

}//c
