package binaryQustion;

import java.util.HashSet;

public class CheckIfNandItsDoubleExist {
    public static boolean checkIfExist(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {

        // Check if double exists
        if (set.contains(num * 2)) {
            return true;
        }

        // Check if half exists
        if (num % 2 == 0 && set.contains(num / 2)) {
            return true;
        }

        set.add(num);
    }

        return false;
}
public static void main(String[] args){
        int[] nums={10,2,3,5};
        CheckIfNandItsDoubleExist obj=new CheckIfNandItsDoubleExist();
        System.out.println(obj.checkIfExist(nums));
}
}
