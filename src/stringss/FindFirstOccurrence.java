package stringss;
//28
public class FindFirstOccurrence {
    public int strStr(String haystack,String needle){
        int n=haystack.length();
        int m=needle.length();
        for(int i=0;i<n-m;i++){
            int j=0;
            while (j<m && haystack.charAt(i+j)==needle.charAt(j)){
                j++;
            }
            if (j==m)return i;
        }
        return haystack.indexOf(needle);
    }
    public static void main(String[] args){
        String haystack="sadbutsad";
        String needle ="sad";
        FindFirstOccurrence obj=new FindFirstOccurrence();
      System.out.println(obj.strStr(haystack,needle));
    }
}
