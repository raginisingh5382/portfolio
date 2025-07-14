public class linkedlist {

    private node head;
    private node tail;

    private int size;

    // public linkedlist()
    // {
    //     this.size=0;
    // }


    public void insertatfirst(int value){
        node n=new node(value);
        n.next=head;
        head=n;

        if(tail==null)
        {
            tail=head;
        }
        size++;
    }

    public void insertatend(int value)
    {
        node n=new node(value);
        if(tail==null)
        {
            insertatfirst(value);
            return;
        }
        tail.next=n;
        tail=n;
        size++;
    }

    public void insertatposition(int value,int position)
    {
        node temp=head;
        if(position==0)
        {
            insertatfirst(value);
            return;
        }
        if(position==size||position>size)
        {
            insertatend(value);
            return;
        }
        for(int i=1;i<position;i++)
        {
            temp=temp.next;
        }
        node n=new node(value,temp.next);
        temp.next=n;
        size++;
    }

    public void display()
    {
        node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.value+" -> ");
            temp=temp.next;
        }
         System.out.println("end");
    }


    private class node{
        private int value;
        private node next;

        public node(int value){
                this.value=value;
        }

        public node(int value,node next){
            this.value=value;
            this.next=next;
    }       
     }
}
