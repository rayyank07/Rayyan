import java.util.*;
public class bank
{
    String name;
    int acc_no;
    double principal;
    Scanner sc=new Scanner(System.in);
    bank()
    {
        System.out.println("Enter the name of the customer:");
        name=sc.nextLine();
        System.out.println("Enter the account number:");
        acc_no=sc.nextInt();
        System.out.println("Enter the principal amount:");
        principal=sc.nextDouble();
    }
    void show()
    {
        
    }
}