package chapter09;

public class Wizard extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("지팡이로 공격@");
	}

	@Override
	protected void useUItimate() {
		System.out.println("뾰로롱");
	}

}
