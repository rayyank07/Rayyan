import java.util.Scanner;
public class add1
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the element of the array:");
        int a[][]=new int[3][3];
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        int add=0;
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                add+=a[i][j];
            }
            System.out.println("The sum of " +(i+1)+ " column is " +add);
            add=0;
        }
        
        
    }
}