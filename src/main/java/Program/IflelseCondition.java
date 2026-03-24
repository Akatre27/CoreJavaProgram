package Program;

import java.util.Scanner;

public class IflelseCondition {

	public static void main(String[] args) {
      int PassingMark=40;
      Scanner Input=new Scanner(System.in);
      System.out.println("Please Enter Marks");
      int MarkObtain=Input.nextInt();
      if(MarkObtain >= PassingMark) {
    	  System.out.println("Result is pass");
      }
      else
      {
    	  System.out.println("Result is fail");
      }
	}

}
