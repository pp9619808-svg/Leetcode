package LinkedList;

public class shorting {
     static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static  Node segregate(Node head){
        if(head == null || head.next == null) return head;

        Node zeroHead = new Node(-1), zeroTail = zeroHead;
        Node oneHead = new Node(-1), oneTail = oneHead;
        Node twoHead = new Node(-1), twoTail = twoHead;

        Node curr = head;

        while(curr != null){
            if(curr.data == 0){
                zeroTail.next = curr;
                zeroTail = zeroTail.next;
            }
            else if(curr.data == 1){
                oneTail.next = curr;
                oneTail = oneTail.next;
            }
            else{
                twoTail.next = curr;
                twoTail = twoTail.next;
            }
            curr = curr.next;
        }
// Connect the three lists
        zeroTail.next = (oneHead.next != null) ? oneHead.next : twoHead.next;
        oneTail.next = twoHead.next;
        twoTail.next = null;

        return zeroHead.next;
    }
    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args){
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(0);
        head.next.next.next = new Node(1);
        head.next.next.next.next = new Node(2);
        head.next.next.next.next.next = new Node(0);
        head = segregate(head);
        printList(head);
    }
    }
