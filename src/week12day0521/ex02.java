package week12day0521;

// 상속 & 생성자함수..

public class ex02 {
	public static void main(String[] args) {
		
		Student s1 = new Student("홍길동");
		s1.print();
		
		Student s2 = new Student("김길동");
		s2.print();
		
		Student s3 = new Student();
		s3.print();
		
		Student s4 = new Student("고길동", 90,98,95);
		s4.print();
		
		// str to int
		Student s5 = new Student("박길동", "90","84","72");
		s5.print();
		
	}

}
