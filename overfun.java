public class overfun
{
    void pattern()
    {
        int t=1;
        for(int i=1;i<=5;i++)
        {
            for (int j=1;j<=1;j++)
            {
                System.out.println(t);
                t=t*11;
            }
        }
    }
    void pattern(int n)
    {
        int p=1;
        for (int i=1;i<=n;i++)
        {
            for(int j=1;j<=1;j++)
            {
                int t=p*p*p;
                p++;
                System.out.print(t+",");
            }
        }
    }
    double fact(double n)
    {
        double f=1;
       for(double i=1;i<=n;i++)
       {
           f=f*i;
           }
       return f;
    }
    void pattern(double n ,double x)
    {
        double sum=0;
        for(double i=1;i<=n;i++)
        {
            sum+=(Math.pow(x,i)/(fact(i)));
        }
        System.out.print(sum);
    }
    void pattern(double m,double n ,double x)
    {
        int t=10;
        int p=0;
        double sum=0;
        for(double i=1;i<=n;i++)
        {
            sum+=((fact(x+p)/t));
            t=t+5;
            p=p+2;
        }
        System.out.print(sum);
    }
}
