package week3day0319;

import java.util.Scanner;

public class 한승아 {
    public static void main(String[] args) {
        String course[] = {"C", "C++", "Python", "Java", "HTML5"};
        String grade[] = {"A", "B+", "B", "A+", "D"};

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("과목>>");
            String input = sc.next();

            if (input.equals("그만")) {
                break;
            }

            int i;
            for (i = 0; i < course.length; i++) {
                
                if (course[i].toUpperCase().equals(input.toUpperCase())) {
                    System.out.println(course[i] + " 학점은 " + grade[i]);
                    break;
                }
            }

            if (i == course.length) {
                System.out.println(input + "는 없는 과목입니다.");
            }
        }

        sc.close();
    }
}
