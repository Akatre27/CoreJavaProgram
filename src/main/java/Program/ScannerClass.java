package Program;

import java.util.Scanner;

public class ScannerClass {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("enter string");
    String s=sc.nextLine();
    System.out.println("String="+s);
    System.out.println("enter integer");
    System.out.println("integer="+sc.nextInt());
    System.out.println("enter Float");
    System.out.println("Flot="+sc.nextFloat());
    }
}
