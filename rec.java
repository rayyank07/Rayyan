import java.util.Scanner;
public class rec
{
    int fact(int n)
    {
        if(n==1)
        return 1;
        else
        return n*fact(n-1);        
    }
    int np(int p,int n)
    {
      if(p==1)
        return 1;
        else
        return(n*p)+n*(p-1);
    }
}