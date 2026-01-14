package chapter03.switchTest;

public class SwitchCase05 {

	public static void main(String[] args) {

		int num = (int)(Math.random()*10+1);
		//System.out.println(num);
		
		switch (num) {
		case 1:  
			System.err.println("10을 획득하셨습니다.");
			break;
		case 2:
			System.err.println("50점 획득하셨습니다.");
			break;
		case 3:
			System.err.println("점수를 획득하지 못했습니다.");
			break;
			
		default:
			System.err.println(num + "점수를 획득하셨습니다.");;
		}
	}

}
