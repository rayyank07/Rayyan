import java.util.Scanner;
public class pnum
{
    int p,t,i,f;
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a to check perfect number");
        p=sc.nextInt();
    }
    void calc()
    {
        for(i=1;i<p;i++)
        {
            t=p%i;
            if (t==0)
            f+=i;
        }
    }
    void display()
    {
        if(f==p)
        System.out.println(p+" is a perfect number");
        else
        System.out.println(p+" is not a perfect number");
    }
    public static void main(String args[])
    {
        pnum obj= new pnum();
        obj.input();
        obj.calc();
        obj.display();
    }
}