package queues;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class RevealCardsIn {
    public int[] deckRevealedIncreasing(int[] deck) {
int n=deck.length;
        Arrays.sort(deck);
        int []ans =new  int[n];
        boolean skip=false;
        int i=0;
        int j=0;
    while (i<n){
        if(ans[j]==0){
           if (skip==false){
               ans[j]=deck[i];
               i++;
           }
skip = !skip;
        }
        j=(j+1)%n;
    }
return ans;
    }


    public int[] DeckRevealedIncreasing(int[] deck) {
int n=deck.length;
Queue<Integer> q = new LinkedList<>();
        Arrays.sort(deck);
int[]ans= new int[n];

        // Store indexes
        for (int i = 0; i < n; i++) {
            q.offer(i);

}
        for (int card : deck) {

            // Place current smallest card
            int index = q.poll();
            ans[index] = card;

            // Move next index to back
            if (!q.isEmpty()) {
                q.offer(q.poll());
            }
        }

        return ans;

    }

    public static void main(String[] args){
        RevealCardsIn obj=new RevealCardsIn();
int[] dack={17,13,11,2,3,5,7};
System.out.println(Arrays.toString(obj.DeckRevealedIncreasing(dack)));
    }
}
