package chapter04;

public class ArrayTest_07 {

	public static void main(String[] args) {


		//이차원 배열
		int arr[][]=new int[2][3];
		int n=0;
		int arr1[][]= {{1,2,3},{4,5,6}};
		
		for(int i=0; i<arr.length;i++) {
			for(int j=0; j<arr[i].length;j++) {
				n++; //1
				System.out.print((arr[i][j]=n)+" ");
			}//for
			System.out.println();
		}//for
		
		System.out.println("-------------------");
		System.out.println(arr.length+"행");
		System.out.println(arr[1].length+"열");
		System.out.println("-------------------");
	}

}
