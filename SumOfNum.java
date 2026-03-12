import java.util.*;

public class SumOfNum {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int num = s.nextInt();

        System.out.println("Using formula");
        int result = (num * (num + 1) ) / 2;

        System.out.println("Sum of the numbers is: " + result);

        System.out.println("With using for loop");
        int sum = 0;
        for(int i = 0; i <= num; i++) {
            sum = sum + i;
        }
        System.out.println("Sum of numbers: " + sum);
    }
}