package stringss;

import java.util.Arrays;

public class ReverseString {
    public static void  reversString(char[]s){
        int left=0;
        int right=s.length-1;
        while (left<right){
            char tamp=s[right];
            s[right]=s[left];
            s[left]=tamp;
            left++;
            right--;
        }
    }
    public static void main(String[] args){
        char[]s={'h','e','l','l','o'};
        ReverseString obj=new ReverseString();
        obj.reversString(s);
        System.out.println(Arrays.toString(s));
    }
}
