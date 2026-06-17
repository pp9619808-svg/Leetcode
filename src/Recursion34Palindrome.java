import java.util.Scanner;
public class Recursion34Palindrome {
    static boolean isPalindrome(String s, int l,int r){
        if(1>=r)return true;
        return (s.charAt(1)==s.charAt(r)&&isPalindrome(s,l+1,r-1));
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(isPalindrome(s,0,s.length()-1));
    }
}// problam havinge this qustion ,problam tipe give allwasi false
