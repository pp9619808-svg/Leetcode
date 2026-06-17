package LinkedList;


import java.util.ArrayList;
import java.util.List;

public class palindrom {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static boolean isPaliandrome(Node head){
if(head==null||head.next==null)
    return true;
// 1.find middle
        Node slow =head;
        Node fast=head;
        while (fast.next!=null && fast.next.next!=null){
            slow= slow.next;
            fast=fast.next.next;
        }
        //2.reverse second half
        Node secondHalf=reverse(slow.next);
        //3.compare halves
        Node firstHalfe=head;
        while (secondHalf!=null){
            if (firstHalfe.data!=secondHalf.data)return false;
            firstHalfe=firstHalfe.next;
            secondHalf=secondHalf.next;
        }
        return true;

    }
    static Node reverse(Node head){
        Node prev=null;
        Node carr=head;
        while (carr!=null){
            Node next=carr.next;
            carr.next=prev;
            prev=carr;
            carr=next;
        }
        return prev;
    }
//Solution 1
    public  static boolean IsPaliandrome(Node head) {
        List<Integer> arr = new ArrayList<>();

        while (head != null) {
            arr.add(head.data);
            head = head.next;
        }

        int left = 0;
        int right = arr.size() - 1;

        while (left < right) {
            if (!arr.get(left).equals(arr.get(right))) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }



    //Solution 2


    public static boolean ispalindrome(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        Node prev = null;
        while (slow != null) {
            Node temp = slow.next;
            slow.next = prev;
            prev = slow;
            slow = temp;
        }

        Node first = head;
        Node second = prev;

        while (second != null) {
            if (first.data != second.data) {
                return false;
            }
            first = first.next;
            second = second.next;
        }

        return true;
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(2);
        head.next.next.next.next = new Node(1);
        System.out.println(ispalindrome(head));
    }
}



