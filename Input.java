import java.util.*;

public class Input{
    public static void main (String args[]) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = s.nextLine();

        System.out.print("Enter age: ");
        int i = s.nextInt();

        System.out.print("Enter Gender (M/F): ");
        char gen = s.next().charAt(0);

        System.out.println("Name: " + name);
        System.out.println("Age: " + i);
        System.out.println("Gender: " + gen);
    }
}