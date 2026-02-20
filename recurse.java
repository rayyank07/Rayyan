import java.util.Scanner;
public class recurse
{
    double  n;
    int p,i;
    double f,t;
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n");
        n=sc.nextInt();
        System.out.println("Enter the value of p");
        p=sc.nextInt();
    }
    void clac()
    {
        for (i=1;i<=p;i++)
        {
            f+=Math.pow(n,i);
        }
    }
    void display()
    {
        System.out.println("The value is "+ f);
    }
    public static void main (String args[])
    {
        recurse obj=new recurse();
        obj.input();
        obj.clac();
        obj.display();
    }
}