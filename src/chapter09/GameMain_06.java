package chapter09;

public class GameMain_06 {

	public static void main(String[] args) {
		System.out.println("===전사 전투===");
		gm(new Warrir());

		System.out.println();
		System.out.println("===마법사 전투===");
		gm(new Wizard());

		/*
		 * System.out.println("====전사 전투====");
		 * GameCharacter warrir = new Warrior();
		 * warrir.fight(); 
		 * System.out.println("\n====마법사 전투===="); 
		 * GameCharacter wizard = new Wizard(); wizard.fight();
		 */

	}

	public static void gm(GameCharacter figth) {
		figth.fight();
	}

}
