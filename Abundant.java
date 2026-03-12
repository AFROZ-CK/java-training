public class Abundant {
    public static void main (String args[]) {
        int num = 10;
        int sum = 0;
        int org = num;

        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }

        System.out.println("Sum :" + sum);

        if (org == sum) {
            System.out.println("Abundant");
        }
        else {
            System.out.println("Not Abundant");
        }
    }
}