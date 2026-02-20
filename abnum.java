import java.util.Scanner;
public class abnum
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int n=sc.nextInt();
        int t=0;
        for(int i=1;i<n;i++)
        {
            if(n%i==0)
            t+=i;   
        }
        if(t>n)
        System.out.println(t+">"+n);
        else
        System.out.println(t+"<"+n);
    }
}