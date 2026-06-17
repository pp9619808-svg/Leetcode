package Stacks;


import java.util.Stack;

public class FinalPricesWithASpecial {
    public static int[]findprice(int[]prices){
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < prices.length; i++) {

            while (!stack.isEmpty() &&
                    prices[stack.peek()] >= prices[i]) {

                int index = stack.pop();

                prices[index] =
                        prices[index] - prices[i];
            }

            stack.push(i);
        }

        return prices;
    }

    public static void main(String[] args) {

        int[] prices = {8,4,6,2,3};

        FinalPricesWithASpecial obj = new FinalPricesWithASpecial();

        int[] ans = obj.findprice(prices);

        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}