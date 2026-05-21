package week12day0521;

import week11day0514.Student;
// 서로 다른 패키지에서 클래스 가져와서 사용하기 위해 import
// class 가 public 형식이어야 가능함 (중요)

public class ex01 {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.name = "";
		// name 변수는 private 로 설정했기 때문에 다른 package class 에서 수정 불가
		// 사용하기 위해서는 -> public 으로 변경해야 함
		
		s1.print();
	}

}
