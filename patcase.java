import java.util.Scanner;
public class patcase
{
    public static void main(String atgs[])
    {
        int n;
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter your choice:");
        n=sc.nextInt();
        switch(n)
        {
            case 1:
                for(int i=5;i>=1;i--)
                {
                    for(int j=i;j>=1;j--)
                    {
                        System.out.print(j);
                    }
                    System.out.println(" ");
                }
                break;
                case 2:
                    for(int i=1;i<=4;i++)
                {
                    char ch='A';
                    for(int j=1;j<=i;j++)
                    {
                        System.out.print(ch);
                        ch++;
                    }
                    System.out.println(" ");
                }
                break;                    
                case 3:
                    char ch1='A';
                    for(int i=1;i<=5;i++)
                {
                    for(int j=1;j<=i;j++)
                    {
                        System.out.print(ch1);
                        ch1++;
                    }
                    System.out.println(" ");
                }
                break;
                case 4:
                    char ch2='A';
                for(int i=4;i>=1;i--)
                {
                    for(int j=1;j<=i;j++)
                    {
                        System.out.print(ch2);
                    }
                    ch2++;
                    System.out.println(" ");
                }
                break;
                case 5:
                    for(int i=1;i<=4;i++)
                {
                    for(int j=1;j<=i;j++)
                    {
                        if(j%2==0)
                        System.out.print("*");
                        else
                        System.out.print("@");
                    }
                    System.out.println(" ");
                }
                break;                    
                default:
                    System.out.println("Error");
        }
    }
}