package LinkedList;

public class LinkedList53 {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val=val;
        }
    }
    public static void display(Node head){
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void displayRevers(Node tail){
        Node temp= tail;
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.prev;
        }
        System.out.println();
    }
    public static void rendamdisplay(Node rendom){
        Node temp=rendom;
        while (temp.prev!=null){
            temp=temp.prev;
        }
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static Node insertAtHead(Node head,int x){
        Node t= new Node(34);
        t.next=head;
        head.prev=t;
        head=t;
        return head;
    }
    public static void  inseartAtTail(Node head,int x){
        Node temp=head;
        while (temp.next!=null){
            temp=temp.next;
        }
        Node t=new Node(x);
        temp.next=t;
        t.prev=temp;
    }
    public static void insertArInx(Node head, int idx,int x){
        Node s=head;
        for (int i=1;i<=idx-1;i++){
          s=s.next;
        }
        Node r=s.next;
        Node t=new Node(x);
       s.next=t;
       t.prev=s;
       t.next=r;
       r.prev=t;
    }
    public static void  main(String[] args){
        Node a=new Node(4);
        Node b=new Node(10);
        Node c=new Node(2);
        Node d=new Node(99);
        Node e=new Node(5);
      a.prev=null;
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;
        d.next=e;
        e.prev=d;
        e.next=null;
     display(a);//4 10 2 99 2
     // displayRevers(e);//2 99 2 10 4
    //  rendamdisplay(e);//4 10 2 99 2

        insertArInx(a,4,54);
        display(a);//4 10 2 99 54 5
       // inseartAtTail(a,77);
        //display(a);//4 10 2 99 2 77

        //Node newHead=insertAtHead(a,35);
        //display(newHead);//34 4 10 2 99 2 77
    }
}
