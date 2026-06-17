package binaryQustion;
//Given two numbers N and M, find the Nth root of M. The Nth root of a number M is defined as a number X such that when X
// is raised to the power of N, it equals M. If the Nth root is not an integer, return -1.
public class NthRoot {
    static int findNthRoot(int N,int M){
        int st=1;
        int end=M;
        while (st<=end){
            int mid=st+(end-st)/2;
            long power=1;
            for (int i=0;i<N;i++){
                power*=mid;
                if(power>M)break;
            }
            if (power==M){
                return mid;
            }else  if(power<M){
                st=M+1;
            }
            else {
                end=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int N=2;
        int M=16;
        System.out.println(findNthRoot(N,M));
    }
}
