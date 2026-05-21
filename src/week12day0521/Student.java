package week12day0521;

// 생성자 함수를 고려해서 만든 class

import week11day0514.Util;

public class Student {
	private String name;
	private int ko;
	private int eng;
	private int math;
	
	
	// default 생성자 함수..
	public Student() {
		// 데이터 초기
		//System.out.println("Student() call...");
		// 
		this("null",0,0,0);
		// name = "공백";
		// ko = 0;
		// eng = 0;
		// math = 0;
	}
	
	public Student(String name) {
		this(name,60,60,60); // 1라인에 있어야 작동, 아래에 있으면 작동 불가능..
		// 바로 아래 생성자 호출 str,int,int,int 함수로 넘김..
		// 아래 this.name... 과 중복..
		// this.name = name;
		// ko = 60;
		// eng = 60;
		// math = 60;
	}
	
	public Student(String name, int ko, int eng, int math) {
		// super(); >> 자동생성..
		this.name = name;
		this.setKo(ko);
		this.setEng(eng);
		this.setMath(math);
	}
	
	public Student(String name, String ko, String eng, String math) {
		this.name = name;
		this.setKo(Integer.parseInt(ko));
		this.setEng(Integer.parseInt(eng));
		this.setMath(Integer.parseInt(math));
	}
	
	

	public void setName(String name) {
		if(name == null || name.length()==0 ) {
			System.err.println("이름확인불가");
			return;
			
		}
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

	
	
	public void setKo(int ko) {
		
		if(ko < 0) {
			System.err.println("ko점수확인필요");
			return;
		}
		this.ko = ko;
	}
	
	public int getKo() {
		return this.ko;
	}
	
	
	
	public void setEng(int eng) {
		if(eng < 0) {
			System.err.println("eng점수확인필요");
			return;
		}
		this.eng = eng;
		
	}
	
	public int getEng() {
		return this.eng;
	}
	
	
	
	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}
	
	
	
	
	
	public void print() {
		double avg = (ko+eng+math)/3.0;
		
		System.out.printf("student name: %s [%d, %d, %d], average: %.2f %n", 
				this.name, this.ko, this.eng, this.math, avg);
		
		
	}
	
	public void print1() {
		System.out.printf("%s, 영어학점: %s %n", name, Util.grade(eng));
		
		
	}

}
