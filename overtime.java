import java.util.*;
public class overtime extends empsal
{
    int hours,totsal;
    Scanner sc=new Scanner(System.in);
    overtime()
    {
        System.out.println("Enter the overtime hours :");
        hours=sc.nextInt();        
    }
    void calsal()
    {
        if(30<hours && hours<=40)
        {
            totsal=salary+3000;
        }
        else if(40<hours)
        {
            totsal=salary+5000;
        }
    }
    void show()
    {
        System.out.println("Name of employee:"+empnum);
        System.out.println("Code of employee:"+empcode);
        System.out.println("Salary of employee:"+salary);
        System.out.println("Overtime of employee:"+hours);
        System.out.println("The total salary is:"+totsal);
    }
    public static void main()
    {
        overtime obj=new overtime();
        obj.calsal();
        obj.show();
    }
}