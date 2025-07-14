import java.util.Scanner;

public class ceiling_value {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the length of the array");
        int n=sc.nextInt();
        System.out.println("enter target whose ceiling value is to be found");
        int target=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the elements of array");
        for (int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        int s=0;
        int e=arr.length-1;
        int mid=s+e/2;
        while(s<=e){
            mid=s+e/2;
            if(arr[mid]<target)
            {
                s=mid+1;
            }
            else if(arr[mid]>target)
            {
                e=mid-1;
            }
            else if(arr[mid]==target)
            {
                System.out.println(arr[mid]);
            }
            else
            {
                System.out.println(arr[mid+1]);
            }
        }
    }
}
