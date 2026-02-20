import java.util.Scanner;
public class fas
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        if(n<500)
        {
            int ar[]=new int [9];
            int t =0;
            for(int i=0;i<3;i++)
            {
                t=(n*10)+(n*i);
            }
            int o=t;
            for(int i=0;i<9;i++)
            {
                ar[i]=o%10;
                o=o/10;
            }
            int c=0;
            for(int i=0;i<9;i++)
            {
                for(int j=0;j<9;j++)
              {
                if(i+1==ar[j])
                c++;
              }
            }
            if(c==9)
            System.out.println("yas Fascinating Number");
            else
            System.out.println("nah Fascinating Number");
        }
        else
        {
            int ar[]=new int [9];
            int t =0;
            for(int i=0;i<2;i++)
            {
                t=(n*10)+(n*i);
            }
            int o=t;
            for(int i=0;i<9;i++)
            {
                ar[i]=o%10;
                o=o/10;
            }
            int c=0;
            for(int i=0;i<9;i++)
            {
                for(int j=0;j<9;j++)
              {
                if(ar[i]==ar[j])
                c++;
              }
            }
            if(c==9)
            System.out.println("yas Fascinating Number");
            else
            System.out.println("nah Fascinating Number");
        }
    }
}