import java.util.ArrayList;
public class Recursion33Main {
    static void  allIndices2( int []a, int n, int x, int idx){
        if(idx>=n)return;;
        if(a[idx]==x)System.out.println(idx);
        allIndices2(a,n,x,idx+1);
    }

    static int firstIndex1(int[]a,int n, int target ,int idx ){
        if( idx==n)return -1;
        if(a[idx]==target)return idx;
        return firstIndex1(a,n,target,idx+1);
    }
    static int lastIndex(int[]a,int n, int target,int idx){
        if(idx==-1)return -1;
        if(a[idx]==target)return idx;
        return lastIndex(a,n,target,idx-1);
    }

    public static void main(String[] args){
        int[]a = { 1,2,2,2,3};
        int target = 3;
        int n= a.length;
        System.out.println(firstIndex1(a,n,target,0));
        System.out.println(lastIndex(a, n, target, n-1));
  allIndices2(a,n,target,0);

    }


}
