package Program;

import java.util.Random;

public class RandomNumberGen {

	public static void main(String[] args) {
		Random Rd=new Random();//create class obj to genrate random number
		for(int i =0; i<=5;i++) {          //-->>how many random number gen
			System.out.println(Rd.nextInt(10));//--->>give range 
		}

	}

}
