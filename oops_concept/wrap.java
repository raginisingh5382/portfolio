public class wrap {
    public static void main(String[] args)
    {
        int x=Integer.parseInt("123");
        int t=Integer.parseInt("1001",2);
        Integer x1=Integer.valueOf("10110",2);
        int y=x1.intValue();
        System.out.println(x);//123
        System.out.println(y);//22
        System.out.println(t);//9
    }
}
