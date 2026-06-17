package LinkedList;

 public class searchKey {
     public static class Node {
     int data;
            Node next;
            Node(int data){
                this.data=data;
                this.next=null;
            }
     }
static  boolean search(Node head,int key){
         Node temp=head;
         while (temp!=null){
         if(temp.data==key){
             return true;
         }
         temp=temp.next;
         }
         return false;
}
     public static void main(String[] args){
Node head=new Node(10);
head.next=new Node(1);
head.next.next=new Node(15);
head.next.next.next=new Node(19);
head.next.next.next.next=new Node(17);
         int key=10;
         System.out.println(search(head,key));
     }
 }