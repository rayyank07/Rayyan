import java.util.Scanner;
public class lucky
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        int arr[]=new int [n];
        int t=0;
        for(int i=0;i<n;i++)
        {
            arr[i]=t+1;
            t++;
        }
        t=0;
        for(int i=0;i<n;i++)
        {
            if(i%2==0)
            {
                arr[t]=arr[i];           
            }
        }
        t=0;
        for(int i=0;i<n;i++)
        {
            if(i%3!=0)
            {
                arr[t]=arr[i];           
            }
        }
            for(int i=0;i<n;i++)
        {
            if(arr[i]==n)
            {
             System.out.println("The number "+n+" is a lucky number.");
            }
        }
    }
}