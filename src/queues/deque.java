package queues;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class deque {
    public static void main(String[] args){
        Deque<Integer>dq = new LinkedList<>();
        dq.addLast(1);
        dq.addLast(2);
        dq.addLast(3);
        dq.addLast(4);
        dq.addLast(5);
        dq.add(6);
        dq.remove();
        dq.removeAll(dq);
        System.out.println(dq+" ");
        
    }
}
