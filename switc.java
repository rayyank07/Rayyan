import java.util.Scanner;
public class switc
{
    double fact(double n)
    {
        double f=0;
        for(double i=1;i<=n;i++)
        {
            f=f*1;
        }
        return f;
    }
    public static void main(String args[])
    {
        switc obj=new switc();
        int x;
        int n;
        int choice;
        double f=1;
        double s=0;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the value of x");
        x=sc.nextInt();
        System.out.println("Enter the value of n");
        n=sc.nextInt();
        System.out.println("1 for series1");
        System.out.println("2 for series2");
        System.out.println("3 for series3");
        System.out.println("Enter the choice");
        choice=sc.nextInt();
         switch(choice)
        {
            case 1:
                obj.fact(n);
               double sum1=1;
 for(double i=1;i<=n;i++)
  {
     sum1=sum1+(1/(n));
     System.out.println(sum1);
    }
                break;
            case 2:
                obj.fact(n);
                   double sum2=0;
 for(double i=1;i<=n;i++)
  {
     sum2=sum2-(Math.pow(x,i)/(n));
     System.out.println(sum2);
    }
                break;
            case 3:
 for (double i=0;i<=n;i++)
 {
     s= s + Math.pow(x,i);
     System.out.println(s);
    }
                break;
                default:
                    System.out.println("wrong choice");
        }
        
    }
}