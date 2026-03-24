package Program;

import java.io.FileInputStream;

public class ReadDataFromNotePad {

	public static void main(String[] args) {
		try {
			FileInputStream fi=new FileInputStream("D:\\Project1.txt");
			int i;
			while((i=fi.read())!=-1) {
				System.out.print((char)i);
				
			}
			fi.close();
		}
		catch (Exception e) {
			System.out.println(e);
		}

	}

}
