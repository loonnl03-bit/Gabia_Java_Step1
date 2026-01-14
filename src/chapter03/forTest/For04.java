package chapter03.forTest;

public class For04 {

	public static void main(String[] args) {
		
		System.out.println("===0부터 100까지의 수중 홀수의 합을 출력===");
		
		int num;
		int total = 0;
		
		for(num=1;num<=100;num++) {
			
			if(num % 2 == 0) {
				continue; //그냥 가세요(2로 나누었을 때 나머지가 0이면 
				          //조건으로 다시 올라감)
			}
			System.out.print(num+" ");
			total+=num; //total = total+num;
		}//for
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합: " + total);
		System.out.println("-----------------");
		
		int n;
		int sum = 0;
		for(n=1; n<=100;n+=2) {
			System.out.println(n+" ");
			sum+=n;
		}
		System.out.println();
		System.out.println("/n 0부터 100까지의 수중 홀수의 합: " + sum);

		System.out.println("---------------");
		
		int n2;
		int hap=0;
		for(n2=1;n2<=100;n2++) {
				
				if(n2 % 2 == 1) {
					hap+=n2;
				}//if
				System.out.println(n2 + " ");
		}//for

		System.out.print(n2+" ");
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합: " + hap);
	}//main

}
