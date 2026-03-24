package Program;

public class ConvertStringToOther {

	public static void main(String[] args) {
		String str="7715894100";
		String s="30.25";
		
		//long
		long a=Long.parseLong(str);
		System.out.println(1000000000+a);
		
		//float
		float f=Float.parseFloat(str);
		System.out.println(f);
		
		//double
		double d=Double.parseDouble("30.25");
		System.out.println(d);
		
		

	}

}
