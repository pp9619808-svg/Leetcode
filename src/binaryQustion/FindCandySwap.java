package binaryQustion;

import java.util.HashMap;
import java.util.HashSet;

public class FindCandySwap {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0;
        int sumB = 0;

        for (int x : aliceSizes) {
            sumA += x;
        }

        for (int x : bobSizes) {
            sumB += x;
        }

        int diff = (sumB - sumA) / 2;

        HashSet<Integer> set = new HashSet<>();

        for (int x : bobSizes) {
            set.add(x);
        }

        for (int x : aliceSizes) {

            int y = x + diff;

            if (set.contains(y)) {
                return new int[]{x, y};
            }
        }

        return new int[]{};
    }

    public static void main(String[] args) {

        int[] alice = {1,2};
        int[] bob = {2,3};

        FindCandySwap obj = new FindCandySwap();

        int[] ans = obj.fairCandySwap(alice, bob);

        System.out.println(ans[0] + " " + ans[1]);
    }
}