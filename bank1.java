import java.util.Scanner;
public class bank1
{
    public static void main (String args[])
    {
        int m;
        int y;
        int i;
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter the amount of money deposited");
        m=sc.nextInt();
        System.out.print("Enter the amount of year it was deposited");
        y=sc.nextInt();
        if(m<2000)
        {
            i=(m*5*y)/100;
            System.out.println("The intrest will be " +i);
        }
        else if (m>=2000 && m<6000)
        {
            i=(m*7*y)/100;
            System.out.println("The intrest will be " +i);
        }
        else if(m>6000)
        {
            i=(m*8*y)/100;
            System.out.println("The intrest will be " +i);
        }
        else if(y>5)
        {
          i=(m*10*y)/100;
            System.out.println("The intrest will be " +i);   
        }
        else
        {
            i=(m*3*y)/100;
            System.out.println("The intrest will be " +i);
        }
    }
}