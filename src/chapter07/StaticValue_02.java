package chapter07;

public class StaticValue_02 {
	
	int a;
	static int b;
	
	public static int serialNum = 10000;
	int studentID;
	String StudentName;
	int grade;
	String address;

	public String getStudentName() {
		return StudentName;
	}

	public void setStudentName(String studentName) {
		StudentName = studentName;
	}

	public static int getSerialNum() {
		return serialNum;
	}
	
}
