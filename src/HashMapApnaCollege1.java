
import java.util.*;

public class HashMapApnaCollege1 {
    public static int union(int arr1[],int arr2[]){
        HashSet<Integer>set = new HashSet<>();
        for(int i = 0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        for (int j = 0;j<arr2.length;j++){
            set.add(arr2[j]);
        }
        return set.size();
    }
    public static int intersection(int arr1[],int arr2[]){
        HashSet<Integer>set=new HashSet<>();
        int count = 0;
        for(int i = 0;i<arr1.length;i++){
        set.add(arr1[i]);}
        for (int j = 0;j<arr2.length;j++){
            if (set.contains(arr2[j])){
                count++;
                set.remove(arr2[j]);
            }
        }
        return count;
    }

    //
//    public static void main(String[] args){
//        int arr1[] = { 7, 3, 9};
//        int arr2[] = {6, 3, 9, 2, 9, 4};
//        System.out.println(union(arr1,arr2));
//        System.out.println(intersection(arr1,arr2));
//    }



    public static String Itinerary(HashMap<String,String>tick){
HashMap<String,String>revMap= new HashMap<>();
for(String key : tick.keySet()){
    revMap.put(tick.get(key),key);
}
        for(String key : tick.keySet()){
            if (!revMap.containsKey(key)){
                return key;
            }
    }
    return null;
    }

//   public static void main(String[] args){
//        HashMap<String,String> tickets = new HashMap<>();
//        tickets.put("Chennai","Bengaluru");
//        tickets.put("Mumbai","Delhi");
//        tickets.put("Goa","Chennai");
//        tickets.put("Delhi","Goa");
//
//        String start = Itinerary(tickets);
//        while (tickets.containsKey(start)) {
//            System.out.print(start+" <= ");
//            start = tickets.get(start);
//        }
//            System.out.println(start);
//    }


    public static void main(String[] args){
      int arr[]= { 10, 2, -2, -20, 10,};
      int k = -10 ;
        HashMap<Integer,Integer> mp = new HashMap<>();
        mp.put(0,1);
        int ans = 0;
        int sum=0;
        for(int j=0;j<arr.length;j++){
            sum+=arr[j];
            if(mp.containsKey(sum-k)){
                ans+=mp.get(sum-k);
            }
            if (mp.containsKey(sum)){
                mp.put(sum,mp.get(sum)+1);
            }else {
                mp.put(sum,1);
            }
        }
        System.out.println(ans);
    }
}
