package week10day0507;

public class ex03 {

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.print();
		System.out.println(s1.avg());
		
		Student s2 = new Student();
		s2.name = "홍길동";
		s2.ko = 90;
		s2.eng = 99;
		s2.math = 100;
		
		s2.print();
		System.out.println(s2.avg());

		Student s3 = s2;
		s3.print();
		
	}

}

class Student{
	// 데이터 + 기능  
	String name;
	int ko;
	int eng;
	int math;
	
	public void print(){
		System.out.printf("%s [%d,%d,%d ]%n",name , ko,eng,math);
	}
	public double avg(){
		return (ko+eng+math)/3.0;
	}
}
