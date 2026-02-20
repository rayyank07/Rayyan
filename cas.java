public class cas
{
    public static void main(int n,int f)
    {
        switch(n)
        {
          case 1:
          {
            for(int i=1;i<=f;i++)
            {
            int a=0;
            int b=3;
            int c=8;
            int t,s,x,l;
            x=c-b;
            s=b*x;
            t=s-c;
            l=t*c;
            
            }
          }
          case 2:
          {
              int s=0;
              int i;
              int t=2;
              for(i=1;i<=f;i+=i++)
              {
                  s+=i/++i;
              }
              System.out.print(s);
          }
          break;
          case 4:
          {
            for(int i=1;i<=f;i++)
           {
           int t=f%i;
           if(t==0)
           System.out.print(i+",");
           }
          }
          break;
        }
    }
}