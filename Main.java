public class Main {
    public static void main (String args[]) {
        System.out.println("Hello java");
        int a = 10;
        int b = 23;

        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);

        //swap a and b
        System.out.println("Swap with temp variable");
        int temp = a;
        a = b;
        b = temp;

        System.out.println(a);
        System.out.println(b);

        //swap without using temp variable
        System.out.println("Swap without temp variable");
        a = a + b; // a now becomes 33
        b = a - b; // b now becomes 10
        a = a - b; // a now becomes 23
        System.out.println(a);
        System.out.println(b); 

        System.out.println("Swap with bitwise variable");
        a = a ^ b; // a now becomes 29 (23 XOR 10)
        b = a ^ b; // b now becomes 23 (29 XOR 10)
        a = a ^ b; // a now becomes 10 (29 XOR 23)

        System.out.println(a);
        System.out.println(b);
        System.out.println(~a);
    }
}