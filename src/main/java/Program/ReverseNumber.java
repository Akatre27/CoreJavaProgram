package Program;

public class ReverseNumber {

	public static void main(String[] args) {
		int n=348;
		int Rev=0;
		System.out.println("ActualNumber="+n);
		while(n!=0) {
			Rev=Rev*10;//--------->>shift digit left
			Rev=Rev+n%10;//------->add last digit,
			n=n/10;//-------->>remove last digit.
		}	
		System.out.println("ReverseNumber="+ Rev);

	}

}
