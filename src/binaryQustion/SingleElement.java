package binaryQustion;

public class SingleElement {
    static int singleNonDuplicate(int[]a){
        int st=0;
        int end=a.length;
        while (st<end){
            int mid=st+(end-st)/2;
            if(mid%2==1){
                mid--;
            }
            if (a[mid]==a[mid+1]){
                st=mid+2;
            }
            else {
                end=mid;
            }
        }
        return a[st];
}
public static void main(String[] args){
        int[]a={1,1,2,2,3,4,4,5,5};
        System.out.println(singleNonDuplicate(a));
}
}
