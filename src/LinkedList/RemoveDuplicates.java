package LinkedList;

public class RemoveDuplicates {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }
    public ListNode deleteNode(ListNode head){
        ListNode temp=head;
        while (temp!=null && temp.next!=null){
            if (temp.val==temp.next.val){
                temp.next=temp.next.next;
            }else {
                temp=temp.next;
            }
        }
        return head;
    } public static void main(String[] args) {

        ListNode a = new ListNode(1);
        ListNode b = new ListNode(1);
        ListNode c = new ListNode(2);
        ListNode d = new ListNode(3);
        ListNode e = new ListNode(3);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        RemoveDuplicates obj = new RemoveDuplicates();

        ListNode ans = obj.deleteNode(a);

        // Print list
        while (ans != null) {
            System.out.print(ans.val + " ");
            ans = ans.next;
        }


    }
}
