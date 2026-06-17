package hashmap;

import java.util.HashMap;
import java.util.Map;

public class Hashmap60MaxFreq {
    public static void main(String[] args){
        int[]arr={ 1,4,4,4,4,6};
        Map<Integer,Integer> freq=new HashMap<>();
        for( int el: arr){
            if( !freq.containsKey(el)){
                freq.put(el,1);
            }else {
                freq.put(el,freq.get(el)+1);
            }
        }
        System.out.println(" frequency map");
        System.out.println(freq.entrySet());


        int mxFreq=0,anskey=-1;
        for(var e : freq.entrySet()){
            if (e.getValue()>mxFreq){
                mxFreq=e.getValue();
                anskey = e.getKey();
            }
        }

//        for (var key: freq.keySet()){
//            if(freq.get(key)>mxFreq){
//                mxFreq=freq.get(key);
//                anskey=key;
//            }
//        }
        System.out.printf("%d has max frequency and it occurs %d time ", anskey,mxFreq);
    }

}
