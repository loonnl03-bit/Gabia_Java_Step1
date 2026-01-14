package chapter05;

import java.util.Arrays;

import javax.swing.JOptionPane;

public class MyLotto {

	public static void main(String[] args) {		
		int number = Integer.parseInt(JOptionPane.showInputDialog("원하는 로또 구매횟수를 입력하세요"));
		int cnt = 0;
		System.out.println("==== 이번주 로또 예상번호 ====");

		while (number > cnt) {
			System.out.print("[" + (cnt + 1) + "]: ");
			int[] lotto = new int[6];
			int index = 0;   //첨자
			
			//로또 6개 출력
			while(index < 6);{
				int num = (int)(Math.random()*45) + 1 ;
				//중복체크
				if(!contains(lotto, num)) {
					lotto[index++]=num;
				}//if
			}//while
		
			Arrays.sort(lotto);
			
			for(int num:lotto) {
				System.out.println(num + " ");
			}
			System.out.println();
			cnt++;
		}//while
	}//main

	// ----------------------------------------
	
	//중복 검수
	
	public static boolean contains(int[]arr, int num) {
		
		for(int i:arr) {
			if(i == num	) { //배열방에 있는 것과 방금 받은 숫자
				return true; //중복 발견
			}//if
		}//for
		
		return false; //중복숫자 없음
	}
}//class
