package chapter03.switchTest;

public class SwitchCase01 {

	public static void main(String[] args) {

		int ranking = 5;
		char medalColor;
		
		switch (ranking) {
		case 1: {
			medalColor='G';
			break; //쓰지 않으면 뒤에 있는 것도 다 읽어 버리니까 꼭 써줘야함	
		}case 2: {
			medalColor='S';
			break;	
		}case 3: {
			medalColor='B';
			break;	
		}
		default:
			medalColor='A';
		} //switch
		
		System.out.println(ranking + "등 매달은 " + medalColor + "입니다");
	}

}
