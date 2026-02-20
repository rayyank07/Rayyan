import java.util.Scanner;
public class ded
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String thing=sc.nextLine();
        int i=thing.length();
        char c=thing.charAt(i-1);
        if(c=='.')
        {
            thing=thing.toUpperCase();
            System.out.println(thing);
        }
        else if(c=='?')
        {
            thing=thing.toUpperCase();
            System.out.println(thing);
        }
        else if(c=='!')
        {
            thing=thing.toUpperCase();
            System.out.println(thing);
        }
        else
        {
            System.out.println("error");
        }
    }
}