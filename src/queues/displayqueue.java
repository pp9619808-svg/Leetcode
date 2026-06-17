package queues;

import java.util.*;

public class displayqueue {
    public static void main(String[] args){
        Queue<Integer> q = new LinkedList<>();
        q.add(1);     //add()-push()
        q.add(2);     //remove()/poll()-pop()
        q.add(3);     //peek()/element()-top()
        q.add(4);
        q.add(5);
        Queue<Integer> helper = new ArrayDeque<>();
        while (q.size()>0){
            System.out.print(q.peek() +" ");
            helper.add(q.poll());
        }
        while (helper.size()>0){
            q.add(helper.poll());
        }
}}
