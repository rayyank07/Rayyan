import java.util.Scanner;
public class bn
{
    int s=1000;
    int b;
    int a;
    int w;
    int b1;
    int w1;
    String n;
    String t;
    void input()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the name of depositer");
        n=sc.nextLine();
        System.out.println("The balance of account is "+s);
        System.out.println("Enter the type of account");
        t=sc.nextLine();
        System.out.println("Enter the amount deposited");
        b=sc.nextInt();
        System.out.println("Enter the account number");
        a=sc.nextInt();
        System.out.println("Enter the amount to be withdraw");
        w=sc.nextInt();
    }
    void calc()
    {
        b1=s+b;
        if(w<b1)
        w1=b1-w;
        else
        System.out.println("The amount is not in the account");
    }
    void display()
    {
        System.out.println("The new balance of "+ n +" is "+ b1);
        System.out.println("The amount after withdraw is "+w1);
    }
    public static void main(String args[])
    {
        bn obj=new bn();
        obj.input();
        obj.calc();
        obj.display();
    }
}