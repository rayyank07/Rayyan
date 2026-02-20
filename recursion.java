import java.util.Scanner;
public class recursion
{
    static int fact(int n)
    {
        if(n==1)
        return 1;
        else
        return n*fact(n-1);
    }
    public static void main(String args[])
    {
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n");
        n=sc.nextInt();
        int fact=fact(n);
        System.out.println("Result=" +fact);
    }
}