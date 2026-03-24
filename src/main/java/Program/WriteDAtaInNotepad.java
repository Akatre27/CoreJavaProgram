package Program;

import java.io.FileOutputStream;

public class WriteDAtaInNotepad {

	public static void main(String[] args) {
		try {
		FileOutputStream fi=new FileOutputStream("D:\\Project1.txt");
        String str="hello word";
        fi.write(str.getBytes());
        fi.close();
        System.out.println("sucess....");
	}
		catch (Exception e) {
			System.out.println(e);
		}

}
}