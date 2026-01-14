package chapter03.forTest;

public class For09 {

	public static void main(String[] args) {
		
		System.out.println("=== 연필 ===");
		
		for(int i=1 ; i<=5 ; i++) {
				System.out.println("연필" + i + "개: " + (i*500) + "원");
			}
			System.out.println();
			
			System.out.println("=== 공책 ===");
		for(int k=1 ; k<=5 ; k++) {
				System.out.println("공책" + k + "개: " + (k*1000) + "원");
			}
			System.out.println();
			
			System.out.println("=== 지우개 ===");
		for(int j=1 ; j<=5 ; j++) {
				System.out.println("지우개" + j + "개: " + (j*300) + "원");
			}
			System.out.println();
		}

	}
		/* 상품 종류 결정
		 
		 for (int item = 1; item <=3; item++){
		 
		String name = "" ;
		int price = 0;
		
		if(item == 1){
			name = "연필" ;
			price = 500;
		} else if (item==2){
			name = "공책" ;
			price = 1000;			
		} else {
			name = "지우개" ;
			price = 300;			
		}
		System.out.printIn("===" + name + "===");
		
		for(int count = 1; count <=5 ; count++){
			System.out.printIn(name + "" + count + "개: " + (price*500));
		}
		System.out.printIn();
}
}
*/