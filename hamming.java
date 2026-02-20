import java.util.Scanner;
public class hamming
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int in=sc.nextInt();
        if(in<0)
        System.out.print("Invalid input!");
        else
        {
         boolean r=true;
         int n=in;
         int p=2;
         System.out.print(in +" = ");
         while(n>1)
         {
            while(n%p==0)
            {
                System.out.print(p);
                n/=p;
                if(n>1)
                System.out.print("x");
                switch(p)
                {
                    case 2:
                    case 3:
                    case 5:
                        break;
                    default:
                        r=false;
                }
            }
            p++;
         }
         if(r)
         System.out.print("\n"+in+" is hamming.");
         else
         System.out.print("\n"+in+" is not hamming.");
         } 
    }
}
