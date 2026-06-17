import javax.swing.filechooser.FileSystemView;
import java.io.PrintStream;
import java.util.*;
import java.util.concurrent.StructuredTaskScope;

public class Collections59 {
    static void ArrayListExamples(){
     //   ArrayList<Integer> l = new ArrayList<>();
        LinkedList<Integer> l = new LinkedList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        System.out.println(l);//1 2 3
        System.out.println(l.get(1));// 1-based indexing = 2
        l.set(1,10);//modify at index i
        System.out.println(l);//1 10 3
        System.out.println(l.contains(10));//
    }
    static void PriorityQueueExamples(){
      //  PriorityQueue<Integer> pq = new PriorityQueue<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());// max pq
        pq.add(10);
        pq.add(5);
        pq.add(7);
        System.out.println(pq.peek());//5- the smallest elt has the highest priority queue
        System.out.println(pq);//gurantee - topmost priority elt will be provcesses
       System.out.println(pq.poll());//5
        System.out.println(pq);
        System.out.println(pq.peek());//7


    }
    static void QueueInterFaceExamples(){
        LinkedList<Integer> q = new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        System.out.println(q.peek());//1
        System.out.println(q.pop());//1 also remove one
        System.out.println(q.peek());//2
        System.out.println(q.isEmpty());//false
        System.out.println(q.size());//2
        System.out.println(q);
    }
    static void StackExamples(){
        Stack<String>st = new Stack<>();
        st.push("pw");
        st.push("skills");
        System.out.println(st.peek());//skills
        System.out.println(st.pop());//skills(will also remove it)
        System.out.println(st.peek());//pw
        System.out.println(st.size());//1
        System.out.println(st.empty());//false
    }
    static void SetInterFaceExamples(){
      //  HashSet<Integer> st=new HashSet<>();
        LinkedHashSet<Integer> st=new LinkedHashSet<>();

        st.add(1);
        st.add(2);
        st.add(3);
        st.add(38);
        st.add(13);
        st.add(32);

        System.out.println(st);// 1 2 3
        st.remove(2);
        System.out.println(st.contains(2));// false
        System.out.println(st.size());//2

    }
    static void DequeExamples(){
        Deque<Integer> dq = new LinkedList<>();
        dq.addFirst(1);
        dq.addFirst(2);
        dq.addLast(3);
        dq.addLast(4);
        System.out.println(dq);//2 1 3 4
        System.out.println(dq.pollFirst());//2
        System.out.println(dq.pollLast());//4
        System.out.println(dq);//1 3


    }
public static void main(String[] args){
      //  ArrayListExamples();
      //  StackExamples();
//QueueInterFaceExamples();
   // PriorityQueueExamples();
   // DequeExamples();
    SetInterFaceExamples();
    }
}
