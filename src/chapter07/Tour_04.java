package chapter07;

import java.util.Scanner;

public class Tour_04{

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("관광객 수 : ");
		int n = scan.nextInt(); //여기가 5 라면
		
		
		
		// 초기화를 통해서 참조 메모리 확보(Guide의 객체 갯수)
		// guide.guest[0] ~ guide.guest[4] 이렇게 적어야 함
		Guide guide = new Guide(n);
		System.out.println();
		System.out.println("관광객 등록");
		
		// 이름 성별
		for(int i=0; i<guide.guest.length; i++) {   //i<n 으로 써도 가능!
			System.out.println("이름 > ");
			String name = scan.next();
			guide.guest[i].setName(name);
			System.out.println("성별 > ");
			String gender = scan.next();
			guide.guest[i].setGender(gender);;
		}

		while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");
			
			int select = scan.nextInt();

			if(select == 1) {
				for(int i=0; i<n ; i++) {
					System.out.println((i+1) + ". 이름 : "+ guide.guest[i].getName()+" | 성별 : " + guide.guest[i].getGender() + " | 목적지 : " + Guide.getPoint());
				}
			}else if(select == 2) {
				System.out.println("어디로 변경하시겠습니까? ");
				Guide.point = scan.next();
				System.out.println(Guide.point+"로 목적지가 변경되었습니다.");
			}else{
				break;
			}
		}
		System.out.println("종료하겠습니다.");
	}

}



/*
outer : while(true) {
System.out.println("1. 관광객 정보");
System.out.println("2. 목적지 변경");
System.out.println("3. 종료");
System.out.print("선택>> ");

int select = scan.nextInt();

switch (select) {
case 1:
	for(int i=0; i<n; i++) {
		System.out.println((i+1)+". 이름: "+guide.guest[i].getName());
		System.out.println((i+1)+". 성별: "+guide.guest[i].getGender());
		System.out.println((i+1)+". 목적지: "+Guide.getPoint());
	}				
	break;
case 2:
	System.out.println("어디로 변경하시겠습니까? ");
	Guide.point=scan.next();
	System.out.println(Guide.point+"로 목적지가 변경되었습니다.");
	System.out.println("----------------------");
	break;
case 3:
	System.out.println("종료");
	break outer;
}//switch
}//while
*/
