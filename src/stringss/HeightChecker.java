package stringss;

import java.util.Arrays;
//1051
public class HeightChecker {
    public int heightChecker(int[]heights){
        int[]expected=heights.clone();
        Arrays.sort(expected);
        int count=0;
        for(int i=0;i<heights.length;i++){
            if(heights[i]!=expected[i]){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {

        int[] heights = {1,1,4,2,1,3};

        HeightChecker obj = new HeightChecker();

        System.out.println(obj.heightChecker(heights));
    }
}

