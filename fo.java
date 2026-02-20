public class fo
{
    void s(int n,int x)
    {
        double s=0.0;
        for(int i=1;i<=n;i++)
        {
            if(i%2==0)
            s+=x/i;
            else
            s+=x/i;
        }
        System.out.println(s);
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
    void ds()
    {
        long s=0;
        for(int i=1;i<=20;i++)
        {
            s+=fact(i);
        }
        System.out.println(s);
    }
}