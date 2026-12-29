import java.util.*;
public class Question5{
    public static void main (String [] args)
    {
        int a;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Three Number's: ");
        System.out.println("Enter 1st Number: ");
        a = scanner.nextInt();
        

        System.out.println( "Number is between 100 and 500" + (a >= 100 && a <= 500) );
        System.out.println("Number is equal to 200 :" + (a == 200));
        
        

    }
}