package chapter10.Interface;

public class MyClassMain_04 {

	public static void main(String[] args) {
		
		MyClass mClass = new MyClass();
		
		X xclass = mClass;
		xclass.x();
		
		Y yclass = mClass;
		yclass.y();

		MyInterface iclass = mClass;
		iclass.myMethod();
		
		iclass.x();
		iclass.y();
		
	}

}
