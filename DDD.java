import java.util.Scanner;
public class DDD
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
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(a[i][j]+",");
            }
            System.out.println(" ");
        }
        int add=0;
        for(int i=0;i<3;i++)
        {
            add+=a[i][i];
        }
        System.out.println("The sum of left diagonal is " +add);
        int bdd=0;
        int n=2;
        for(int i=0;i<3;i++)
        {
            bdd+=a[i][n];
            n--;
        }
        System.out.println("The sum of right diagonal is " +bdd);
    }
}