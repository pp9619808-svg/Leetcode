import java.util.Scanner;

public class
Array19PrefixSun {
    static void printArray(int[]arr){
        for (int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    static int []makePrefixSumArray(int[]arr){
        int n=arr.length;
        for(int i=1;i<n;i++){
            arr[i]=arr[i-1]+arr[i];
        }
        return arr;
     }

    static int []MakePrefixSumArray(int[]arr) {
    int n=arr.length;
    int []iref = new int[n];
    iref[0]=arr[0];
    for(int i=1;i<n;i++){
        iref[i]=iref[i-1]+arr[i];
    }
    return iref;
    }

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter array size ");
        int n=sc.nextInt();
        int []arr=new int[n];

        System.out.print("enter " + n +" element ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("input Array");
        printArray(arr);
        int[] iref = MakePrefixSumArray(arr);
        printArray(iref);


        int[] pref = makePrefixSumArray(arr);
        printArray(pref);

    }
}

