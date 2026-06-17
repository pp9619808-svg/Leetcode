package queues;

import java.util.LinkedList;
import java.util.*;

//225
public class ImplementStackUsingQueue {
        Queue<Integer> q =new LinkedList<>();

        public void push(int x){
        q.add(x);
        }
        public Integer pop(){//1 2 3 4
            for(int i=1;i<q.size()-1;i++){
                q.add(q.remove());
            }//4 3 2 1
               return q.remove();
        }//1 2 3 4
        public int  peek(){
            for(int i=0;i<q.size()-1;i++){
                q.add(q.remove());
            }//4 3 2 1
           int val=q.peek();
            q.add(q.remove());
            return val;
        }
        public boolean empty(){
            if(q.size()==0)return true;
            else return false;
        }
        public static void main(String[] args){
            ImplementStackUsingQueue st = new ImplementStackUsingQueue();
            st.push(10);
            st.push(22);
            st.push(89);
            st.push(34);
            st.push(12);

            System.out.println("Top: " + st.peek()); // 12
            System.out.println("Pop: " + st.pop());  // 12
            System.out.println("Pop: " + st.pop());  // 34
            System.out.println(st);
            System.out.println("Top: " + st.peek()); // 89
        }

        }



