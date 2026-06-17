package queues;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfRecentCalls {

    Queue<Integer> q;

    // Constructor
    public NumberOfRecentCalls() {
        q = new LinkedList<>();
    }

    public int ping(int t) {

        q.offer(t);

        // Remove old calls
        while (q.peek() < t - 3000) {
            q.poll();
        }

        return q.size();
    }

    public static void main(String[] args) {

        NumberOfRecentCalls rc = new NumberOfRecentCalls();

        System.out.println(rc.ping(1));     // 1
        System.out.println(rc.ping(100));   // 2
        System.out.println(rc.ping(3001));  // 3
        System.out.println(rc.ping(3002));  // 3
    }
}
