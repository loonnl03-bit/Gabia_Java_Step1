package chapter15.hashmap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapMain_05 {

	public static void main(String[] args) {

		// #1.Collections.synchronizedMap 객체 생성 및 데이터 추가
		Map<String, Integer> inventory = Collections.synchronizedMap(new HashMap<>());

		inventory.put("apple", 50);
		inventory.put("banana", 30);
		inventory.put("grape", 20);
		inventory.put("mango", 10);

		// 상품 재고 출력
		System.out.println("---------상품 재고 출력---------");
		for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue() + "개");
		}

		// 특정 상품의 재고 확인
		Scanner scan = new Scanner(System.in);
		System.out.print("\n재고를 확인할 상품명을 입력하세요 : ");
		String product = scan.nextLine(); // Key

		if (inventory.containsKey(product)) {
			System.out.println(product + "의 재고는: " + inventory.get(product) + "개 입니다");
		} else {
			System.out.println("해당 상품은 재고가 없습니다.");
		}

		// 재고 상품 업데이트
		System.out.println("\n재고를 확인할 상품명을 입력하세요 : ");
		String updateProduct = scan.nextLine(); // Key(mango)

		if (inventory.containsKey(updateProduct)) {
			System.out.println("추가할 수량을 입력하세요");
			int addQuantity = scan.nextInt(); // value(50)
			inventory.put(updateProduct, inventory.get(updateProduct) + addQuantity);
			System.out.println(updateProduct + "의 재고는 현재 "+ inventory.get(updateProduct)+"개 입니다,");
		}else {
			System.out.println("해당 상품은 재고에 없습니다.");

			/*
			System.out.println("수량을 입력하세요.");
			int newaddQuantity = scan.nextInt();
			inventory.put(updateProduct, newaddQuantity);
			*/
			
			
		}

	}
}
