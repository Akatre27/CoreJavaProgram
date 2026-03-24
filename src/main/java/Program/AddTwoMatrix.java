package Program;

import java.util.Scanner;

public class AddTwoMatrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number of row value");
		int r=sc.nextInt();
		System.out.println("Enter Number of Cloumn Value");
		int c=sc.nextInt();
		//declare
		int first [][]=new int[r][c];
		int secound [][]=new int[r][c];
		int sum[][]=new int[r][c];
		
		System.out.println("Enter 1st Matrix Data");
		
		for(int i=0;i<r;i++) {
			for(int n=0;n<c;n++) {
				first [i][n]=sc.nextInt();
			}
		}
System.out.println("Enter 2ed Matrix Data");
		
		for(int i=0;i<r;i++) {
			for(int n=0;n<c;n++) {
				secound [i][n]=sc.nextInt();
			}
		}
		
		for(int i=0;i<r;i++) {
			for(int n=0;n<c;n++) {
				sum [i][n]=first [i][n]+secound [i][n];
		

	}

}
		System.out.println("sum of matrix");
		for(int i=0;i<r;i++) {
			for(int n=0;n<c;n++) 
				System.out.println(sum[i][n]);
				//System.out.println();
			
		
	}}}
