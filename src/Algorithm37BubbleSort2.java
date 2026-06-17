public class Algorithm37BubbleSort2 {
    static void bubbleShort2(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            boolean flag = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
            if (!flag) {
                return;
            }}}

            public static void main (String[]args){
        int []a={2,4,5,3,6,8,7};
        bubbleShort2(a);
        for(int i:a){
            System.out.print(i+" ");
        }
            }
    }
