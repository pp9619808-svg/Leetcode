package stringss;

import static java.util.Collections.swap;

public class ReversVowels {
    static boolean isVowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
                ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            return true;
        return false;
    }
    public static String revers(String s) {
        char[] arr = s.toCharArray(); // ✅ convert to array
        int l = 0;
        int r = s.length() - 1;
        while (l < r) {
            if (l < r && !isVowel(arr[l])) {
                l++;
            } else if (l < r && !isVowel(arr[r])) {
                r--;
            } else {
                // ✅ swap
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;
                r--;
            }
        }
        return s;
    }
    public static void main(String[] args){
        String s="IceCreAm";
        ReversVowels obj=new ReversVowels();
        System.out.println(obj.revers(s));
    }
}
