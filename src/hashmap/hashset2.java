package hashmap;
//leed code 128 q

import java.util.HashSet;

public class hashset2 {
    public  int logestConsecutive(int []nums){
        HashSet<Integer> st= new HashSet<>();
        for(int num:nums)st.add(num);
         int maxStack=0;
        for(int num: st){
            if(!st.contains(num-1)){
                int currNum=num;
                int currStack=1;
                while (st.contains(currNum+1)){
                    currStack++;
                     currNum++;

                }
                maxStack=Math.max(maxStack,currStack);
            }

        }
        return maxStack;
    }
}
