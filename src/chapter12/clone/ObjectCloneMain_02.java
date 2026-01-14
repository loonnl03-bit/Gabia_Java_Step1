package chapter12.clone;

public class ObjectCloneMain_02 {

	public static void main(String[] args) {
		
		Circle circle = new Circle(10, 20, 30);
		//Circle circleCopy = (Circle) circle.clone();
		// String str = new String("H");
		
		System.out.println(circle);
	//	System.out.println(circleCopy);
		// System.out.println(str);s
		
		//hash
		System.out.println(System.identityHashCode(circle));
		//System.out.println(System.identityHashCode(circleCopy));
		
	}

}
