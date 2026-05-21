package week11day0514;

public class Student {
	public String name;
	private int ko;
	// 이 class 안에서만 ko값에 접근 가능 -> hidden 상태
	private int eng;
	private int math;
//	double avg;
	
	
	
	
	public void setEng(int eng) {
		if(eng < 0) {
			System.err.println("eng점수확인필요");
			return;
		}
		this.eng = eng;
		
	}
	
	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	public int getEng() {
		return this.eng;
	}
	
	public void setName(String name) {
		if(name == null || name.length()==0 ) {
			// 이름의 값이 null 이고 && 길이가 0 이하이면 입력할 수 없다 ||
			// null 과 length 자리가 중요한가? -> null 이 아니라면,length를 비교한다 순서이기때문에 꼭!!! 지켜져야한다
			System.err.println("이름확인불가");
			return;
			
		}
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setKo(int ko) {
		// ko를 외부에서 사용하기 위한 과정
		// 접근 못하게 하는 자원을 접근 가능하게 해야하기 때문에 public 설정 필요
		
		if(ko < 0) {
			System.err.println("ko점수확인필요");
			return;
			// ko 값이 음수일시 에러메세지 출력 후 return 으로 종료
		}
		this.ko = ko;
	}
	
	public int getKo() {
		// 점수는 int 정수형이기때문에 void가 아닌 int 로 함수 설정, public
		return this.ko;
	}
	
	
	public void print() {
		double avg = (ko+eng+math)/3.0;
		
		System.out.printf("student name: %s [%d, %d, %d], average: %.2f %n", 
				this.name, this.ko, this.eng, this.math, avg);
		
		// class : 사물의 개념을 기술하는 단위
		
	}
	
	public void print1() {
		System.out.printf("학생이름: %s, 영어학점: %s %n", name, Util.grade(eng));
		
		
	}

}
