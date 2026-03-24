package Program;

public class SplitString {

	public static void main(String[] args) {
		String str="i love my India";
		
		String[]word=str.split("\\s");
		for(String s:word) {
			System.out.println(s);
		}

	}

}
