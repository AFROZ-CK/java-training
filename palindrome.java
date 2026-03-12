import java.util.*;
public class palindrome
{
    public staticvoid main(String[] args)ja
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int original=n;
        int reverse=0;
        while ((n>0))
             {
                int id=n%10;
                reverse=reverse*10+id;
                n=n/10;
        }
        if (original==reverse) System.out.println("palindrome");
        else System.out.println("not a plaindrome");

    }

}
