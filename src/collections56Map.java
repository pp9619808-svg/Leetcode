import java.util.*;

public class collections56Map {
    public static void main(String[] args){
        Map<Integer,String> mp=new HashMap<>();
        mp.put(3,"Aman");
        mp.put(1,"rohan");
        mp.put(2,"Riya");
        // Iterating over keys in c map
for( Integer i :mp.keySet()){
    System.out.println(i);
}
//Iterating over the key,value mapping
        for(var e : mp.entrySet()){
            System.out.println(e.getValue());
        }
     //   mp.putIfAbsent(1,"priya");
       // System.out.println(mp);
     //   System.out.println(mp.entrySet());
//        System.out.println(mp.get(2));// Riya
//        System.out.println(mp.containsKey(4));
//        System.out.println(mp.containsValue("Riya"));
      //  System.out.println(mp.keySet());
     //   System.out.println(mp.values());

    }
}
