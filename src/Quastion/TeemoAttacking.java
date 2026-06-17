package Quastion;

public class TeemoAttacking {
    public static int findPoisonedDuration(int[]timeSeries,int duration){
        int total = 0;

        for (int i = 1; i < timeSeries.length; i++) {
            int gap = timeSeries[i] - timeSeries[i - 1];
            total += Math.min(duration, gap);
        }

        return total + duration; // last attack

    }


        public static void main(String[] args) {
        int[] timeSeries = {1, 4};
        int duration = 2;

        System.out.println(findPoisonedDuration(timeSeries, duration));
    }
}