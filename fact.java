public class fact
{
 void case1(double n)
{
 double sum=1;
 for(double i=1;i<=n;i++)
  {
     sum=sum+(1/(fact(i)));
     System.out.print(sum);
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
void case2(double n ,double x)
{
    double sum=x;
 for(double i=1;i<=n;i++)
  {
     sum=sum-(Math.pow(x,i)/(fact(i)));
     System.out.print(sum);
    }
}
void case3 (double n ,double x) 
{
    double s=0;
 for (double i=0;i<=n;i++)
 {
     
     s= s + Math.pow(x,i);
     System.out.print(s);
    }
}
}