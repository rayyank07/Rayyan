import java.util.Scanner;
public class merarr
{
    int a[],b[],c[],aa,bb,cc;
    int count =0;
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of arr a (>3)");
        aa=sc.nextInt();
        a=new int [aa];
        System.out.println("Enter the element of the array");
        for(int i=0;i<aa;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the length of arr b (>3)");
        bb=sc.nextInt();
        b=new int [bb];
        System.out.println("Enter the element of the array");
        for(int i=0;i<bb;i++)
        {
            b[i]=sc.nextInt();
        }
    }
    void merge()
    {
        if(aa>bb && aa+bb<8)
        {
            cc=((aa+bb)/2)+1;
        }
        else if(aa>bb && aa+bb>8)
        {
            cc=((aa+bb)/2);
        }
        else if(bb>aa && bb+aa<8)
        {
            cc=((aa+bb)/2);
        }
        else if(bb>aa && aa+bb>8)
        {
            cc=((aa+bb)/2)+1;
        }
        else if(aa==bb)
        {
            cc=((aa+bb)/2);
        }
        c=new int[cc];
        for(int i=0;i<aa;i++)
        {
            if(i%2==1)
            {
                c[count]=a[i];
                count++;
            }
        }
        for(int i=0;i<bb;i++)
        {
            if(i%2==0)
            {
                c[count]=b[i];
                count++;
            }
        }
        cc=c.length;
    }
    void display()
    {
       for(int i=0;i<cc;i++)
        {
            System.out.print(c[i]+",");
        } 
    }
    public static void main(String args[])
    {
        merarr obj=new merarr();
        obj.input();
        obj.merge();
        obj.display();
    }
}