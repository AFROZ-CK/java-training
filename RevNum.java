public class RevNum {
    public static void main (String args[]) {
        int num = 12344321;
        int rev = 0;
        // int org = num;

        while(num > 0) {
            System.out.println("num: " + num);
            int temp = num % 10;
            System.out.println("temp: " + temp);
            rev = rev * 10 + temp;
            System.out.println("rev: " + rev);
            num = num / 10;
            System.out.println("num: " + num);
        }
        System.out.println("The reversed number is: " + rev);

        // if(org == rev) {
        //     System.out.println("Palindrom");
        // } else {
        //     System.out.println("Not");
        // }
    }
}