public class patter1 {
    public static void main(String[] args) {
        int i;
        for(i=0;i<10;i++)
        { 
            int j; 
            for(j=0;j<9-i;j++)
              System.out.print(" ");
            System.out.println("*");
        }
    }
}
