package chapter14.stack;

import java.util.Stack;

public class CoinMain_03 {

	public static void main(String[] args) {
		
		Stack<Coin> coinBox = new Stack<Coin>();
		
		coinBox.push(new Coin(200000));
		coinBox.push(new Coin(5000000));
		coinBox.push(new Coin(1000000));
		coinBox.push(new Coin(50000));
		coinBox.push(new Coin(300000));
		
		//System.out.println(coinBox.isEmpty());  // 비어있는지 물어본 것 = false(들어있당)
		//System.out.println(!coinBox.isEmpty()); // 위의 반대. 안 비어있지? = ㅇㅇ
		
		while(!coinBox.isEmpty()) {
			Coin coin = coinBox.pop();
			System.out.println("꺼내온 돈: "+coin.getValue());
			
		}
		
	}

}
