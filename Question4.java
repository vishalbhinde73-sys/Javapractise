import java.util.*;
public class Question4{
    public static void main (String [] args)
    {
        int a,b,c;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Three Number's: ");
        System.out.println("Enter 1st Number: ");
        a = scanner.nextInt();
        System.out.println("Enter 2nd Number: ");
        b = scanner.nextInt();
        
        c = a+b;
        b = c - a;
        a = c - a;

        System.out.println(a);
        System.out.println(b);
        
        



    }
}