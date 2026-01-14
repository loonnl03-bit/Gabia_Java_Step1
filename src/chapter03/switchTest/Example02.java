package chapter03.switchTest;

import java.util.Scanner;

public class Example02 {

	public static void main(String[] args) {
		/*
		 * 사용자로부터 요일을 입력받아(1~7) 해당 요일에 어떤 음식을 먹을지 출력하는 프로그램을 작성하세요. 
		 * (월요일:떡볶이,화요일:스파게티,------,일요일:초밥)-->여러분이 먹고싶은거 아무거나
		 */
		Scanner scan = new Scanner(System.in);
		System.out.println("요일을 입력하시오 : ");
		
		int month = scan.nextInt();
		String food;
		
		switch (month) {
		case 1:
			food = "떡볶이";
			System.out.println("월요일은 " + food + " day~");
			break;
		case 2:
			food = "스파게티";
			System.out.println("화요일은 " + food + " day~");
			break;
		case 3:
			food = "텐동";
			System.out.println("수요일은 " + food + " day~");
			break;
		case 4:
			food = "카레";
			System.out.println("목요일은 " + food + " day~");
			break;
		case 5:
			food = "버거킹";
			System.out.println("금요일은 " + food + " day~");
			break;
		case 6:
			food = "맥도날드";
			System.out.println("토요일은 " + food + " day~");
			break;
		case 7:
			food = "짜파게티";
			System.out.println("일요일은 " + food + " day~");
			break;
		
		default:
			System.out.println("밥 먹지 마라~");

		}
	}

}

/*
 * Scanner scan = new Scanner(System.in);
		System.out.print("뭐 먹을까요? ");
		
		String str;
		str = scan.nextLine(); // 요일 입력

		switch (str) {
		case "월요일":
			System.out.println("쌀밥");
			break;
		case "화요일":
			System.out.println("보리밥");
			break;
		case "수요일":
			System.out.println("잡곡밥");
			break;
		case "목요일":
			System.out.println("현미밥");
			break;
		case "금요일":
			System.out.println("전복밥");
			break;
		case "토요일":
			System.out.println("송이밥");
			break;
		case "일요일":
			System.out.println("녹차밥");
			break;
		default:
			System.out.println("잘 못 입력 하셨습니다.");

		}// switch
		*/
