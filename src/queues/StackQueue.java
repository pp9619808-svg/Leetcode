package queues;

import java.util.LinkedList;
import java.util.Queue;
//225 leetcode
public class  StackQueue {
    Queue<Integer>q=new LinkedList<>();
    //push element onto stack
    void push(int x){
        q.add(x);
        int size= q.size();
        //rotate the queus
        for(int i=0;i<size-1;i++){
            q.add(q.remove());
        }
    }
    //remove and return top element
    int pop(){
        if(isEmpty()){
            return -1;
        }
        return q.remove();
    }
    //return top element without removing
    int top(){
        if(isEmpty()){
            return -1;
        }
        return q.peek();
    }
    //check if stack is empty
    boolean isEmpty(){
        return q.isEmpty();
    }
    public static void main(String[] args){
        StackQueue st =new StackQueue();
        st.push(10);
        st.push(22);
        st.push(89);
        System.out.println(st.top());
        System.out.println(st.pop());
        System.out.println(st.top());
        System.out.println(st.isEmpty());
    }
}
