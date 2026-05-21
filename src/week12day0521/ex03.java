package week12day0521;

// 배열..

public class ex03 {

	public static void main(String[] args) {
			Student[] students = new Student[5];
			
			students[0] = new Student("홍길동", 100,78,90);
			students[1] = new Student("고길동");
			students[2] = new Student("이길동", 82,70,100);
			students[3] = new Student("서길동", 49,58,60);
			students[4] = new Student("최길동", 98,89,72);
			
			for(Student data :students) {
				// data.print();
				// data.print1();
				// 원하는 배열만 검색해서 데이터 출력..
				if(data.getName().equals("서길동")) {
					data.print();
				}
			}
	}

}
