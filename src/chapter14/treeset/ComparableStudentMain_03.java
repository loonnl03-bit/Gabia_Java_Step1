package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableStudentMain_03 {

	public static void main(String[] args) {
		
		// students
		List<Student> students = new ArrayList<Student>();

		students.add(new Student("Alice", 80));
		students.add(new Student("Bob", 94));
		students.add(new Student("Charlie", 68));
		
		// Comparable 을 사용한 정렬메서드
		Collections.sort(students);
		
		System.out.println("학생들의 점수를 기준으로 오름차순 정렬");
		for(Student student : students) {
			System.out.println(student);
		}
	}

}
