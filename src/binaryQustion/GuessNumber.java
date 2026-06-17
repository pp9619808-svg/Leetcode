package binaryQustion;

public class GuessNumber {
    //Dummy guess API(for testing
    static int pick=6;
    public static int guess(int num){
        if (num>pick)return -1;
        if (num<pick)return 1;
        else return 0;
    }
    public static int guessNumber(int n) {
int l=1,h=n;
while (l<=h){
    int mid=l+(h-l)/2;
    if (guess(mid)==0) return mid;
    else if (guess(mid)==-1)h=mid-1;
    else l=mid+1;
}
return -1;
    }
    public static void main(String[] args){
        int n=10;
        System.out.println(guessNumber(n));
    }
}
