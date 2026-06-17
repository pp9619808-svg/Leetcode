package stringss;

import java.util.HashMap;
import java.util.Map;

public class RoanToInteger {
    public int romanToInteger(String s){
        HashMap<Character,Integer>map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int sum=0;
        for(int i=0;i<s.length();i++){
            int curr=map.get(s.charAt(i));
            if(i<s.length()-1){
                int next =map.get(s.charAt(i+1));
                if (curr<next){
                    sum-=curr;
                }
                else {
                    sum += curr;
                }

            }else {
                sum+=curr;
             }
        }
        return sum;

    }
    public static void main(String[] args){
          // Roman number
        String s = "LV";
        RoanToInteger obj = new RoanToInteger();
        int result = obj.romanToInteger(s);

        System.out.println(result);

    }
}
