import java.util.Scanner;
public class Armnum
{
    int n,l;
    Armnum(int n)
    {
        int nn=n;
        l=(""+n).length();
    }
    int sum_pow(int i)
    {
        int temp=0;
        int n=i;
        if(i<10)
           return(int)Math.pow(i,l);
        else
           return sum_pow(i/10)+sum_pow(i%10);        
    }
    void isarmstrong()
    {
        if(n==sum_pow(n))
        System.out.println("YAS");
        else
        System.out.println("NUH UH");
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int x=sc.nextInt();
        Armnum obj=new Armnum(x);
        obj.sum_pow(x);
        obj.isarmstrong();
    }
}