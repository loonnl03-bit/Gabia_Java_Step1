package chapter03.whileTest;

public class WhileTest01 {

	public static void main(String[] args) {

		while (true) {
		
			int num = (int)(Math.random()*6)+1; //1 ~ 6 랜덤
			System.out.println("주사위의 눈: " + num);
			
			if(num==6) {
				break;
			}//if
			
		}//while
		System.out.println("프로그램 종료");
		
	}//main

}//c
