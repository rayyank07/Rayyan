import java.util.Scanner;
public class area
{
    int s,r,l,b,ar,as;
    double ac;
    double p=22.0/7.0;
    char ch;
    Scanner sc=new Scanner(System.in);
    void input()
    {
        System.out.println("Enter 'R' for area of Rectangle");
        System.out.println("Enter 'C' for area of Circle");
        System.out.println("Enter 'S' for area of Square");
        System.out.println("Enter your choice: ");
        ch=sc.next().charAt(0);
    }
    void calc()
    {
        switch(ch)
        {
            case'R':
            System.out.println("Enter length");
            l=sc.nextInt();
            System.out.println("Enter breath");
            b=sc.nextInt();
            ar=l*b;
            System.out.println("The area of rectangle is "+ar);
            break;
            case'S':
            System.out.println("Enter length of side");
            s=sc.nextInt();
            as=s*s;
            System.out.println("The area of square is "+as);
            break;
            case'C':
            System.out.println("Enter radius");
            r=sc.nextInt();
            ac=p*(r*r);
            System.out.println("The area of circle is "+ac);
            break;
            default:
                System.out.println("ERROR");
        }
    }
    public static void main(String args[])
    {
        area obj=new area();
        obj.input();
        obj.calc();
    }
}