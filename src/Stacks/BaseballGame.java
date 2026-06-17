package Stacks;

import java.util.Stack;

public class BaseballGame {
    public static int calPoints(String[]ops){
        Stack<Integer>stack=new Stack<>();
        for(String op:ops){
            if(op.equals("C")){
                stack.pop();
            }
            else if (op.equals("D")){
                stack.push(stack.peek()*2);
            }else if (op.equals("+")){
                int top=stack.pop();
                int newScore=top+stack.peek();
                stack.push(top);
                stack.push(newScore);

            }
            else {
                stack.push(Integer.parseInt(op));
            }
        }
        int sum=0;
        for(int score: stack){
            sum+=score;
        }
        return sum;
    }
    public static void main(String[] args){
        String[]ops={"5","2","C","D","+"};
        BaseballGame obj=new BaseballGame();
        System.out.println(obj.calPoints(ops));
    }
}
