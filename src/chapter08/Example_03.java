package chapter08;

import java.util.Scanner;

public class Example_03 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("공격력을 입력하세요 : ");
		int a = s.nextInt();
		
		//
		System.out.println("전사의 스킬: " + useSkill(new Warrior(),a));
		System.out.println("마법사의 스킬: " + useSkill(new Mage(),a));
	
	}

	//--------------------------------
	//메서드(다형성이 핵심)
	public static int useSkill(Character c, int dmg) {
		return c.attack(dmg);

		
	}
	
	
}
