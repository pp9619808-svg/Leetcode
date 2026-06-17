package stringss;

public class FindError {
    public static  int[]find(int[]nums){
        int n=nums.length;
        int []count=new  int[n+1];
        //count frequenc
        for (int num:nums){
            count[num]++;
        }
        int duplicate=-1;
        int missing=-1;
        for (int i=1;i<=n;i++){
            if (count[i]==2)duplicate=i;
            if (count[i]==0)missing=i;
        }
        return new int[]{duplicate,missing};
    }
    public static void main(String[] args){

        int[] nums = {1,1,3,4};

        FindError obj = new FindError();
        int[] result = obj.find(nums);

        System.out.println(result[0] + " " + result[1]);
    }

}
