public class stackmain {
    public static void main(String[] args)throws stackException{
        sstack s= new sstack(5);
        s.push(34);
        s.push(45);
        s.push(2);
        s.push(9);
        s.push(18);

        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
    }
}
