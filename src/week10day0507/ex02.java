package week10day0507;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ex02 {
    public static void main(String[] args) {
    	Scanner file = null;
    	try {
			file = new Scanner(new File("data.txt"));
			while(file.hasNextLine()) {
				String msg = file.nextLine();
				ex01.f1(msg);
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}finally {
//			System.out.println(file);
			if(file != null) file.close();
			file = null;
		}
    	
	
    }
}
