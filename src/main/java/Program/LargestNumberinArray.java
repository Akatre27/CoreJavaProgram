package Program;

public class LargestNumberinArray {

	public static void main(String[] args) {
		int a[]= {10,2,30,50,8,100};
		int max=a[0];
		for(int b:a) {
			if(b>max) {
				max=b;
			}
		}
		System.out.println(max);

	}

}
