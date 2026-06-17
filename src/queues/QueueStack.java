package queues;

import java.util.Stack;

//232 leetcode
public class QueueStack {
    Stack<Integer>st=new Stack<>();
    Stack<Integer>helper = new Stack<>();
    //mothad 1
    public void push(int x){
  if (st.size()==0)st.push(x);
  else {
      while (st.size()>0){
          helper.push(st.pop());
      }
      st.push(x);
      while (helper.size()>0){
          st.push(helper.pop());
  }
    }}
    public int pop(){
       return  st.pop();
    }
    public  int peek(){
      return  st.peek();
    }
    public  boolean empty(){
        if (st.size()==0)return true;
        else return false;
    }




    // mathod 2
//    public void push(int x){
//st.push(x);
//    }
//    public int pop(){
//   while (st.size()>1){
//       helper.push(st.pop());
//   }
//   int x=st.pop();
//   while (helper.size()>0){
//       st.push(helper.pop());
//   }
//   return x;
//    }
//
//    public int peek(){
//        while (st.size()>1){
//            helper.push(st.pop());
//        }
//        int x=st.peek();
//        while (helper.size()>0){
//            st.push(helper.pop());
//        }
//        return x;
//    }
//    public boolean empty(){
//if (st.size()==0)return true;
//else return false;
//    }
    public static void main(String[] args){
        QueueStack q = new QueueStack();

        q.push(10);
        q.push(20);
        q.push(30);

        System.out.println("Front: " + q.peek()); // 10
        System.out.println("Remove: " + q.pop()); // 10
        System.out.println("Remove: " + q.pop()); // 20
        System.out.println("Front: " + q.peek()); // 30
    }
}
