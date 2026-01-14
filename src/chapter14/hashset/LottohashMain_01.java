package chapter14.hashset;

import java.util.HashSet;
import java.util.Random;
import java.util.TreeSet;

public class LottohashMain_01 {

	public static void main(String[] args) {

		HashSet<Integer> lotto = new HashSet<Integer>();  // 중복 없는 랜덤
		//TreeSet<Integer> lotto = new TreeSet<Integer>();  // 중복 없고 랜덤이면서 정렬까지

		while (true) {

			int v = new Random().nextInt(45) + 1;

			lotto.add(v);

			if (lotto.size() >= 6) {
				break;
			} // if

		} // while
		
		System.out.println(lotto);

	}

}
