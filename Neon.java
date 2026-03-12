public class Neon{
    public static void main (String args[]) {
        int num = 9;
        int sum = 0;

        int squ = num * num;

        while (squ > 0) {
            int temp = squ % 10;
            sum = sum + temp;
            squ = squ / 10;
        }

        if ( sum == num) System.out.println("The given number is Neon number");
        else System.out.println("The given number is Not neon");
    }
}