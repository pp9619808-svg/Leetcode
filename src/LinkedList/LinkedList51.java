package LinkedList;
public class LinkedList51 {
    //implement a method to find out the length of a linkedList(iterative and recursive)
    public static int length(Node head){
int count = 0;
while (head!=null){
    count++;
    head = head.next;
}return count;
    }

    public static void insertAtEnd(Node head,int val){
        Node temp=new Node(val);
        Node t=head;
        while (t.next!=null){
            t=t.next;
        }
        t.next=temp;

    }




    public static void displayr(Node head){
    if( head==null)return;
    System.out.print(head.data+" ");
    displayr(head.next);
    }
    public static void display(Node head){// displaying a linked list
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    // need for a new linear data structure
    public static class Node{
        int data;
        Node next;
       Node( int  data){
           this.data=data;
       }
    }
    public static void main(String[] args) {
        Node a = new Node(6);
        Node b = new Node(8);
        Node c = new Node(0);
        Node d = new Node(3);
        Node e = new Node(2);
        Node f = new Node(9);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        insertAtEnd(a,45);
        display(a);


        Node temp = a;
        for (int i = 1; i <= 3; i++) {
            System.out.print(temp.data + " ");
            temp = temp.next;}

           while (temp != null){
            System.out.print(temp.data + " ");
               temp = temp.next;
           }
           System.out.println(length(a));//6 8 0 3 2 9 6
        display(a);//6 8 0 3 2 9
        System.out.println();
        displayr(a);//6 8 0 3 2 9;

        }

   }