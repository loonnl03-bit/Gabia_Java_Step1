package chapter08;

import java.util.Scanner;

public class ExampleMain {
	
	public static void main(String[] args) {

	Scanner s = new Scanner(System.in);
	
	System.out.println("정수 A를 입력하세요 : ");
	int a = s.nextInt();	
	System.out.println("정수 B를 입력하세요 : ");
	int b = s.nextInt();	

	Example[] calculators = { new CalPlus(), new CalMinus() };
	
	CalPlus cp = new CalPlus();
	CalMinus cm = new CalMinus();	
	
	System.out.println("CalPlus: "+cp.getResult(a, b));
	System.out.println("CalPlus: "+cm.getResult(a, b));
	System.out.println();
	
	System.out.println("CalPlus(30): "+cp.getResult(20, 10));
	System.out.println("CalMinus(10): "+cm.getResult(20, 10));
	
	// 방법1
	for (Example ca : calculators) {
		System.out.println(ca.getClass().getSimpleName()+": "+ca.getResult(a, b));
	}
	System.out.println();
	
	/* 방법2 : 메서드 활용
	int plus = calc(new CalPlus(),a,b);
	System.out.println("두 수의 합: " + plus);
	int minus = calc(new CalMinus(),a,b);
	System.out.println("두 수의 차: " + minus);
	
	//방법3
	System.out.println("두 수의 합: " + calc(new CalPlus(),a,b));
	System.out.println("두 수의 차: " + calc(new CalMinus(),a,b));*/
	}	
	
}
/*
int n1 = 20;
int n2 = 10;

CalPlus cp = new CalPlus();
cp.getResult(n1, n2);
System.out.println("CalPlus: "+cp.getResult(n1, n2));

CalMinus cm = new CalMinus();
cm.getResult(n1, n2);
System.out.println("CalMinus: "+cm.getResult(n1, n2));
*/