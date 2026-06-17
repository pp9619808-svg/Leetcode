package hashmap;
//this qustion is ablabal on GG
import java.util.*;

public class LargestSubarray {
    int zeroSumLargestSubarray(int[]arr,int n ){
        HashMap<Integer,Integer>mp = new HashMap<>();
        int maxLen = 0 ,prefsum =0;
        mp.put(0,-1);
        for (int i = 0; i < arr.length; i++) {
            prefsum +=arr[i];
if(mp.containsKey(prefsum)){
    maxLen=Math.max(maxLen,i-mp.get(prefsum));
} else{
    mp.put(prefsum,i);
}
        }
        return maxLen;
    }
    public static void main(String[] args) {

        LargestSubarray obj = new LargestSubarray();

        int arr[] = {15,-2,2,-8,1,7,10,23};

        System.out.println(obj.zeroSumLargestSubarray(arr,arr.length));
    }

}
