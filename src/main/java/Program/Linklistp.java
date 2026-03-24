package Program;

import java.util.LinkedList;

public class Linklistp {

	public static void main(String[] args) {
		LinkedList<String> AL= new LinkedList<String>();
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


