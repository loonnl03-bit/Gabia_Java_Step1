package chapter06;

import java.util.Random;

public class UpDown {
	
	int ran= (int)(Math.random()*50)+1;
	int count=1;
	boolean run = true;
	
	public void ud(int num) {
		//랜덤
		if(num==ran) {
			System.out.println(count+"회 만에 정답!");
			run = false;
		}else if(num <ran ) {
			System.out.println("UP");
		}else if(num>ran) {
			System.out.println("DOWN");
		}
		count++;  //n회 만에 정답 에 들어가는 n에 ++해주는 단계
	}
}
