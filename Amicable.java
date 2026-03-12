public class Amicable {
    public static void main(String[] args) {
        int first = 220;
        int second = 284;
        int sum1 = 0;
        int sum2 = 0;

        for (int i = 1; i <= first/2; i++) {
            if (first % i == 0) sum1 = sum1 + i;
        }
        for (int i = 1; i <= second/2; i++) {
            if (second % i == 0) sum2 = sum2 + i;
        }

        if (first == sum2 && second == sum1) System.out.println("Amicable");
        else System.out.println("Not Amicable");
    }
}