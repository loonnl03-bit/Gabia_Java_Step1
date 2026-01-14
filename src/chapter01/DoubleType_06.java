package chapter01;

public class DoubleType_06 {

	public static void main(String[] args) {

		// 정수와 실수중 크기가 같다면 어디로 넘어갈까~
		int aVal = 10;
		float bVal = 10.5f;

		// int result1=aVal+bVal; //ERROR 더 정밀한 걸로 넘어가기 때문에 float
		float result2 = aVal + bVal;

		// 타입확인
		System.out.println(
				((Object) (aVal + bVal)).getClass().getName());
		System.out.println("aVal+bVal: " + result2);
		System.out.println("aVal+bVal: " + (aVal + bVal));

	}

}
