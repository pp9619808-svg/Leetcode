package Quastion;

import java.util.HashSet;
import java.util.Set;

public class DistributeCandies {
    public  static int distributeCandies(int[]candytype) {
        Set<Integer> set = new HashSet<>();
        for (int i : candytype) {
            set.add(i);}
            int n = candytype.length / 2;
            if (set.size() >= n) return n;
            else return set.size();
    }
    public  static void main(String[] args){

        int [] candytype={4,4,5,5,3,3};
        System.out.println(distributeCandies(candytype));
    }
}
