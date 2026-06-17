package stringss;

import java.util.Arrays;
//14
public class LongestCommonPrefix {
    public static String longestCommon(String str[]) {
        Arrays.sort(str);
        String str1 = str[0];
        String str2 = str[str.length - 1];
        int idx = 0;
        while (idx < str1.length()) {
            if (str1.charAt(idx) == str2.charAt(idx)) {
                idx++;
            } else {
                break;
            }

        }
        return str1.substring(0, idx);
    }
    public static void main(String[] args){
        String[] strs = {"flower", "flow", "flight"};

        LongestCommonPrefix obj = new LongestCommonPrefix();
        System.out.println(obj.longestCommon(strs));
    }
}
