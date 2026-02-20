import java.util.Scanner;
public class strlit
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String str=sc.nextLine().toUpperCase();
        int len=str.length();
        char ch = str.charAt(len-1);
        if(ch=='.'||ch=='!'||ch=='?')
        {
            String ar[]=str.split("[. ?!]");
            int l = ar.length;
            for(int i=0;i<l;i++)
            {
                for(int j=0;j<l-i-1;j++)
                {
                    if(ar[j].compareTo(ar[j+1])>0)
                    {
                        String temp=ar[j];
                        ar[j]=ar[j+1];
                        ar[j+1]=temp;
                    }
                }
                System.out.println("The length of term "+ar[i]+" is "+ar[i].length());
            }
        }
        else 
        System.out.println("invalid input");
    }
}