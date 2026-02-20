import java.util.*;
public class compute extends library
{
    int d;
    double f;
    double rent=0.0;
    Scanner sc=new Scanner(System.in);
    compute()
    {
        System.out.println("Enter the days taken to return:");
        d=sc.nextInt();        
    }
    public void fine()
    {
        rent =(0.02*super.p)*d;
        int temp=d-7;
        if(temp>0)
        {
            if(1<=temp&&temp<=5)
            f=temp*2.00;
            else if(6<=temp&&temp<=10)
            f=temp*3.00;
            else if(10<temp)
            f=temp*5.00;
        }        
    }
    public void show()
    {
        System.out.println("Enter the name of the book:"+name);
        System.out.println("Enter the author of the book:"+author);
        System.out.println("Enter the price of the book:"+p);
        System.out.println("The number of days the book was taken is "+d);
        System.out.println("The amount to be paid is :"+(rent+f));
    }
    public static void main()
    {
        compute obj=new compute();
        obj.fine();
        obj.show();
    }
}