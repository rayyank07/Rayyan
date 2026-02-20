import java.util.Scanner;
public class stringre
{
    String str;
    String ar[];
    int l;
    int al;
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
        str=sc.nextLine();
        l=str.length();
    }
    void calc()
    {
        ar=str.split("[? .!]");
        al=ar.length;
        for(int i=0;i<al;i++)
        {
            char ch=ar[i].charAt(0);
            for(int j=0;j<al-1;j++)
            {
                char c=ar[j].charAt(0);
                if(c>ch)
                {
                    String temp=ar[i];
                    ar[i]=ar[j];
                    ar[j]=temp;
                }
            }
        }
    }
    void display()
    {
        System.out.println("OUTPUT:");
        System.out.println("LENGTH:"+al);
        System.out.println("REARRANGED SENTENCE:");
        for(int i=0;i<al;i++)
        {
            System.out.print(ar[i]+" ");
        }
    }
    public static void main(String args[])
    {
        stringre obj=new stringre();
        obj.input();
        obj.calc();
        obj.display();
    }
}