import java.util.Scanner;
public class tribbonacci
{
    public static void main (String args[])
    {
        int n;
        int t;
        int x=0;
        int y=1;
        int z=2;
        tribbonacci obj=new tribbonacci();
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the last digit for tribbonacci");
        n=sc.nextInt();
        System.out.println("The num is " +x);
        System.out.println("The num is " +y);
        System.out.println("The num is " +z);
        for(int i=0;i<n;i++)
        {
            t=x+y+z;
            x=y;
            y=z;
            z=t;
            System.out.println("The num is " +t );
        }
    }
}