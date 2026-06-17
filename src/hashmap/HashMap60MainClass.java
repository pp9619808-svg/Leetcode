package hashmap;

import java.util.HashMap;
import java.util.Map;

public class HashMap60MainClass {
    static void HashMapMethods(){
        //syntax
        Map<String,Integer> mp = new HashMap<>();
        //adding element
        mp.put("Akash",21);
        mp.put("Yash",16);
        mp.put("Lac",17);
        mp.put("Rishika",19);
        mp.put("Harry",18);
        //getting value of a key from the HashMAp
        System.out.println(mp.get("Yash"));//16
        System.out.println(mp.get("Rahul"));//null
        //changing value of a key in the HashMAp
        mp.put("Akash",25);//Akash-25
        System.out.println(mp.get("Akash"));//25
        //removing  a pair from the HashMAP
        System.out.println(mp.remove("Akash"));//25
        System.out.println(mp.remove("riya"));//null
        //checking if a kye is in the HashMap
        System.out.println(mp.containsKey("Akash"));//false
        System.out.println(mp.containsKey("Yash"));//true
        //adding a new  entry only if the  new key doesn't exist alresdy
        mp.putIfAbsent("Yashika",30);//will enter
        mp.putIfAbsent("Yash",30);//will not  enter
        //get all keys in the HashMap
        System.out.println(mp.keySet());//[Rishika, Yash, Harry, Yashika, Lac]
        //get all values in the HASHMap
        System.out.println(mp.values());//[19, 16, 18, 30, 17]
        //get all entries in the HashMap
        System.out.println(mp.entrySet());//[Rishika=19, Yash=16, Harry=18, Yashika=30, Lac=17]
        //traversing all entries of HashMap - multiple methods
        for(String key:mp.keySet()){
            System.out.printf(" age of %s is %d\n",key,mp.get(key));
        }System.out.println();

        for (Map.Entry<String,Integer> e : mp.entrySet()){
            System.out.printf("Age of %s is %d\n ",e.getKey(),e.getValue());
        }
        System.out.println();
        for(var e : mp.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
    }public static void main(String[] args){
        HashMapMethods();
    }


}


