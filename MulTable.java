import java.util.*;

public class MulTable{
    public static void main (String args[]) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = s.nextInt();
        int mul = 1;

        for (int i = 1; i <= 10; i++) {
            mul = n * i;

            System.out.println(n + " * " + i + " = " + mul);
        }
    }
}