public class BinarySearch48 {
   static boolean inDivisionPossible(int[]a,int m , int mxChocAllomed){
        int numOfStudents =1;
        int cho = 0;
        for(int i = 0;i<a.length;i++){
            if(a[i]>mxChocAllomed)return false;
            if(cho+a[i]<=mxChocAllomed){
                cho+=a[i];
            }else {
                numOfStudents++;
                cho=a[i];
            }
        }if (numOfStudents>m)return false;
        return true;}

   static int distributeChocllates(int[]a,int m){
       if (a.length<m)return -1;
       int ans =0, st=1,end=(int )1e9;
       while (st<=end){
           int mid=st+(end-st)/2;
           if (inDivisionPossible(a,m,mid)){
               ans=mid;
               end=mid-1;
           }else {
st=mid+1;
           }
       }
       return ans;
    }
//public static void main(String[] args){
//    int []a={5,3,1,4,2};
//    int m=3;
//    System.out.println(distributeChocllates(a,m));}




static boolean isPossible(int[]a,int k, int dist){
int kidsPlaced=1;
int lastKid = a[0];
for(int i = 1;i<a.length;i++){
    if( a[i]-lastKid>=dist){
        kidsPlaced++;
        lastKid=a[i];
    }
}return kidsPlaced>=k;
}
static int raceTrack(int[]a,int k) {
    if (k > a.length) return -1;
    int st = 0, end = (int) 1e9;
    int ans = -1;
    while (st <= end) {
        int mid = st + (end - st) / 2;
        if (isPossible(a, k, mid)) {
            ans = mid;
            st = mid + 1;
        } else {
            end = mid - 1;
        }
    }return ans;
}
    public static void main(String[] args){
       int []a={1,2,4,8,9};
       int k=2;
       System.out.println(raceTrack(a,k));
        int []arr={5,3,1,4,2};
        int m=3;
        System.out.println(distributeChocllates(arr,m));



   }

}

