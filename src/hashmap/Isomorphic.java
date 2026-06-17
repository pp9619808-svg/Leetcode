package hashmap;
import java.util.HashMap;
import java.util.HashSet;

public class Isomorphic {
   public  boolean isIsomorphic(String s, String t) {
  //      HashMap<Character, Character> mp = new HashMap<>();
//        for (int i = 0; i < s.length(); i++) {
//            char sCH = s.charAt(i);
//            char tCH = t.charAt(i);
//
//            if (mp.containsKey(sCH)) {
//                if (mp.get(sCH) != tCH)
//                    return false;
//            } else if (mp.containsValue(tCH)) {
//                return false;
//            } else {
//                mp.put(sCH, tCH);
//            }
//        }
//        return true;
//    }

       if(s.length() != t.length()) return false;
        HashMap<Character, Character> mp = new HashMap<>();
        HashSet<Character> st = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char sCH = s.charAt(i);
            char tCH = t.charAt(i);

            if (mp.containsKey(sCH)) {
                if (mp.get(sCH) != tCH)
                    return false;
            } else if (st.contains(tCH)) {
                return false;
            } else {
                mp.put(sCH, tCH);
                st.add(tCH);
            }
        }
        return true;
    }

// 🔴 MAIN METHOD (MOST IMPORTANT)
    public static void main(String[] args) {

        Isomorphic obj = new Isomorphic();

        System.out.println(obj.isIsomorphic("egg","add"));   // true
        System.out.println(obj.isIsomorphic("foo","bar"));//false
        System.out.println(obj.isIsomorphic("paper","title"));//true
    }
}
