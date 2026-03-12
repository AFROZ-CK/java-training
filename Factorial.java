import java.util.*;

public class Factorial {
    public static void main (String args[]) {

        Scanner s = new Scanner(System.in);

        System.out.print("ENter the number: ");
        int n = s.nextInt();
        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println("The factorial of " + n + " is " + fact);
    }
}