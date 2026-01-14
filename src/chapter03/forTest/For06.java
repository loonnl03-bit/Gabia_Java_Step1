package chapter03.forTest;

public class For06 {

	public static void main(String[] args) {
		// 1에서부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하세요.
		
		int num;
		int total = 0;
		
		for(num=1; num<=100 ; num++) {
			
			if(num % 3 == 0) {
				total+=num;
			}//if
		}//for
	
		System.out.println("1부터 100까지의 수 중에서 3의 배수의 합은" + total + "입니다.");
	}

}
