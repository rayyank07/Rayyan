import java.util.Scanner;
public class rotateac
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the element of the array");
        int arr[][]=new int [3][3];
        int ar[][]=new int [3][3];
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                arr[i][j]=sc.nextInt();
            }            
        }
        System.out.println("OG array");
        for(int i = 0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
               System.out.print(arr [i][j] + "  ");
            }
            System.out.println();
        }
        int r=0;int c=0;
        for(int j=2;j>=0;j--)
        {
            for(int i=0;i<3;i++)
            {
                ar[r][c]=arr[i][j];
                c++;
            }  
            c=0;
            r++;
        }
        System.out.println("NEW array");
        for(int i = 0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
               System.out.print(ar [i][j] + "  ");
            }
            System.out.println();
        }
    }
}