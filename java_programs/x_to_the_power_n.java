import java.util.*;
class x_to_the_pwer_n
{
    public static int power(int x,int n)
    {
        int pow=1;
        for(int i=1;i<=n;i++)
        {
         pow=pow*x;
        }
        return pow;
    }
    public static void main(String[] args) {
        System.out.println("enter two numbers");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        int pow=power(x,n);
        System.out.println(pow);
    }
}