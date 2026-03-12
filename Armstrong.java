public class Armstrong {
    public static void main (String args[]) {
        int num = 1634;
        int count = 0;
        int org = num;

        while (num > 0) {
            count++;
            num = num / 10;
        }
        System.out.println("count: " + count);

        num = org;
        double sum = 0;
        while (num > 0) {
            int temp = num % 10;
            sum = sum + Math.pow(temp, count);
            num = num / 10;
        }
        System.out.println("Sum is: " + sum);
        if (org == sum) System.out.println("Armstrong");
        else System.out.println("Not Armstrong");
    }
}