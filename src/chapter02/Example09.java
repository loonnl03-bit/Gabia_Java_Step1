package chapter02;

import java.util.Scanner;

public class Example09 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 게임 점수를 입력받으세요.
		 * 2. 점수가 80점 이상이면 골드 레벨, 그렇지 않으면 실버 레벨입니다.
		 * 3. 삼항연산자를 사용하여 레벨을 판정하세요.
		 * 4. "⭐ 골드 레벨!" 또는 "🥉 실버 레벨"을 출력하세요.
		 */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("게임 점수를 입력하시오: ");
		int num=scan.nextInt();
		
		// boolean isHighScore = num >= 80;
		// String level = isHighScore ? "⭐ 골드 레벨!" : "🥉 실버 레벨";
		String result = num >= 80 ? "⭐ 골드 레벨!" : "🥉 실버 레벨";
		System.out.println(result);
		
		scan.close(); //해주는 게 좋음~
	}

}
