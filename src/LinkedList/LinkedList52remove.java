package LinkedList;

public class LinkedList52remove {
    //finding  Nth Node from the end of linked lst.
    public static Node nthNode(Node head,int n){
int size =1;
Node temp = head;
while (temp!=null){
    size++;
    temp=temp.next;
}int m = size-n+1;
temp=head;
for (int i=1;i<m-1;i++){
    temp=temp.next;
}
return temp;
}
public static Node nthNode2(Node head,int n){
        Node slow = head;
        Node fast = head;
        for (int i = 1;i<=n;i++) {
            fast = fast.next;

        }while (fast!=null){
            slow=slow.next;
            fast=fast.next;
        }return slow;
}

// removing nth node from the end of linkedlist n one traversal
public static Node  deleteNodeFroomEnd(Node head,int n){
        Node slow = head;
        Node fast = head;
        for (int i = 1;i<=n;i++){
            fast= fast.next;
        }
        if (fast==null){
            head= head.next;
            return head;
        }
        while (fast.next!=null){
            slow= slow.next;
            fast=fast.next;

        }
        slow.next=slow.next.next;
        return head;
}
public static void disply(Node head){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.data+" ");
            temp= temp.next;
        }
        System.out.println();
    }

public static class Node {
       int data;
       Node next;

       Node(int data) {
           this.data = data;
       }}

    public static void main(String[] args){
        Node a = new Node(100);
        Node b = new Node(13);
        Node c = new Node(4);
        Node d = new Node(5);
        Node  e= new Node(12);
        Node f = new Node(10);
        a.next=b;//100
        b.next=c;//13
        c.next=d;//5
        d.next=e;//12
        e.next=f;//10
        Node q = nthNode(a,2);
       System.out.println(q.data);

        disply(a);
      a=deleteNodeFroomEnd(a,2);
       disply(a);
    }
}
