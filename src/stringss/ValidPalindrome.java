package stringss;
//125
public class ValidPalindrome {
    public static boolean isPalindrome(String s){
        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int i = 0;
        int j = clean.length() - 1;

        while (i <= j) {
            if (clean.charAt(i) != clean.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
    public static void main(String[] args){
        String s = "A man, a plan, a canal: Panama";

        ValidPalindrome obj = new ValidPalindrome();
        System.out.println(obj.isPalindrome(s));
    }
}
