package Quastion;

import java.util.Arrays;

public class aaa {
public static boolean anagram(String s,String t){
  if (s.length()!=t.length()) return  false;
   char[] a=s.toCharArray();
   char[] b=t.toCharArray();
   Arrays.sort(a);
   Arrays.sort(b);
   return  Arrays.equals(a,b);
}


    public static boolean Anagram(String s,String t){
        if (s.length()!=t.length()) return  false;
        int[]count=new  int[26];
         for (int i=0;i<s.length();i++){
             count[s.charAt(i)-'a']++;
             count[t.charAt(i)-'a']--;
         }
         for (int a:count){
             if (a!=0)return false;
         }
    return true;

    }

    public static void main(String[] args) {
   String s="anagram";
String t="nagaram";
aaa obj=new aaa();
System.out.println(obj.Anagram(s,t));
    }}