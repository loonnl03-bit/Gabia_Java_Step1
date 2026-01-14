package chapter07;

import java.util.Scanner;

public class Guide {

	//멤버변수
	static String point;
	Guest[] guest;  // String[] str = new String [5];
	Scanner scan;
	
	//생성자
	public Guide() {
		// TODO Auto-generated constructor stub
	}
	
	// String str; 은 Null 이지만 , =""; 으로 하면 공백
	public Guide(int n) {
		// point = 목적지
		point = "발리";
		
		// 관광객수 만큼 메모리 참조공간 확보
		guest = new Guest[n];  //null
		
		// null 대신 객체 선언 , 초기화
		for(int i=0; i<n ; i++) {
			guest[i] = new Guest();
			
		}//for
		
	}//Guide
	
	public static String getPoint() {
		return point;
	}
	
}
