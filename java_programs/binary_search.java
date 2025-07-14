import java.util.*;
public class binary_search
{
    public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("enter length of the array");
    int n=sc.nextInt();
    System.out.println("enter elements of the array");
    int[] arr=new int[n];
    for(int i=0;i<n;i++)
    {
        arr[i]=sc.nextInt();
    }
    System.out.println("enter target to be found");
    int target=sc.nextInt();
    int ans;
    int s=arr[0];
    int e=arr[n-1];
    if(s>e)
     ans=decending_search(arr,target);
    else
     ans=ascending_search(arr,target);
    System.out.println(ans);
}
public static int decending_search(int[] arr,int target){
    int s=0;
    int e=arr.length-1;
    while(s<=e)
    {
    int mid=(s+e)/2;
    if(arr[mid]==target)
     return mid;
    else if(arr[mid]>target)
     s=mid+1;
    else
     e=mid-1;
    }
    return -1;
}
    public static int ascending_search(int[] arr,int target){
        int s=0;
        int e=arr.length-1;
        while(s<=e)
        {    
        int mid=(s+e)/2;
        if(arr[mid]==target)
         return mid;
        else if(arr[mid]<target)
         s=mid+1;
        else
         e=mid-1;
        }
        return -1;
}
}