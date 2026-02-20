import java.util.*;
public class intrest extends bank
{
    int rate;
    double time,ci=0.0;
    Scanner sc=new Scanner(System.in);
    intrest()
    {
        System.out.println("Enter the rate:");
        rate =sc.nextInt();
        System.out.println("Enter the time period:");
        time=sc.nextDouble();
    }
    double calculate()
    {
        int temp=1+(rate/100);
        double n=Math.pow(temp,time);
        return((principal*n)-principal);
    }
    void display()
    {
        System.out.println("Customer name:"+name);
        System.out.println("Account number:"+acc_no);
        System.out.println("Principal number:"+principal);
        System.out.println("Rate amount:"+rate);
        System.out.println("Time period:"+time);
        ci=calculate();
        System.out.println("Compound Intrest:"+ci);
    }
    public static void main()
    {
        intrest obj=new intrest();
        obj.display();
    }
}