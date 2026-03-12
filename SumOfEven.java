import java.util.Scanner;

public class SumOfEven{
    public static void main (String args[]) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter First number: ");
        int a = s.nextInt();

        System.out.print("Enter Second number: ");
        int b = s.nextInt();
        int sum = 0;

        for(int i = a; i <= b; i++) {
            if (i % 2 == 0) {
                sum = sum + i;
            }
        }
        System.out.println("Sum of even numbers in the given range is " + sum);
    }
}