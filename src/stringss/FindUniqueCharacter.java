package stringss;
//387
public class FindUniqueCharacter {
    public static int findChar(String s) {
        int[] count = new int[26];

        // Step 1: count frequency
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        // Step 2: find first unique
        for (int i = 0; i < s.length(); i++) {
            if (count[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }
    public static void main(String[] args){
        String s="leetcode";
        FindUniqueCharacter obj=new FindUniqueCharacter();
        System.out.println(obj.findChar(s));
    }
}