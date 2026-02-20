public class overloading
{
    void area(int r)
    {
        double a1=3.14*r;
        System.out.println("Area of circle ="+a1);        
    }
    void area(double s)
    {
        double a2=s*s;
        System.out.println("Area of Square"+a2);
    }
    void area (int b,int h)
    {
        int a3=b*h;
        System.out.println("Area of rectangle="+a3);
    }
}