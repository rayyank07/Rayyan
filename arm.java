import java.util.Scanner;
public class arm
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        int n=num;
        int i=0;
        while(num>0)
        {
            num/=10;
            i++;
        }
        num=n;
        int t=0;
        int s=0;
        while(num>0)
        {
            t=num%10;
            s+=Math.pow(t,i);
            num=num/10;
            t=0;
        }
        if(n==s)
        System.out.println("yas armnum");
        else
        System.out.println("no armnum");
    }
}