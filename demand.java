import java.util.Scanner;
public class demand
{
    Scanner sc=new Scanner(System.in);
    String pid,pname;
    int pdemand;
    demand()
    {
        System.out.println("Enter the id of product :");
        pid=sc.nextLine();
        System.out.println("Enter the name of product :");
        pname=sc.nextLine();
        System.out.println("Enter the demand of product :");
        pdemand=sc.nextInt();
    }
    void display()
    {
               
    }
}