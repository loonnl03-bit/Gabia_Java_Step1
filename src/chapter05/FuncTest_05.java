package chapter05;

import java.util.Scanner;

public class FuncTest_05 {

	public static void EduStep(int step) {
		
		if(step == 1 ) {
			System.out.println("해당하는 스터디 단계는 step1 입니다.");
		}else if(step == 2) {
			System.out.println("해당하는 스터디 단계는 step2 입니다.");
		}else if(step ==3 ) {
			System.out.println("해당하는 스터디 단계는 step3 입니다.");
		}else {
			System.out.println("해당하는 스터디 단계가 없습니다.");
		}
	}
	
	//---------------------------------------
	
	
	
	public static void main(String[] args) {

		//매개변수를 Scanner로 입력 받아서 사용 number
		Scanner scan = new Scanner(System.in);
		System.out.println("입력> ");
		int number = scan.nextInt();
		
		EduStep(number);
	}

}
