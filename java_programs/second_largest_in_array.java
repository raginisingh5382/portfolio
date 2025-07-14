import java.util.*;
public class second_largest_in_array
{
    public static void main(String[] args)
    {
      int first=0;
      int second=0;
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      if(n<2)
      {
        System.out.println(-1);
      }
      int[] arr=new int[n];
      for(int i=0;i<arr.length;i++)
      {
        arr[i]=sc.nextInt();
      }
      for(int i=0;i<arr.length;i++)
      {
        if(arr[i]>first)
        {
            second=first;
            first=arr[i];
        }
        else if(arr[i]>second&&arr[i]!=first)
         second=arr[i];
      }
      System.out.println(second);
    }
}