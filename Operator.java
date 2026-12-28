import java.util.Scanner;
 public class Operator
{
    public static void main (String [] args)
    {
        int a,b;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Two numbers");
        a = scanner.nextInt();
        b = scanner.nextInt();
        System.out.println("Sum is : " + (a+= b));
        System.out.println("The difference is: " + (a-= b));
        System.out.println("The product is: " + (a*= b));
        System.out.println("The division is: " + (a/= b));
        System.out.println("The modulus is: " + (a%= b));
            }
}