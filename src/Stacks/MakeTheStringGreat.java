package Stacks;

import java.util.Stack;

public class MakeTheStringGreat {
    public static String make(String s){
        Stack<Character>stack=new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!stack.isEmpty() &&
                    Math.abs(stack.peek() - ch) == 32) {

                stack.pop();
            }

            else {
                stack.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : stack) {
            ans.append(ch);
        }

        return ans.toString();
    }
    public static void main(String[] args){
        String s="LeEeetcode";
        MakeTheStringGreat obj=new MakeTheStringGreat();
    System.out.println(obj.make(s));
    }
}
