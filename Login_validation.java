import java.util.*;

public class Login_validation{
    public static void main (String [ ] args)
    {
        String username = "User1", input;
        int pass = 123, passinput;

        Scanner scan = new Scanner (System.in);
        System.out.println("Enter Username:");
        input = scan.next();
        System.out.println("Enter Password:");
        passinput = scan.nextInt();

        if (input.equals(username) && passinput == pass)
        {
            System.out.println("Login Succesfull ");
            System.out.println("Welcome User ");
        }
        else 
        {
            System.out.println("Error Please Enter Correct Detail's");
        }

    }
}