package Program;

import java.util.ArrayList;

public class CreateArrylist {

	public static void main(String[] args) {
		ArrayList<String> AL= new ArrayList<String>();
		AL.add("HELLO");
		AL.add("JAVA");
		AL.add("AUTOMATION");
		AL.add("PROGRAM");
		
		for(String s:AL) {
			String SC=s.toLowerCase();
			System.out.println(SC);
		}

	}

}
