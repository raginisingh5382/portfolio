import java.util.Scanner;
class function
{
    public static int fact(int a)
    {
    int mul=1;
     for(int i=a;i>=1;i--)
     mul=i*mul;
     return mul;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int factorial=fact(a);
        System.out.println("factorial of"+a+"="+factorial);
    }
}