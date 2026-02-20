import java.util.Scanner;
public class oddeven
{
    public static void main(String args[])
    {
        int e=0,o=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of array:");
        int n=sc.nextInt();
        int arr[]=new int [n];
        int arre[]=new int [n];
        int arro[]=new int [n];
        System.out.println("Enter the element of array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            if(arr[i]%2==0)
            {
                arre[i]=arr[i];
            }
            else
            {
                arro[i]=arr[i];
            }
        }
        System.out.println("Orignal array is :");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+",");
        }
        System.out.println("\nOdd array is :");
        for(int i=0;i<n;i++)
        {
            System.out.print(arro[i]+",");
        }
        System.out.println("\nEven array is :");
        for(int i=0;i<n;i++)
        {
            System.out.print(arre[i]+",");
        }
    }
}