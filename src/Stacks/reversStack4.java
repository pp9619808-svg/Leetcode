package Stacks;
import java.util.Stack;
public class reversStack4 {
    //using recursive
    public static void pushAtBottom( Stack<Integer>st , int x ){
        if ( st.size()==0) {
            st.push(x) ;
            return;
        }
        int top = st.pop();
        pushAtBottom(st,x);
        st.push(top);//[1, 2, 3, 4, 5]
    } public static void revers(Stack<Integer>st){
        if(st.size()==1)return;
        int top = st.pop();
        revers(st);
        pushAtBottom(st,top);//[5, 4, 3, 2, 1]
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);
        revers(st);
        System.out.println(st);


        //using stack

//        System.out.println(st);//[1, 2, 3, 4, 5]
//        Stack<Integer> rt = new Stack<>();
//        while (st.size() > 0) {
//            rt.push(st.pop());
//        }
//      System.out.println(rt);//[5, 4, 3, 2, 1]
//       Stack<Integer> qt = new Stack<>();
//        while (rt.size() > 0) {
//            qt.push(rt.pop());
//    }
//        System.out.println(qt);//[5, 4, 3, 2, 1]
//        while (qt.size() > 0) {
//            st.push(qt.pop());
//        }System.out.println(st);//[5, 4, 3, 2, 1]

    }}