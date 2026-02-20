 import java.util.Scanner;
public class menuswitch
{
    public static void main(String args[])
    {
        int o,x,n;
        double z;
        double y=5.5;
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter your choice");
        o=sc.nextInt();
        switch(o)
        {
            case 1:
                System.out.println("Enter the value of x:(The value should be in increment of 10)");
                x=sc.nextInt();
                z=((x*x*x)+(0.5*x))/y;
                System.out.println(z);
                break;
            case 2:
                System.out.println("Enter the number of line ");
                n=sc.nextInt();
                int t=1;
                for(int i=1;i<=n;i++)
                {
                    for(int j=1;j<i;j++)
                    {
                        System.out.print(t+" ");
                        t++;
                    }
                    System.out.println();
                }
                break;
            default:
                System.out.println("Error");
        }
    }
}