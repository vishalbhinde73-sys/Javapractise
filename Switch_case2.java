import java.util.*;
public class Switch_case2{
    public static void main (String[] args)
    {
        int a,b;
        String c;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Two Number's ::");
        System.out.println("Enter 1st Number :");
        a = scanner.nextInt();
        System.out.println("Enter 2nd Number :");
        b = scanner.nextInt();

        System.out.println("Enter Operator (+,-,*,/,%)");
        c = scanner.next();

        switch(c)
        {
            case "+":
            System.out.println(a+b);
            break;
            case "-":
            System.out.println(a-b);
            break;
            case "*":
            System.out.println(a*b);
            break;
            case "/":
            System.out.println(a/b);
            break;
            case "%":
            System.out.println(a%b);
            break;

            default:
            System.out.println("Enter correct Operator (-,+,*,/,%)");
        }
    }
}