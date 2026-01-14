package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInfoMain_05 {

	public static void main(String[] args) {
		String idd;
		String pw;
		
		// UserInfo타입의 ArrayList -> arr
		ArrayList<UserInfo> arr = new ArrayList<UserInfo>();
		
		while(true) {
			System.out.println("아이디 생성(exit입력시 종료): ");
			
			Scanner scan = new Scanner(System.in);
			idd = scan.nextLine();
			
			if(idd == "exit") {
				System.out.println("프로그램이 종료됩니다.");
				return;
			}
			System.out.println("패스워드 입력: ");
			pw = scan.nextLine();
			System.out.println();
			System.out.println("-----------------------");
		}
	}

}
