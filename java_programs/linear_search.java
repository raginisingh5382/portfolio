import java.util.Scanner;

public class linear_search {
    public static void main(String[] args)
    {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int target=sc.nextInt();
      int[] arr=new int[n];
      for (int i = 0; i < arr.length; i++) {
        arr[i]=sc.nextInt();
      }
      int ans= linearsearch(arr, target);
      System.out.println(ans);
    }
    static int linearsearch(int[] arr,int target)
    {
        if(arr.length==0)
        {
            return -1;
        }
        //run a loop
        for (int i = 0; i < arr.length; i++) {
            int  element=arr[i];
            if(element==target)
            {
                return i;
            }
        }
        return -1;
    }
}
