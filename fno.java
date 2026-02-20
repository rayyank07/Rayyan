public class fno
{
    int sum(int a,int b)
    {
        int t=0;
        for(int i=a;i<=b;i++)
        {
         if(i%2==0)
         t+=i;
        }
        return t;
    }
    double sum(double n)
    {
        double sum=0.0;
        for(int i=1;i<=n;i++)
        {
            double t=1.0;
            double f=0+0.2;
            sum=t*(t+f);
            t=t+f;
        }
        return sum;
    }
    int sum(int n)
    {
        int d=0;
        int c=0;
        while(n>0)
        {
         d=n%10;
         if(d%2!=0)
          c+=d;
         n=n/10;   
        }
        return c;
    }
}