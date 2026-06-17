package stringss;

import java.util.Arrays;

public class TheKWeakestRowMatrix {
    public int[] kWeakestRows(int[][] mat, int k) {
            int m = mat.length;
            int[][] rows = new int[m][2];
            // count soldiers
            for (int i = 0; i < m; i++) {
                int soldiers = 0;
                for (int num : mat[i]) {
                    soldiers += num;
                }
                rows[i][0] = soldiers;
                rows[i][1] = i;
            }
            // sort
            Arrays.sort(rows, (a, b) -> {
                if (a[0] == b[0]) {
                    return a[1] - b[1];
                }
                return a[0] - b[0];
            });
            int[] result = new int[k];
            for (int i = 0; i < k; i++) {
                result[i] = rows[i][1];
            }
            return result;
        }

        public static void main(String[] args) {

            int[][] mat = {
                    {1,1,0,0,0},
                    {1,1,1,1,0},
                    {1,0,0,0,0},
                    {1,1,0,0,0},
                    {1,1,1,1,1}
            };

            int k = 3;

            TheKWeakestRowMatrix obj = new TheKWeakestRowMatrix();

            int[] ans = obj.kWeakestRows(mat, k);

            for (int x : ans) {
                System.out.print(x + " ");
            }
        }
    }

