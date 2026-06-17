package stringss;
//1122
public class RelativeSortArray {
    public static int []relativeSortArray(int[]arr1,int[]arr2){
        int[] count = new int[1001];

        // frequency count
        for (int num : arr1) {
            count[num]++;
        }

        int index = 0;


        // place arr2 elements first
        for (int num : arr2) {

            while (count[num] > 0) {
                arr1[index++] = num;
                count[num]--;
            }
        }

        // remaining elements in ascending order
        for (int i = 0; i < count.length; i++) {

            while (count[i] > 0) {
                arr1[index++] = i;
                count[i]--;
            }
        }

        return arr1;
    }

    public static void main(String[] args){
        int[] arr1 = {2,3,1,3,2,4,6,7,9,2,19};
        int[] arr2 = {2,1,4,3,9,6};
       RelativeSortArray obj=new  RelativeSortArray();
      int[]ans= obj.relativeSortArray(arr1,arr2);
      for (int x:ans){
          System.out.print(x + " ");
      }


    }
}
