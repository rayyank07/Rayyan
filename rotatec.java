import java.util.Scanner;
public class rotatec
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
        int r=0;int c=0;
        for(int i=0;i<3;i++)
        {
            for(int j=2;j>=0;j--)
            {
                ar[r][c]=arr[j][i];
                c++;
            }  
            c=0;
            r++;
        }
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