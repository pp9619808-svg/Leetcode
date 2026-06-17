package stringss;
//12
public class IntToRoman {
    public static String inttoRoman(int num){
              int []val={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[]symbols={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder result=new StringBuilder();
        for(int i=0;i<val.length;i++){
            while (num>=val[i]){
                num-=val[i];
                result.append(symbols[i]);
            }
        }
        return result.toString();
    }



    public static void main(String[] args){
        int num=1994;
        IntToRoman obj=new IntToRoman();
        System.out.println(obj.inttoRoman(num));

    }

}
