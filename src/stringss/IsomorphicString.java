package stringss;
//205
public class IsomorphicString {
    public boolean isIsomorphic(String s, String t) {

    int[] mapS = new int[256];
    int[] mapT = new int[256];

        for (int i = 0; i < s.length(); i++) {

        char c1 = s.charAt(i);
        char c2 = t.charAt(i);

        if (mapS[c1] != mapT[c2]) return false;

        mapS[c1] = i + 1;
        mapT[c2] = i + 1;
    }

        return true;
}
    public static void main(String[] args) {

        String s = "egg";
        String t = "aded";

        IsomorphicString obj = new IsomorphicString();
        System.out.println(obj.isIsomorphic(s, t));
    }
}
