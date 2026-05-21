package week11day0514;

public class Util {
	// 메소드 오버로딩 : 같은 이름의 메소드가 여러개 존재 가능
	// 단 조건 매개변수의 갯수 또는타입이 달라야 함
	
	public static char grade(int jumsu) {
		char grade = 'F';
		switch(jumsu/10) {
			case 10:
			case 9:
				grade = 'A';
				break;
			case 8:
				grade = 'B';
				break;
			case 7:
				grade = 'C';
				break;
			case 6:
				grade = 'D';
				break;
			default:
				grade = 'F';
			// 초기값이 F로 설정되어 있기 때문에 디폴트 F가없어도 나
		}
		
		return grade;
		
	}
	
	

}
