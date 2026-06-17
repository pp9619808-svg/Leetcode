package Stacks;

import java.util.Scanner;
import java.util.Stack;


public class moveStacksInSameOrder1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Stack<Integer>st = new Stack<>();
        // input mathad{

//        int n;
//        System.out.println("enter the number of elements :");
//n= sc.nextInt();
//System.out.println("enter the elements :" );
//for (int i = 1;i<=n;i++){
//    int x= sc.nextInt();
//    st.push(x);
//}System.out.println(st);}


        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);
        //reverse order
        Stack<Integer> rt= new Stack<>();
        while (st.size()>0){
            rt.push(st.pop());
//            rt.push(x);
//            int x= st.peek();
//           st.pop();
        }
        System.out.println(rt);



    }
}
