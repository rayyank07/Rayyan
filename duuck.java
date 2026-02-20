import java.util.Scanner;
public class duuck
{
    int g,b,y;
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        b=sc.nextInt();
    }
    void calc()
    {
        for(int i=0;i<=g;i++)
        {
            y=b%10;
            g=b/10;
        }
    }
    void display()
    {
        if(y==0)
        System.out.println("Its a duck number");
        else
        System.out.println("Its not a duck number");
    }
    public static void main(String args[])
    {
        duuck obj=new duuck();
        obj.input();
        obj.calc();
        obj.display();
    }
}