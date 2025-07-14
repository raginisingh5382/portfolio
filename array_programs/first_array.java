package array_programs;

import java.util.Arrays;
import java.util.Scanner;

public class first_array {
    public static void main(String[] args) {
        {
         Scanner sc=new Scanner(System.in);
         //array of primitives
         int[] ros=new int[5];
        // System.out.println(ros[1]);
        //  String arr[]=new String[4];
        //  System.out.println(arr[0]);
         for(int i=0;i<ros.length;i++)
          {
             ros[i]=sc.nextInt();
         }     
        //  for(int i=0;i<ros.length;i++)
        //  {
        //     System.out.print(ros[i]);
        //  }  
        System.out.println(Arrays.toString(ros)); 
         //array of objects
         String[] str=new String[4];
         for(int i=0;i<str.length;i++)
         {
            str[i]=sc.next();
        } 
        System.out.println(Arrays.toString(str));
    }
    }
}
