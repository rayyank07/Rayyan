public class over
{
    void compare(int a,int b)
    {
        if(a>b)
        System.out.print(a);
        else
        System.out.print(b);
    }
    void compare(char ch1,char ch2)
    {
        int a=(int)ch1;
        int b=(int)ch2;
        if(a>b)
        System.out.print(ch1);
        else
        System.out.print(ch2);
    }
    void compare(String str1,String str2)
    {
        int a=str1.length();
        int b=str2.length();
        if(a>b)
        System.out.print(str1);
        else
        System.out.print(str2);
    }
}