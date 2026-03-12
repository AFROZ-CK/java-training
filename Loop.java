public class Loop {
    public static void main (String args[]) {
        // increment
        System.out.println("Increment");
        for (int i = 0; i <= 5; i++) {
            System.out.println(i);
        }
        //decrement
        System.out.println("decrement");
        for (int j = 5; j >= 0; j--) {
            System.out.println(j);
        }
        int i = 0;
        while (i <= 5) {
            System.out.println(i);
            i++;
        }
        int i = 0;
        do {
            System.out.println(i);
            i++;    
        } while (i <= 5);
    }
}