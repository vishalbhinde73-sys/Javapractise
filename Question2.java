import java.util.*;
public class Question2{
    public static void main (String [] args)
    {
        int a,b,c;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Three Number's: ");
        System.out.println("Enter 1st Number: ");
        a = scanner.nextInt();
        System.out.println("Enter 2nd Number: ");
        b = scanner.nextInt();
        System.out.println("Enter 3rd Number: ");
        c = scanner.nextInt();

        System.out.println( a == b && b == c && c == a);
        



    }
}