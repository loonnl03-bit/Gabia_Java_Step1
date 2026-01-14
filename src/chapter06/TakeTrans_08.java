package chapter06;

public class TakeTrans_08 {

	public static void main(String[] args) {
		
		
		// 학생 2명 생성(studentJames, studentTom)
		
		StdInfo studentJames = new StdInfo("Jamse", 20000);
		StdInfo studentTom = new StdInfo("Tom", 23000);

		// studentJames가 100번 bus 타기
		Bus bus100 = new Bus(100);
		studentJames.takeBus(bus100);
		
		//학생 잔액 확인
		studentJames.showinfo();
	
		//버스 수입
		bus100.showinfo();
		System.out.println("-------------------------------");
	
		
		// studentTom가 999번 bus 타기
		Bus bus999 = new Bus(999);
		studentTom.takeBus(bus999);
		
		//학생 잔액 확인
		studentTom.showinfo();
		
		//버스 수입
		bus999.showinfo();
		System.out.println("-------------------------------");
	
		Subway subwayOrange = new Subway("3");  //지하철 만들깅
		studentJames.takeSubway(subwayOrange);  //James가 지하철에 탐  

		studentJames.showinfo();  //James의 잔액
		subwayOrange.showinfo();  //지하철의 수익

		studentTom.takeSubway(subwayOrange);    
		
		studentTom.showinfo();  
		subwayOrange.showinfo();  

		System.out.println("-------------------------------");
		
		Subway subwayGreen = new Subway("2"); 
		studentTom.takeSubway(subwayGreen);  

		studentTom.showinfo();  
		subwayGreen.showinfo();  
	}

}
