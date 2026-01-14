package chapter11;

public class FunInterMain_07 {

	public void test() {

		// FunInter fi = new FunInter()으로도 가능한데 앞에있는 FunInter fi 는 생략 가능
		new FunInter() {
			@Override
			public void printData() {
				System.out.println("목요일!");

			}// printData

		}.printData(); //객체명 대신 메서드 호출

	}// test

	public FunInterMain_07() {
		FunInterMain_07 funinter = new FunInterMain_07();
		funinter.test();
	}
}
