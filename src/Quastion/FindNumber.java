package Quastion;

import java.util.*;

public class FindNumber {
    public List<Integer> findDisappearedNumbers(int[] nums) {
int  size= nums.length;
Set<Integer> set=new HashSet();
List<Integer>list =new ArrayList<>();

for(int i=0;i<nums.length;i++){
    set.add(nums[i]);
}
for (int i=1;i<=size;i++){
    if (!set.contains(i)){
        list.add(i);

    }
}
return list;
    }



    public List<Integer> FindDisappearedNumbers(int[] nums){
    int size=nums.length;
    List<Integer> list=new ArrayList();
    for(int i=0;i<size;i++){
        int idx=Math.abs(nums[i])-1;
        if(nums[idx]>0){
            nums[idx]=nums[idx]*-1;
        }
    }
    for (int i=0;i<size;i++){
        if(nums[i]>0){
     list.add(i+1);
        }
    }
    return list;
    }
    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        FindNumber obj = new FindNumber();
        System.out.println(obj.findDisappearedNumbers(nums));
        System.out.println(obj.FindDisappearedNumbers(nums));

    }

}
