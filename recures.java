public class recures
{
        double fac(int n)
        {
            if(n==0)
            return 1;
            else
            return n*fac(n-1);
        }
        double powa(int n,int x)
        {
            return (Math.pow(n,x));
        }
        
}