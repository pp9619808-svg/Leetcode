package Quastion;

public class unicknumber {
    static int Number(int[]arr){
        int n= arr.length;
        int ans=0;
        for(int i=0;i<n-1;i++){
                if(arr[i]!=arr[i+1]){
                    ans=arr[i];
                }
            }
        return ans;
    }
    public static void main(String[] args){
        int[]arr={2,3,2,6,3};
        System.out.println(Number(arr));
    }
}
