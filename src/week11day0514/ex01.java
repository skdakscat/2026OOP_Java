package week11day0514;

public class ex01 {
	public static void main(String[] args) {
		
		Student s1 = new Student();
		s1.print();
		
		Student s2 = new Student();
		// s2.name = "홍길동";
		s2.setName("홍길동");
		// s2.ko = 90;
		s2.setKo(-90);
		// s2.eng = 93;
		s2.setEng(93);
		// s2.math = 87;
		s2.setMath(87);
		s2.print();
		s2.print1();
		
		// encapsulation(캡슐화) : data hidden
		// inheritanc(상속) : java에서는 단일상
		// polymorphism(다형성) : 상속이 전제 (e.g. overloading, overriding) 
		
	}

}
