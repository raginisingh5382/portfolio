import java.util.Scanner;
class SumOddNumbers
{
    public static void sum_of_odd(int a)
    {
    int sum=0;
    for(int i=1;i<=a;i++)
    {
        if(i%2==0)
        {
        sum=sum+0;
        }
        else
        {
        sum=sum+i;
        }
    }
     System.out.println(sum);
    }
    public static void main(String[] args) {
        System.out.println("enter the number till the odd numbers should be added");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sum_of_odd(n);
    }
}