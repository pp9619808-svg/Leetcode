package Stacks;

import java.util.Stack;

public class RemoveAllAdjacentDuplicatesInSteing {
    public static String removeDuplicate(String s){
        Stack<Character>stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.isEmpty()&& stack.peek()==ch){
                stack.pop();
            }else {
                stack.push(ch);
            }
        }
        StringBuilder ans=new StringBuilder();
        for(char ch:stack){
            ans.append(ch);
        }
        return ans.toString();
    }
    public static void main(String[] args){
        String s="abbaca";
        RemoveAllAdjacentDuplicatesInSteing obj= new RemoveAllAdjacentDuplicatesInSteing();
        System.out.println(obj.removeDuplicate(s));
    }
}
