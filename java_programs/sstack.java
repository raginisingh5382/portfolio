import java.util.Stack;
public class sstack {
    // public static void main(String[] args) {
    //     Stack<Integer> s=new Stack<>();
    //     s.push(34);
    //     s.push(16);
    //     s.push(3);
    //     s.push(9);
    //     s.push(18);


    //     System.out.println(s.pop());
    //     System.out.println(s.pop());
    //     System.out.println(s.pop());
    //     System.out.println(s.pop());
    //     System.out.println(s.pop());
    // }
      
    protected int[] data;
    private static final int default_size=10;

    int ptr = -1;
    public sstack(int size)
    {
        this.data= new int[size];
    }

    public sstack()
    {
        this(default_size);
    }

    public boolean push(int item)
    {
        if(isFull())
        {
            System.out.println("stack is full");
            return false;
        }
        ptr++;
        data[ptr]=item;
        return true;
    }

    public int pop() throws stackException
    {
        if(isEmpty())
        {
            throw new stackException("cannot pop from an empty stack");
        }
         return data[ptr--];
    }

    public int peek() throws stackException
    {
        if(isEmpty())
        {
            throw new stackException("cannot peek from an empty stack");
        }
         return data[ptr];
    }

    public boolean isFull()
    {
        return ptr==data.length-1;
    }

    public boolean isEmpty()
    {
        return ptr==-1;
    }
}
