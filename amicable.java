import java.util.*;
public class amicable
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int first=sc.nextInt();
        int second=sc.nextInt();
        int sum1=0;
        int sum2=0;
        for(int i=1;i<=first/2;i++)
            {
                if(first%i==0)sum1=sum1+i;
            }
            for(int i=1;i<=second/2;i++){
                if(second%i==0)sum2=-sum2+i;
            }
            if(fiest)