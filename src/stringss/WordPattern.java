package stringss;

import java.util.HashMap;
import java.util.Map;
//290
public class WordPattern {
    public static boolean wordPattern(String pattern, String s){
        String[] words = s.split(" ");

        if (pattern.length() != words.length) return false;

        HashMap<Character, String> map1 = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {

            char ch = pattern.charAt(i);
            String word = words[i];

            // char → word
            if (map1.containsKey(ch)) {
                if (!map1.get(ch).equals(word)) return false;
            } else {
                map1.put(ch, word);
            }

            // word → char
            if (map2.containsKey(word)) {
                if (map2.get(word) != ch) return false;
            } else {
                map2.put(word, ch);
            }
        }

        return true;
    }

    public static void main(String[] args){


        String pattern = "abba";
        String s = "dog cat cat dog";

        WordPattern obj = new WordPattern();
        System.out.println(obj.wordPattern(pattern, s));
    }
}
