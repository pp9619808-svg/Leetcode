public class Recursion29SOD {
    static int sod(int n){
    //    if(n>=0&&n<=9)return n;
        //base case
        if (n >= 0 && n <= 9) {
            return n;
        }
        //recursive work
        int smallAns = sod(n/10);
        //self woek
        return  smallAns+n%10;
       // return sod(n/10)+n%10;

    }
    public static void main(String[] args){

        System.out.println(sod(123456));
    }
}
