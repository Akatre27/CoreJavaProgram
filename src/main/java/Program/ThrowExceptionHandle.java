package Program;

public class ThrowExceptionHandle {
	static  void validate(int age) {
		if (age<18) {
			throw new ArithmeticException("invalid data");
		}
		else {
			System.out.println("Welcome to vote");
		}
	}

	public static void main(String[] args) {
		validate(25);
		System.out.println("rest of the code........");

	}

}
