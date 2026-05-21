package week2day0312;

public class P02_Hello {
	// 클래스 구성요소
	// 데이터와 메소드로만 구성
	// 교재 58p
	
	// data
	static String name = "홍길동";
	// 마찬가지로 static을 붙여야지 메모리에 불러올 수 있
	
	// method
	// : 메모리에 떠 있어야지만 호출이 가능, 호출을 해야만 작동
	public static int sum(int n, int m) {
		// sum 연산자, return
		// static : keyword를 붙여야 method를 메모리에 불러올 수 있음(호출가능상태)
		return n + m;
	}
	
	// method
	public static void main(String[] args) {
		int i = 20;
		int s;
		char a;
		
		s = sum(i, 10);
		// sum(s, 10); 는 작동하지 않음
		// 원인 : s가 초기화 되지 않았음
		a = '?';
		System.out.println(a);
		System.out.println("Hello");
		System.out.println(s);
		System.out.println(name);
		
	
	}

}
