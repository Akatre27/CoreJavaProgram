package Program;

public class ReverseStringWithInternalMethod {
	public static void main(String[] args) {
		String Str="Auto";
		StringBuilder a= new StringBuilder(Str);
		StringBuilder rev=a.reverse();
		System.out.println(rev);
	}
}
