package Stacks;

public class RemoveOuterParentheses {
    public static String reversouter(String s){
        StringBuilder result = new StringBuilder();
        //track the nesting level
        int level = 0;

        for(char ch: s.toCharArray()){

            if(ch=='('){

                if(level > 0) result.append(ch);
                level++;

            }
            else if(ch==')'){
                level--;
                if(level>0) result.append(ch);

            }
        }

        return result.toString();



    }

public static void main(String[] args){
        String s="(()())(())";
        RemoveOuterParentheses obj=new RemoveOuterParentheses();
        System.out.println(obj.reversouter(s));
}
}