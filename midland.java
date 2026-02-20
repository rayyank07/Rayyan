import java.util.Scanner;
public class midland
{
    int m;
    int p;
    double a;
    void input()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the amount of money deposited");
        p=sc.nextInt();
        System.out.println("Enter the number of months it was deposited for");
        m=sc.nextInt();
    }
    void calc()
    {
        if(m<=6)
        {
            a=p*(Math.pow(1.07,m));
        }
        else if(m>6 && m<=12)
        {
            a=p*(Math.pow(1.08,m));
        }
        else if(m>12 && m<=36)
        {
            a=p*(Math.pow(1.09,m));
        }
        else if(m>36)
        {
            a=p*(Math.pow(1.10,m));
        }
    }
    void display()
    {
        System.out.println("The total amount is "+a);        
    }
    public static void main(String args[])
    {
        midland obj=new midland();
        obj.input();
        obj.calc();
        obj.display();
    }
}