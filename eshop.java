import java.util.Scanner;
public class eshop
{
    String name;
    double price,t;
    void accept()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name of the product:");
        name= sc.nextLine();
        System.out.println("Enter the price of the product:");
        price=sc.nextDouble();
    }
    void calculate()
    {
        if(1000<=price && 25000>=price)
        t=price-(price*0.05);
        else if(25000<price && price<=57000)
        t=price-(price*0.075);
        else if(57000<price && price<=100000)
        t=price-(price*0.1);
        else if(100000<price)
        t=price-(price*0.15);    
    }
    void display()
    {
        System.out.println("The discounted price of "+name+" is "+t);
    }
    public static void main(String args[])
    {
        eshop obj=new eshop();
        obj.accept();
        obj.calculate();
        obj.display();
    }
}