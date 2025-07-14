public class dll {

    Node head;

    public void insertatfirst(int val){
        Node n=new Node(val);
        n.next=head;
        n.prev=null;
        if(head!=null)
          head.prev=n;
        head=n;
    }

    public void display(){
        Node temp=head;
        Node last=null;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println("end");
    }


    private class Node{
        int val;
        Node next;
        Node prev;

        public  Node(int val){
            this.val=val;
        }

        public  Node(int value , Node next, Node prev){
            this.val=value;
            this.prev=prev;
            this.next=next;
        }
    }
}
