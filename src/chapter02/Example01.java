package chapter02;

public class Example01 {

	public static void main(String[] args) {
		// 534개의 책(books)을 학생(students) 30명에게 똑같은 갯수로 나눠줄 때,
		// 학생당 몇개씩 가지고, 최종적으로 몇개 남는지 구해보기
		
		int books=534;
		int students=30;
		
		int stbo=books/students;
		System.out.println("인당 가지게 되는 책 수: "+(stbo));
		
		int bookLeft = (books % students);
		System.out.println("최종적으로 남는 책 수: "+bookLeft);
		// System.out.println("최종적으로 남는 책 수: "+(books-(stbo*students)));
	}

}
