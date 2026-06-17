package Quastion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
public class findWords {
    public String[] findWords(String[] words) {
        Set<Character> row1 = Set.of('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p');
        Set<Character> row2 = Set.of('a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l');
        Set<Character> row3 = Set.of('z', 'x', 'c', 'v', 'b', 'n', 'm');
        List<String> res = new ArrayList<>();

        for(String word : words){
            String lower = word.toLowerCase();
            if (row1.contains(lower.charAt(0))){
                int i = 1;
                for (; i < lower.length(); i++){
                    if (!row1.contains(lower.charAt(i))) break;
                }
                if (i == lower.length()) res.add(word);
            }
            else if (row2.contains(lower.charAt(0))){
                int i = 1;
                for (; i < lower.length(); i++){
                    if (!row2.contains(lower.charAt(i))) break;
                }
                if (i == lower.length()) res.add(word);
            }
            else{
                int i = 1;
                for (; i < lower.length(); i++){
                    if (!row3.contains(lower.charAt(i))) break;
                }
                if (i == lower.length()) res.add(word);
            }
        }
        return res.toArray(new String[0]);
    }
    public static void main(String[] args) {
        findWords obj = new findWords();

        String[] input = {"Hello", "Alaska", "Dad", "Peace"};
        String[] output = obj.findWords(input);

        // Print output
        System.out.println(Arrays.toString(output));
    }

}

