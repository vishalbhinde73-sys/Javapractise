import java.util.*;
public class Question1
{
    public static void main( String [] args)
    {

    int a,b;
    Scanner scanner = new Scanner( System.in);
    System.out.println("Enter two Number's");
    System.out.println("Enter 1st Number:");
    a = scanner.nextInt();
    System.out.println("Enter 2nd Number:");
    b = scanner.nextInt();
    
    System.out.println("Sum of A and B :" + (a+b));
    }
}