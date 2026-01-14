package chapter14.linkedList;

import java.util.LinkedList;

public class LinkedList_02 {

	public static void main(String[] args) {

		LinkedList<String> myList = new LinkedList<String>();

		myList.add("a");
		myList.add("b");
		myList.add("c");

		System.out.println(myList);
		myList.add(2, "d");
		System.out.println(myList);

		myList.addFirst("s"); // 제일 앞에
		System.out.println(myList);
		System.out.println(myList.removeLast()); // 마지막 거 빼기
		System.out.println(myList.removeFirst()); // 제일 앞에 거 빼기
		System.out.println(myList);

	}

}
