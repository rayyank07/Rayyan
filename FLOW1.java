import java.util.Scanner;
public class FLOW1
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int a,b,c;
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if(a<b&&a<c)
        {
            System.out.println("The smallest number is :"+a);
            if(b<c)
            {
                  System.out.println("The next higher number is :"+b);
                  System.out.println("The highest number is :"+c);
            }
            else if(c<b)
            {
                System.out.println("The next higher number is :"+c);
                System.out.println("The highest number is :"+b);
            }
        }
        else if(b<a&&b<c)
        {
            System.out.println("The smallest number is :"+b);
            if(a<c)
            {
                  System.out.println("The next higher number is :"+a);
                  System.out.println("The highest number is :"+c);
            }
            else if(c<a)
            {
                System.out.println("The next higher number is :"+c);
                System.out.println("The highest number is :"+a);
            }
        }
        else if(c<a&&c<b)
        {
            System.out.println("The smallest number is :"+c);
            if(a<b)
            {
                  System.out.println("The next higher number is :"+a);
                  System.out.println("The highest number is :"+b);
            }
            else if(b<a)
            {
                System.out.println("The next higher number is :"+b);
                System.out.println("The highest number is :"+a);
            }
        }
        else 
        {
            System.out.println("The smallest number is :");
        }
    }
}