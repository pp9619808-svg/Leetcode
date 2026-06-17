package hashmap;
import java.util.*;
public class LongestConsecutive {
    public int longestConsecutive(int[]nums){
    HashSet<Integer> st = new HashSet<>();
    for (int num: nums)st.add(num);
  int maxStreak=0;
    for (int num: st){
        if (!st.contains(num-1)){
            int currNum= num;
            int crrStreak=1;
            while (st.contains(currNum+1)){
                crrStreak++;
                currNum++;
            }
            maxStreak=Math.max(maxStreak,crrStreak);
        }
    }
    return maxStreak;
}
public static void main(String[] args) {
    int[] nums = {100, 4, 200, 1, 3, 2};
    LongestConsecutive obj = new LongestConsecutive();
    System.out.println(obj.longestConsecutive(nums));
}
}
