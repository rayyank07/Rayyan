import java.util.Scanner;
public class scase
{
    public static void main(String args[])
    {
        int n;
        int x;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choice:");
        n=sc.nextInt();
        switch(n)
        {
            case 1:
                System.out.println("Enter the value of x:");
                x=sc.nextInt();
                double t=0.0;
                for(int i=1;i<=20;i++)
                {
                    t+=Math.pow(x,i);
                }
                System.out.println(t);
                break;
            case 2:
                double p=0;
                for(int i=0;i<5;i++)
                {
                    p+=Math.pow(10,i);
                    System.out.print(p+",");
                }
                break;
                default:
                    System.out.println("Error");
        }
    }
}