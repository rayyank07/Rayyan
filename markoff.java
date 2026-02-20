import java.util.Scanner;
public class markoff
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n=sc.nextInt();
        int m=n;
        double arr[][]=new double [m][n];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                arr[i][j]=sc.nextDouble();
            }
        }
        int c=0;
        int r=0;
        int t=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                r+=arr[i][j];
                c+=arr[i][j];                
            }
            if(r==1 && c==1)
            {
                t++;
                r=0;
                c=0;
            }
        }
        if(t==n)
        System.out.println("yas mark off");
        else
        System.out.println("nah mark off");
    }
}