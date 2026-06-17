public class Algorithm37BubbleSort {
    static void bubbleSort(int[]a){
        int n = a.length;
        // n-1 iteration? passes
        for(int i =0;i<n-1;i++){
            for( int j=0;j<n-i-1;j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }}
   public static void main(String[]args){
            int[]a= { 1,4,3,5,6,2,8};
            bubbleSort(a);
            for(int i:a){
                System.out.print(i+ " ");
            }
        }


}
