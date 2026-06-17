package Quastion;

public class SingleNumber {
static int singel(int[]nums){
    int result = 0;

    for (int num : nums) {
        result ^= num;
    }

    return result;

}
public static void main(String[] args){
    int[]arr={4,5,5,4,3};
    System.out.println(SingleNumber.singel(arr));
}

}
