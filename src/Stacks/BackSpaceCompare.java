package Stacks;

import java.util.Stack;

public class BackSpaceCompare {
    public static Boolean baxkSpace(String s,String t){
        Stack<Character>stack1=new Stack<>();
        Stack<Character>stack2=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch !='#'){
                stack1.push(ch);
            }else if (!stack1.isEmpty()){
                stack1.pop();
            }
        }
        for (char ch:t.toCharArray()){
            if(ch!='#'){
                stack2.push(ch);
            }else if (!stack2.isEmpty()){
                stack2.pop();
            }
        }
        return stack1.equals(stack2);

    }
    public static void main(String[] args){
        String s="ab#";
        String t="ab#c#";
        BackSpaceCompare obj=new BackSpaceCompare();
        System.out.println(obj.baxkSpace(s,t));
    }
}
