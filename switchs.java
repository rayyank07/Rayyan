import java.util.Scanner;
public class switchs
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks scored in exam:");
        int n=sc.nextInt();
        if(n>89)
        System.out.println("You got an A");
        else if(n>79)
        System.out.println("You got an B");
        else if(n>69)
        System.out.println("You got an C");
        else if(n>59)
        System.out.println("You got an D");
        else if(n>59)
        System.out.println("You got an E");
        else
        System.out.println("You got an F");
    }
}