public class ll {
    Node head;
    Node tail;

    int size=0;

    public void insertatfirst(int value){
        Node n= new Node(value);
        n.next=head;
        head=n;
        if(tail==null){
            tail=n;
        }
        size++;
    }

    public void insertatlast(int value){
        if(tail==null){
            insertatfirst(value);
            return;
        }
        Node n= new Node(value);
        tail.next=n;
        tail=n;
        size++;
    }

    public void insertatposition(int value,int position){
        if(tail==null){
            insertatfirst(value);
            return;
        }
        Node temp=head;
        int v=0;
        Node n= new Node(value);
        while(v!=position-1)
        {
            temp=temp.next;
            v++;
        }
        n.next=temp.next;
        temp.next=n;
        size++;
    }

    public void deleteatfirst(){
        if(head==null) 
         return;
        else if(size==1)
        {
        System.out.println(head.val);
         head=null;
        }
        else
        {
        System.out.println(head.val);
        head=head.next;
        }
        size--;
    }

    public void deleteatlast(){
        Node temp=head;
        if(head==null)
         return;
        else if(size==1)
         deleteatfirst();
        while(temp.next.next!=null)
        {
            temp=temp.next;
        }
        System.out.println(temp.next.val);
        temp.next=null;
        size--;
    }


    public void deleteatposition(int position){
        Node temp=head;
        if(head==null)
         return;
        else if(size==1)
         deleteatfirst();
        else{
          int track_position=0;
          while(track_position!=position-1){
           temp=temp.next; 
           track_position++;
          }
          System.out.println(temp.next.val);
          temp.next=temp.next.next;
        }
        size--;
    }

    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println("end");
    }

    public class Node{
        int val;
        Node next;

        Node(int value){
            this.val=value;
        }

        Node(int value,Node next){
            this.val=value;
            this.next=next;
        }
    }
}
