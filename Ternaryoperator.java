import java.util.*;
public class Ternaryoperator{
    public static void main(String [] args)
    {
        int a,b;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 1st Number:");
        a = scanner.nextInt();
        System.out.println("Enter 2nd Number:");
        b = scanner.nextInt();

       int result =  (a>b)?(a):(b);
       System.out.println("Result is :"+result);

    }
}