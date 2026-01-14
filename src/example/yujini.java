package example;

import java.util.Scanner;

public class yujini {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		boolean run = true ;
		int total=0;
		int balance = 0;
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			int num = Integer.parseInt(scan.nextLine());
			if(num<=0 || num>4) {
				System.out.println("잘못 입력하셨습니다.");
				System.out.println(" ");
				break;
			}
			switch (num) {
			case 1:
				System.out.print("예금액> ");
				int money=Integer.parseInt(scan.nextLine());
				
				if(money<0) {
					System.out.println("잘못된 입력입니다");
				} else {balance+=money;
				}
				System.out.println("");
				break;
			case 2:
				System.out.print("출금액> ");
				int money2=Integer.parseInt(scan.nextLine());
				
				if(money2<0) {
					System.out.println("잘못된 입력입니다");
				}else if(money2>balance) {
					System.out.println("잔액이 부족합니다.");
				}else {balance-=money2;
				}
				System.out.println("");
				break;
			case 3:
				System.out.println("잔액> "+balance);
				System.out.println("");
				break;
			default:
				run=false;
				}//switch
			
		}//while
		System.out.println("");
		System.out.println("시스템 종료");
	}
}