import java.util.Scanner;
public class duck
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int t,d;
        int c=0;
        System.out.println("Enter to check if it's a duck number ");
        t=sc.nextInt();
        for(int i=0;i<=t;i++)
        {
         d=t%10;
         if(d==0)
          c++; 
          t=t/10;
        }
        if(c%2==0)
        System.out.println("Its a even duck number");
        else
        System.out.println("Its not a even duck number");
    }
}
