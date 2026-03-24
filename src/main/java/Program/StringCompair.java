package Program;

import java.util.Scanner;

public class StringCompair {

	public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
          System.out.println("Please Enter 1 st String");
          String S1 = sc.nextLine();
          System.out.println("Please Enter 2ed String");
          String S2 = sc.nextLine();
          if(S1.compareTo(S2)>0) {
        	  System.out.println("S1 Sting is grater than s2");
          }
          else if(S1.compareTo(S2)<0) {
        	  System.out.println("s2 string is grater tham s1");
          }
          else {
        	  System.out.println("both string is same");
          }
	}

}
