import java.util.Scanner;
public class asr
{
    int m=0;
    int n=0;
    int l,lr,lc;
    int s,sr,sc;
    int x;
    int ar[][];
    int arr[][];
    int a[];
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("M(2<=m<=20) =");
        m=sc.nextInt();
        System.out.println("N(2<=n<=20) =");
        n=sc.nextInt();
        x=m*m;
        ar=new int [m][n];
        arr=new int [m][n];
        a=new int [x];
        System.out.println("Enter the element of the array:");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                ar[i][j]=sc.nextInt();
            }
        }
    }
    void clac()
    {
            l=ar[0][0];
            for(int i=0;i<m;i++)
            {
                for(int j=0;j<n;j++)
                {
                    if(l<ar[i][j])
                    {
                        l=ar[i][j];
                        lr=i;
                        lc=j;
                    }
                }
            }
            s=ar[0][0];
            for(int i=0;i<m;i++)
            {
                for(int j=0;j<n;j++)
                {
                    if(s>ar[i][j])
                    {
                        s=ar[i][j];
                        sr=i;
                        sc=j;
                    }
                }
            }
            int t=0;
            for(int i=0;i<m;i++)
            {
                for(int j=0;j<n;j++)
                {
                    a[t]=ar[i][j];
                    t++;
                }
            }
            for(int i=0;i<x-1;i++)
            {
                for(int j=0;j<x-i-1;j++)
                {
                    if(a[j]>a[j+1])
                    {
                        int temp=a[j];
                        a[j]=a[j+1];
                        a[j+1]=temp;
                    }
                }
            }
            int k=0;
            for(int i=0;i<m;i++)
            {
                for(int j=0;j<n;j++)
                {
                    arr[i][j]=a[k];
                    k++;
                }
            }
    }
    void display()
    {
        System.out.println("OUTPUT:");
        System.out.println("Original Matrix:");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(ar[i][j]+" ");
            }
            System.out.println(" ");
        }
        System.out.println("Largest number:"+l);
        System.out.println("Row:"+lr);
        System.out.println("Column:"+lc);
        System.out.println("Smallest number:"+s);
        System.out.println("Row:"+sr);
        System.out.println("Colimn:"+sc);
        System.out.println("Rearranged matrix:");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println(" ");
        }
    }
    public static void main(String args[])
    {
        asr obj=new asr();
        obj.input();
        obj.clac();
        obj.display();
    }
}