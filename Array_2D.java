import java.util.*;
public class Array_2D
{
    public static void main(String args [])
    {
        int m,n;
        Scanner sc = new Scanner (System.in);
        System.out.println("E no. of rows and coloumns");
        m = sc.nextInt();
        n = sc.nextInt();
        int a [][]= new int [m][n];
        System.out.println("Enter the elements of the array");
        for(int i = 0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                a [i][j] = sc.nextInt();
            }
        }
        System.out.println("Elements of array are:");
        for(int i = 0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
               System.out.print(a [i][j] + "  ");
            }
            System.out.println();
        }
    }
}