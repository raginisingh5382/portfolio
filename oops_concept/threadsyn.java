import java.util.Scanner;

class account implements Runnable
{
    int bal;
    account(int b)
    {
        bal=b;
    }
    public void run()
    {

    }
    boolean isSufficientBal(int w) 
    {
        if(bal>w)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
   void withdraw(int amt)
    {
        bal=bal-amt;
        System.out.println("transaction successful");
        System.out.println("current balance "+ bal);
    }
}
class customer implements Runnable
{
    account x1;
    String m1;
    customer(account j1,String g1)
    {
        x1=j1;
        m1=g1;
    }
      public void run()
     {
        Scanner s1=new Scanner(System.in);
        synchronized(x1)
        {
        System.out.println("enter amount to withdraw for "+m1+":");
        int amt=s1.nextInt();
        if(x1.isSufficientBal(amt))
        {
            x1.withdraw(amt);
        }
        else
        {
        System.out.println("insufficient balance");
        }
       }
     }
}
public class threadsyn {
    public static void main(String[] args) {
        account a1=new account(5000);
        customer c1=new customer(a1,"amit");
        customer c2=new customer(a1,"sumit");
        Thread t1=new Thread(c1);
        Thread t2=new Thread(c2);
        t1.start();
        t2.start();
    }
}
