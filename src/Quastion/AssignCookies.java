package Quastion;
import java.util.*;
//455
public class AssignCookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int m=g.length;
        int n=s.length;
      int i=0,j=0;
        while (i< m && j<n){
          if (g[i]<=s[j]){
             i++;
        }
           j++;
      }
        return i;

    }
    public static void main(String[] args){
  int[] g={1,2,3};
  int[]s ={1,1};
        AssignCookies obj = new AssignCookies();
        System.out.println(obj.findContentChildren(g, s));

    }
}
