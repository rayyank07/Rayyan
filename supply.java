import java.util.Scanner;
public class supply extends demand
{
    Scanner sc=new Scanner(System.in);
    int pproduced;
    double prate,amt=0.0;
    supply()
    {
        System.out.println("Enter the product produced :");
        pproduced=sc.nextInt();
        System.out.println("Enter the rate of product :");
        prate=sc.nextDouble();
    }
    double calc()
    {
        return(prate*super.pdemand)-(prate*pproduced);
    }
    void display()
    {
        System.out.println("Product id:"+super.pid);
        System.out.println("Product name:"+super.pname);
        System.out.println("Product demand:"+super.pdemand);
        System.out.println("Product rate:"+prate);
        System.out.println("Product produced:"+pproduced);
        amt=calc();
        System.out.println("Amount"+amt);
    }
    public static void main()
    {
        supply obj=new supply();
        obj.display();
    }
}