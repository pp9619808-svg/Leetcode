package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class TimeNeededToBuyTickets {
    public static int timeRequiredToBuy(int[] tickets, int k) {
int time=0;
for(int i=0;i<tickets.length;i++){
    if(i<=k){
        time+=Math.min(tickets[i],tickets[k]);
    }else {
        time+=Math.min(tickets[i],tickets[k]-1);
    }
}return time;

    }
    public static int TimeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer>q=new LinkedList<>();
        Queue<Integer>q1=new LinkedList<>();
        for(int i=0;i<tickets.length;i++){
            q.add(tickets[i]);
            q1.add(i);
        }
        int cnt=0;
        while (!q.isEmpty()){
            int a=q.poll();
            int b=q1.peek();
            a--;
            cnt++;
            if(k==b && a==0)return cnt;
            if (a>0){
                q.offer(a);
                q1.offer(b);
            }
        }
        return cnt;


    }
    public static void main(String[] args){
        int[]tickets={2,3,2};
        int k=2;
        System.out.println(TimeRequiredToBuy(tickets,k));
    }
}
