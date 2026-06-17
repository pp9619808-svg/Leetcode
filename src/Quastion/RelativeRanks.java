package Quastion;

import java.util.Arrays;

public class RelativeRanks {
    public String[] FindRelativeRanks(int[] score) {
                int n = score.length;
                int max = 0;
                for (int x : score) {
                    if (x > max) {
                        max = x;
                    }
                }
                int score_idx[] = new int[max + 1];
                for (int i = 0; i < n; i++) {
                    score_idx[score[i]] = i + 1;
                }

                String rank[] = new String[n];
                int c = 1;
                String medals[] = { "Gold Medal", "Silver Medal", "Bronze Medal" };

                for (int i = max; i >= 0; i--) {
                    if (score_idx[i] != 0) {
                        int org_idx = score_idx[i] - 1;
                        if (c < 4) {
                            rank[org_idx] = medals[c - 1];
                        } else {
                            rank[org_idx] = Integer.toString(c);
                        }
                        c++;
                    }
                }
                return rank;
    }

    public String[] findRelativeRanks(int[] score) {

        int n = score.length;

        int[][] arr = new int[n][2]; // [score, index]

        for (int i = 0; i < n; i++) {
            arr[i][0] = score[i];
            arr[i][1] = i;
        }

        // sort by score descending
        Arrays.sort(arr, (a, b) -> b[0] - a[0]);

        String[] res = new String[n];

        for (int i = 0; i < n; i++) {
            int idx = arr[i][1];

            if (i == 0) res[idx] = "Gold Medal";
            else if (i == 1) res[idx] = "Silver Medal";
            else if (i == 2) res[idx] = "Bronze Medal";
            else res[idx] = String.valueOf(i + 1);
        }

        return res;
    }



public static void main(String[] args) {
        RelativeRanks obj = new RelativeRanks();

        int[] score = {10,3,8};

        String[] result = obj.findRelativeRanks(score);

        // ✅ Print output
        System.out.println(Arrays.toString(result));
    }

}
