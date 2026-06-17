package Quastion;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class ContainerMostWater {
  public static int MaxArea(int[]height){
      int i=0;
      int j=height.length-1;
      int maxWater=0;
      while (i<j){
          int h=Math.min(height[i],height[j]);
          int w=j-i;
          int area=h*w;
          maxWater=Math.max(maxWater,area);
          //move smaller height pointer
          if (height[i]<height[j]){
              i++;
          }else {
              j--;
          }
      }
      return maxWater;
  }



    public  static  int maxArea(int[]height){
      int maxWater=0;
      for(int i=0;i<height.length;i++){
          for (int j=i+1;j<height.length;j++){
              int w=j-i;
              int h=min(height[i] ,height[j]);
              int currentWater=w*h;
              maxWater=max(maxWater,currentWater);
          }
      }
      return maxWater;
    }
    public static void main(String[] args){
        int[]height={1,8,6,2,5,4,8,3,7};
        ContainerMostWater obj=new ContainerMostWater();
        System.out.println(obj.maxArea(height));
        System.out.println(obj.MaxArea(height));
    }
}
