import java.util.Scanner;
public class snowball
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        String str=sc.nextLine().toUpperCase();
        int len =str.length();
        char ch = str.charAt(len-1);
        if(ch == '.'||ch == '?'||ch == '!')
        {
            String ar[]=str.split("[. ?!]");
            int l =ar.length;
            int count=0;
            for(int i=0;i<l-1;i++)
            {
                if(ar[i].length()+1==ar[i+1].length())
                count++;
            }
            if(count==l-1)
            System.out.println("Yas snowball");
            else 
            System.out.println("No snowball");
        }
        else 
        System.out.println("No snowball");
    }
}
