import java.util.*;
public class library
{
    double p;
    String name,author;
    Scanner sc=new Scanner(System.in);
    library()//System.out.println();
    {
        System.out.println("Enter the name of the book:");
        name=sc.nextLine();
        System.out.println("Enter the name of the author:");
        author=sc.nextLine();
        System.out.println("Enter the price of the book:");
        p=sc.nextDouble();
    }
    void show()
    {
        
    }
}