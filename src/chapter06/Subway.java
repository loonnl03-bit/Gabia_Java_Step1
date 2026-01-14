package chapter06;

public class Subway {

	// 멤버변수
	public String lineNumber;
	int passengerCount;
	int money;
	
	public Subway() {
		// TODO Auto-generated constructor stub
	}
	
	// 생성자 오버로딩
	public Subway(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	
	// 메서드
	public void take(int money) { // 승객이 낸 돈
		this.money += money; // 지하철의 수입
		passengerCount++; // 승객의 수 증가
	}
	
	public void showinfo() {
		System.out.println("지하철 " + lineNumber + "호선의 승객은 " + passengerCount + 
				"명이고, 수입은 " + money + "원 입니다.");
	}
	
}
