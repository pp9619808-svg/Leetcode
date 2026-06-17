package stringss;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
//1331
public class RankTransformOfAnArrAY {
   public static int[]arrayRankTransform(int []arr){
       //copy array
       int[]temp=arr.clone();
       //sort copy
       Arrays.sort(temp);
       HashMap<Integer,Integer> map=new HashMap<>();
      int rank=1;
       //assign rank
       for(int num:temp){
           if(!map.containsKey(num)){
               map.put(num,rank++);
           }
       }
       //replace with rank
       for(int i=0;i<arr.length;i++){
           arr[i]= map.get(arr[i]);
       }
       return arr;
   }
   public static void main(String[] args){
       int[]arr={40,10,30,20};
       RankTransformOfAnArrAY obj= new RankTransformOfAnArrAY();
   int[]  ans=obj.arrayRankTransform(arr);

   for (int x:ans){
   System.out.print(x+ " ");}
   }
}
