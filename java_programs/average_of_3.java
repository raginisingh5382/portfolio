import java.util.Scanner;
class average_of_3
{
    public static void average(int a,int b,int c)
    {
    int sum=a+b+c;
    float avg=sum/3;
    System.out.println("average of the given numbers is "+avg);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        average(a,b,c);
    }
}