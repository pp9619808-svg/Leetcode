public class Algorithms44Shorting {
  static void  display(int []num){
      for(int val:num){
          System.out.print(val + " ");
      }
      System.out.println();
  }
  static void sortAer(int[]num){
      int n= num.length;
      int x=-1,y=-1;
      if(n<=1){//corner case.\,
          return;
      }
      //process all adjacent elements
      for(int i=1;i<n;i++){
          if(num[i-1]>num[i]){
              if(x==-1){
                  x=i-1;
                  y=i;
              }
              else {
                  y=i;
              }
          }
      }
      int temp=num[x];
      num[x]=num[y];
      num[y]=temp;
  }
  public static void main(String[] args){
      int[] num = {10,4,5,6,7,8,9,3};
    //  int [] num = {3};
      sortAer(num);
     display(num);
  }
}
