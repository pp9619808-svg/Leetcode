package hashmap;

import java.util.*;

public class hashset {
    public static void main(String[] args) {
        HashSet<String> st = new HashSet<>();
        st.add("jamse");
        st.add("scott");
        st.add("jamse");
        System.out.println(st);
        System.out.println(st.contains("jamse"));
        System.out.println(st.size());
        st.remove("jamse");
        System.out.println(st.contains("james"));
        System.out.println(st.size());
        System.out.println("mark");
    for(String s: st){
        System.out.println(s);

    }


    }
}