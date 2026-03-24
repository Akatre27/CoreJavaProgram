package Program;

public class PalidromeWithString {

	public static void main(String[] args) {
		String str="111";
		StringBuilder a=new StringBuilder(str);
		StringBuilder b=a.reverse();
		if(str.equals(b.toString())) {
			System.out.println("tHIS NUMber is palindeome");
			
		}
		else
		{
			System.out.println("no plaiderome");
		}

	}

}
