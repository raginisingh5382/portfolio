import java.util.Scanner;
class greater_of_two
{
    public static int greateroftwo(int a,int b)
    {
        if(a>b)
        return a;
        else
        return b;
    }
    public static void main(String[] args) {
        System.out.println("enter the numbers");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int greater=greateroftwo(a,b);
        System.out.println(greater);
    }
}