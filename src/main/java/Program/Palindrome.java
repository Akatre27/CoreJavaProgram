package Program;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Please Enter Number");
		int num=sc.nextInt();
		int org=num;
		int temp=0;
		while(num!=0) {
			temp=temp*10;
			temp=temp+num%10;
			num=num/10;
		}
		
		System.out.println(temp);
		if(org==temp){
			System.out.println("this is plindrome number");
		}
		else
		{
			System.out.println("Not palindrome ");
		}

	}

}
