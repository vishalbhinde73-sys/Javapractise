import java.util.*;
public class Question3{
    public static void main (String [] args)
    {
        int a,b;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Three Number's: ");
        System.out.println("Enter 1st Number: ");
        a = scanner.nextInt();
        System.out.println("Enter 2nd Number: ");
        b = scanner.nextInt();
        
        a = a+b;
        b = a - b;
        a = a - b;

        System.out.println(a);
        System.out.println(b);
        
        



    }
}