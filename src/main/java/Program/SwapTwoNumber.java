package Program;

import java.util.Scanner;

public class SwapTwoNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter 1st Value");
		int A=sc.nextInt();
		//System.out.println("A="+A);
		System.out.println("Please Enter 2ed Value");
		int B=sc.nextInt();
		//System.out.println("B="+B);
		A=A+B;
	    B=A-B;
		A=A-B;
		System.out.println("This is output after swap.....");
		System.out.println("A="+A+",B="+B);

	}

}
