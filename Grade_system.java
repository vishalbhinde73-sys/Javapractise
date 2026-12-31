import java.util.*;
public class Grade_system{
    public static void main(String [] args){
        int a,b,c,d;
        Scanner scan = new Scanner (System.in);
        System.out.println("Enter Student Number's :");
        System.out.println("Enter Number of Hindhi :");
        a = scan.nextInt();
        System.out.println("Enter Number of English :");
        b = scan.nextInt();
        System.out.println("Enter Number of Science :");
        c = scan.nextInt();
        
        d = a+b+c / 3;

        System.out.println(d);

        if(d >= 90 )
        {
            System.out.println("A Grade");
        }
        else if (d >= 70)
        {
            System.out.println("B Grade");
        }
        else if (d >= 50)
        {
            System.out.println("C Grade");
        }
        else if(d >= 35)
        {
            System.out.println("D Grade");
        }
        else
        {
            System.out.println("Fail");
        }
    }

}