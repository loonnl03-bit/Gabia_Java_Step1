package chapter06;

import java.util.Scanner;

public class UpDownMain_10 {

	public static void main(String[] args) {
		int select;
		boolean check=true;

		// 객체생성
		UpDown updown = new UpDown();
		Scanner scan = new Scanner(System.in);
		while(check) {
			System.out.println("숫자를 입력하세요(1~50): ");
			select = scan.nextInt();
			
			updown.ud(select);
			if(updown.run == false) {
				check = false;
			}
		}
		
	
	}

}
