import java.util.Scanner;
public class d1
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter the number of element:");
        n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("Enter the value of element:");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("Unsorted array:");
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+",");
        }
        System.out.println(" ");
        System.out.println("Sorted array:");
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+",");
        }
    }
}