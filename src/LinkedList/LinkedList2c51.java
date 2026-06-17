package LinkedList;
 //implement a method to return the element at any given index of the linked list.
public class  LinkedList2c51 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
      }
      public static class linkedlist{
          Node head = null;
          Node tail = null;

        void insertAtEnd(int val){
            Node temp = new Node(val);
            if( head==null){
                head= temp;
            }else {
                tail.next = temp;
            }
            tail=temp;
        }
          // implement a method to insert a node at the end of a linked list.
        void insertAtHead(int val){
            Node temp=new Node(val);
           if(head == null){
               head = tail=temp ;
           }else {
               temp.next = head;
               head = temp;
           }
        }
        void insertAt(int idx,int val){
            Node t=new Node(val);
            Node temp=head;
            if (idx==Size()){
                insertAtEnd(val);
                return;
            }else if (idx==0){
                insertAtHead(val);
                return;
            }
            for(int i = 1 ;i<=idx-1;i++){
             temp= temp.next;
            }
            t.next=temp.next;
            temp.next=t;
        }
        int getAt(int idx){
            Node temp= head;
            for (int i=1;i<=idx;i++){
                temp=temp.next;
            }
            return temp.data;
        }



        void display(){
            Node temp = head;
            while (temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
          }
          int Size(){
              Node temp = head;
              int count=0;
              while (temp!=null){
                  count++;
                  temp=temp.next;
              }
              return count;
      }}
  public static void main(String[] args) {
      linkedlist ll = new linkedlist();
      ll.insertAtEnd(4);
      ll.display();
      System.out.println();
      ll.insertAtEnd(5);
      ll.display();
      System.out.println();
      ll.insertAtEnd(12);
      ll.display();
      ll.insertAtHead(13);
      ll.display();
      System.out.println();
      ll.insertAt(4, 10);
      ll.display();

      ll.getAt(3);
       System.out.println();



  }}

