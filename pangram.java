import java.util.Scanner;
public class pangram
{
    String str,a[],max,min,le[];
    char alpha[]={'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
    int l,ll,k,count;
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("INPUT:");
        str=sc.nextLine();
        l=str.length();
        le=str.split("[ .?!]");
        a=str.toUpperCase().split("[ .?!]");
        ll=a.length;
    }
    void pan()
    {
        if(str.charAt(l-1)=='.'||str.charAt(l-1)=='?'||str.charAt(l-1)=='!')
        {
            for(int i=0;i<ll;i++)
            {
                k=a[i].length();
                for(int j=0;j<k;j++)
                {
                    char ch=a[i].charAt(j);
                    for(int f=0;f<26;f++)
                    {
                        if(alpha[f]==ch)
                        {
                            count++;
                            alpha[f]=' ';
                        }
                    }
                }
            }
            if(count==26)
            System.out.println("IT IS AN PANGRAM");
            else
            System.out.println("IT IS NOT AN PANGRAM");
        }
        else
        System.out.println("INVAILD INPUT!");
    }
    void len()
    {
        if(str.charAt(l-1)=='.'||str.charAt(l-1)=='?'||str.charAt(l-1)=='!')
        {
            max=le[0];min=le[0];
            for(int i=0;i<ll;i++)
            {
                if(max.length()<le[i].length())
                {
                    max=le[i];                    
                }
                else if(min.length()>le[i].length())
                {
                    min=le[i];
                }
            }
            System.out.println("LONGEST WORD: "+max);
            System.out.println("SHORTEST WORD: "+min);
        }
    }
    public static void main(String args[])
    {
        pangram obj=new pangram();
        obj.input();
        obj.pan();
        obj.len();
    }
}