import java.util.Scanner;

public class search_in_strings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name = sc.nextLine();
        char target=sc.next().charAt(0);
        System.out.println(search_string(name,target));
    }
    static boolean search_string(String str,char target)
    {
         if(str.length()==0)
          return false;
          for (int i = 0; i < str.length(); i++) {
            if(target==str.charAt(i))
            {
                return true;
            }
          }
          return false;
    }
}
