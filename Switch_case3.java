import java.util.*;
public class Switch_case3{
    public static void main(String[] args){
        String a;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Any Alphabet :");
        a = scanner.next();

        switch(a)
        {
            case "a":
            System.out.println("A is a Vovel");
            break;
            case "e":
            System.out.println("E is a vovel");
            case "i":
            System.out.println("I is a Vovel");
            case "o":
            System.out.println("O is a Vovel");
            case "u":
            System.out.println("U is a Vovel");
            break;
            case "A":
            System.out.println("A is a Vovel");
            break;
            case "E":
            System.out.println("E is a vovel");
            case "I":
            System.out.println("I is a Vovel");
            case "O":
            System.out.println("O is a Vovel");
            case "U":
            System.out.println("U is a Vovel");
            break;

            default:
            System.out.println(a+ " is not a Vovel");
        }
    }
}