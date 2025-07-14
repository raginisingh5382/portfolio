import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class qqueue {
    public static void main(String[] args) {
        // Queue<Integer> q = new LinkedList<>();
        // q.add(3); 
        // q.add(4); 
        // q.add(5); 
        // q.add(6); 
        // q.add(7); 
        // q.add(8); 

        // System.out.println(q.remove());
        // System.out.println(q.remove());
        // System.out.println(q.remove());
        // System.out.println(q.remove());
        // System.out.println(q.remove());

        Deque<Integer> d=new ArrayDeque<>();
         d.add(89);
         d.addLast(55);  
         d.removeFirst(); 
         d.removeLast(); 
    }
}
