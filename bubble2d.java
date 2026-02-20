import java.util.Scanner;
public class bubble2d
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a[][]=new int [3][3];
        System.out.println("Enter the element of the array:");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) 
        {
           for (int j = 0; j < 3 - 1; j++) 
           {
              for (int k = 0; k < 3 - j - 1; k++) 
              {
                 if (a[i][k] > a[i][k + 1]) 
                 {
                      int temp = a[i][k];
                      a[i][k] = a[i][k + 1];
                      a[i][k + 1] = temp;
                    }
                }
            }
        }
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) 
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}