package stringss;

import java.util.HashSet;
//3
public class LongthSubstring {
public static int longthOfLongest(String s){
    HashSet<Character> set = new HashSet<>();
    int left = 0;
    int maxLen = 0;

    for (int right = 0; right < s.length(); right++) {

        while (set.contains(s.charAt(right))) {
            set.remove(s.charAt(left));
            left++;
        }
        set.add(s.charAt(right));
        maxLen = Math.max(maxLen, right - left + 1);
    }
    return maxLen;
}
    public static void main(String[] args){
        String s="abcabcbb";
  LongthSubstring obj=new LongthSubstring();
  System.out.println(obj.longthOfLongest(s));
    }
}
