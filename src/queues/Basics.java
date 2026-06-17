package queues;

import java.util.LinkedList;
import java.util.Queue;

public class Basics {
    public static void main(String[] args){
        Queue<Integer> q = new LinkedList<>();
        System.out.println(q.isEmpty()); //true
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q.size());//5
        System.out.println(q);//[1, 2, 3, 4, 5]
        q.remove();
        System.out.println(q);//[2, 3, 4, 5]
        System.out.println(q.size());//4
        q.poll();
        System.out.println(q);//[3, 4, 5]
        System.out.println(q.element());//3 top element current parsent

    }
}
