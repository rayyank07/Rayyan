import java.util.Scanner;
public class due
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int d=sc.nextInt();
        int t=0;
        for(int i=1;i<d;i++)
        {
            t+=d%10;
        }
        t=t*t*t;
        if(t==d)
        System.out.println("its a duedancy number");
        else 
        System.out.println("its not a duedancy number");
    }
}