import java.util.Scanner;
public class recc
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        int n;
        System.out.println("Enter the number of element the array:");
        n=sc.nextInt();
        int a[]=new int [n];
        System.out.println("Enter the value of element the array:");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the element to be found");
        int f=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            if(a[i]==f)
            System.out.println("The place of "+f+" is "+i);
        }
    }
}