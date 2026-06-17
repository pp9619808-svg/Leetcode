package Quastion;

import java.util.*;

public class Sum3 {
    //Optimized (Two Pointer) — O(n²)
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    //Brute Force — O(n³)
    public List<List<Integer>> ThreeSum(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {

                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> temp = Arrays.asList(nums[i], nums[j], nums[k]);
                        Collections.sort(temp); // normalize
                        set.add(temp);
                    }
                }
            }
        }
        return new ArrayList<>(set);
    }




    //Better Approach
    // Function to find triplets with sum zero
    public List<List<Integer>> threesum(int[] nums) {
        // Store unique triplets
        Set<List<Integer>> ans = new HashSet<>();
int n=nums.length;
        // First loop for first element
        for (int i = 0; i < n; i++) {
            // Set to store elements seen in this iteration
            Set<Integer> hashset = new HashSet<>();

            // Second loop for second element
            for (int j = i + 1; j < n; j++) {
                // Calculate third element needed
                int third = -(nums[i] + nums[j]);

                // If third already in set, we found a triplet
                if (hashset.contains(third)) {
                    List<Integer> temp = Arrays.asList(nums[i], nums[j], third);
                    Collections.sort(temp);
                    ans.add(temp);
                }

                // Add current element to set
                hashset.add(nums[j]);
            }
        }

        // Convert set to list
        return new ArrayList<>(ans);
    }


    public static void main(String[] args) {

        int[] nums = {-1, 0, 1, 2, -1, -4};

        Sum3 obj = new Sum3();
        List<List<Integer>> result = obj.threesum(nums);

        System.out.println(result);
}
}