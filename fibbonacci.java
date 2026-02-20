import java.util.Scanner;
public class fibbonacci
{
    public static void main (String args[])
    {
        int n;
        int t=0;
        int x=0;
        int y=1;
        fibbonacci obj=new fibbonacci();
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the last digit for fibbonacci");
        n=sc.nextInt();
        System.out.println("The first num is " +x);
        System.out.println("The second num is " +y);
        for(int i=0;i<n;i++)
        {
            t=x+y;
            x=y;
            y=t;
        }
        System.out.println("The last num is " +t );
    }
}