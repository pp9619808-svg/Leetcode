package stringss;

import javax.print.attribute.standard.OutputBin;
//389
public class FindDifference {
    public static char find(String s, String t){
char result=0;
for(char c: s.toCharArray()){
    result ^= c;
}

        for (char c : t.toCharArray()) {
            result ^= c;
        }

        return result;

    }
    public static char findDifference(String s,String t){
        int[] count = new int[26];

        for (char c : s.toCharArray()) count[c - 'a']++;
        for (char c : t.toCharArray()) count[c - 'a']--;

        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) return (char)(i + 'a');
        }
        return 0;
    }
    public static void main(String[] args){
        String s="abcd";
        String t="abcde";
        FindDifference obj= new FindDifference();
        System.out.println(obj.find(s,t));
            System.out.println(obj.findDifference(s,t));


        }
}
