public class dectobin
{
    public void binary(int num)
    {
        int tnum=num;
        int sum=0;
        int n=1;
        while(tnum>0)
        {
            int q=tnum/2;
            int r=tnum%2;
            tnum=q;
            sum=sum+r*n;
            n=n*10;
        }
        System.out.println(sum);
    }
}
