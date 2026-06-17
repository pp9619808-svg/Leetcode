package Stacks;
import java.util.*;

public class blancedBrackets9 {
    public static boolean isBalance(String str ) {
        Stack<Character> st = new Stack<>();
        int n = str.length();
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == '(') {
                st.push(ch);
            } else {
                if (st.size()==0) return false;
                if (st.peek()=='(') st.pop();
            }
        }
        if(st.size()>0)return false;
            else return true;
        }


        public static boolean isValid(String s){
        Stack<Character>stack=new Stack<>();
        for(char ch: s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
        }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter brackets: ");
        String str = sc.nextLine();

        System.out.println(isBalance(str));
        //System.out.println(isValid("()[]{}"));


        
    }
}
