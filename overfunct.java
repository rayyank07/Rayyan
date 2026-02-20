public class overfunct
{
    void fac(int n)
    {
        int f=1;
        int i=1;
        for(i=1;i<=n;i++)
        {
            f=f*i;
            System.out.print(f+"+");
        }
    }
    void fact(int n,int x)
    {
        int f=1;
        int i=1;
        double sum1=1;
        for(i=1;i<=n;i++)
        {
            f=f*i;
        }
        for(i=1;i<=n;i++)
        {
            sum1=sum1+(Math.pow(x,i)/f);
            sum1=sum1;
            System.out.print(sum1+"+");
        }
    }
}