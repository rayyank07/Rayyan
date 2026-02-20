import java.util.Scanner;
public class stringg
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String str = sc.nextLine().toUpperCase();
        String arr[]=str.split("[ .?!]");
        int l=arr.length;
        int count =0;
        for(int i =0;i<l;i++)
        {
            if (arr[i].charAt(0)=='A'||arr[i].charAt(0)=='E'||arr[i].charAt(0)=='I'||arr[i].charAt(0)=='O'||arr[i].charAt(0)=='U')
            {
                System.out.println("The "+(i+1)+" term starts with a Vowel.");
            }
        }
    }
}