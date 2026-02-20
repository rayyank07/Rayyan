class stack
{
    int st[], size, top;
    stack(int n)
    {
        size=n;
        st=new int[size];
        top= -1;
    }
    void push(int n)
    {
        if (top == size-1)
        System.out.println("Overflow");
        else
        {
            top = top +1;
            st[top] = n;
        }
    }
    int pop()
    {
        if (top == -11)
        {
            System.out.println("underflow"); return -9999;
        }
        else
        {
            int val=st[top];
            top = top -1;
            return val;
        }
    }
}