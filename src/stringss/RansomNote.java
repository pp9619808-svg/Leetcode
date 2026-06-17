package stringss;
//383
public class RansomNote {
    public boolean canCount(String ransomNote,String magazine){
        int[]count=new int[26];
        // Step 1: count magazine
        for (char c : magazine.toCharArray()) {
            count[c - 'a']++;
        }

        // Step 2: use for ransomNote
        for (char c : ransomNote.toCharArray()) {
            count[c - 'a']--;

            if (count[c - 'a'] < 0) {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {

        String ransomNote = "aa";
        String magazine = "aab";

        RansomNote obj = new RansomNote();
        System.out.println(obj.canCount(ransomNote, magazine));
    }
    }

