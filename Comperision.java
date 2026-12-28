import java.util.Scanner;

public class Comparison
{
    public static void main (String [] args)
    {
        int a,b;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Two numbers");
        a = scanner.nextInt();
        b = scanner.nextInt();
        System.out.println("greater than: " + (a>b));
        System.out.println("less than: " + (a<b));
        System.out.println("greater than or equal to: " + (a>=b));
        System.out.println("less than or equal to: " + (a<=b));
        System.out.println("equal to: " + (a==b));
        System.out.println("not equal to: " + (a!=b));

    }
}