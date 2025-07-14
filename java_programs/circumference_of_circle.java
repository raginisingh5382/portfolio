import java.util.Scanner;
class circumference_of_circle
{
    public static double circumference(int a)
    {
        double c=2*a*3.14;
        return c;
    }
    public static void main(String[] args) {
        System.out.println("enter the radius of the circle");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        double r=circumference(a);
        System.out.println(r);
    }
}