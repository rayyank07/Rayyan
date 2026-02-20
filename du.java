import java.util.Scanner;
public class du
{
    public static void main(String args[])
    {
        int n=0,count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        n=sc.nextInt();
    
        for(int i=1;i<n;i++)
        {
            if(n==0)
            {
                int sum = n;
            }
            
            else
            {
                int c=n/10;
                count++;
            }
        }
    
        System.out.println("The number is du");
    }
}