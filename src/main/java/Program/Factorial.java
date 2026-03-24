package Program;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		int n,c, fact=1;
		Scanner SC= new Scanner(System.in);
		n=SC.nextInt();
		if(n<0) {
			System.out.println("Number should be not Negative");
		}
		else
		{
			for(c=1;c<=n;c++) {
				fact=fact*c;
			}
			System.out.println(fact);
		}
	}

}
