package chapter03.whileTest;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu;
		int totalPrice = 0;
		
		while(run) {
			System.out.println("╔═══════════════════════════════════════╗");
            System.out.println("║                                       ║");
            System.out.println("╚═══════════════════════════════════════╝\n");
            System.out.println("1. 커피 주문 | 2. 디저트 주문 | 3. 영수증 출력");
            System.out.println("------------------------------------------");
            System.out.println("선택>> ");
            
            choice = Integer.parseInt(scan.nextLine());
            
            if(choice == 1 ) { //커피 주문
            	System.out.println("주문 수량 : ");
            	count = Integer.parseInt(scan.nextLine());
            	
            	System.out.println("온도 선택 ( 1.HOT / 2.ICE )");
            	temperature = Integer.parseInt(scan.nextLine());
            	
            	System.out.println("사이즈 ( 1.Regular / 2. Large )");
            	size = Integer.parseInt(scan.nextLine());
            	
            	System.out.println("=== 커피 주문 내역 ===");

            	int price = 0;
            	String tempStr = "";
            	String sizeStr = "";
            	
            	if(temperature==1) {
            		tempStr = "HOT 아메리카노 ";
            		price = 4000;
            	}else if(temperature==2) {
            		tempStr = "ICE 아메리카노 ";
            		price = 4500;
            	}else {
            		System.out.println("잘못 입력하셨습니다.");
            		continue;
            	}
            	if(size==1) {
            		sizeStr = "Regular ";
            	}else if(size==2) {
            		tempStr = "Large";
            		price = +500;
            	}else {
            		System.out.println("잘못 입력하셨습니다.");
            		continue;
            	}	
           		}else if(choice ==2) {
    			
    		}
		}
	}

}
