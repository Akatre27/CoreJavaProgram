package Program;

public interface Program1 {
	static final String Assign="java";
	public void display1();
}
class sim implements Program1{
	
	public static void main(String[] args) {
		sim sc=new sim();
		sc.display1();

	}
	 public void display1() { 
		 System.out.println(Assign + " is awesome");
	 }
} 

