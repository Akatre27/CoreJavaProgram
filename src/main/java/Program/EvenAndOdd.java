package Program;

import java.util.Scanner;

public class EvenAndOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Plase Enter Number");
		int A=sc.nextInt();
		if(A%2==0) {
			System.out.println("This is the Even Number");
		}
		else
		{
			System.out.println("THis is odd number");
		}

	}

}
